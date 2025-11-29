package b.c.a;

import b.c.a.e.c.a;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.crypt.DoneCallBack;

/* renamed from: b.c.a.x  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0114x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f247a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DoneCallBack f248b;

    public RunnableC0114x(IpfsSDK ipfsSDK, String str, DoneCallBack doneCallBack) {
        this.f247a = str;
        this.f248b = doneCallBack;
    }

    @Override // java.lang.Runnable
    public void run() {
        H.a().c(this.f247a);
        a.a().post(new RunnableC0113w(this));
    }
}
