package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C2793aa;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
@WorkerThread
/* renamed from: com.google.android.gms.measurement.internal.eg */
/* loaded from: classes.dex */
final class RunnableC3600eg implements Runnable {

    /* renamed from: a */
    private final AbstractC3596ec f20814a;

    /* renamed from: b */
    private final int f20815b;

    /* renamed from: c */
    private final Throwable f20816c;

    /* renamed from: d */
    private final byte[] f20817d;

    /* renamed from: e */
    private final String f20818e;

    /* renamed from: f */
    private final Map<String, List<String>> f20819f;

    private RunnableC3600eg(String str, AbstractC3596ec ecVar, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        C2793aa.m19050a(ecVar);
        this.f20814a = ecVar;
        this.f20815b = i;
        this.f20816c = th;
        this.f20817d = bArr;
        this.f20818e = str;
        this.f20819f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20814a.mo15957a(this.f20818e, this.f20815b, this.f20816c, this.f20817d, this.f20819f);
    }
}
