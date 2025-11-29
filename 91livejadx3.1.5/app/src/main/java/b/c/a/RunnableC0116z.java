package b.c.a;

import b.c.a.e.c.a;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.crypt.DoneCallBack;

/* renamed from: b.c.a.z  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0116z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DoneCallBack f250a;

    public RunnableC0116z(IpfsSDK ipfsSDK, DoneCallBack doneCallBack) {
        this.f250a = doneCallBack;
    }

    @Override // java.lang.Runnable
    public void run() {
        H.a().g();
        a.a().post(new RunnableC0115y(this));
    }
}
