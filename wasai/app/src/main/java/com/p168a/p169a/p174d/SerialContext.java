package com.p168a.p169a.p174d;

/* renamed from: com.a.a.d.av */
/* loaded from: classes.dex */
public class SerialContext {

    /* renamed from: a */
    public final SerialContext f7654a;

    /* renamed from: b */
    public final Object f7655b;

    /* renamed from: c */
    public final Object f7656c;

    /* renamed from: d */
    public final int f7657d;

    public SerialContext(SerialContext avVar, Object obj, Object obj2, int i, int i2) {
        this.f7654a = avVar;
        this.f7655b = obj;
        this.f7656c = obj2;
        this.f7657d = i;
    }

    public String toString() {
        if (this.f7654a == null) {
            return "$";
        }
        if (this.f7656c instanceof Integer) {
            return this.f7654a.toString() + "[" + this.f7656c + "]";
        }
        return this.f7654a.toString() + "." + this.f7656c;
    }
}
