package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import com.xiaomi.push.C17088m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.g */
/* loaded from: classes3.dex */
public final class C17202g extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    final /* synthetic */ int f54765a;

    /* renamed from: b */
    final /* synthetic */ String f54766b;

    /* renamed from: c */
    final /* synthetic */ Context f54767c;

    /* renamed from: d */
    final /* synthetic */ String f54768d;

    /* renamed from: e */
    final /* synthetic */ Notification f54769e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17202g(int i, String str, Context context, String str2, Notification notification) {
        this.f54765a = i;
        this.f54766b = str;
        this.f54767c = context;
        this.f54768d = str2;
        this.f54769e = notification;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        String b;
        b = C17197e.m19211b(this.f54765a, this.f54766b);
        return b;
    }

    @Override // java.lang.Runnable
    @TargetApi(19)
    public void run() {
        C17197e.m19207b(this.f54767c, this.f54768d, this.f54765a, this.f54766b, this.f54769e);
    }
}
