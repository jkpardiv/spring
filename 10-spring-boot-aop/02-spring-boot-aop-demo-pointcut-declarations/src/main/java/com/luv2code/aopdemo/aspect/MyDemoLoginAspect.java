package com.luv2code.aopdemo.aspect;

import com.luv2code.aopdemo.Account;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Aspect
@Component
@Order(2)
public class MyDemoLoginAspect {

    @Around("execution(* com.luv2code.aopdemo.service.*.getFortune(..))")
    public Object aroundGetFortune(ProceedingJoinPoint theProceedingJoinPoint) throws Throwable{

        String method = theProceedingJoinPoint.getSignature().toShortString();
        System.out.println("\n=====>>> Executing @After(finally) on method: "+method);

        //long begin = System.currentTimeMillis();

        long begin = System.nanoTime();

        Object result=null;

        try {
            result = theProceedingJoinPoint.proceed();
        }
        catch (Exception exc){
            System.out.println(exc.getMessage());

            throw exc;
        }
        //long end = System.currentTimeMillis();

        long end = System.nanoTime();

        long duration = end-begin;

        System.out.println("\n======>>> Duration: "+duration +"Seconds");

        return result;

    }

    @After("execution(* com.luv2code.aopdemo.dao.AccountDAO.findAccounts(..))")
    public void afterFinallyFindAccountsAdvice(JoinPoint theJoinPoint){
        String method = theJoinPoint.getSignature().toShortString();
        System.out.println("\n=====>>> Executing @After(finally) on method: "+method);
    }

    @AfterThrowing(
            pointcut = "execution(* com.luv2code.aopdemo.dao.AccountDAO.findAccounts(..))",
            throwing = "theExc")
    public void afterThrowingFindAccountsAdvice(JoinPoint theJoinPoint, Throwable theExc){

        String method = theJoinPoint.getSignature().toShortString();
        System.out.println("\n=====>>> Executing @AfterThrowing on method: "+method);

        System.out.println("\n=====>>> The Exception is : "+theExc);


    }

    @AfterReturning(
            pointcut = "execution(* com.luv2code.aopdemo.dao.AccountDAO.findAccounts(..))",
            returning = "result"
    )
    public void afterReturningFindAccountsAdvice(JoinPoint theJoinPoint, List<Account> result){
        String method = theJoinPoint.getSignature().toShortString();
        System.out.println("\n=====>>> Executing @AfterReturning on method: "+method);

        System.out.println("\n=====>>> result is : "+result);

        convertAccountNamesToUpperCase(result);

        System.out.println("\n=====>>> result is : "+result);
    }

    private void convertAccountNamesToUpperCase(List<Account> result) {

        for(Account tempAccount:result){
            String theUpperName = tempAccount.getName().toUpperCase();

            tempAccount.setName(theUpperName);
        }
        
    }


    @Before("com.luv2code.aopdemo.aspect.LuvAopExpressions.forDaoPackageNoGetterSetter()")
    public void beforeAccountAdvice(JoinPoint theJoinPoint){

        System.out.println("\n=======>>> Executing @Before advice on addAccount()");

        MethodSignature methodSignature = (MethodSignature) theJoinPoint.getSignature();

        System.out.println("Method: "+methodSignature);

        Object[] args = theJoinPoint.getArgs();

        for(Object tempArg:args){
            System.out.println(tempArg);

            if(tempArg instanceof Account){
                Account theAccount = (Account) tempArg;

                System.out.println("account name : "+theAccount.getName());
                System.out.println("account level : "+theAccount.getLevel());
            }

        }

    }


}
