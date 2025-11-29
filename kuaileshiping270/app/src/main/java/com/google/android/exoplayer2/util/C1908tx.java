package com.google.android.exoplayer2.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.exoplayer2.util.tx */
/* loaded from: classes5.dex */
public final class C1908tx<T> implements AbstractC1944ux<T> {
    public final AbstractC1618lv<T> OooO00o;
    public final AbstractC2015wv<T, T> OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.tx$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements Iterator<T> {
        public T OooO0Oo;
        public int OooO0o0 = -2;

        public OooO00o() {
        }

        public final void OooO00o() {
            T t;
            if (this.OooO0o0 == -2) {
                t = (T) C1908tx.this.OooO00o.invoke();
            } else {
                AbstractC2015wv wvVar = C1908tx.this.OooO0O0;
                T t2 = this.OooO0Oo;
                C1907tw.OooO0OO(t2);
                t = (T) wvVar.invoke(t2);
            }
            this.OooO0Oo = t;
            this.OooO0o0 = t == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.OooO0o0 < 0) {
                OooO00o();
            }
            return this.OooO0o0 == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.OooO0o0 < 0) {
                OooO00o();
            }
            if (this.OooO0o0 != 0) {
                T t = this.OooO0Oo;
                if (t != null) {
                    this.OooO0o0 = -1;
                    return t;
                }
                throw new NullPointerException("null cannot be cast to non-null type T");
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1908tx(AbstractC1618lv<? extends T> lvVar, AbstractC2015wv<? super T, ? extends T> wvVar) {
        C1907tw.OooO0o0(lvVar, "getInitialValue");
        C1907tw.OooO0o0(wvVar, "getNextValue");
        this.OooO00o = lvVar;
        this.OooO0O0 = wvVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1944ux
    public Iterator<T> iterator() {
        return new OooO00o();
    }
}
