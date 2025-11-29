package com.vector.update_app.listener;

/* loaded from: classes12.dex */
public class ExceptionHandlerHelper {
    private static ExceptionHandler instance;

    public static void init(ExceptionHandler exceptionHandler) {
        if (instance == null) {
            synchronized (ExceptionHandlerHelper.class) {
                if (instance == null) {
                    instance = exceptionHandler;
                }
            }
        }
    }

    public static ExceptionHandler getInstance() {
        return instance;
    }
}
