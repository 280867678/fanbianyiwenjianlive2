package b.c.a;

import java.util.concurrent.BlockingQueue;

/* renamed from: b.c.a.n  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0105n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0107p f238a;

    public RunnableC0105n(C0107p pVar) {
        this.f238a = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        BlockingQueue blockingQueue;
        while (true) {
            try {
                blockingQueue = this.f238a.e;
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
