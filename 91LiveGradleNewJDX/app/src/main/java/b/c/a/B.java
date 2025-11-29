package b.c.a;

import com.zzz.ipfssdk.callback.OnStateChangeListenner;

/* loaded from: classes2.dex */
public class B implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f126a;

    public B(D d) {
        this.f126a = d;
    }

    @Override // java.lang.Runnable
    public void run() {
        OnStateChangeListenner onStateChangeListenner = this.f126a.f129a;
        if (onStateChangeListenner != null) {
            onStateChangeListenner.onInitted();
        }
    }
}
