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
public final class C4122kc {

    /* renamed from: a */
    private String f23395a;

    /* renamed from: b */
    private Set<Integer> f23396b = new HashSet();

    /* renamed from: c */
    private Map<Integer, C4118jz> f23397c = new ArrayMap();

    /* renamed from: d */
    private final /* synthetic */ C4116jx f23398d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4122kc(C4116jx jxVar, String str) {
        this.f23398d = jxVar;
        this.f23395a = str;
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
    public final java.util.List<com.google.android.gms.internal.measurement.zzbr.C3811a> m18432a(java.util.List<com.google.android.gms.internal.measurement.zzbr.C3815c> r61, java.util.List<com.google.android.gms.internal.measurement.zzbr.C3829j> r62, java.lang.Long r63) {
        /*
            Method dump skipped, instructions count: 2127
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C4122kc.m18432a(java.util.List, java.util.List, java.lang.Long):java.util.List");
    }

    /* renamed from: a */
    private final C4118jz m18434a(int i) {
        if (this.f23397c.containsKey(Integer.valueOf(i))) {
            return this.f23397c.get(Integer.valueOf(i));
        }
        C4118jz jzVar = new C4118jz(this.f23398d, this.f23395a);
        this.f23397c.put(Integer.valueOf(i), jzVar);
        return jzVar;
    }

    /* renamed from: a */
    private final boolean m18433a(int i, int i2) {
        BitSet bitSet;
        if (this.f23397c.get(Integer.valueOf(i)) == null) {
            return false;
        }
        bitSet = this.f23397c.get(Integer.valueOf(i)).f23375c;
        return bitSet.get(i2);
    }
}
