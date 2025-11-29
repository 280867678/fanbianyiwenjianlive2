package p007b.p023c.p024a;

import com.zzz.ipfssdk.crypt.DoneCallBack;

/* renamed from: b.c.a.w */
class RunnableC0808w implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ RunnableC0809x f742a;

    public RunnableC0808w(RunnableC0809x xVar) {
        this.f742a = xVar;
    }

    public void run() {
        DoneCallBack doneCallBack = this.f742a.f744b;
        if (doneCallBack != null) {
            doneCallBack.onFinish();
        }
    }
}
