package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007¢\u0006\u0002\u0010\bJ\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m10020e = {"Lkotlin/sequences/GeneratorSequence;", C0460a.f1912er, "", "Lkotlin/sequences/Sequence;", "getInitialValue", "Lkotlin/Function0;", "getNextValue", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "iterator", "", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.j */
/* loaded from: classes.dex */
public final class C19704j<T> implements AbstractC19710m<T> {

    /* renamed from: a */
    private final AbstractC19517a<T> f60259a;

    /* renamed from: b */
    private final AbstractC19518b<T, T> f60260b;

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000#\n\u0000\n\u0002\u0010(\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\t\u0010\u0010\u001a\u00020\u0011H\u0096\u0002J\u000e\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0007\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013"}, m10020e = {"kotlin/sequences/GeneratorSequence$iterator$1", "", "nextItem", "getNextItem", "()Ljava/lang/Object;", "setNextItem", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "nextState", "", "getNextState", "()I", "setNextState", "(I)V", "calcNext", "", "hasNext", "", "next", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.j$a */
    /* loaded from: classes.dex */
    public static final class C19705a implements Iterator<T>, AbstractC19550a {
        @AbstractC21187e

        /* renamed from: b */
        private T f60262b;

        /* renamed from: c */
        private int f60263c = -2;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19705a() {
        }

        @AbstractC21187e
        /* renamed from: a */
        public final T m10242a() {
            return this.f60262b;
        }

        /* renamed from: a */
        public final void m10240a(@AbstractC21187e T t) {
            this.f60262b = t;
        }

        /* renamed from: a */
        public final void m10241a(int i) {
            this.f60263c = i;
        }

        /* renamed from: b */
        public final int m10239b() {
            return this.f60263c;
        }

        /* renamed from: c */
        private final void m10238c() {
            T t;
            if (this.f60263c == -2) {
                t = (T) C19704j.this.f60259a.invoke();
            } else {
                AbstractC19518b bVar = C19704j.this.f60260b;
                T t2 = this.f60262b;
                if (t2 == null) {
                    C19563ae.m10770a();
                }
                t = (T) bVar.invoke(t2);
            }
            this.f60262b = t;
            this.f60263c = this.f60262b == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        @AbstractC21186d
        public T next() {
            if (this.f60263c < 0) {
                m10238c();
            }
            if (this.f60263c != 0) {
                T t = this.f60262b;
                if (t != null) {
                    this.f60263c = -1;
                    return t;
                }
                throw new TypeCastException("null cannot be cast to non-null type T");
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f60263c < 0) {
                m10238c();
            }
            return this.f60263c == 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19704j(@AbstractC21186d AbstractC19517a<? extends T> getInitialValue, @AbstractC21186d AbstractC19518b<? super T, ? extends T> getNextValue) {
        C19563ae.m10736f(getInitialValue, "getInitialValue");
        C19563ae.m10736f(getNextValue, "getNextValue");
        this.f60259a = getInitialValue;
        this.f60260b = getNextValue;
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<T> mo9448a() {
        return new C19705a();
    }
}
