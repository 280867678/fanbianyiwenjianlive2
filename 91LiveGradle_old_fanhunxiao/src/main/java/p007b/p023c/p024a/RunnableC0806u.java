package p007b.p023c.p024a;

import android.util.Pair;
import com.zzz.ipfssdk.crypt.ResultCallBack;

/* renamed from: b.c.a.u */
class RunnableC0806u implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Pair f736a;

    /* renamed from: b */
    public final /* synthetic */ RunnableC0807v f737b;

    public RunnableC0806u(RunnableC0807v vVar, Pair pair) {
        this.f737b = vVar;
        this.f736a = pair;
    }

    public void run() {
        ResultCallBack resultCallBack = this.f737b.f741d;
        if (resultCallBack != null) {
            resultCallBack.onResult(this.f736a);
        }
    }
}
