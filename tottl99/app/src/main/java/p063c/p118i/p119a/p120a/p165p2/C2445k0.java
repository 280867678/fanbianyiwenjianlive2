package p063c.p118i.p119a.p120a.p165p2;

import android.os.Handler;
import android.os.Message;

/* renamed from: c.i.a.a.p2.k0 */
/* loaded from: classes.dex */
final class C2445k0 implements AbstractC2461r {

    /* renamed from: a */
    private final Handler f10446a;

    public C2445k0(Handler handler) {
        this.f10446a = handler;
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2461r
    /* renamed from: a */
    public Message mo8935a(int i, int i2, int i3) {
        return this.f10446a.obtainMessage(i, i2, i3);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2461r
    /* renamed from: b */
    public boolean mo8936b(Runnable runnable) {
        return this.f10446a.post(runnable);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2461r
    /* renamed from: c */
    public Message mo8937c(int i) {
        return this.f10446a.obtainMessage(i);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2461r
    /* renamed from: d */
    public boolean mo8938d(int i) {
        return this.f10446a.hasMessages(i);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2461r
    /* renamed from: e */
    public boolean mo8939e(int i) {
        return this.f10446a.sendEmptyMessage(i);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2461r
    /* renamed from: f */
    public Message mo8940f(int i, int i2, int i3, Object obj) {
        return this.f10446a.obtainMessage(i, i2, i3, obj);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2461r
    /* renamed from: g */
    public boolean mo8941g(int i, long j) {
        return this.f10446a.sendEmptyMessageAtTime(i, j);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2461r
    /* renamed from: h */
    public void mo8942h(int i) {
        this.f10446a.removeMessages(i);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2461r
    /* renamed from: i */
    public Message mo8943i(int i, Object obj) {
        return this.f10446a.obtainMessage(i, obj);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2461r
    /* renamed from: j */
    public void mo8944j(Object obj) {
        this.f10446a.removeCallbacksAndMessages(obj);
    }
}
