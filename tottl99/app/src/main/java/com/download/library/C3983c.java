package com.download.library;

import android.content.Context;
import android.content.SharedPreferences;
import com.download.library.AbstractC4025w;

/* renamed from: com.download.library.c */
/* loaded from: classes.dex */
public class C3983c implements AbstractC4025w {

    /* renamed from: a */
    Context f14986a;

    /* renamed from: com.download.library.c$a */
    /* loaded from: classes.dex */
    public static class C3984a implements AbstractC4025w.AbstractC4026a {
        @Override // com.download.library.AbstractC4025w.AbstractC4026a
        /* renamed from: a */
        public AbstractC4025w mo14213a(Context context) {
            return new C3983c(context);
        }
    }

    C3983c(Context context) {
        this.f14986a = context;
    }

    @Override // com.download.library.AbstractC4025w
    /* renamed from: a */
    public String mo14211a(String str, String str2) {
        return this.f14986a.getSharedPreferences(C4022u.m17689r().mo14368q(), 0).getString(str, str2);
    }

    @Override // com.download.library.AbstractC4025w
    /* renamed from: b */
    public void mo14212b(String str, String str2) {
        SharedPreferences.Editor edit = this.f14986a.getSharedPreferences(C4022u.m17689r().mo14368q(), 0).edit();
        edit.putString(str, str2);
        edit.apply();
    }
}
