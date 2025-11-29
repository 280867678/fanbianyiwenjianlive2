package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.net.URL;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
@WorkerThread
/* loaded from: classes.dex */
public final class zzfe implements Runnable {

    /* renamed from: a */
    public final URL f21409a;

    /* renamed from: b */
    public final byte[] f21410b;

    /* renamed from: c */
    public final zzfc f21411c;

    /* renamed from: d */
    public final String f21412d;

    /* renamed from: e */
    public final Map<String, String> f21413e;

    /* renamed from: f */
    public final /* synthetic */ zzfa f21414f;

    public zzfe(zzfa zzfaVar, String str, URL url, byte[] bArr, Map<String, String> map, zzfc zzfcVar) {
        this.f21414f = zzfaVar;
        Preconditions.m24851b(str);
        Preconditions.m24858a(url);
        Preconditions.m24858a(zzfcVar);
        this.f21409a = url;
        this.f21410b = bArr;
        this.f21411c = zzfcVar;
        this.f21412d = str;
        this.f21413e = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfe.run():void");
    }
}
