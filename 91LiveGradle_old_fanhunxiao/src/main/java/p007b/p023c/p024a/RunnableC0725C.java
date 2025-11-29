package p007b.p023c.p024a;

import com.zzz.ipfssdk.callback.OnStateChangeListenner;
import com.zzz.ipfssdk.callback.exception.CodeState;

/* renamed from: b.c.a.C */
class RunnableC0725C implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ CodeState f358a;

    /* renamed from: b */
    public final /* synthetic */ C0726D f359b;

    public RunnableC0725C(C0726D d, CodeState codeState) {
        this.f359b = d;
        this.f358a = codeState;
    }

    public void run() {
        OnStateChangeListenner onStateChangeListenner = this.f359b.f360a;
        if (onStateChangeListenner != null) {
            onStateChangeListenner.onException(this.f358a);
        }
    }
}
