package com.xiaomi.mipush.sdk;

import com.xiaomi.mipush.sdk.C16761s;
import com.xiaomi.push.C17026hj;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.bp */
/* loaded from: classes3.dex */
public class RunnableC16736bp implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C17026hj f52569a;

    /* renamed from: b */
    final /* synthetic */ C16761s.C16762a.C16763a f52570b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16736bp(C16761s.C16762a.C16763a aVar, C17026hj hjVar) {
        this.f52570b = aVar;
        this.f52569a = hjVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f52570b.f52662a.add(this.f52569a);
        this.f52570b.m21519a();
    }
}
