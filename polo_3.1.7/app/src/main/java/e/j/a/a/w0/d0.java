package e.j.a.a.w0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: SystemHandlerWrapper.java */
/* loaded from: classes.dex */
public final class d0 implements n {

    /* renamed from: a  reason: collision with root package name */
    public final Handler f10840a;

    public d0(Handler handler) {
        this.f10840a = handler;
    }

    @Override // e.j.a.a.w0.n
    public Message a(int i2, Object obj) {
        return this.f10840a.obtainMessage(i2, obj);
    }

    @Override // e.j.a.a.w0.n
    public void b(int i2) {
        this.f10840a.removeMessages(i2);
    }

    @Override // e.j.a.a.w0.n
    public Looper getLooper() {
        return this.f10840a.getLooper();
    }

    @Override // e.j.a.a.w0.n
    public Message a(int i2, int i3, int i4) {
        return this.f10840a.obtainMessage(i2, i3, i4);
    }

    @Override // e.j.a.a.w0.n
    public Message a(int i2, int i3, int i4, Object obj) {
        return this.f10840a.obtainMessage(i2, i3, i4, obj);
    }

    @Override // e.j.a.a.w0.n
    public boolean a(int i2) {
        return this.f10840a.sendEmptyMessage(i2);
    }

    @Override // e.j.a.a.w0.n
    public boolean a(int i2, long j) {
        return this.f10840a.sendEmptyMessageAtTime(i2, j);
    }
}
