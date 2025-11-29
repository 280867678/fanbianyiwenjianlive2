package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;
import java.net.URL;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
@WorkerThread
/* renamed from: com.google.android.gms.measurement.internal.ef */
/* loaded from: classes.dex */
public final class RunnableC3962ef implements Runnable {

    /* renamed from: a */
    private final URL f22834a;

    /* renamed from: b */
    private final byte[] f22835b;

    /* renamed from: c */
    private final AbstractC3959ec f22836c;

    /* renamed from: d */
    private final String f22837d;

    /* renamed from: e */
    private final Map<String, String> f22838e;

    /* renamed from: f */
    private final /* synthetic */ C3957ea f22839f;

    public RunnableC3962ef(C3957ea eaVar, String str, URL url, byte[] bArr, Map<String, String> map, AbstractC3959ec ecVar) {
        this.f22839f = eaVar;
        C3156aa.m21633a(str);
        C3156aa.m21635a(url);
        C3156aa.m21635a(ecVar);
        this.f22834a = url;
        this.f22835b = bArr;
        this.f22836c = ecVar;
        this.f22837d = str;
        this.f22838e = map;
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.RunnableC3962ef.run():void");
    }
}
