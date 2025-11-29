package p067e.p170j.p171a.p172a.p219w0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: e.j.a.a.w0.d0 */
/* loaded from: classes.dex */
public final class SystemHandlerWrapper implements HandlerWrapper {

    /* renamed from: a */
    public final Handler f16403a;

    public SystemHandlerWrapper(Handler handler) {
        this.f16403a = handler;
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.HandlerWrapper
    /* renamed from: a */
    public Message mo6190a(int i, Object obj) {
        return this.f16403a.obtainMessage(i, obj);
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.HandlerWrapper
    /* renamed from: b */
    public void mo6189b(int i) {
        this.f16403a.removeMessages(i);
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.HandlerWrapper
    public Looper getLooper() {
        return this.f16403a.getLooper();
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.HandlerWrapper
    /* renamed from: a */
    public Message mo6193a(int i, int i2, int i3) {
        return this.f16403a.obtainMessage(i, i2, i3);
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.HandlerWrapper
    /* renamed from: a */
    public Message mo6192a(int i, int i2, int i3, Object obj) {
        return this.f16403a.obtainMessage(i, i2, i3, obj);
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.HandlerWrapper
    /* renamed from: a */
    public boolean mo6194a(int i) {
        return this.f16403a.sendEmptyMessage(i);
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.HandlerWrapper
    /* renamed from: a */
    public boolean mo6191a(int i, long j) {
        return this.f16403a.sendEmptyMessageAtTime(i, j);
    }
}
