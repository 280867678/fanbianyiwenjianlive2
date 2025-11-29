package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.iz */
/* loaded from: classes3.dex */
public class RunnableC17070iz implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f54405a;

    /* renamed from: b */
    final /* synthetic */ String f54406b;

    /* renamed from: c */
    final /* synthetic */ String f54407c;

    /* renamed from: d */
    final /* synthetic */ C17069iy f54408d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC17070iz(C17069iy iyVar, String str, String str2, String str3) {
        this.f54408d = iyVar;
        this.f54405a = str;
        this.f54406b = str2;
        this.f54407c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.f54408d.f54402b;
        SharedPreferences.Editor edit = context.getSharedPreferences(this.f54405a, 4).edit();
        edit.putString(this.f54406b, this.f54407c);
        edit.commit();
    }
}
