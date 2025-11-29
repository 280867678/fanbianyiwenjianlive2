package d.b.a.q.p;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import d.b.a.w.l;

/* compiled from: ResourceRecycler.java */
/* loaded from: classes.dex */
class x {

    /* renamed from: a  reason: collision with root package name */
    private boolean f6742a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f6743b = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: ResourceRecycler.java */
    /* loaded from: classes.dex */
    private static final class a implements Handler.Callback {

        /* renamed from: a  reason: collision with root package name */
        static final int f6744a = 1;

        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((u) message.obj).a();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(u<?> uVar) {
        l.b();
        if (this.f6742a) {
            this.f6743b.obtainMessage(1, uVar).sendToTarget();
            return;
        }
        this.f6742a = true;
        uVar.a();
        this.f6742a = false;
    }
}
