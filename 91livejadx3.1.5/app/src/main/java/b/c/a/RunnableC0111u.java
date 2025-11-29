package b.c.a;

import android.util.Pair;
import com.zzz.ipfssdk.crypt.ResultCallBack;

/* renamed from: b.c.a.u  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0111u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Pair f242a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RunnableC0112v f243b;

    public RunnableC0111u(RunnableC0112v vVar, Pair pair) {
        this.f243b = vVar;
        this.f242a = pair;
    }

    @Override // java.lang.Runnable
    public void run() {
        ResultCallBack resultCallBack = this.f243b.d;
        if (resultCallBack != null) {
            resultCallBack.onResult(this.f242a);
        }
    }
}
