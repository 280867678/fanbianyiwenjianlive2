package p468j.p469a.p470a.p472i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* renamed from: j.a.a.i.c */
/* loaded from: classes2.dex */
public final class C7994c<T> {

    /* renamed from: a */
    private C7995a<T>[] f31236a;

    /* renamed from: b */
    private int f31237b;

    /* renamed from: c */
    private int f31238c;

    /* renamed from: d */
    private int f31239d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j.a.a.i.c$a */
    /* loaded from: classes2.dex */
    public static final class C7995a<T> {

        /* renamed from: a */
        final long f31240a;

        /* renamed from: b */
        T f31241b;

        /* renamed from: c */
        C7995a<T> f31242c;

        C7995a(long j, T t, C7995a<T> c7995a) {
            this.f31240a = j;
            this.f31241b = t;
            this.f31242c = c7995a;
        }
    }

    public C7994c() {
        this(16);
    }

    public C7994c(int i) {
        this.f31237b = i;
        this.f31238c = (i * 4) / 3;
        this.f31236a = new C7995a[i];
    }

    /* renamed from: a */
    public T m453a(long j) {
        for (C7995a<T> c7995a = this.f31236a[((((int) j) ^ ((int) (j >>> 32))) & SubsamplingScaleImageView.TILE_SIZE_AUTO) % this.f31237b]; c7995a != null; c7995a = c7995a.f31242c) {
            if (c7995a.f31240a == j) {
                return c7995a.f31241b;
            }
        }
        return null;
    }

    /* renamed from: b */
    public T m452b(long j, T t) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & SubsamplingScaleImageView.TILE_SIZE_AUTO) % this.f31237b;
        C7995a<T> c7995a = this.f31236a[i];
        for (C7995a<T> c7995a2 = c7995a; c7995a2 != null; c7995a2 = c7995a2.f31242c) {
            if (c7995a2.f31240a == j) {
                T t2 = c7995a2.f31241b;
                c7995a2.f31241b = t;
                return t2;
            }
        }
        this.f31236a[i] = new C7995a<>(j, t, c7995a);
        int i2 = this.f31239d + 1;
        this.f31239d = i2;
        if (i2 > this.f31238c) {
            m450d(this.f31237b * 2);
            return null;
        }
        return null;
    }

    /* renamed from: c */
    public void m451c(int i) {
        m450d((i * 5) / 3);
    }

    /* renamed from: d */
    public void m450d(int i) {
        C7995a<T>[] c7995aArr = new C7995a[i];
        int length = this.f31236a.length;
        for (int i2 = 0; i2 < length; i2++) {
            C7995a<T> c7995a = this.f31236a[i2];
            while (c7995a != null) {
                long j = c7995a.f31240a;
                int i3 = ((((int) (j >>> 32)) ^ ((int) j)) & SubsamplingScaleImageView.TILE_SIZE_AUTO) % i;
                C7995a<T> c7995a2 = c7995a.f31242c;
                c7995a.f31242c = c7995aArr[i3];
                c7995aArr[i3] = c7995a;
                c7995a = c7995a2;
            }
        }
        this.f31236a = c7995aArr;
        this.f31237b = i;
        this.f31238c = (i * 4) / 3;
    }
}
