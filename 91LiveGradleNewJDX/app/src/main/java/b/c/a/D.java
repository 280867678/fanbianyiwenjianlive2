package b.c.a;

import b.c.a.e.c.a;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.callback.OnStateChangeListenner;
import com.zzz.ipfssdk.callback.exception.CodeState;

/* loaded from: classes2.dex */
public class D implements OnStateChangeListenner {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnStateChangeListenner f129a;

    public D(IpfsSDK ipfsSDK, OnStateChangeListenner onStateChangeListenner) {
        this.f129a = onStateChangeListenner;
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onException(CodeState codeState) {
        a.a().post(new C(this, codeState));
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onIniting() {
        a.a().post(new A(this));
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onInitted() {
        a.a().post(new B(this));
    }
}
