package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.br */
/* loaded from: classes.dex */
public final class C3481br extends AbstractC3476bm<Boolean> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3481br(C3482bs bsVar, String str, Boolean bool) {
        super(bsVar, str, bool, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3476bm
    /* renamed from: a */
    final /* synthetic */ Boolean mo20717a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (C3459aw.f21976b.matcher(str).matches()) {
                return true;
            }
            if (C3459aw.f21977c.matcher(str).matches()) {
                return false;
            }
        }
        String b = super.m20731b();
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
