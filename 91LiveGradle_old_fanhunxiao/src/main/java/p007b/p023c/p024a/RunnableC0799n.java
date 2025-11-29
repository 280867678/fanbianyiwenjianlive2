package p007b.p023c.p024a;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.n */
public class RunnableC0799n implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C0801p f729a;

    public RunnableC0799n(C0801p pVar) {
        this.f729a = pVar;
    }

    public void run() {
        while (true) {
            try {
                RunnableC0796m mVar = (RunnableC0796m) this.f729a.f734e.take();
                if (mVar.mo11797a()) {
                    mVar.run();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
