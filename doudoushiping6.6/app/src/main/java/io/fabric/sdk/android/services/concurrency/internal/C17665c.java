package io.fabric.sdk.android.services.concurrency.internal;

/* renamed from: io.fabric.sdk.android.services.concurrency.internal.c */
/* loaded from: classes.dex */
public class C17665c implements AbstractC17663a {

    /* renamed from: a */
    private static final int f56043a = 2;

    /* renamed from: b */
    private final long f56044b;

    /* renamed from: c */
    private final int f56045c;

    public C17665c(long j) {
        this(j, 2);
    }

    public C17665c(long j, int i) {
        this.f56044b = j;
        this.f56045c = i;
    }

    @Override // io.fabric.sdk.android.services.concurrency.internal.AbstractC17663a
    /* renamed from: a */
    public long mo17707a(int i) {
        double d = this.f56044b;
        double pow = Math.pow(this.f56045c, i);
        Double.isNaN(d);
        return (long) (d * pow);
    }
}
