package b.c.a;

import java.util.concurrent.BlockingQueue;

/* renamed from: b.c.a.o  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0106o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0107p f239a;

    public RunnableC0106o(C0107p pVar) {
        this.f239a = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        BlockingQueue blockingQueue;
        while (true) {
            try {
                blockingQueue = this.f239a.f;
                RunnableC0104m mVar = (RunnableC0104m) blockingQueue.take();
                if (mVar.a()) {
                    mVar.run();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
