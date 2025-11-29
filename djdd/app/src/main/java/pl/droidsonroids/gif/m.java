package pl.droidsonroids.gif;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvalidationHandler.java */
/* loaded from: classes.dex */
public class m extends Handler {

    /* renamed from: b  reason: collision with root package name */
    static final int f13215b = -1;

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<e> f13216a;

    public m(e eVar) {
        super(Looper.getMainLooper());
        this.f13216a = new WeakReference<>(eVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        e eVar = this.f13216a.get();
        if (eVar != null) {
            if (message.what == -1) {
                eVar.invalidateSelf();
                return;
            }
            Iterator<a> it = eVar.f13177h.iterator();
            while (it.hasNext()) {
                it.next().a(message.what);
            }
        }
    }
}
