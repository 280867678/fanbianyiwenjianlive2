package p007b.p023c.p024a;

import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.crypt.DoneCallBack;
import p007b.p023c.p024a.p030e.p033c.HandlerC0780a;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.x */
public class RunnableC0809x implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f743a;

    /* renamed from: b */
    public final /* synthetic */ DoneCallBack f744b;

    public RunnableC0809x(IpfsSDK ipfsSDK, String str, DoneCallBack doneCallBack) {
        this.f743a = str;
        this.f744b = doneCallBack;
    }

    public void run() {
        C0730H.m414a().mo11495c(this.f743a);
        HandlerC0780a.m702a().post(new RunnableC0808w(this));
    }
}
