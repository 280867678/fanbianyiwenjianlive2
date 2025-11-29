package com.vivo.push.p424g;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.vivo.push.g.ab */
/* loaded from: classes2.dex */
public final class SpCache implements AbstractC4597i {

    /* renamed from: a */
    private static String f19195a = "SpCache";

    /* renamed from: b */
    private static String f19196b = "com.vivo.push.cache";

    /* renamed from: c */
    private SharedPreferences f19197c;

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: a */
    public final boolean mo5101a(Context context) {
        if (this.f19197c != null) {
            return true;
        }
        this.f19197c = context.getSharedPreferences(f19196b, 0);
        return true;
    }

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: a */
    public final String mo5100a(String str, String str2) {
        String string = this.f19197c.getString(str, str2);
        String str3 = f19195a;
        C4598s.m5122d(str3, "getString " + str + " is " + string);
        return string;
    }

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: b */
    public final void mo5099b(String str, String str2) {
        SharedPreferences.Editor edit = this.f19197c.edit();
        if (edit != null) {
            edit.putString(str, str2);
            BaseSharePreference.m5182a(edit);
            C4598s.m5122d(f19195a, "putString by ".concat(String.valueOf(str)));
            return;
        }
        C4598s.m5126b(f19195a, "putString error by ".concat(String.valueOf(str)));
    }

    /* renamed from: a */
    public final void m5220a() {
        SharedPreferences.Editor edit = this.f19197c.edit();
        if (edit != null) {
            edit.clear();
            BaseSharePreference.m5182a(edit);
        }
        C4598s.m5122d(f19195a, "system cache is cleared");
    }
}
