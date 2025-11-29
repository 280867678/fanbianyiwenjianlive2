package b.c.a;

import b.c.a.e.c.a;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.crypt.DoneCallBack;

/* renamed from: b.c.a.x  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0151x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f259a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DoneCallBack f260b;

    public RunnableC0151x(IpfsSDK ipfsSDK, String str, DoneCallBack doneCallBack) {
        this.f259a = str;
        this.f260b = doneCallBack;
    }

    @Override // java.lang.Runnable
    public void run() {
        H.a().c(this.f259a);
        a.a().post(new RunnableC0150w(this));
    }
}
