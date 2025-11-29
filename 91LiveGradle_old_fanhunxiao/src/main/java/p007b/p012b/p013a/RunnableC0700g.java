package p007b.p012b.p013a;

import android.util.Log;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.g */
public class RunnableC0700g implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C0597G f316a;

    public RunnableC0700g(C0597G g) {
        this.f316a = g;
    }

    public void run() {
        try {
            this.f316a.mo11258e();
        } catch (Exception unused) {
            Log.i("NIO", "Selector Exception? L Preview?");
        }
    }
}
