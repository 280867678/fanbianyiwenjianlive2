package tencent.p186f7;

import android.content.ServiceConnection;
import java.util.concurrent.Executor;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.e */
/* loaded from: classes.dex */
public abstract class AbstractC1874e {

    /* renamed from: a */
    public static final Object f8998a = new Object();

    /* renamed from: b */
    public static C1878f0 f8999b;

    /* renamed from: a */
    public final void m8671a(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        C1871c0 c0Var = new C1871c0(str, str2, i, z);
        C1878f0 f0Var = (C1878f0) this;
        C5817h0.m2430p(serviceConnection, "ServiceConnection must not be null");
        synchronized (f0Var.f9002c) {
            ServiceConnectionC1873d0 d0Var = f0Var.f9002c.get(c0Var);
            if (d0Var == null) {
                String c0Var2 = c0Var.toString();
                StringBuilder sb = new StringBuilder(c0Var2.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(c0Var2);
                throw new IllegalStateException(sb.toString());
            } else if (d0Var.f8991a.containsKey(serviceConnection)) {
                d0Var.f8991a.remove(serviceConnection);
                if (d0Var.f8991a.isEmpty()) {
                    f0Var.f9004e.sendMessageDelayed(f0Var.f9004e.obtainMessage(0, c0Var), f0Var.f9007h);
                }
            } else {
                String c0Var3 = c0Var.toString();
                StringBuilder sb2 = new StringBuilder(c0Var3.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(c0Var3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }

    /* renamed from: b */
    public abstract boolean mo8670b(C1871c0 c0Var, ServiceConnection serviceConnection, String str, Executor executor);
}
