package com;

import java.io.File;

/* compiled from: ۖۢۖۢۢۖۢۢۖۢۖۢۢۖۖۢۢۢۖۖۖۖۖۖۢۖۢۢۖۢ */
/* renamed from: com.rg */
/* loaded from: classes6.dex */
public final class C11453rg {

    /* renamed from: a */
    public final C11454rh f39173a;

    /* renamed from: b */
    public final boolean[] f39174b;

    /* renamed from: c */
    public boolean f39175c;

    /* renamed from: d */
    public final /* synthetic */ C11456rj f39176d;

    public /* synthetic */ C11453rg(C11456rj rjVar, C11454rh rhVar, CallableC11451re reVar) {
        this.f39176d = rjVar;
        this.f39173a = rhVar;
        this.f39174b = rhVar.f39181e ? null : new boolean[rjVar.f39192g];
    }

    /* renamed from: a */
    public void m33533a() {
        this.f39176d.m33529a(this, false);
    }

    /* renamed from: a */
    public File m33532a(int i) {
        File file;
        synchronized (this.f39176d) {
            if (this.f39173a.f39182f == this) {
                if (!this.f39173a.f39181e) {
                    this.f39174b[i] = true;
                }
                file = this.f39173a.f39180d[i];
                if (!this.f39176d.f39186a.exists()) {
                    this.f39176d.f39186a.mkdirs();
                }
            } else {
                throw new IllegalStateException();
            }
        }
        return file;
    }
}
