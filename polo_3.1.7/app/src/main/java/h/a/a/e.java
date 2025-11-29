package h.a.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;

/* compiled from: HandlerPoster.java */
/* loaded from: classes2.dex */
public class e extends Handler implements k {

    /* renamed from: b  reason: collision with root package name */
    public final j f14670b = new j();

    /* renamed from: c  reason: collision with root package name */
    public final int f14671c;

    /* renamed from: d  reason: collision with root package name */
    public final c f14672d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14673e;

    public e(c cVar, Looper looper, int i2) {
        super(looper);
        this.f14672d = cVar;
        this.f14671c = i2;
    }

    @Override // h.a.a.k
    public void a(p pVar, Object obj) {
        i a2 = i.a(pVar, obj);
        synchronized (this) {
            this.f14670b.a(a2);
            if (!this.f14673e) {
                this.f14673e = true;
                if (!sendMessage(obtainMessage())) {
                    throw new EventBusException("Could not send handler message");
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
                i a2 = this.f14670b.a();
                if (a2 == null) {
                    synchronized (this) {
                        a2 = this.f14670b.a();
                        if (a2 == null) {
                            this.f14673e = z;
                            return;
                        }
                    }
                }
                this.f14672d.a(a2);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f14671c);
            if (sendMessage(obtainMessage())) {
                z = true;
                return;
            }
            throw new EventBusException("Could not send handler message");
        } finally {
            this.f14673e = z;
        }
    }
}
