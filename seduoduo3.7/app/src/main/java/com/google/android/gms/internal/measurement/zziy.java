package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zziy<K, V> {
    /* renamed from: a */
    public static <K, V> void m23493a(zzhf zzhfVar, zzix<K, V> zzixVar, K k, V v) throws IOException {
        zzho.m23607a(zzhfVar, zzixVar.f20707a, 1, k);
        zzho.m23607a(zzhfVar, zzixVar.f20709c, 2, v);
    }

    /* renamed from: a */
    public static <K, V> int m23492a(zzix<K, V> zzixVar, K k, V v) {
        return zzho.m23603a(zzixVar.f20707a, 1, k) + zzho.m23603a(zzixVar.f20709c, 2, v);
    }
}
