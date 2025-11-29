package p007b.p023c.p024a;

import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.crypt.DoneCallBack;
import p007b.p023c.p024a.p030e.p033c.HandlerC0780a;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.z */
public class RunnableC0811z implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ DoneCallBack f746a;

    public RunnableC0811z(IpfsSDK ipfsSDK, DoneCallBack doneCallBack) {
        this.f746a = doneCallBack;
    }

    public void run() {
        C0730H.m414a().mo11499g();
        HandlerC0780a.m702a().post(new RunnableC0810y(this));
    }
}
