package b.c.a;

import java.util.concurrent.BlockingQueue;

/* renamed from: b.c.a.o  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0143o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0144p f251a;

    public RunnableC0143o(C0144p pVar) {
        this.f251a = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        BlockingQueue blockingQueue;
        while (true) {
            try {
                blockingQueue = this.f251a.f;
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
