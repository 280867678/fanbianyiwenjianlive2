package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller;

/* renamed from: e.t.a.h.f.k.n.a.a.a.a.i */
/* loaded from: classes2.dex */
public class UpdateThread extends Thread {

    /* renamed from: b */
    public volatile boolean f19309b;

    public UpdateThread(String str) {
        super(str);
    }

    /* renamed from: a */
    public boolean m2480a() {
        return this.f19309b;
    }

    /* renamed from: b */
    public void m2479b() {
        this.f19309b = true;
    }
}
