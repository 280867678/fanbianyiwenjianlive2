package b.c.a;

import com.zzz.ipfssdk.callback.OnStateChangeListenner;
import com.zzz.ipfssdk.callback.exception.CodeState;

/* loaded from: classes2.dex */
public class C implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ CodeState f127a;

    /* renamed from: b */
    public final /* synthetic */ D f128b;

    public C(D d, CodeState codeState) {
        this.f128b = d;
        this.f127a = codeState;
    }

    @Override // java.lang.Runnable
    public void run() {
        OnStateChangeListenner onStateChangeListenner = this.f128b.f129a;
        if (onStateChangeListenner != null) {
            onStateChangeListenner.onException(this.f127a);
        }
    }
}
