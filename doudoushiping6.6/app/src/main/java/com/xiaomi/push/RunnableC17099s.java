package com.xiaomi.push;

import com.xiaomi.push.C17095q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.s */
/* loaded from: classes3.dex */
public class RunnableC17099s implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C17095q.AbstractC17097b f54461a;

    /* renamed from: b */
    final /* synthetic */ C17095q f54462b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC17099s(C17095q qVar, C17095q.AbstractC17097b bVar) {
        this.f54462b = qVar;
        this.f54461a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f54462b.m19595a(this.f54461a);
    }
}
