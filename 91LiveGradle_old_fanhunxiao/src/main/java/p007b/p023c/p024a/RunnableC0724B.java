package p007b.p023c.p024a;

import com.zzz.ipfssdk.callback.OnStateChangeListenner;

/* renamed from: b.c.a.B */
class RunnableC0724B implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C0726D f357a;

    public RunnableC0724B(C0726D d) {
        this.f357a = d;
    }

    public void run() {
        OnStateChangeListenner onStateChangeListenner = this.f357a.f360a;
        if (onStateChangeListenner != null) {
            onStateChangeListenner.onInitted();
        }
    }
}
