package b.c.a;

import com.zzz.ipfssdk.callback.OnStateChangeListenner;
import com.zzz.ipfssdk.callback.exception.CodeState;

/* loaded from: classes2.dex */
public class C implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CodeState f139a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ D f140b;

    public C(D d, CodeState codeState) {
        this.f140b = d;
        this.f139a = codeState;
    }

    @Override // java.lang.Runnable
    public void run() {
        OnStateChangeListenner onStateChangeListenner = this.f140b.f141a;
        if (onStateChangeListenner != null) {
            onStateChangeListenner.onException(this.f139a);
        }
    }
}
