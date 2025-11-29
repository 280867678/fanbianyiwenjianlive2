package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.TypeCastException;
import kotlin.jvm.internal.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Sequences.kt */
/* renamed from: lu  reason: default package */
/* loaded from: classes2.dex */
public final class lu<T> implements mu<T> {
    private final vt<T> a;
    private final wt<T, T> b;

    /* compiled from: Sequences.kt */
    /* renamed from: lu$a */
    /* loaded from: classes2.dex */
    public static final class a implements Iterator<T>, yt {
        private T a;
        private int b = -2;

        a() {
        }

        private final void a() {
            T t;
            if (this.b == -2) {
                t = (T) lu.this.a.invoke();
            } else {
                wt wtVar = lu.this.b;
                T t2 = this.a;
                if (t2 != null) {
                    t = (T) wtVar.invoke(t2);
                } else {
                    h.a();
                    throw null;
                }
            }
            this.a = t;
            this.b = this.a == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < 0) {
                a();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.b < 0) {
                a();
            }
            if (this.b != 0) {
                T t = this.a;
                if (t != null) {
                    this.b = -1;
                    return t;
                }
                throw new TypeCastException("null cannot be cast to non-null type T");
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public lu(vt<? extends T> vtVar, wt<? super T, ? extends T> wtVar) {
        h.b(vtVar, "getInitialValue");
        h.b(wtVar, "getNextValue");
        this.a = vtVar;
        this.b = wtVar;
    }

    @Override // defpackage.mu
    public Iterator<T> iterator() {
        return new a();
    }
}
