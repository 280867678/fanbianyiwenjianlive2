package p007b.p023c.p024a;

import com.zzz.ipfssdk.callback.OnStateChangeListenner;

/* renamed from: b.c.a.A */
class RunnableC0723A implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C0726D f356a;

    public RunnableC0723A(C0726D d) {
        this.f356a = d;
    }

    public void run() {
        OnStateChangeListenner onStateChangeListenner = this.f356a.f360a;
        if (onStateChangeListenner != null) {
            onStateChangeListenner.onIniting();
        }
    }
}
