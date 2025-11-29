package com.squareup.okhttp.internal;

/* renamed from: com.squareup.okhttp.internal.f */
/* loaded from: classes5.dex */
public abstract class AbstractRunnableC11885f implements Runnable {

    /* renamed from: a */
    private final String f40382a;

    /* renamed from: e */
    protected abstract void mo32146e();

    public AbstractRunnableC11885f(String str, Object... objArr) {
        this.f40382a = String.format(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f40382a);
        try {
            mo32146e();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
