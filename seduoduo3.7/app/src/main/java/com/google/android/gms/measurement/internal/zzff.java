package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
@WorkerThread
/* loaded from: classes.dex */
public final class zzff implements Runnable {

    /* renamed from: a */
    public final zzfc f21415a;

    /* renamed from: b */
    public final int f21416b;

    /* renamed from: c */
    public final Throwable f21417c;

    /* renamed from: d */
    public final byte[] f21418d;

    /* renamed from: e */
    public final String f21419e;

    /* renamed from: f */
    public final Map<String, List<String>> f21420f;

    public zzff(String str, zzfc zzfcVar, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        Preconditions.m24858a(zzfcVar);
        this.f21415a = zzfcVar;
        this.f21416b = i;
        this.f21417c = th;
        this.f21418d = bArr;
        this.f21419e = str;
        this.f21420f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21415a.mo22064a(this.f21419e, this.f21416b, this.f21417c, this.f21418d, this.f21420f);
    }
}
