package com.download.library;

import android.content.Context;
import android.content.SharedPreferences;
import com.download.library.AbstractC4046w;

/* renamed from: com.download.library.c */
/* loaded from: classes.dex */
public class C4004c implements AbstractC4046w {

    /* renamed from: a */
    Context f14997a;

    /* renamed from: com.download.library.c$a */
    /* loaded from: classes.dex */
    public static class C4005a implements AbstractC4046w.AbstractC4047a {
        @Override // com.download.library.AbstractC4046w.AbstractC4047a
        /* renamed from: a */
        public AbstractC4046w mo12695a(Context context) {
            return new C4004c(context);
        }
    }

    C4004c(Context context) {
        this.f14997a = context;
    }

    @Override // com.download.library.AbstractC4046w
    /* renamed from: a */
    public String mo12697a(String str, String str2) {
        return this.f14997a.getSharedPreferences(C4043u.m12707r().m12708q(), 0).getString(str, str2);
    }

    @Override // com.download.library.AbstractC4046w
    /* renamed from: b */
    public void mo12696b(String str, String str2) {
        SharedPreferences.Editor edit = this.f14997a.getSharedPreferences(C4043u.m12707r().m12708q(), 0).edit();
        edit.putString(str, str2);
        edit.apply();
    }
}
