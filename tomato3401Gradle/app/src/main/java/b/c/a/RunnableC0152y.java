package b.c.a;

import com.zzz.ipfssdk.crypt.DoneCallBack;

/* renamed from: b.c.a.y  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0152y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RunnableC0153z f261a;

    public RunnableC0152y(RunnableC0153z zVar) {
        this.f261a = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        DoneCallBack doneCallBack = this.f261a.f262a;
        if (doneCallBack != null) {
            doneCallBack.onFinish();
        }
    }
}
