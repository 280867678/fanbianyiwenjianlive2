package tencent.p186f7;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Objects;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.e0 */
/* loaded from: classes.dex */
public final class C1875e0 implements Handler.Callback {

    /* renamed from: a */
    public final /* synthetic */ C1878f0 f9000a;

    public /* synthetic */ C1875e0(C1878f0 f0Var) {
        this.f9000a = f0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.f9000a.f9002c) {
                C1871c0 c0Var = (C1871c0) message.obj;
                ServiceConnectionC1873d0 d0Var = this.f9000a.f9002c.get(c0Var);
                if (d0Var != null && d0Var.f8991a.isEmpty()) {
                    if (d0Var.f8993c) {
                        d0Var.f8997g.f9004e.removeMessages(1, d0Var.f8995e);
                        C1878f0 f0Var = d0Var.f8997g;
                        f0Var.f9006g.m8322c(f0Var.f9003d, d0Var);
                        d0Var.f8993c = false;
                        d0Var.f8992b = 2;
                    }
                    this.f9000a.f9002c.remove(c0Var);
                }
            }
            return true;
        } else if (i != 1) {
            return false;
        } else {
            synchronized (this.f9000a.f9002c) {
                C1871c0 c0Var2 = (C1871c0) message.obj;
                ServiceConnectionC1873d0 d0Var2 = this.f9000a.f9002c.get(c0Var2);
                if (d0Var2 != null && d0Var2.f8992b == 3) {
                    String valueOf = String.valueOf(c0Var2);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentName = d0Var2.f8996f;
                    if (componentName == null) {
                        Objects.requireNonNull(c0Var2);
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = c0Var2.f8974b;
                        Objects.requireNonNull(str, "null reference");
                        componentName = new ComponentName(str, IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN);
                    }
                    d0Var2.onServiceDisconnected(componentName);
                }
            }
            return true;
        }
    }
}
