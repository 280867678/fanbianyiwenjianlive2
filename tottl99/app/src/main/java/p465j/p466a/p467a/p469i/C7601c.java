package p465j.p466a.p467a.p469i;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* renamed from: j.a.a.i.c */
/* loaded from: classes2.dex */
public final class C7601c<T> {

    /* renamed from: a */
    private C7602a<T>[] f27515a;

    /* renamed from: b */
    private int f27516b;

    /* renamed from: c */
    private int f27517c;

    /* renamed from: d */
    private int f27518d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j.a.a.i.c$a */
    /* loaded from: classes2.dex */
    public static final class C7602a<T> {

        /* renamed from: a */
        final long f27519a;

        /* renamed from: b */
        T f27520b;

        /* renamed from: c */
        C7602a<T> f27521c;

        C7602a(long j, T t, C7602a<T> c7602a) {
            this.f27519a = j;
            this.f27520b = t;
            this.f27521c = c7602a;
        }
    }

    public C7601c() {
        this(16);
    }

    public C7601c(int i) {
        this.f27516b = i;
        this.f27517c = (i * 4) / 3;
        this.f27515a = new C7602a[i];
    }

    /* renamed from: a */
    public T mo26217a(long j) {
        for (C7602a<T> c7602a = this.f27515a[((((int) j) ^ ((int) (j >>> 32))) & SubsamplingScaleImageView.TILE_SIZE_AUTO) % this.f27516b]; c7602a != null; c7602a = c7602a.f27521c) {
            if (c7602a.f27519a == j) {
                return c7602a.f27520b;
            }
        }
        return null;
    }

    /* renamed from: b */
    public T mo26218b(long j, T t) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & SubsamplingScaleImageView.TILE_SIZE_AUTO) % this.f27516b;
        C7602a<T> c7602a = this.f27515a[i];
        for (C7602a<T> c7602a2 = c7602a; c7602a2 != null; c7602a2 = c7602a2.f27521c) {
            if (c7602a2.f27519a == j) {
                T t2 = c7602a2.f27520b;
                c7602a2.f27520b = t;
                return t2;
            }
        }
        this.f27515a[i] = new C7602a<>(j, t, c7602a);
        int i2 = this.f27518d + 1;
        this.f27518d = i2;
        if (i2 > this.f27517c) {
            mo26220d(this.f27516b * 2);
            return null;
        }
        return null;
    }

    /* renamed from: c */
    public void mo26219c(int i) {
        mo26220d((i * 5) / 3);
    }

    /* renamed from: d */
    public void mo26220d(int i) {
        C7602a<T>[] c7602aArr = new C7602a[i];
        int length = this.f27515a.length;
        for (int i2 = 0; i2 < length; i2++) {
            C7602a<T> c7602a = this.f27515a[i2];
            while (c7602a != null) {
                long j = c7602a.f27519a;
                int i3 = ((((int) (j >>> 32)) ^ ((int) j)) & SubsamplingScaleImageView.TILE_SIZE_AUTO) % i;
                C7602a<T> c7602a2 = c7602a.f27521c;
                c7602a.f27521c = c7602aArr[i3];
                c7602aArr[i3] = c7602a;
                c7602a = c7602a2;
            }
        }
        this.f27515a = c7602aArr;
        this.f27516b = i;
        this.f27517c = (i * 4) / 3;
    }
}
