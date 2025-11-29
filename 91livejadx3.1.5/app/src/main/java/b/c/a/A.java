package b.c.a;

import com.zzz.ipfssdk.callback.OnStateChangeListenner;

/* loaded from: classes2.dex */
public class A implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ D f125a;

    public A(D d) {
        this.f125a = d;
    }

    @Override // java.lang.Runnable
    public void run() {
        OnStateChangeListenner onStateChangeListenner = this.f125a.f129a;
        if (onStateChangeListenner != null) {
            onStateChangeListenner.onIniting();
        }
    }
}
