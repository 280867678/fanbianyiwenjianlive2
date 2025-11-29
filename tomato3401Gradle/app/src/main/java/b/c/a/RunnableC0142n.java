package b.c.a;

import java.util.concurrent.BlockingQueue;

/* renamed from: b.c.a.n  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0142n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0144p f250a;

    public RunnableC0142n(C0144p pVar) {
        this.f250a = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        BlockingQueue blockingQueue;
        while (true) {
            try {
                blockingQueue = this.f250a.e;
                RunnableC0141m mVar = (RunnableC0141m) blockingQueue.take();
                if (mVar.a()) {
                    mVar.run();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
