package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import com.xiaomi.push.C6302ai;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.ae */
/* loaded from: classes2.dex */
public final class C6649ae extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    final /* synthetic */ int f25845a;

    /* renamed from: a */
    final /* synthetic */ Notification f25846a;

    /* renamed from: a */
    final /* synthetic */ Context f25847a;

    /* renamed from: a */
    final /* synthetic */ String f25848a;

    /* renamed from: b */
    final /* synthetic */ String f25849b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6649ae(int i, String str, Context context, String str2, Notification notification) {
        this.f25845a = i;
        this.f25848a = str;
        this.f25847a = context;
        this.f25849b = str2;
        this.f25846a = notification;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        String b;
        b = C6644ac.m777b(this.f25845a, this.f25848a);
        return b;
    }

    @Override // java.lang.Runnable
    @TargetApi(19)
    public void run() {
        C6644ac.m772b(this.f25847a, this.f25849b, this.f25845a, this.f25848a, this.f25846a);
    }
}
