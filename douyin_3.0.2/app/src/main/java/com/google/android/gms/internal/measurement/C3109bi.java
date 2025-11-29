package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bi */
/* loaded from: classes.dex */
public final class C3109bi {
    @Nullable

    /* renamed from: a */
    private final Map<String, Map<String, String>> f19986a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3109bi(@Nullable Map<String, Map<String, String>> map) {
        this.f19986a = map;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3109bi m18160a() {
        return new C3109bi(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public final String m18159a(@Nullable Uri uri, @Nullable String str, @Nullable String str2, String str3) {
        if (this.f19986a == null) {
            return null;
        }
        if (uri != null) {
            str = uri.toString();
        } else if (str == null) {
            return null;
        }
        Map<String, String> map = this.f19986a.get(str);
        if (map == null) {
            return null;
        }
        if (str2 != null) {
            String valueOf = String.valueOf(str2);
            String valueOf2 = String.valueOf(str3);
            str3 = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
        return map.get(str3);
    }
}
