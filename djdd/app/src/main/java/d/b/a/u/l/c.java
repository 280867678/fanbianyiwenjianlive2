package d.b.a.u.l;

import android.graphics.drawable.Drawable;

/* compiled from: DrawableCrossFadeFactory.java */
/* loaded from: classes.dex */
public class c implements g<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    private final int f7231a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f7232b;

    /* renamed from: c  reason: collision with root package name */
    private d f7233c;

    /* compiled from: DrawableCrossFadeFactory.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: c  reason: collision with root package name */
        private static final int f7234c = 300;

        /* renamed from: a  reason: collision with root package name */
        private final int f7235a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f7236b;

        public a() {
            this(f7234c);
        }

        public a a(boolean z) {
            this.f7236b = z;
            return this;
        }

        public a(int i2) {
            this.f7235a = i2;
        }

        public c a() {
            return new c(this.f7235a, this.f7236b);
        }
    }

    protected c(int i2, boolean z) {
        this.f7231a = i2;
        this.f7232b = z;
    }

    @Override // d.b.a.u.l.g
    public f<Drawable> a(d.b.a.q.a aVar, boolean z) {
        return aVar == d.b.a.q.a.MEMORY_CACHE ? e.a() : a();
    }

    private f<Drawable> a() {
        if (this.f7233c == null) {
            this.f7233c = new d(this.f7231a, this.f7232b);
        }
        return this.f7233c;
    }
}
