package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.aw */
/* loaded from: classes2.dex */
public class TTransportException extends TException {

    /* renamed from: a */
    public int f34553a;

    public TTransportException() {
        this.f34553a = 0;
    }

    public TTransportException(int i) {
        this.f34553a = 0;
        this.f34553a = i;
    }

    public TTransportException(int i, String str) {
        super(str);
        this.f34553a = 0;
        this.f34553a = i;
    }

    public TTransportException(String str) {
        super(str);
        this.f34553a = 0;
    }

    public TTransportException(int i, Throwable th) {
        super(th);
        this.f34553a = 0;
        this.f34553a = i;
    }
}
