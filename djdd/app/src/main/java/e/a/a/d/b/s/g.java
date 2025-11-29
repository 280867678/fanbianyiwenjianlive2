package e.a.a.d.b.s;

import e.a.a.d.b.o;
import e.a.a.d.b.t.c;

/* compiled from: DrawingCache.java */
/* loaded from: classes.dex */
public class g implements o<h>, c<g> {

    /* renamed from: c  reason: collision with root package name */
    private g f11314c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11315d;

    /* renamed from: b  reason: collision with root package name */
    private int f11313b = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f11316e = 0;

    /* renamed from: a  reason: collision with root package name */
    private final h f11312a = new h();

    @Override // e.a.a.d.b.o
    public synchronized boolean S() {
        return this.f11316e > 0;
    }

    @Override // e.a.a.d.b.o
    public synchronized void T() {
        this.f11316e--;
    }

    @Override // e.a.a.d.b.o
    public int U() {
        return this.f11312a.f11322f;
    }

    @Override // e.a.a.d.b.o
    public int V() {
        return this.f11312a.f11321e;
    }

    @Override // e.a.a.d.b.o
    public void W() {
        this.f11312a.a();
    }

    @Override // e.a.a.d.b.o
    public synchronized void X() {
        this.f11316e++;
    }

    @Override // e.a.a.d.b.o
    public void destroy() {
        h hVar = this.f11312a;
        if (hVar != null) {
            hVar.b();
        }
        this.f11313b = 0;
        this.f11316e = 0;
    }

    @Override // e.a.a.d.b.o
    public int size() {
        return this.f11313b;
    }

    @Override // e.a.a.d.b.o
    public void a(int i2, int i3, int i4, boolean z, int i5) {
        this.f11312a.a(i2, i3, i4, z, i5);
        this.f11313b = this.f11312a.f11318b.getRowBytes() * this.f11312a.f11318b.getHeight();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.a.a.d.b.t.c
    public g b() {
        return this.f11314c;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.a.a.d.b.o
    public h get() {
        h hVar = this.f11312a;
        if (hVar.f11318b == null) {
            return null;
        }
        return hVar;
    }

    public void a(g gVar) {
        this.f11314c = gVar;
    }

    @Override // e.a.a.d.b.t.c
    public boolean a() {
        return this.f11315d;
    }

    @Override // e.a.a.d.b.t.c
    public void a(boolean z) {
        this.f11315d = z;
    }
}
