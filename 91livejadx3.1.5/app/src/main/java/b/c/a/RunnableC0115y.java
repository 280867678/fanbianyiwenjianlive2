package b.c.a;

import com.zzz.ipfssdk.crypt.DoneCallBack;

/* renamed from: b.c.a.y  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0115y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RunnableC0116z f249a;

    public RunnableC0115y(RunnableC0116z zVar) {
        this.f249a = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        DoneCallBack doneCallBack = this.f249a.f250a;
        if (doneCallBack != null) {
            doneCallBack.onFinish();
        }
    }
}
