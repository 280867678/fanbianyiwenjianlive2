package com.io.liquidlink.d;

import com.io.liquidlink.e.p;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ a f522a;

    public b(a aVar) {
        this.f522a = aVar;
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0006 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        LinkedBlockingQueue linkedBlockingQueue;
        p pVar;
        while (z) {
            try {
                linkedBlockingQueue = this.f522a.f521a;
                linkedBlockingQueue.poll(10L, TimeUnit.SECONDS);
                pVar = this.f522a.h;
                pVar.g();
            } catch (InterruptedException unused) {
            }
        }
    }
}
