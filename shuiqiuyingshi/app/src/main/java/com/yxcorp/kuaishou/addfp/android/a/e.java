package com.yxcorp.kuaishou.addfp.android.a;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f5313a;

    /* renamed from: b  reason: collision with root package name */
    private SharedPreferences.Editor f5314b;

    public e(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("kscfg_outdfp", 0);
            this.f5313a = sharedPreferences;
            this.f5314b = sharedPreferences.edit();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void a(String str) {
        this.f5314b.putString("kwtk", str);
        this.f5314b.commit();
    }

    public boolean a() {
        return this.f5313a.getBoolean("xytk", true);
    }

    public String b() {
        return this.f5313a.getString("kwtk", "");
    }
}
