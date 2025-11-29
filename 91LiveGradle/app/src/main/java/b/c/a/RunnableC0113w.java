package b.c.a;

import com.zzz.ipfssdk.crypt.DoneCallBack;

/* renamed from: b.c.a.w */
/* loaded from: classes2.dex */
public class RunnableC0113w implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ RunnableC0114x f246a;

    public RunnableC0113w(RunnableC0114x xVar) {
        this.f246a = xVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        DoneCallBack doneCallBack = this.f246a.f248b;
        if (doneCallBack != null) {
            doneCallBack.onFinish();
        }
    }
}
