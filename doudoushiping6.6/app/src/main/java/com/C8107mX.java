package com;

/* compiled from: ۢۖۖۖۖۖۢۢۢۢۢۢۢۢۖۢۖۢۢۖۖۢۖۖۢۖۖۢۖۢ */
/* renamed from: com.mX */
/* loaded from: classes6.dex */
public class C8107mX {

    /* renamed from: a */
    public boolean f26348a;

    /* renamed from: b */
    public boolean f26349b;

    /* renamed from: c */
    public boolean f26350c;

    /* renamed from: a */
    public synchronized boolean m43451a() {
        this.f26349b = true;
        return m43450a(false);
    }

    /* renamed from: a */
    public final boolean m43450a(boolean z) {
        return (this.f26350c || z || this.f26349b) && this.f26348a;
    }

    /* renamed from: b */
    public synchronized boolean m43449b() {
        this.f26350c = true;
        return m43450a(false);
    }

    /* renamed from: b */
    public synchronized boolean m43448b(boolean z) {
        this.f26348a = true;
        return m43450a(z);
    }

    /* renamed from: c */
    public synchronized void m43447c() {
        this.f26349b = false;
        this.f26348a = false;
        this.f26350c = false;
    }
}
