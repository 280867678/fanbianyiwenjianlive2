package b.b.a;

import android.util.Log;

/* renamed from: b.b.a.g */
/* loaded from: classes2.dex */
public class RunnableC0124g implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ G f121a;

    public RunnableC0124g(G g) {
        this.f121a = g;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f121a.e();
        } catch (Exception unused) {
            Log.i("NIO", "Selector Exception? L Preview?");
        }
    }
}
