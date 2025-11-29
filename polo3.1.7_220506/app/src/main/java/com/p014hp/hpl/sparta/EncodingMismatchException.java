package com.p014hp.hpl.sparta;

/* renamed from: com.hp.hpl.sparta.EncodingMismatchException */
/* loaded from: classes.dex */
public class EncodingMismatchException extends ParseException {
    public String declaredEncoding_;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EncodingMismatchException(String str, String str2, String str3) {
        super(str, 0, r4, str2, "encoding '" + str2 + "' declared instead of of " + str3 + " as expected");
        char charAt = str2.charAt(str2.length() - 1);
        this.declaredEncoding_ = str2;
    }

    public String getDeclaredEncoding() {
        return this.declaredEncoding_;
    }
}
