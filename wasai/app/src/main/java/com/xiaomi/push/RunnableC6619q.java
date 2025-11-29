package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.q */
/* loaded from: classes2.dex */
public class RunnableC6619q implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C6617p f25752a;

    /* renamed from: a */
    final /* synthetic */ String f25753a;

    /* renamed from: b */
    final /* synthetic */ String f25754b;

    /* renamed from: c */
    final /* synthetic */ String f25755c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6619q(C6617p pVar, String str, String str2, String str3) {
        this.f25752a = pVar;
        this.f25753a = str;
        this.f25754b = str2;
        this.f25755c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.f25752a.f25743a;
        SharedPreferences.Editor edit = context.getSharedPreferences(this.f25753a, 4).edit();
        edit.putString(this.f25754b, this.f25755c);
        edit.commit();
    }
}
