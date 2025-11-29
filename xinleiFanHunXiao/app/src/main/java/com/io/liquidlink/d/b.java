package com.io.liquidlink.d;

import com.io.liquidlink.e.p;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class b implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        this.a = aVar;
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
                linkedBlockingQueue = this.a.a;
                linkedBlockingQueue.poll(10L, TimeUnit.SECONDS);
                pVar = this.a.h;
                pVar.g();
            } catch (InterruptedException unused) {
            }
        }
    }
}
