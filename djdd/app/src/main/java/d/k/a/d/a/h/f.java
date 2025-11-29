package d.k.a.d.a.h;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: WeakDownloadHandler.java */
/* loaded from: classes.dex */
public class f extends Handler {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<a> f9916a;

    /* compiled from: WeakDownloadHandler.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(Message message);
    }

    public f(Looper looper, a aVar) {
        super(looper);
        this.f9916a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = this.f9916a.get();
        if (aVar != null && message != null) {
            aVar.a(message);
        }
    }
}
