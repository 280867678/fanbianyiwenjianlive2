package p462j.p463a.p464a.p466i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* renamed from: j.a.a.i.c */
/* loaded from: classes2.dex */
public final class C7628c<T> {

    /* renamed from: a */
    private C7629a<T>[] f30364a;

    /* renamed from: b */
    private int f30365b;

    /* renamed from: c */
    private int f30366c;

    /* renamed from: d */
    private int f30367d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j.a.a.i.c$a */
    /* loaded from: classes2.dex */
    public static final class C7629a<T> {

        /* renamed from: a */
        final long f30368a;

        /* renamed from: b */
        T f30369b;

        /* renamed from: c */
        C7629a<T> f30370c;

        C7629a(long j, T t, C7629a<T> c7629a) {
            this.f30368a = j;
            this.f30369b = t;
            this.f30370c = c7629a;
        }
    }

    public C7628c() {
        this(16);
    }

    public C7628c(int i) {
        this.f30365b = i;
        this.f30366c = (i * 4) / 3;
        this.f30364a = new C7629a[i];
    }

    /* renamed from: a */
    public T m421a(long j) {
        for (C7629a<T> c7629a = this.f30364a[((((int) j) ^ ((int) (j >>> 32))) & SubsamplingScaleImageView.TILE_SIZE_AUTO) % this.f30365b]; c7629a != null; c7629a = c7629a.f30370c) {
            if (c7629a.f30368a == j) {
                return c7629a.f30369b;
            }
        }
        return null;
    }

    /* renamed from: b */
    public T m420b(long j, T t) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & SubsamplingScaleImageView.TILE_SIZE_AUTO) % this.f30365b;
        C7629a<T> c7629a = this.f30364a[i];
        for (C7629a<T> c7629a2 = c7629a; c7629a2 != null; c7629a2 = c7629a2.f30370c) {
            if (c7629a2.f30368a == j) {
                T t2 = c7629a2.f30369b;
                c7629a2.f30369b = t;
                return t2;
            }
        }
        this.f30364a[i] = new C7629a<>(j, t, c7629a);
        int i2 = this.f30367d + 1;
        this.f30367d = i2;
        if (i2 > this.f30366c) {
            m418d(this.f30365b * 2);
            return null;
        }
        return null;
    }

    /* renamed from: c */
    public void m419c(int i) {
        m418d((i * 5) / 3);
    }

    /* renamed from: d */
    public void m418d(int i) {
        C7629a<T>[] c7629aArr = new C7629a[i];
        int length = this.f30364a.length;
        for (int i2 = 0; i2 < length; i2++) {
            C7629a<T> c7629a = this.f30364a[i2];
            while (c7629a != null) {
                long j = c7629a.f30368a;
                int i3 = ((((int) (j >>> 32)) ^ ((int) j)) & SubsamplingScaleImageView.TILE_SIZE_AUTO) % i;
                C7629a<T> c7629a2 = c7629a.f30370c;
                c7629a.f30370c = c7629aArr[i3];
                c7629aArr[i3] = c7629a;
                c7629a = c7629a2;
            }
        }
        this.f30364a = c7629aArr;
        this.f30365b = i;
        this.f30366c = (i * 4) / 3;
    }
}
