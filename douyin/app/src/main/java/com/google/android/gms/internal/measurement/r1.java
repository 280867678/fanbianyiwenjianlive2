package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class r1 extends m1<Boolean> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public r1(s1 s1Var, String str, Boolean bool) {
        super(s1Var, str, bool, null);
    }

    @Override // com.google.android.gms.internal.measurement.m1
    final /* synthetic */ Boolean a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (w0.f6354c.matcher(str).matches()) {
                return true;
            }
            if (w0.f6355d.matcher(str).matches()) {
                return false;
            }
        }
        String a2 = super.a();
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(String.valueOf(a2).length() + 28 + String.valueOf(valueOf).length());
        sb.append("Invalid boolean value for ");
        sb.append(a2);
        sb.append(": ");
        sb.append(valueOf);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
