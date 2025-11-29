package com.google.android.gms.measurement.internal;

import b.b.a;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class ca {

    /* renamed from: a  reason: collision with root package name */
    private String f6449a;

    /* renamed from: b  reason: collision with root package name */
    private Set<Integer> f6450b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private Map<Integer, z9> f6451c = new a();

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ x9 f6452d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ca(x9 x9Var, String str) {
        this.f6452d = x9Var;
        this.f6449a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0258 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x076c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0251  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.internal.measurement.zzbr.a> a(java.util.List<com.google.android.gms.internal.measurement.zzbr.c> r62, java.util.List<com.google.android.gms.internal.measurement.zzbr.j> r63, java.lang.Long r64) {
        /*
            Method dump skipped, instructions count: 2119
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.ca.a(java.util.List, java.util.List, java.lang.Long):java.util.List");
    }

    private final z9 a(int i) {
        if (this.f6451c.containsKey(Integer.valueOf(i))) {
            return this.f6451c.get(Integer.valueOf(i));
        }
        z9 z9Var = new z9(this.f6452d, this.f6449a, null);
        this.f6451c.put(Integer.valueOf(i), z9Var);
        return z9Var;
    }

    private final boolean a(int i, int i2) {
        BitSet bitSet;
        if (this.f6451c.get(Integer.valueOf(i)) == null) {
            return false;
        }
        bitSet = this.f6451c.get(Integer.valueOf(i)).f6698c;
        return bitSet.get(i2);
    }
}
