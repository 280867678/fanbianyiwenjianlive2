package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.aw */
/* loaded from: classes.dex */
public class TTransportException extends TException {

    /* renamed from: a */
    public static final int f4292a = 0;

    /* renamed from: b */
    public static final int f4293b = 1;

    /* renamed from: c */
    public static final int f4294c = 2;

    /* renamed from: d */
    public static final int f4295d = 3;

    /* renamed from: e */
    public static final int f4296e = 4;

    /* renamed from: g */
    private static final long f4297g = 1;

    /* renamed from: f */
    public int f4298f;

    public TTransportException() {
        this.f4298f = 0;
    }

    /* renamed from: a */
    public int m10680a() {
        return this.f4298f;
    }

    public TTransportException(int i) {
        this.f4298f = 0;
        this.f4298f = i;
    }

    public TTransportException(int i, String str) {
        super(str);
        this.f4298f = 0;
        this.f4298f = i;
    }

    public TTransportException(String str) {
        super(str);
        this.f4298f = 0;
    }

    public TTransportException(int i, Throwable th) {
        super(th);
        this.f4298f = 0;
        this.f4298f = i;
    }

    public TTransportException(Throwable th) {
        super(th);
        this.f4298f = 0;
    }

    public TTransportException(String str, Throwable th) {
        super(str, th);
        this.f4298f = 0;
    }

    public TTransportException(int i, String str, Throwable th) {
        super(str, th);
        this.f4298f = 0;
        this.f4298f = i;
    }
}
