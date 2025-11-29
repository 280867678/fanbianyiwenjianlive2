package com.umeng.socialize;

/* loaded from: classes5.dex */
public class SocializeException extends RuntimeException {

    /* renamed from: b */
    private static final long f50694b = 1;

    /* renamed from: a */
    protected int f50695a;

    /* renamed from: c */
    private String f50696c;

    public int getErrorCode() {
        return this.f50695a;
    }

    public SocializeException(int i, String str) {
        super(str);
        this.f50695a = 5000;
        this.f50696c = "";
        this.f50695a = i;
        this.f50696c = str;
    }

    public SocializeException(String str, Throwable th) {
        super(str, th);
        this.f50695a = 5000;
        this.f50696c = "";
        this.f50696c = str;
    }

    public SocializeException(String str) {
        super(str);
        this.f50695a = 5000;
        this.f50696c = "";
        this.f50696c = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f50696c;
    }
}
