package p007b.p023c.p024a;

import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.crypt.ResultCallBack;
import p007b.p023c.p024a.p030e.p033c.HandlerC0780a;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.v */
public class RunnableC0807v implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f738a;

    /* renamed from: b */
    public final /* synthetic */ String f739b;

    /* renamed from: c */
    public final /* synthetic */ int f740c;

    /* renamed from: d */
    public final /* synthetic */ ResultCallBack f741d;

    public RunnableC0807v(IpfsSDK ipfsSDK, String str, String str2, int i, ResultCallBack resultCallBack) {
        this.f738a = str;
        this.f739b = str2;
        this.f740c = i;
        this.f741d = resultCallBack;
    }

    public void run() {
        HandlerC0780a.m702a().post(new RunnableC0806u(this, C0730H.m414a().mo11485a(this.f738a, this.f739b, this.f740c)));
    }
}
