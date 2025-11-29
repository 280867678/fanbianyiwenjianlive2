package d.m;

import d.j.b.d;
import d.l.c;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b implements c<d.k.c> {

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f2932a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2933b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2934c;

    /* renamed from: d  reason: collision with root package name */
    public final d.j.a.c<CharSequence, Integer, d.b<Integer, Integer>> f2935d;

    /* loaded from: classes.dex */
    public static final class a implements Iterator<d.k.c>, d.j.b.k.a {

        /* renamed from: b  reason: collision with root package name */
        public int f2936b = -1;

        /* renamed from: c  reason: collision with root package name */
        public int f2937c;

        /* renamed from: d  reason: collision with root package name */
        public int f2938d;

        /* renamed from: e  reason: collision with root package name */
        public d.k.c f2939e;

        /* renamed from: f  reason: collision with root package name */
        public int f2940f;

        public a() {
            int i = b.this.f2933b;
            int length = b.this.f2932a.length();
            if (length >= 0) {
                if (i < 0) {
                    i = 0;
                } else if (i > length) {
                    i = length;
                }
                this.f2937c = i;
                this.f2938d = i;
                return;
            }
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + length + " is less than minimum 0.");
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
            if (r6 < r3) goto L_0x001a;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a() {
            /*
                r7 = this;
                int r0 = r7.f2938d
                r1 = 0
                if (r0 >= 0) goto L_0x000b
                r7.f2936b = r1
                r0 = 0
                r7.f2939e = r0
                goto L_0x007d
            L_0x000b:
                d.m.b r2 = d.m.b.this
                int r3 = r2.f2934c
                r4 = -1
                r5 = 1
                if (r3 <= 0) goto L_0x001a
                int r6 = r7.f2940f
                int r6 = r6 + r5
                r7.f2940f = r6
                if (r6 >= r3) goto L_0x0022
            L_0x001a:
                java.lang.CharSequence r2 = r2.f2932a
                int r2 = r2.length()
                if (r0 <= r2) goto L_0x0032
            L_0x0022:
                int r0 = r7.f2937c
                d.k.c r1 = new d.k.c
                d.m.b r2 = d.m.b.this
                java.lang.CharSequence r2 = r2.f2932a
                int r2 = d.m.e.e(r2)
                r1.<init>(r0, r2)
                goto L_0x0055
            L_0x0032:
                d.m.b r0 = d.m.b.this
                d.j.a.c<java.lang.CharSequence, java.lang.Integer, d.b<java.lang.Integer, java.lang.Integer>> r2 = r0.f2935d
                java.lang.CharSequence r0 = r0.f2932a
                int r3 = r7.f2938d
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r0 = r2.a(r0, r3)
                d.b r0 = (d.b) r0
                if (r0 != 0) goto L_0x005a
                int r0 = r7.f2937c
                d.k.c r1 = new d.k.c
                d.m.b r2 = d.m.b.this
                java.lang.CharSequence r2 = r2.f2932a
                int r2 = d.m.e.e(r2)
                r1.<init>(r0, r2)
            L_0x0055:
                r7.f2939e = r1
                r7.f2938d = r4
                goto L_0x007b
            L_0x005a:
                A r2 = r0.f2879b
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                B r0 = r0.f2880c
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r3 = r7.f2937c
                d.k.c r3 = d.k.d.c(r3, r2)
                r7.f2939e = r3
                int r2 = r2 + r0
                r7.f2937c = r2
                if (r0 != 0) goto L_0x0078
                r1 = 1
            L_0x0078:
                int r2 = r2 + r1
                r7.f2938d = r2
            L_0x007b:
                r7.f2936b = r5
            L_0x007d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: d.m.b.a.a():void");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f2936b == -1) {
                a();
            }
            return this.f2936b == 1;
        }

        @Override // java.util.Iterator
        public d.k.c next() {
            if (this.f2936b == -1) {
                a();
            }
            if (this.f2936b != 0) {
                d.k.c cVar = this.f2939e;
                if (cVar != null) {
                    this.f2939e = null;
                    this.f2936b = -1;
                    return cVar;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(CharSequence charSequence, int i, int i2, d.j.a.c<? super CharSequence, ? super Integer, d.b<Integer, Integer>> cVar) {
        d.d(charSequence, "input");
        d.d(cVar, "getNextMatch");
        this.f2932a = charSequence;
        this.f2933b = i;
        this.f2934c = i2;
        this.f2935d = cVar;
    }

    @Override // d.l.c
    public Iterator<d.k.c> iterator() {
        return new a();
    }
}
