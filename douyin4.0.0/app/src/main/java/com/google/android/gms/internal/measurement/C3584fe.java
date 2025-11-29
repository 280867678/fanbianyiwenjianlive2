package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fe */
/* loaded from: classes.dex */
public final class C3584fe<K, V> {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <K, V> void m20502a(zzen zzenVar, C3583fd<K, V> fdVar, K k, V v) throws IOException {
        C3542dw.m20603a(zzenVar, fdVar.f22182a, 1, k);
        C3542dw.m20603a(zzenVar, fdVar.f22184c, 2, v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <K, V> int m20503a(C3583fd<K, V> fdVar, K k, V v) {
        return C3542dw.m20602a(fdVar.f22182a, 1, k) + C3542dw.m20602a(fdVar.f22184c, 2, v);
    }
}
