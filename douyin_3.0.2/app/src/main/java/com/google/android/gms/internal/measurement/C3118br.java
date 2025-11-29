package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.br */
/* loaded from: classes.dex */
public final class C3118br extends AbstractC3113bm<Boolean> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3118br(C3119bs bsVar, String str, Boolean bool) {
        super(bsVar, str, bool, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3113bm
    /* renamed from: a */
    final /* synthetic */ Boolean mo18132a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (C3096aw.f19950b.matcher(str).matches()) {
                return true;
            }
            if (C3096aw.f19951c.matcher(str).matches()) {
                return false;
            }
        }
        String b = super.m18146b();
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(String.valueOf(b).length() + 28 + String.valueOf(valueOf).length());
        sb.append("Invalid boolean value for ");
        sb.append(b);
        sb.append(": ");
        sb.append(valueOf);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
