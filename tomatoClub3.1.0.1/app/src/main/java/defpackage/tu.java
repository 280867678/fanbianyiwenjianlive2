package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.h;

/* compiled from: Sequences.kt */
/* renamed from: tu  reason: default package */
/* loaded from: classes2.dex */
public final class tu<T, R> implements mu<R> {
    private final mu<T> a;
    private final wt<T, R> b;

    /* compiled from: Sequences.kt */
    /* renamed from: tu$a */
    /* loaded from: classes2.dex */
    public static final class a implements Iterator<R>, yt {
        private final Iterator<T> a;

        a() {
            this.a = tu.this.a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) tu.this.b.invoke(this.a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tu(mu<? extends T> muVar, wt<? super T, ? extends R> wtVar) {
        h.b(muVar, "sequence");
        h.b(wtVar, "transformer");
        this.a = muVar;
        this.b = wtVar;
    }

    @Override // defpackage.mu
    public Iterator<R> iterator() {
        return new a();
    }
}
