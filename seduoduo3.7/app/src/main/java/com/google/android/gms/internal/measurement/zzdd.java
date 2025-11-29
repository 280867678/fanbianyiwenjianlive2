package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.collection.ArrayMap;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzdd {

    /* renamed from: a */
    public static final ArrayMap<String, Uri> f20392a = new ArrayMap<>();

    /* renamed from: a */
    public static synchronized Uri m23917a(String str) {
        Uri uri;
        synchronized (zzdd.class) {
            uri = f20392a.get(str);
            if (uri == null) {
                String valueOf = String.valueOf(Uri.encode(str));
                uri = Uri.parse(valueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(valueOf) : new String("content://com.google.android.gms.phenotype/"));
                f20392a.put(str, uri);
            }
        }
        return uri;
    }
}
