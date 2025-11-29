package b.c.a;

import android.util.Pair;
import com.zzz.ipfssdk.crypt.ResultCallBack;

/* renamed from: b.c.a.u  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0148u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Pair f254a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RunnableC0149v f255b;

    public RunnableC0148u(RunnableC0149v vVar, Pair pair) {
        this.f255b = vVar;
        this.f254a = pair;
    }

    @Override // java.lang.Runnable
    public void run() {
        ResultCallBack resultCallBack = this.f255b.d;
        if (resultCallBack != null) {
            resultCallBack.onResult(this.f254a);
        }
    }
}
