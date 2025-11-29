package com.p037io.liquidlink.p041d;

import com.p037io.liquidlink.p042e.HandlerC3069p;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.d.b */
/* loaded from: classes7.dex */
public class RunnableC3051b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C3050a f1281a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3051b(C3050a aVar) {
        this.f1281a = aVar;
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0006 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        LinkedBlockingQueue linkedBlockingQueue;
        HandlerC3069p pVar;
        while (z) {
            try {
                linkedBlockingQueue = this.f1281a.f1273a;
                linkedBlockingQueue.poll(10L, TimeUnit.SECONDS);
                pVar = this.f1281a.f1280h;
                pVar.m1409g();
            } catch (InterruptedException unused) {
            }
        }
    }
}
