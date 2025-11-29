package b.b.a;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.b.a.g  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0124g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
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
