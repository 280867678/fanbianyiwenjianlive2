package a.b.w.g;

import a.b.a.g0;

/* compiled from: BatchingListUpdateCallback.java */
/* loaded from: classes.dex */
public class c implements e {

    /* renamed from: f  reason: collision with root package name */
    private static final int f765f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static final int f766g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static final int f767h = 2;

    /* renamed from: i  reason: collision with root package name */
    private static final int f768i = 3;

    /* renamed from: a  reason: collision with root package name */
    final e f769a;

    /* renamed from: b  reason: collision with root package name */
    int f770b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f771c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f772d = -1;

    /* renamed from: e  reason: collision with root package name */
    Object f773e = null;

    public c(@g0 e eVar) {
        this.f769a = eVar;
    }

    public void a() {
        int i2 = this.f770b;
        if (i2 != 0) {
            if (i2 == 1) {
                this.f769a.b(this.f771c, this.f772d);
            } else if (i2 == 2) {
                this.f769a.c(this.f771c, this.f772d);
            } else if (i2 == 3) {
                this.f769a.a(this.f771c, this.f772d, this.f773e);
            }
            this.f773e = null;
            this.f770b = 0;
        }
    }

    @Override // a.b.w.g.e
    public void b(int i2, int i3) {
        int i4;
        if (this.f770b == 1 && i2 >= (i4 = this.f771c)) {
            int i5 = this.f772d;
            if (i2 <= i4 + i5) {
                this.f772d = i5 + i3;
                this.f771c = Math.min(i2, i4);
                return;
            }
        }
        a();
        this.f771c = i2;
        this.f772d = i3;
        this.f770b = 1;
    }

    @Override // a.b.w.g.e
    public void c(int i2, int i3) {
        int i4;
        if (this.f770b != 2 || (i4 = this.f771c) < i2 || i4 > i2 + i3) {
            a();
            this.f771c = i2;
            this.f772d = i3;
            this.f770b = 2;
            return;
        }
        this.f772d += i3;
        this.f771c = i2;
    }

    @Override // a.b.w.g.e
    public void a(int i2, int i3) {
        a();
        this.f769a.a(i2, i3);
    }

    @Override // a.b.w.g.e
    public void a(int i2, int i3, Object obj) {
        int i4;
        if (this.f770b == 3) {
            int i5 = this.f771c;
            int i6 = this.f772d;
            if (i2 <= i5 + i6 && (i4 = i2 + i3) >= i5 && this.f773e == obj) {
                this.f771c = Math.min(i2, i5);
                this.f772d = Math.max(i6 + i5, i4) - this.f771c;
                return;
            }
        }
        a();
        this.f771c = i2;
        this.f772d = i3;
        this.f773e = obj;
        this.f770b = 3;
    }
}
