package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.mipush.sdk.AbstractC16744j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.k */
/* loaded from: classes3.dex */
public final class RunnableC16752k implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f52643a;

    /* renamed from: b */
    final /* synthetic */ String f52644b;

    /* renamed from: c */
    final /* synthetic */ String f52645c;

    /* renamed from: d */
    final /* synthetic */ AbstractC16744j.AbstractC16746b f52646d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16752k(String str, String str2, String str3, AbstractC16744j.AbstractC16746b bVar) {
        this.f52643a = str;
        this.f52644b = str2;
        this.f52645c = str3;
        this.f52646d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = AbstractC16744j.f52637k;
        AbstractC16744j.m21612b(context, this.f52643a, this.f52644b, null, this.f52645c, this.f52646d);
    }
}
