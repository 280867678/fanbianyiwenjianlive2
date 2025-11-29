package com.google.android.gms.internal.measurement;

import android.util.Log;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzdg extends zzdc<Boolean> {
    public zzdg(zzdl zzdlVar, String str, Boolean bool, boolean z) {
        super(zzdlVar, str, bool, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzdc
    /* renamed from: a */
    public final /* synthetic */ Boolean mo23915a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (zzck.f20345c.matcher(str).matches()) {
                return true;
            }
            if (zzck.f20346d.matcher(str).matches()) {
                return false;
            }
        }
        String b = super.m23925b();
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
