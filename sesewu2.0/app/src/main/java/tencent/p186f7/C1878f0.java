package tencent.p186f7;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
import tencent.p248h7.C2236a;
import tencent.p434n7.HandlerC3414d;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.f0 */
/* loaded from: classes.dex */
public final class C1878f0 extends AbstractC1874e {

    /* renamed from: d */
    public final Context f9003d;

    /* renamed from: e */
    public volatile Handler f9004e;

    /* renamed from: f */
    public final C1875e0 f9005f;
    @GuardedBy("connectionStatus")

    /* renamed from: c */
    public final HashMap<C1871c0, ServiceConnectionC1873d0> f9002c = new HashMap<>();

    /* renamed from: g */
    public final C2236a f9006g = C2236a.m8323b();

    /* renamed from: h */
    public final long f9007h = 5000;

    /* renamed from: i */
    public final long f9008i = 300000;

    public C1878f0(Context context, Looper looper) {
        C1875e0 e0Var = new C1875e0(this);
        this.f9005f = e0Var;
        this.f9003d = context.getApplicationContext();
        this.f9004e = new HandlerC3414d(looper, e0Var);
    }

    @Override // tencent.p186f7.AbstractC1874e
    /* renamed from: b */
    public final boolean mo8670b(C1871c0 c0Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean z;
        C5817h0.m2430p(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f9002c) {
            try {
                ServiceConnectionC1873d0 d0Var = this.f9002c.get(c0Var);
                if (d0Var == null) {
                    d0Var = new ServiceConnectionC1873d0(this, c0Var);
                    d0Var.f8991a.put(serviceConnection, serviceConnection);
                    d0Var.m8672a(str, null);
                    this.f9002c.put(c0Var, d0Var);
                } else {
                    this.f9004e.removeMessages(0, c0Var);
                    if (!d0Var.f8991a.containsKey(serviceConnection)) {
                        d0Var.f8991a.put(serviceConnection, serviceConnection);
                        int i = d0Var.f8992b;
                        if (i == 1) {
                            ((ServiceConnectionC1898v) serviceConnection).onServiceConnected(d0Var.f8996f, d0Var.f8994d);
                        } else if (i == 2) {
                            d0Var.m8672a(str, null);
                        }
                    } else {
                        String c0Var2 = c0Var.toString();
                        StringBuilder sb = new StringBuilder(c0Var2.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(c0Var2);
                        throw new IllegalStateException(sb.toString());
                    }
                }
                z = d0Var.f8993c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
