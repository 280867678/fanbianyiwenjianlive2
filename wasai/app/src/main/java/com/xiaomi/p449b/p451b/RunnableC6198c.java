package com.xiaomi.p449b.p451b;

import com.xiaomi.p449b.p450a.C6192b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.b.b.c */
/* loaded from: classes2.dex */
public class RunnableC6198c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C6192b f23782a;

    /* renamed from: b */
    final /* synthetic */ C6197b f23783b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6198c(C6197b bVar, C6192b bVar2) {
        this.f23783b = bVar;
        this.f23782a = bVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f23783b.m3114b(this.f23782a);
    }
}
