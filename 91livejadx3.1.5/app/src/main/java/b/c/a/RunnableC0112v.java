package b.c.a;

import b.c.a.e.c.a;
import com.zzz.ipfssdk.IpfsSDK;
import com.zzz.ipfssdk.crypt.ResultCallBack;

/* renamed from: b.c.a.v  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0112v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f244a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f245b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ResultCallBack d;

    public RunnableC0112v(IpfsSDK ipfsSDK, String str, String str2, int i, ResultCallBack resultCallBack) {
        this.f244a = str;
        this.f245b = str2;
        this.c = i;
        this.d = resultCallBack;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.a().post(new RunnableC0111u(this, H.a().a(this.f244a, this.f245b, this.c)));
    }
}
