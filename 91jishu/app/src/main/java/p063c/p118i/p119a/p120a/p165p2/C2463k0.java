package p063c.p118i.p119a.p120a.p165p2;

import android.os.Handler;
import android.os.Message;

/* renamed from: c.i.a.a.p2.k0 */
/* loaded from: classes.dex */
final class C2463k0 implements AbstractC2479r {

    /* renamed from: a */
    private final Handler f10452a;

    public C2463k0(Handler handler) {
        this.f10452a = handler;
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2479r
    /* renamed from: a */
    public Message mo17333a(int i, int i2, int i3) {
        return this.f10452a.obtainMessage(i, i2, i3);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2479r
    /* renamed from: b */
    public boolean mo17332b(Runnable runnable) {
        return this.f10452a.post(runnable);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2479r
    /* renamed from: c */
    public Message mo17331c(int i) {
        return this.f10452a.obtainMessage(i);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2479r
    /* renamed from: d */
    public boolean mo17330d(int i) {
        return this.f10452a.hasMessages(i);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2479r
    /* renamed from: e */
    public boolean mo17329e(int i) {
        return this.f10452a.sendEmptyMessage(i);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2479r
    /* renamed from: f */
    public Message mo17328f(int i, int i2, int i3, Object obj) {
        return this.f10452a.obtainMessage(i, i2, i3, obj);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2479r
    /* renamed from: g */
    public boolean mo17327g(int i, long j) {
        return this.f10452a.sendEmptyMessageAtTime(i, j);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2479r
    /* renamed from: h */
    public void mo17326h(int i) {
        this.f10452a.removeMessages(i);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2479r
    /* renamed from: i */
    public Message mo17325i(int i, Object obj) {
        return this.f10452a.obtainMessage(i, obj);
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2479r
    /* renamed from: j */
    public void mo17324j(Object obj) {
        this.f10452a.removeCallbacksAndMessages(obj);
    }
}
