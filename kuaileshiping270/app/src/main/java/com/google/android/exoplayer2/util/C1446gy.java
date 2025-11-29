package com.google.android.exoplayer2.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.exoplayer2.util.gy */
/* loaded from: classes5.dex */
public final class C1446gy implements AbstractC1944ux<C1479hx> {
    public final CharSequence OooO00o;
    public final int OooO0O0;
    public final int OooO0OO;
    public final AbstractC1227aw<CharSequence, Integer, C1795qs<Integer, Integer>> OooO0Oo;

    /* renamed from: com.google.android.exoplayer2.util.gy$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements Iterator<C1479hx> {
        public int OooO0Oo = -1;
        public int OooO0o;
        public int OooO0o0;
        public C1479hx OooO0oO;
        public int OooO0oo;

        public OooO00o() {
            int OooO0o0 = C1550jx.OooO0o0(C1446gy.this.OooO0O0, 0, C1446gy.this.OooO00o.length());
            this.OooO0o0 = OooO0o0;
            this.OooO0o = OooO0o0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
            if (r0 < r6.OooO.OooO0OO) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void OooO00o() {
            /*
                r6 = this;
                int r0 = r6.OooO0o
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.OooO0Oo = r1
                r0 = 0
                r6.OooO0oO = r0
                goto L9e
            Lc:
                com.google.android.exoplayer2.util.gy r0 = com.google.android.exoplayer2.util.C1446gy.this
                int r0 = com.google.android.exoplayer2.util.C1446gy.OooO0OO(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.OooO0oo
                int r0 = r0 + r3
                r6.OooO0oo = r0
                com.google.android.exoplayer2.util.gy r4 = com.google.android.exoplayer2.util.C1446gy.this
                int r4 = com.google.android.exoplayer2.util.C1446gy.OooO0OO(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.OooO0o
                com.google.android.exoplayer2.util.gy r4 = com.google.android.exoplayer2.util.C1446gy.this
                java.lang.CharSequence r4 = com.google.android.exoplayer2.util.C1446gy.OooO0O0(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                int r0 = r6.OooO0o0
                com.google.android.exoplayer2.util.hx r1 = new com.google.android.exoplayer2.util.hx
                com.google.android.exoplayer2.util.gy r4 = com.google.android.exoplayer2.util.C1446gy.this
                java.lang.CharSequence r4 = com.google.android.exoplayer2.util.C1446gy.OooO0O0(r4)
                int r4 = com.google.android.exoplayer2.util.C1801qy.OooOo0o(r4)
                r1.<init>(r0, r4)
                r6.OooO0oO = r1
                r6.OooO0o = r2
                goto L9c
            L47:
                com.google.android.exoplayer2.util.gy r0 = com.google.android.exoplayer2.util.C1446gy.this
                com.google.android.exoplayer2.util.aw r0 = com.google.android.exoplayer2.util.C1446gy.OooO00o(r0)
                com.google.android.exoplayer2.util.gy r4 = com.google.android.exoplayer2.util.C1446gy.this
                java.lang.CharSequence r4 = com.google.android.exoplayer2.util.C1446gy.OooO0O0(r4)
                int r5 = r6.OooO0o
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                com.google.android.exoplayer2.util.qs r0 = (com.google.android.exoplayer2.util.C1795qs) r0
                if (r0 != 0) goto L77
                int r0 = r6.OooO0o0
                com.google.android.exoplayer2.util.hx r1 = new com.google.android.exoplayer2.util.hx
                com.google.android.exoplayer2.util.gy r4 = com.google.android.exoplayer2.util.C1446gy.this
                java.lang.CharSequence r4 = com.google.android.exoplayer2.util.C1446gy.OooO0O0(r4)
                int r4 = com.google.android.exoplayer2.util.C1801qy.OooOo0o(r4)
                r1.<init>(r0, r4)
                r6.OooO0oO = r1
                r6.OooO0o = r2
                goto L9c
            L77:
                java.lang.Object r2 = r0.OooO00o()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.OooO0O0()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.OooO0o0
                com.google.android.exoplayer2.util.hx r4 = com.google.android.exoplayer2.util.C1550jx.OooO0oo(r4, r2)
                r6.OooO0oO = r4
                int r2 = r2 + r0
                r6.OooO0o0 = r2
                if (r0 != 0) goto L99
                r1 = 1
            L99:
                int r2 = r2 + r1
                r6.OooO0o = r2
            L9c:
                r6.OooO0Oo = r3
            L9e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1446gy.OooO00o.OooO00o():void");
        }

        /* renamed from: OooO0O0 */
        public C1479hx next() {
            if (this.OooO0Oo == -1) {
                OooO00o();
            }
            if (this.OooO0Oo != 0) {
                C1479hx hxVar = this.OooO0oO;
                if (hxVar != null) {
                    this.OooO0oO = null;
                    this.OooO0Oo = -1;
                    return hxVar;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.OooO0Oo == -1) {
                OooO00o();
            }
            return this.OooO0Oo == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1446gy(CharSequence charSequence, int i, int i2, AbstractC1227aw<? super CharSequence, ? super Integer, C1795qs<Integer, Integer>> awVar) {
        C1907tw.OooO0o0(charSequence, "input");
        C1907tw.OooO0o0(awVar, "getNextMatch");
        this.OooO00o = charSequence;
        this.OooO0O0 = i;
        this.OooO0OO = i2;
        this.OooO0Oo = awVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1944ux
    public Iterator<C1479hx> iterator() {
        return new OooO00o();
    }
}
