package com.arialyy.aria.exception;

/* loaded from: classes.dex */
public class AriaException extends Exception {
    public AriaException(String str) {
        super(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AriaException(String str, Exception exc) {
        super(String.format("%s\n%s", r0));
        Object[] objArr = new Object[2];
        String str2 = "";
        objArr[0] = str == null ? str2 : str;
        objArr[1] = exc != null ? exc.getMessage() : str2;
    }
}
