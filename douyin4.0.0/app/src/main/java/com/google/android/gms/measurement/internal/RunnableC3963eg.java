package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
@WorkerThread
/* renamed from: com.google.android.gms.measurement.internal.eg */
/* loaded from: classes.dex */
final class RunnableC3963eg implements Runnable {

    /* renamed from: a */
    private final AbstractC3959ec f22840a;

    /* renamed from: b */
    private final int f22841b;

    /* renamed from: c */
    private final Throwable f22842c;

    /* renamed from: d */
    private final byte[] f22843d;

    /* renamed from: e */
    private final String f22844e;

    /* renamed from: f */
    private final Map<String, List<String>> f22845f;

    private RunnableC3963eg(String str, AbstractC3959ec ecVar, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        C3156aa.m21635a(ecVar);
        this.f22840a = ecVar;
        this.f22841b = i;
        this.f22842c = th;
        this.f22843d = bArr;
        this.f22844e = str;
        this.f22845f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22840a.mo18542a(this.f22844e, this.f22841b, this.f22842c, this.f22843d, this.f22845f);
    }
}
