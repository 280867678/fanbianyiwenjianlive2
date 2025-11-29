package b.c.a;

import com.zzz.ipfssdk.crypt.DoneCallBack;

/* renamed from: b.c.a.w */
/* loaded from: classes2.dex */
public class RunnableC0150w implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ RunnableC0151x f258a;

    public RunnableC0150w(RunnableC0151x xVar) {
        this.f258a = xVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        DoneCallBack doneCallBack = this.f258a.f260b;
        if (doneCallBack != null) {
            doneCallBack.onFinish();
        }
    }
}
