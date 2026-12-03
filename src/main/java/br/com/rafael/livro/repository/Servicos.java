
package br.com.rafael.livro.repository;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class Servicos {

    private static ApplicationContext context;

    public Servicos(ApplicationContext context) {
        Servicos.context = context;
    }

    public static <T> T getService(Class<T> classe) {
        return context.getBean(classe);
    }
}
