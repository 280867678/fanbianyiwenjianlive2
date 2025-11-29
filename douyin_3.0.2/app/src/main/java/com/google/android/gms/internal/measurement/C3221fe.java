package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fe */
/* loaded from: classes.dex */
public final class C3221fe<K, V> {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <K, V> void m17917a(zzen zzenVar, C3220fd<K, V> fdVar, K k, V v) throws IOException {
        C3179dw.m18018a(zzenVar, fdVar.f20156a, 1, k);
        C3179dw.m18018a(zzenVar, fdVar.f20158c, 2, v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <K, V> int m17918a(C3220fd<K, V> fdVar, K k, V v) {
        return C3179dw.m18017a(fdVar.f20156a, 1, k) + C3179dw.m18017a(fdVar.f20158c, 2, v);
    }
}
