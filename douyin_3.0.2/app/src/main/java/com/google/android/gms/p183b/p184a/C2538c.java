package com.google.android.gms.p183b.p184a;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.common.C2777g;

/* renamed from: com.google.android.gms.b.a.c */
/* loaded from: classes.dex */
public final class C2538c {

    /* renamed from: a */
    private SharedPreferences f18758a;

    public C2538c(Context context) {
        try {
            Context h = C2777g.m19140h(context);
            this.f18758a = h == null ? null : h.getSharedPreferences("google_ads_flags", 0);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while getting SharedPreferences ", th);
            this.f18758a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final float m19905a(String str, float f) {
        try {
            if (this.f18758a == null) {
                return 0.0f;
            }
            return this.f18758a.getFloat(str, 0.0f);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th);
            return 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final String m19904a(String str, String str2) {
        try {
            return this.f18758a == null ? str2 : this.f18758a.getString(str, str2);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th);
            return str2;
        }
    }

    /* renamed from: a */
    public final boolean m19903a(String str, boolean z) {
        try {
            if (this.f18758a == null) {
                return false;
            }
            return this.f18758a.getBoolean(str, false);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while reading from SharedPreferences ", th);
            return false;
        }
    }
}
