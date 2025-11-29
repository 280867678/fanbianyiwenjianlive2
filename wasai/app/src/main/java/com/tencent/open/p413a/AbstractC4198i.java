package com.tencent.open.p413a;

import com.tencent.open.p413a.C4189d;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.a.i */
/* loaded from: classes.dex */
public abstract class AbstractC4198i {

    /* renamed from: a */
    private volatile int f18904a;

    /* renamed from: b */
    private volatile boolean f18905b;

    /* renamed from: c */
    private C4197h f18906c;

    /* renamed from: a */
    protected abstract void mo5580a(int i, Thread thread, long j, String str, String str2, Throwable th);

    public AbstractC4198i() {
        this(C4188c.f18879a, true, C4197h.f18903a);
    }

    public AbstractC4198i(int i, boolean z, C4197h hVar) {
        this.f18904a = C4188c.f18879a;
        this.f18905b = true;
        this.f18906c = C4197h.f18903a;
        m5581a(i);
        m5578a(z);
        m5579a(hVar);
    }

    /* renamed from: b */
    public void m5577b(int i, Thread thread, long j, String str, String str2, Throwable th) {
        if (m5576d() && C4189d.C4190a.m5610a(this.f18904a, i)) {
            mo5580a(i, thread, j, str, str2, th);
        }
    }

    /* renamed from: a */
    public void m5581a(int i) {
        this.f18904a = i;
    }

    /* renamed from: d */
    public boolean m5576d() {
        return this.f18905b;
    }

    /* renamed from: a */
    public void m5578a(boolean z) {
        this.f18905b = z;
    }

    /* renamed from: e */
    public C4197h m5575e() {
        return this.f18906c;
    }

    /* renamed from: a */
    public void m5579a(C4197h hVar) {
        this.f18906c = hVar;
    }
}
