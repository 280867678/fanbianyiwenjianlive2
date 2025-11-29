package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bo */
/* loaded from: classes.dex */
public final class C3115bo extends AbstractC3113bm<Long> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3115bo(C3119bs bsVar, String str, Long l) {
        super(bsVar, str, l, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final Long mo18132a(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        String b = super.m18146b();
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(String.valueOf(b).length() + 25 + String.valueOf(valueOf).length());
        sb.append("Invalid long value for ");
        sb.append(b);
        sb.append(": ");
        sb.append(valueOf);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
