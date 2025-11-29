package p063c.p120j.p121a.p122a.p167p2;

import android.os.Handler;
import android.os.Message;

/* renamed from: c.j.a.a.p2.k0 */
/* loaded from: classes.dex */
final class C2487k0 implements AbstractC2503r {

    /* renamed from: a */
    private final Handler f10480a;

    public C2487k0(Handler handler) {
        this.f10480a = handler;
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2503r
    /* renamed from: a */
    public Message mo18340a(int i, int i2, int i3) {
        return this.f10480a.obtainMessage(i, i2, i3);
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2503r
    /* renamed from: b */
    public boolean mo18339b(Runnable runnable) {
        return this.f10480a.post(runnable);
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2503r
    /* renamed from: c */
    public Message mo18338c(int i) {
        return this.f10480a.obtainMessage(i);
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2503r
    /* renamed from: d */
    public boolean mo18337d(int i) {
        return this.f10480a.hasMessages(i);
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2503r
    /* renamed from: e */
    public boolean mo18336e(int i) {
        return this.f10480a.sendEmptyMessage(i);
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2503r
    /* renamed from: f */
    public Message mo18335f(int i, int i2, int i3, Object obj) {
        return this.f10480a.obtainMessage(i, i2, i3, obj);
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2503r
    /* renamed from: g */
    public boolean mo18334g(int i, long j) {
        return this.f10480a.sendEmptyMessageAtTime(i, j);
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2503r
    /* renamed from: h */
    public void mo18333h(int i) {
        this.f10480a.removeMessages(i);
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2503r
    /* renamed from: i */
    public Message mo18332i(int i, Object obj) {
        return this.f10480a.obtainMessage(i, obj);
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2503r
    /* renamed from: j */
    public void mo18331j(Object obj) {
        this.f10480a.removeCallbacksAndMessages(obj);
    }
}
