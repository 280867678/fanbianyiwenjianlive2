package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.p013b.ArrayMap;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bn */
/* loaded from: classes.dex */
public final class C3477bn {
    @GuardedBy("PhenotypeConstants.class")

    /* renamed from: a */
    private static final ArrayMap<String, Uri> f22025a = new ArrayMap<>();

    /* renamed from: a */
    public static synchronized Uri m20724a(String str) {
        Uri uri;
        synchronized (C3477bn.class) {
            uri = f22025a.get(str);
            if (uri == null) {
                String valueOf = String.valueOf(Uri.encode(str));
                uri = Uri.parse(valueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(valueOf) : new String("content://com.google.android.gms.phenotype/"));
                f22025a.put(str, uri);
            }
        }
        return uri;
    }
}
