package com.google.android.gms.measurement.internal;

import androidx.p013b.ArrayMap;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.kc */
/* loaded from: classes.dex */
public final class C3759kc {

    /* renamed from: a */
    private String f21369a;

    /* renamed from: b */
    private Set<Integer> f21370b = new HashSet();

    /* renamed from: c */
    private Map<Integer, C3755jz> f21371c = new ArrayMap();

    /* renamed from: d */
    private final /* synthetic */ C3753jx f21372d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3759kc(C3753jx jxVar, String str) {
        this.f21372d = jxVar;
        this.f21369a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x025e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0774 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0257  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.internal.measurement.zzbr.C3448a> m15847a(java.util.List<com.google.android.gms.internal.measurement.zzbr.C3452c> r61, java.util.List<com.google.android.gms.internal.measurement.zzbr.C3466j> r62, java.lang.Long r63) {
        /*
            Method dump skipped, instructions count: 2127
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3759kc.m15847a(java.util.List, java.util.List, java.lang.Long):java.util.List");
    }

    /* renamed from: a */
    private final C3755jz m15849a(int i) {
        if (this.f21371c.containsKey(Integer.valueOf(i))) {
            return this.f21371c.get(Integer.valueOf(i));
        }
        C3755jz jzVar = new C3755jz(this.f21372d, this.f21369a);
        this.f21371c.put(Integer.valueOf(i), jzVar);
        return jzVar;
    }

    /* renamed from: a */
    private final boolean m15848a(int i, int i2) {
        BitSet bitSet;
        if (this.f21371c.get(Integer.valueOf(i)) == null) {
            return false;
        }
        bitSet = this.f21371c.get(Integer.valueOf(i)).f21349c;
        return bitSet.get(i2);
    }
}
