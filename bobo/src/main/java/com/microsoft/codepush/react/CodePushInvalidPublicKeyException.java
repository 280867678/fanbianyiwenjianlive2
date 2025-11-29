package com.microsoft.codepush.react;

/* access modifiers changed from: package-private */
public class CodePushInvalidPublicKeyException extends RuntimeException {
    public CodePushInvalidPublicKeyException(String str, Throwable th) {
        super(str, th);
    }

    public CodePushInvalidPublicKeyException(String str) {
        super(str);
    }
}
