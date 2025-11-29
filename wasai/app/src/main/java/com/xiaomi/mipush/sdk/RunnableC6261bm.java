package com.xiaomi.mipush.sdk;

import com.xiaomi.mipush.sdk.C6280p;
import com.xiaomi.push.C6548hj;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.bm */
/* loaded from: classes2.dex */
public class RunnableC6261bm implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C6548hj f23902a;

    /* renamed from: b */
    final /* synthetic */ C6280p.C6281a.C6282a f23903b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6261bm(C6280p.C6281a.C6282a aVar, C6548hj hjVar) {
        this.f23903b = aVar;
        this.f23902a = hjVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f23903b.f23949a.add(this.f23902a);
        this.f23903b.m2743a();
    }
}
