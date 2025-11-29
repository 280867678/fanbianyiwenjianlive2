package b.c.a;

import b.c.a.e.c.a;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.crypt.ResultCallBack;

/* renamed from: b.c.a.v  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0149v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f256a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f257b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ResultCallBack d;

    public RunnableC0149v(IpfsSDK ipfsSDK, String str, String str2, int i, ResultCallBack resultCallBack) {
        this.f256a = str;
        this.f257b = str2;
        this.c = i;
        this.d = resultCallBack;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.a().post(new RunnableC0148u(this, H.a().a(this.f256a, this.f257b, this.c)));
    }
}
