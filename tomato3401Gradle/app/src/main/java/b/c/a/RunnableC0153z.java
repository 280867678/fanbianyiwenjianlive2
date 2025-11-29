package b.c.a;

import b.c.a.e.c.a;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.crypt.DoneCallBack;

/* renamed from: b.c.a.z  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0153z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DoneCallBack f262a;

    public RunnableC0153z(IpfsSDK ipfsSDK, DoneCallBack doneCallBack) {
        this.f262a = doneCallBack;
    }

    @Override // java.lang.Runnable
    public void run() {
        H.a().g();
        a.a().post(new RunnableC0152y(this));
    }
}
