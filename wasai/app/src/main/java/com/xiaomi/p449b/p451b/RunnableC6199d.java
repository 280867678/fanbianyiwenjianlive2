package com.xiaomi.p449b.p451b;

import com.xiaomi.p449b.p450a.C6193c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.b.b.d */
/* loaded from: classes2.dex */
public class RunnableC6199d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C6193c f23784a;

    /* renamed from: b */
    final /* synthetic */ C6197b f23785b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6199d(C6197b bVar, C6193c cVar) {
        this.f23785b = bVar;
        this.f23784a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f23785b.m3113b(this.f23784a);
    }
}
