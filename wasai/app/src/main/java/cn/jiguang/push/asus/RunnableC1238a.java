package cn.jiguang.push.asus;

import android.content.Context;
import android.content.Intent;

/* renamed from: cn.jiguang.push.asus.a */
/* loaded from: classes.dex */
final class RunnableC1238a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f6290a;

    /* renamed from: b */
    final /* synthetic */ Intent f6291b;

    /* renamed from: c */
    final /* synthetic */ PushMessageReceiver f6292c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1238a(PushMessageReceiver pushMessageReceiver, Context context, Intent intent) {
        this.f6292c = pushMessageReceiver;
        this.f6290a = context;
        this.f6291b = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6292c.m19066a(this.f6290a, this.f6291b);
    }
}
