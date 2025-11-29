package b.b.a;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.b.a.g  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class RunnableC0087g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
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
