package com.download.library;

import android.content.Context;
import android.content.SharedPreferences;
import com.download.library.AbstractC4119w;

/* renamed from: com.download.library.c */
/* loaded from: classes.dex */
public class C4077c implements AbstractC4119w {

    /* renamed from: a */
    Context f15170a;

    /* renamed from: com.download.library.c$a */
    /* loaded from: classes.dex */
    public static class C4078a implements AbstractC4119w.AbstractC4120a {
        @Override // com.download.library.AbstractC4119w.AbstractC4120a
        /* renamed from: a */
        public AbstractC4119w mo13606a(Context context) {
            return new C4077c(context);
        }
    }

    C4077c(Context context) {
        this.f15170a = context;
    }

    @Override // com.download.library.AbstractC4119w
    /* renamed from: a */
    public String mo13608a(String str, String str2) {
        return this.f15170a.getSharedPreferences(C4116u.m13618r().m13619q(), 0).getString(str, str2);
    }

    @Override // com.download.library.AbstractC4119w
    /* renamed from: b */
    public void mo13607b(String str, String str2) {
        SharedPreferences.Editor edit = this.f15170a.getSharedPreferences(C4116u.m13618r().m13619q(), 0).edit();
        edit.putString(str, str2);
        edit.apply();
    }
}
