package b.b.a;

import android.util.Log;

/* renamed from: b.b.a.g */
/* loaded from: classes2.dex */
public class RunnableC0087g implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ G f109a;

    public RunnableC0087g(G g) {
        this.f109a = g;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f109a.e();
        } catch (Exception unused) {
            Log.i("NIO", "Selector Exception? L Preview?");
        }
    }
}
