package p007b.p023c.p024a;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.o */
public class RunnableC0800o implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C0801p f730a;

    public RunnableC0800o(C0801p pVar) {
        this.f730a = pVar;
    }

    public void run() {
        while (true) {
            try {
                RunnableC0796m mVar = (RunnableC0796m) this.f730a.f735f.take();
                if (mVar.mo11797a()) {
                    mVar.run();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
