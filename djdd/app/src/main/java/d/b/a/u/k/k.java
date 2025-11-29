package d.b.a.u.k;

import a.b.a.g0;
import a.b.a.h0;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import d.b.a.l;
import d.b.a.u.l.f;

/* compiled from: PreloadTarget.java */
/* loaded from: classes.dex */
public final class k<Z> extends l<Z> {

    /* renamed from: e  reason: collision with root package name */
    private static final int f7207e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final Handler f7208f = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: d  reason: collision with root package name */
    private final l f7209d;

    /* compiled from: PreloadTarget.java */
    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((k) message.obj).e();
            return true;
        }
    }

    private k(l lVar, int i2, int i3) {
        super(i2, i3);
        this.f7209d = lVar;
    }

    public static <Z> k<Z> a(l lVar, int i2, int i3) {
        return new k<>(lVar, i2, i3);
    }

    void e() {
        this.f7209d.a((n<?>) this);
    }

    @Override // d.b.a.u.k.n
    public void a(@g0 Z z, @h0 f<? super Z> fVar) {
        f7208f.obtainMessage(1, this).sendToTarget();
    }
}
