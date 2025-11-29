package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.ai */
/* loaded from: classes.dex */
public class TProtocolException extends TException {

    /* renamed from: a */
    public static final int f4261a = 0;

    /* renamed from: b */
    public static final int f4262b = 1;

    /* renamed from: c */
    public static final int f4263c = 2;

    /* renamed from: d */
    public static final int f4264d = 3;

    /* renamed from: e */
    public static final int f4265e = 4;

    /* renamed from: f */
    public static final int f4266f = 5;

    /* renamed from: h */
    private static final long f4267h = 1;

    /* renamed from: g */
    public int f4268g;

    public TProtocolException() {
        this.f4268g = 0;
    }

    /* renamed from: a */
    public int m10707a() {
        return this.f4268g;
    }

    public TProtocolException(int i) {
        this.f4268g = 0;
        this.f4268g = i;
    }

    public TProtocolException(int i, String str) {
        super(str);
        this.f4268g = 0;
        this.f4268g = i;
    }

    public TProtocolException(String str) {
        super(str);
        this.f4268g = 0;
    }

    public TProtocolException(int i, Throwable th) {
        super(th);
        this.f4268g = 0;
        this.f4268g = i;
    }

    public TProtocolException(Throwable th) {
        super(th);
        this.f4268g = 0;
    }

    public TProtocolException(String str, Throwable th) {
        super(str, th);
        this.f4268g = 0;
    }

    public TProtocolException(int i, String str, Throwable th) {
        super(str, th);
        this.f4268g = 0;
        this.f4268g = i;
    }
}
