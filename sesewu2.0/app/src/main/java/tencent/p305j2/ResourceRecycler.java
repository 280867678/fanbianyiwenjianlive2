package tencent.p305j2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: tencent.j2.z */
/* loaded from: classes.dex */
public class ResourceRecycler {

    /* renamed from: a */
    public boolean f11361a;

    /* renamed from: b */
    public final Handler f11362b = new Handler(Looper.getMainLooper(), new C2565a());

    /* compiled from: ResourceRecycler.java */
    /* renamed from: tencent.j2.z$a */
    /* loaded from: classes.dex */
    public static final class C2565a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((Resource) message.obj).mo3143c();
            return true;
        }
    }

    /* renamed from: a */
    public synchronized void m7889a(Resource<?> wVar, boolean z) {
        if (!this.f11361a && !z) {
            this.f11361a = true;
            wVar.mo3143c();
            this.f11361a = false;
        }
        this.f11362b.obtainMessage(1, wVar).sendToTarget();
    }
}
