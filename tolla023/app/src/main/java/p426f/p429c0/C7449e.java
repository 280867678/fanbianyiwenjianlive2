package p426f.p429c0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import p426f.C7477j;
import p426f.p428b0.AbstractC7434c;
import p426f.p440x.p441b.AbstractC7582p;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.p443w.AbstractC7615a;
import p426f.p446z.C7626c;
import p426f.p446z.C7630f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.e */
/* loaded from: classes2.dex */
public final class C7449e implements AbstractC7434c<C7626c> {

    /* renamed from: a */
    private final CharSequence f29871a;

    /* renamed from: b */
    private final int f29872b;

    /* renamed from: c */
    private final int f29873c;

    /* renamed from: d */
    private final AbstractC7582p<CharSequence, Integer, C7477j<Integer, Integer>> f29874d;

    /* renamed from: f.c0.e$a */
    /* loaded from: classes2.dex */
    public static final class C7450a implements Iterator<C7626c>, AbstractC7615a {

        /* renamed from: a */
        private int f29875a = -1;

        /* renamed from: b */
        private int f29876b;

        /* renamed from: c */
        private int f29877c;

        /* renamed from: d */
        private C7626c f29878d;

        /* renamed from: e */
        private int f29879e;

        C7450a() {
            int m1917d;
            m1917d = C7630f.m1917d(C7449e.this.f29872b, 0, C7449e.this.f29871a.length());
            this.f29876b = m1917d;
            this.f29877c = m1917d;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
            if (r0 < r6.f29880f.f29873c) goto L15;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m2321a() {
            C7626c m1913h;
            C7626c c7626c;
            int i = 0;
            if (this.f29877c < 0) {
                this.f29875a = 0;
                this.f29878d = null;
                return;
            }
            int i2 = -1;
            if (C7449e.this.f29873c > 0) {
                int i3 = this.f29879e + 1;
                this.f29879e = i3;
            }
            if (this.f29877c <= C7449e.this.f29871a.length()) {
                C7477j c7477j = (C7477j) C7449e.this.f29874d.mo1999c(C7449e.this.f29871a, Integer.valueOf(this.f29877c));
                if (c7477j == null) {
                    c7626c = new C7626c(this.f29876b, C7465q.m2248K(C7449e.this.f29871a));
                    this.f29878d = c7626c;
                    this.f29877c = i2;
                    this.f29875a = 1;
                }
                int intValue = ((Number) c7477j.m2204a()).intValue();
                int intValue2 = ((Number) c7477j.m2203b()).intValue();
                m1913h = C7630f.m1913h(this.f29876b, intValue);
                this.f29878d = m1913h;
                int i4 = intValue + intValue2;
                this.f29876b = i4;
                if (intValue2 == 0) {
                    i = 1;
                }
                i2 = i4 + i;
                this.f29877c = i2;
                this.f29875a = 1;
            }
            c7626c = new C7626c(this.f29876b, C7465q.m2248K(C7449e.this.f29871a));
            this.f29878d = c7626c;
            this.f29877c = i2;
            this.f29875a = 1;
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public C7626c next() {
            if (this.f29875a == -1) {
                m2321a();
            }
            if (this.f29875a != 0) {
                C7626c c7626c = this.f29878d;
                Objects.requireNonNull(c7626c, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.f29878d = null;
                this.f29875a = -1;
                return c7626c;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f29875a == -1) {
                m2321a();
            }
            return this.f29875a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7449e(CharSequence charSequence, int i, int i2, AbstractC7582p<? super CharSequence, ? super Integer, C7477j<Integer, Integer>> abstractC7582p) {
        C7603l.m1980e(charSequence, "input");
        C7603l.m1980e(abstractC7582p, "getNextMatch");
        this.f29871a = charSequence;
        this.f29872b = i;
        this.f29873c = i2;
        this.f29874d = abstractC7582p;
    }

    @Override // p426f.p428b0.AbstractC7434c
    public Iterator<C7626c> iterator() {
        return new C7450a();
    }
}
