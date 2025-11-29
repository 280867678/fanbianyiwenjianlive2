package io.fabric.sdk.android.services.concurrency.internal;

/* renamed from: io.fabric.sdk.android.services.concurrency.internal.b */
/* loaded from: classes.dex */
public class C17664b implements AbstractC17667e {

    /* renamed from: a */
    private final int f56042a;

    public C17664b() {
        this(1);
    }

    public C17664b(int i) {
        this.f56042a = i;
    }

    @Override // io.fabric.sdk.android.services.concurrency.internal.AbstractC17667e
    /* renamed from: a */
    public boolean mo17702a(int i, Throwable th) {
        return i < this.f56042a;
    }
}
