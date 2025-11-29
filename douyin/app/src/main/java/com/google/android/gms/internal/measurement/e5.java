package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class e5<K, V> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> void a(zzen zzenVar, d5<K, V> d5Var, K k, V v) throws IOException {
        w3.a(zzenVar, d5Var.f6189a, 1, k);
        w3.a(zzenVar, d5Var.f6191c, 2, v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> int a(d5<K, V> d5Var, K k, V v) {
        return w3.a(d5Var.f6189a, 1, k) + w3.a(d5Var.f6191c, 2, v);
    }
}
