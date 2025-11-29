package tencent.p049at;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import tencent.p455ns.Tuples;
import tencent.p672us.AbstractC5679p;
import tencent.p703vs.C5964j;
import tencent.p765xs.Ranges;
import tencent.p827zs.Sequence;

/* renamed from: tencent.at.b */
/* loaded from: classes.dex */
public final class Strings implements Sequence<Ranges> {

    /* renamed from: a */
    public final CharSequence f5649a;

    /* renamed from: b */
    public final int f5650b;

    /* renamed from: c */
    public final int f5651c;

    /* renamed from: d */
    public final AbstractC5679p<CharSequence, Integer, Tuples<Integer, Integer>> f5652d;

    /* compiled from: Strings.kt */
    /* renamed from: tencent.at.b$a */
    /* loaded from: classes.dex */
    public static final class C0968a implements Iterator<Ranges> {

        /* renamed from: a */
        public int f5653a = -1;

        /* renamed from: b */
        public int f5654b;

        /* renamed from: c */
        public int f5655c;

        /* renamed from: d */
        public Ranges f5656d;

        /* renamed from: e */
        public int f5657e;

        public C0968a() {
            int i = Strings.this.f5650b;
            int length = Strings.this.f5649a.length();
            if (length >= 0) {
                if (i < 0) {
                    i = 0;
                } else if (i > length) {
                    i = length;
                }
                this.f5654b = i;
                this.f5655c = i;
                return;
            }
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + length + " is less than minimum 0.");
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
            if (r6 < r3) goto L9;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m9852a() {
            /*
                r7 = this;
                int r0 = r7.f5655c
                r1 = 0
                if (r0 >= 0) goto Lc
                r7.f5653a = r1
                r0 = 0
                r7.f5656d = r0
                goto L93
            Lc:
                tencent.at.b r2 = tencent.p049at.Strings.this
                int r3 = r2.f5651c
                r4 = 1
                r5 = -1
                if (r3 <= 0) goto L1b
                int r6 = r7.f5657e
                int r6 = r6 + r4
                r7.f5657e = r6
                if (r6 >= r3) goto L23
            L1b:
                java.lang.CharSequence r2 = r2.f5649a
                int r2 = r2.length()
                if (r0 <= r2) goto L37
            L23:
                tencent.xs.c r0 = new tencent.xs.c
                int r1 = r7.f5654b
                tencent.at.b r2 = tencent.p049at.Strings.this
                java.lang.CharSequence r2 = r2.f5649a
                int r2 = tencent.p049at.C0969e.m9849c(r2)
                r0.<init>(r1, r2)
                r7.f5656d = r0
                r7.f5655c = r5
                goto L91
            L37:
                tencent.at.b r0 = tencent.p049at.Strings.this
                tencent.us.p<java.lang.CharSequence, java.lang.Integer, tencent.ns.f<java.lang.Integer, java.lang.Integer>> r2 = r0.f5652d
                java.lang.CharSequence r0 = r0.f5649a
                int r3 = r7.f5655c
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r0 = r2.mo2989d(r0, r3)
                tencent.ns.f r0 = (tencent.p455ns.Tuples) r0
                if (r0 != 0) goto L5f
                tencent.xs.c r0 = new tencent.xs.c
                int r1 = r7.f5654b
                tencent.at.b r2 = tencent.p049at.Strings.this
                java.lang.CharSequence r2 = r2.f5649a
                int r2 = tencent.p049at.C0969e.m9849c(r2)
                r0.<init>(r1, r2)
                r7.f5656d = r0
                r7.f5655c = r5
                goto L91
            L5f:
                java.lang.Object r2 = r0.m6702a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.m6701b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r3 = r7.f5654b
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r2 > r5) goto L7e
                tencent.xs.c r3 = tencent.p765xs.Ranges.f25607d
                tencent.xs.c r3 = tencent.p765xs.Ranges.f25608e
                goto L86
            L7e:
                tencent.xs.c r5 = new tencent.xs.c
                int r6 = r2 + (-1)
                r5.<init>(r3, r6)
                r3 = r5
            L86:
                r7.f5656d = r3
                int r2 = r2 + r0
                r7.f5654b = r2
                if (r0 != 0) goto L8e
                r1 = r4
            L8e:
                int r2 = r2 + r1
                r7.f5655c = r2
            L91:
                r7.f5653a = r4
            L93:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p049at.Strings.C0968a.m9852a():void");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f5653a == -1) {
                m9852a();
            }
            return this.f5653a == 1;
        }

        @Override // java.util.Iterator
        public Ranges next() {
            if (this.f5653a == -1) {
                m9852a();
            }
            if (this.f5653a != 0) {
                Ranges cVar = this.f5656d;
                Objects.requireNonNull(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.f5656d = null;
                this.f5653a = -1;
                return cVar;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Strings(CharSequence charSequence, int i, int i2, AbstractC5679p<? super CharSequence, ? super Integer, Tuples<Integer, Integer>> pVar) {
        C5964j.m2153e(charSequence, "input");
        C5964j.m2153e(pVar, "getNextMatch");
        this.f5649a = charSequence;
        this.f5650b = i;
        this.f5651c = i2;
        this.f5652d = pVar;
    }

    @Override // tencent.p827zs.Sequence
    public Iterator<Ranges> iterator() {
        return new C0968a();
    }
}
