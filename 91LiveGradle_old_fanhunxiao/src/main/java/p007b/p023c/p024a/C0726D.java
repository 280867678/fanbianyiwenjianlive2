package p007b.p023c.p024a;

import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.callback.OnStateChangeListenner;
import com.zzz.ipfssdk.callback.exception.CodeState;
import p007b.p023c.p024a.p030e.p033c.HandlerC0780a;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.D */
public class C0726D implements OnStateChangeListenner {

    /* renamed from: a */
    public final /* synthetic */ OnStateChangeListenner f360a;

    public C0726D(IpfsSDK ipfsSDK, OnStateChangeListenner onStateChangeListenner) {
        this.f360a = onStateChangeListenner;
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onException(CodeState codeState) {
        HandlerC0780a.m702a().post(new RunnableC0725C(this, codeState));
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onIniting() {
        HandlerC0780a.m702a().post(new RunnableC0723A(this));
    }

    @Override // com.zzz.ipfssdk.callback.OnStateChangeListenner
    public void onInitted() {
        HandlerC0780a.m702a().post(new RunnableC0724B(this));
    }
}
