package master.flame.danmaku.danmaku.model.android;

import master.flame.danmaku.danmaku.model.AbstractC19911o;
import master.flame.danmaku.danmaku.model.p521a.AbstractC19873c;

/* renamed from: master.flame.danmaku.danmaku.model.android.f */
/* loaded from: classes.dex */
public class C19885f implements AbstractC19873c<C19885f>, AbstractC19911o<C19886g> {

    /* renamed from: c */
    private C19885f f60837c;

    /* renamed from: d */
    private boolean f60838d;

    /* renamed from: b */
    private int f60836b = 0;

    /* renamed from: e */
    private int f60839e = 0;

    /* renamed from: a */
    private final C19886g f60835a = new C19886g();

    @Override // master.flame.danmaku.danmaku.model.AbstractC19911o
    /* renamed from: a */
    public void mo8834a(int i, int i2, int i3, boolean z, int i4) {
        this.f60835a.m8951a(i, i2, i3, z, i4);
        this.f60836b = this.f60835a.f60841b.getRowBytes() * this.f60835a.f60841b.getHeight();
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19911o
    /* renamed from: a */
    public void mo8835a() {
        this.f60835a.m8953a();
    }

    /* renamed from: j */
    public C19886g mo8833b() {
        if (this.f60835a.f60841b == null) {
            return null;
        }
        return this.f60835a;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19911o
    /* renamed from: c */
    public void mo8832c() {
        C19886g gVar = this.f60835a;
        if (gVar != null) {
            gVar.m8948b();
        }
        this.f60836b = 0;
        this.f60839e = 0;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19911o
    /* renamed from: d */
    public int mo8831d() {
        return this.f60836b;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo8960a(C19885f fVar) {
        this.f60837c = fVar;
    }

    /* renamed from: k */
    public C19885f mo8954m() {
        return this.f60837c;
    }

    @Override // master.flame.danmaku.danmaku.model.p521a.AbstractC19873c
    /* renamed from: l */
    public boolean mo8955l() {
        return this.f60838d;
    }

    @Override // master.flame.danmaku.danmaku.model.p521a.AbstractC19873c
    /* renamed from: a */
    public void mo8958a(boolean z) {
        this.f60838d = z;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19911o
    /* renamed from: g */
    public synchronized boolean mo8828g() {
        return this.f60839e > 0;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19911o
    /* renamed from: h */
    public synchronized void mo8827h() {
        this.f60839e++;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19911o
    /* renamed from: i */
    public synchronized void mo8826i() {
        this.f60839e--;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19911o
    /* renamed from: e */
    public int mo8830e() {
        return this.f60835a.f60844e;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19911o
    /* renamed from: f */
    public int mo8829f() {
        return this.f60835a.f60845f;
    }
}
