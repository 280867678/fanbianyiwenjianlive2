package p421f.p424c0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import p421f.C7135j;
import p421f.p423b0.AbstractC7092c;
import p421f.p435x.p436b.AbstractC7240p;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.p438v.AbstractC7272a;
import p421f.p441z.C7283c;
import p421f.p441z.C7287f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.e */
/* loaded from: classes2.dex */
public final class C7107e implements AbstractC7092c<C7283c> {

    /* renamed from: a */
    private final CharSequence f29113a;

    /* renamed from: b */
    private final int f29114b;

    /* renamed from: c */
    private final int f29115c;

    /* renamed from: d */
    private final AbstractC7240p<CharSequence, Integer, C7135j<Integer, Integer>> f29116d;

    /* renamed from: f.c0.e$a */
    /* loaded from: classes2.dex */
    public static final class C7108a implements Iterator<C7283c>, AbstractC7272a {

        /* renamed from: a */
        private int f29117a = -1;

        /* renamed from: b */
        private int f29118b;

        /* renamed from: c */
        private int f29119c;

        /* renamed from: d */
        private C7283c f29120d;

        /* renamed from: e */
        private int f29121e;

        C7108a() {
            int m1800d;
            m1800d = C7287f.m1800d(C7107e.this.f29114b, 0, C7107e.this.f29113a.length());
            this.f29118b = m1800d;
            this.f29119c = m1800d;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
            if (r0 < r6.f29122f.f29115c) goto L15;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m2192a() {
            C7283c m1796h;
            C7283c c7283c;
            int i = 0;
            if (this.f29119c < 0) {
                this.f29117a = 0;
                this.f29120d = null;
                return;
            }
            int i2 = -1;
            if (C7107e.this.f29115c > 0) {
                int i3 = this.f29121e + 1;
                this.f29121e = i3;
            }
            if (this.f29119c <= C7107e.this.f29113a.length()) {
                C7135j c7135j = (C7135j) C7107e.this.f29116d.mo1882c(C7107e.this.f29113a, Integer.valueOf(this.f29119c));
                if (c7135j == null) {
                    c7283c = new C7283c(this.f29118b, C7123q.m2122J(C7107e.this.f29113a));
                    this.f29120d = c7283c;
                    this.f29119c = i2;
                    this.f29117a = 1;
                }
                int intValue = ((Number) c7135j.m2080a()).intValue();
                int intValue2 = ((Number) c7135j.m2079b()).intValue();
                m1796h = C7287f.m1796h(this.f29118b, intValue);
                this.f29120d = m1796h;
                int i4 = intValue + intValue2;
                this.f29118b = i4;
                if (intValue2 == 0) {
                    i = 1;
                }
                i2 = i4 + i;
                this.f29119c = i2;
                this.f29117a = 1;
            }
            c7283c = new C7283c(this.f29118b, C7123q.m2122J(C7107e.this.f29113a));
            this.f29120d = c7283c;
            this.f29119c = i2;
            this.f29117a = 1;
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public C7283c next() {
            if (this.f29117a == -1) {
                m2192a();
            }
            if (this.f29117a != 0) {
                C7283c c7283c = this.f29120d;
                Objects.requireNonNull(c7283c, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.f29120d = null;
                this.f29117a = -1;
                return c7283c;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f29117a == -1) {
                m2192a();
            }
            return this.f29117a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7107e(CharSequence charSequence, int i, int i2, AbstractC7240p<? super CharSequence, ? super Integer, C7135j<Integer, Integer>> abstractC7240p) {
        C7261l.m1863e(charSequence, "input");
        C7261l.m1863e(abstractC7240p, "getNextMatch");
        this.f29113a = charSequence;
        this.f29114b = i;
        this.f29115c = i2;
        this.f29116d = abstractC7240p;
    }

    @Override // p421f.p423b0.AbstractC7092c
    public Iterator<C7283c> iterator() {
        return new C7108a();
    }
}
