package d.b.a.q.p.c0;

import a.b.a.h0;
import a.b.a.w0;
import android.graphics.Bitmap;
import d.b.a.w.j;

/* compiled from: PreFillType.java */
/* loaded from: classes.dex */
public final class d {
    @w0

    /* renamed from: e  reason: collision with root package name */
    static final Bitmap.Config f6595e = Bitmap.Config.RGB_565;

    /* renamed from: a  reason: collision with root package name */
    private final int f6596a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6597b;

    /* renamed from: c  reason: collision with root package name */
    private final Bitmap.Config f6598c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6599d;

    /* compiled from: PreFillType.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f6600a;

        /* renamed from: b  reason: collision with root package name */
        private final int f6601b;

        /* renamed from: c  reason: collision with root package name */
        private Bitmap.Config f6602c;

        /* renamed from: d  reason: collision with root package name */
        private int f6603d;

        public a(int i2) {
            this(i2, i2);
        }

        public a a(@h0 Bitmap.Config config) {
            this.f6602c = config;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Bitmap.Config b() {
            return this.f6602c;
        }

        public a(int i2, int i3) {
            this.f6603d = 1;
            if (i2 <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            } else if (i3 > 0) {
                this.f6600a = i2;
                this.f6601b = i3;
            } else {
                throw new IllegalArgumentException("Height must be > 0");
            }
        }

        public a a(int i2) {
            if (i2 > 0) {
                this.f6603d = i2;
                return this;
            }
            throw new IllegalArgumentException("Weight must be > 0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public d a() {
            return new d(this.f6600a, this.f6601b, this.f6602c, this.f6603d);
        }
    }

    d(int i2, int i3, Bitmap.Config config, int i4) {
        this.f6598c = (Bitmap.Config) j.a(config, "Config must not be null");
        this.f6596a = i2;
        this.f6597b = i3;
        this.f6599d = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap.Config a() {
        return this.f6598c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f6597b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f6599d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.f6596a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f6597b == dVar.f6597b && this.f6596a == dVar.f6596a && this.f6599d == dVar.f6599d && this.f6598c == dVar.f6598c;
    }

    public int hashCode() {
        return (((((this.f6596a * 31) + this.f6597b) * 31) + this.f6598c.hashCode()) * 31) + this.f6599d;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f6596a + ", height=" + this.f6597b + ", config=" + this.f6598c + ", weight=" + this.f6599d + '}';
    }
}
