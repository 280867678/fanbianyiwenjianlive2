package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C2793aa;
import java.net.URL;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
@WorkerThread
/* renamed from: com.google.android.gms.measurement.internal.ef */
/* loaded from: classes.dex */
public final class RunnableC3599ef implements Runnable {

    /* renamed from: a */
    private final URL f20808a;

    /* renamed from: b */
    private final byte[] f20809b;

    /* renamed from: c */
    private final AbstractC3596ec f20810c;

    /* renamed from: d */
    private final String f20811d;

    /* renamed from: e */
    private final Map<String, String> f20812e;

    /* renamed from: f */
    private final /* synthetic */ C3594ea f20813f;

    public RunnableC3599ef(C3594ea eaVar, String str, URL url, byte[] bArr, Map<String, String> map, AbstractC3596ec ecVar) {
        this.f20813f = eaVar;
        C2793aa.m19048a(str);
        C2793aa.m19050a(url);
        C2793aa.m19050a(ecVar);
        this.f20808a = url;
        this.f20809b = bArr;
        this.f20810c = ecVar;
        this.f20811d = str;
        this.f20812e = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.RunnableC3599ef.run():void");
    }
}
