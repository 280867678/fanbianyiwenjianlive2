package i.b.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HandlerPoster.java */
/* loaded from: classes.dex */
public final class f extends Handler {

    /* renamed from: a  reason: collision with root package name */
    private final i f12626a = new i();

    /* renamed from: b  reason: collision with root package name */
    private final int f12627b;

    /* renamed from: c  reason: collision with root package name */
    private final c f12628c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f12629d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(c cVar, Looper looper, int i2) {
        super(looper);
        this.f12628c = cVar;
        this.f12627b = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(n nVar, Object obj) {
        h a2 = h.a(nVar, obj);
        synchronized (this) {
            this.f12626a.a(a2);
            if (!this.f12629d) {
                this.f12629d = true;
                if (!sendMessage(obtainMessage())) {
                    throw new e("Could not send handler message");
                }
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        boolean z = false;
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            do {
                h a2 = this.f12626a.a();
                if (a2 == null) {
                    synchronized (this) {
                        a2 = this.f12626a.a();
                        if (a2 == null) {
                            this.f12629d = z;
                            return;
                        }
                    }
                }
                this.f12628c.a(a2);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f12627b);
            if (sendMessage(obtainMessage())) {
                z = true;
                return;
            }
            throw new e("Could not send handler message");
        } finally {
            this.f12629d = z;
        }
    }
}
