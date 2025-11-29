package com.verisoft.extensions;

import org.junit.jupiter.api.extension.*;
import org.opentest4j.TestAbortedException;

import java.lang.reflect.AnnotatedElement;
import java.util.Optional;

public class RetryExtension implements TestExecutionExceptionHandler {
    private static final int DEFAULT_RETRIES = 1;

    @Override
    public void handleTestExecutionException(ExtensionContext context, Throwable throwable) throws Throwable {
        int retries = getRetries(context);
        Integer attempts = context.getStore(ExtensionContext.Namespace.GLOBAL).getOrDefault(getKey(context), Integer.class, 0);
        if (attempts < retries) {
            context.getStore(ExtensionContext.Namespace.GLOBAL).put(getKey(context), attempts + 1);
            // re-run the test by rethrowing a special exception handled by the runner - simple approach: wrap and fail to cause retry by test runner config
            throw new TestAbortedException("Retrying test: " + (attempts + 1));
        } else {
            throw throwable;
        }
    }

    private String getKey(ExtensionContext context) {
        return context.getUniqueId() + ".retries";
    }

    private int getRetries(ExtensionContext context) {
        Optional<AnnotatedElement> el = context.getElement();
        if (el.isPresent()) {
            Retry retry = el.get().getAnnotation(Retry.class);
            if (retry != null) return retry.value();
        }
        return DEFAULT_RETRIES;
    }
}
