package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtilLight;

/* loaded from: classes.dex */
public final class zzb {

    /* renamed from: a */
    public SharedPreferences f19870a;

    public zzb(Context context) {
        try {
            Context b = GooglePlayServicesUtilLight.m24972b(context);
            this.f19870a = b == null ? null : b.getSharedPreferences("google_ads_flags", 0);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while getting SharedPreferences ", th);
            this.f19870a = null;
        }
    }

    /* renamed from: a */
    public final float m24996a(String str, float f) {
        try {
            if (this.f19870a == null) {
                return 0.0f;
            }
            return this.f19870a.getFloat(str, 0.0f);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th);
            return 0.0f;
        }
    }

    /* renamed from: a */
    public final String m24995a(String str, String str2) {
        try {
            return this.f19870a == null ? str2 : this.f19870a.getString(str, str2);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th);
            return str2;
        }
    }

    /* renamed from: a */
    public final boolean m24994a(String str, boolean z) {
        try {
            if (this.f19870a == null) {
                return false;
            }
            return this.f19870a.getBoolean(str, false);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th);
            return false;
        }
    }
}
