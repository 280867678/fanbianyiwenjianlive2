package p007b.p023c.p024a;

import com.zzz.ipfssdk.crypt.DoneCallBack;

/* renamed from: b.c.a.y */
class RunnableC0810y implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ RunnableC0811z f745a;

    public RunnableC0810y(RunnableC0811z zVar) {
        this.f745a = zVar;
    }

    public void run() {
        DoneCallBack doneCallBack = this.f745a.f746a;
        if (doneCallBack != null) {
            doneCallBack.onFinish();
        }
    }
}
