package com.google.android.gms.p203b.p204a;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.common.C3140g;

/* renamed from: com.google.android.gms.b.a.c */
/* loaded from: classes.dex */
public final class C2901c {

    /* renamed from: a */
    private SharedPreferences f20784a;

    public C2901c(Context context) {
        try {
            Context h = C3140g.m21725h(context);
            this.f20784a = h == null ? null : h.getSharedPreferences("google_ads_flags", 0);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while getting SharedPreferences ", th);
            this.f20784a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final float m22490a(String str, float f) {
        try {
            if (this.f20784a == null) {
                return 0.0f;
            }
            return this.f20784a.getFloat(str, 0.0f);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th);
            return 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final String m22489a(String str, String str2) {
        try {
            return this.f20784a == null ? str2 : this.f20784a.getString(str, str2);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th);
            return str2;
        }
    }

    /* renamed from: a */
    public final boolean m22488a(String str, boolean z) {
        try {
            if (this.f20784a == null) {
                return false;
            }
            return this.f20784a.getBoolean(str, false);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th);
            return false;
        }
    }
}
