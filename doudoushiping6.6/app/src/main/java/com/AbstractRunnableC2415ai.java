package com;

/* compiled from: ۖۖۢۖۖۖۖۖۖۢۖۖۢۢۢۖۢۖۖۢۢۖۢۢۢۖۖۢۢۖ */
/* renamed from: com.ai */
/* loaded from: classes6.dex */
public abstract class AbstractRunnableC2415ai implements Runnable {

    /* renamed from: a */
    public final String f4553a;

    public AbstractRunnableC2415ai(String str, Object... objArr) {
        this.f4553a = C8600oh.m42072a(str, objArr);
    }

    /* renamed from: a */
    public abstract void mo31154a();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f4553a);
        try {
            mo31154a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
