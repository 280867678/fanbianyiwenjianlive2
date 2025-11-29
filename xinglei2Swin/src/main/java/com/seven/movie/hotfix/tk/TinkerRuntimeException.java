package com.seven.movie.hotfix.tk;

public class TinkerRuntimeException extends RuntimeException {
    private static final String TINKER_RUNTIME_EXCEPTION_PREFIX = "Tinker Exception:";
    private static final long serialVersionUID = 1;

    public TinkerRuntimeException(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(TINKER_RUNTIME_EXCEPTION_PREFIX);
        stringBuilder.append(str);
        super(stringBuilder.toString());
    }

    public TinkerRuntimeException(String str, Throwable th) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(TINKER_RUNTIME_EXCEPTION_PREFIX);
        stringBuilder.append(str);
        super(stringBuilder.toString(), th);
    }
}
