package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.dx */
/* loaded from: classes2.dex */
public final class RunnableC6436dx implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f24405a;

    /* renamed from: a */
    final /* synthetic */ Context f24406a;

    /* renamed from: a */
    final /* synthetic */ String f24407a;

    /* renamed from: b */
    final /* synthetic */ String f24408b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6436dx(Context context, String str, int i, String str2) {
        this.f24406a = context;
        this.f24407a = str;
        this.f24405a = i;
        this.f24408b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C6435dw.m2102c(this.f24406a, this.f24407a, this.f24405a, this.f24408b);
    }
}
