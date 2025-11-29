package com.google.android.gms.internal;

import android.content.SharedPreferences;
import android.util.Log;

/* access modifiers changed from: package-private */
public final class zzcun extends zzcui<String> {
    zzcun(zzcup zzcup, String str, String str2) {
        super(zzcup, str, str2, null);
    }

    /* access modifiers changed from: private */
    /* renamed from: zzc */
    public final String zzb(SharedPreferences sharedPreferences) {
        try {
            return sharedPreferences.getString(this.zzjxb, null);
        } catch (ClassCastException e) {
            String valueOf = String.valueOf(this.zzjxb);
            Log.e("PhenotypeFlag", valueOf.length() != 0 ? "Invalid string value in SharedPreferences for ".concat(valueOf) : new String("Invalid string value in SharedPreferences for "), e);
            return null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.google.android.gms.internal.zzcui
    public final /* synthetic */ String zzkt(String str) {
        return str;
    }
}
