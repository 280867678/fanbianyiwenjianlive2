package com;

/* compiled from: ۖۢۢۖۢۖۢۖۢۢۢۖۢۢۖۢۢۢۢۢۖۢۖۢۢۢۢۖۢۢ */
/* renamed from: com.hU */
/* loaded from: classes6.dex */
public class RunnableC7569hU implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C5192gW f25307a;

    public RunnableC7569hU(C5192gW gWVar) {
        this.f25307a = gWVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C5192gW gWVar = this.f25307a;
        if (gWVar != null) {
            while (true) {
                try {
                    gWVar.m52374a((C5191gV) gWVar.f15444c.remove());
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        } else {
            throw null;
        }
    }
}
