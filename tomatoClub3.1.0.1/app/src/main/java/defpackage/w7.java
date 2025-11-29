package defpackage;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: w7  reason: default package */
/* loaded from: classes.dex */
public class w7 implements Runnable {
    final /* synthetic */ t7 a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w7(t7 t7Var) {
        this.a = t7Var;
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0006 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        LinkedBlockingQueue linkedBlockingQueue;
        boolean d;
        while (z) {
            try {
                linkedBlockingQueue = this.a.a;
                linkedBlockingQueue.poll(10L, TimeUnit.SECONDS);
                d = this.a.d();
                if (d) {
                    this.a.e();
                }
            } catch (InterruptedException unused) {
            }
        }
    }
}
