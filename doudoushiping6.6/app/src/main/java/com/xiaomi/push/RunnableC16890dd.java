package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.dd */
/* loaded from: classes2.dex */
public final class RunnableC16890dd implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f53066a;

    /* renamed from: b */
    final /* synthetic */ String f53067b;

    /* renamed from: c */
    final /* synthetic */ int f53068c;

    /* renamed from: d */
    final /* synthetic */ String f53069d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16890dd(Context context, String str, int i, String str2) {
        this.f53066a = context;
        this.f53067b = str;
        this.f53068c = i;
        this.f53069d = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C16889dc.m20863c(this.f53066a, this.f53067b, this.f53068c, this.f53069d);
    }
}
