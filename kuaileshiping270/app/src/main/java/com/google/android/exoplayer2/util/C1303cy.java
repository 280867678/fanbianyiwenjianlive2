package com.google.android.exoplayer2.util;

import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.cy */
/* loaded from: classes5.dex */
public final class C1303cy<T, R> implements AbstractC1944ux<R> {
    public final AbstractC1944ux<T> OooO00o;
    public final AbstractC2015wv<T, R> OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.cy$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements Iterator<R> {
        public final Iterator<T> OooO0Oo;

        public OooO00o() {
            this.OooO0Oo = C1303cy.this.OooO00o.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooO0Oo.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) C1303cy.this.OooO0O0.invoke(this.OooO0Oo.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1303cy(AbstractC1944ux<? extends T> uxVar, AbstractC2015wv<? super T, ? extends R> wvVar) {
        C1907tw.OooO0o0(uxVar, "sequence");
        C1907tw.OooO0o0(wvVar, "transformer");
        this.OooO00o = uxVar;
        this.OooO0O0 = wvVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1944ux
    public Iterator<R> iterator() {
        return new OooO00o();
    }
}
