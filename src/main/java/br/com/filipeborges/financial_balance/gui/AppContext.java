package br.com.filipeborges.financial_balance.gui;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppContext {

    private static ApplicationContext applicationContext;

    public AppContext(ApplicationContext appContext) {
        applicationContext = appContext;
    }

    public static <T> T getBean(Class<T> clazz) {
        return applicationContext.getBean(clazz);
    }

}
