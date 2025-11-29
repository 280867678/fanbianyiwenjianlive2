package com;

import java.util.concurrent.Callable;

/* compiled from: ۖۢۢۖۢۖۖۖۢۢۖۖۖۖۖۢۖۖۢۢۢۖۢۖۢۖۢۢۖۖ */
/* renamed from: com.re */
/* loaded from: classes6.dex */
public class CallableC11451re implements Callable<Void> {

    /* renamed from: a */
    public final /* synthetic */ C11456rj f39172a;

    public CallableC11451re(C11456rj rjVar) {
        this.f39172a = rjVar;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: call  reason: avoid collision after fix types in other method */
    public Void call2() {
        synchronized (this.f39172a) {
            if (this.f39172a.f39194i == null) {
                return null;
            }
            this.f39172a.m33514o();
            if (this.f39172a.m33518k()) {
                this.f39172a.m33515n();
                this.f39172a.f39196k = 0;
            }
            return null;
        }
    }
}
