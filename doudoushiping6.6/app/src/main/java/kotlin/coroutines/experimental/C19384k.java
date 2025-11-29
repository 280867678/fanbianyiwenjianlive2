package kotlin.coroutines.experimental;

import android.support.p014f.C0460a;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.coroutines.experimental.jvm.internal.C19383a;
import kotlin.coroutines.experimental.p497a.C19348a;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\t\u0010\u0018\u001a\u00020\u0019H\u0096\u0002J\u000e\u0010\u001a\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001bJ\r\u0010\u001c\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0017H\u0016J\u0019\u0010\"\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010#J\u001f\u0010$\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010&R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u0012\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\t¨\u0006'"}, m10020e = {"Lkotlin/coroutines/experimental/SequenceBuilderIterator;", C0460a.f1912er, "Lkotlin/coroutines/experimental/SequenceBuilder;", "", "Lkotlin/coroutines/experimental/Continuation;", "", "()V", "context", "Lkotlin/coroutines/experimental/CoroutineContext;", "getContext", "()Lkotlin/coroutines/experimental/CoroutineContext;", "nextIterator", "nextStep", "getNextStep", "()Lkotlin/coroutines/experimental/Continuation;", "setNextStep", "(Lkotlin/coroutines/experimental/Continuation;)V", "nextValue", "Ljava/lang/Object;", TransferTable.f7661e, "", "Lkotlin/coroutines/experimental/State;", "exceptionalState", "", "hasNext", "", "next", "()Ljava/lang/Object;", "nextNotReady", "resume", "value", "(Lkotlin/Unit;)V", "resumeWithException", "exception", "yield", "(Ljava/lang/Object;Lkotlin/coroutines/experimental/Continuation;)Ljava/lang/Object;", "yieldAll", "iterator", "(Ljava/util/Iterator;Lkotlin/coroutines/experimental/Continuation;)Ljava/lang/Object;", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.k */
/* loaded from: classes.dex */
final class C19384k<T> extends AbstractC19382j<T> implements Iterator<T>, AbstractC19367c<C19193bi>, AbstractC19550a {

    /* renamed from: a */
    private int f59942a;

    /* renamed from: b */
    private T f59943b;

    /* renamed from: c */
    private Iterator<? extends T> f59944c;
    @AbstractC21187e

    /* renamed from: d */
    private AbstractC19367c<? super C19193bi> f59945d;

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @AbstractC21187e
    /* renamed from: a */
    public final AbstractC19367c<C19193bi> m11402a() {
        return this.f59945d;
    }

    /* renamed from: a */
    public final void m11398a(@AbstractC21187e AbstractC19367c<? super C19193bi> cVar) {
        this.f59945d = cVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i = this.f59942a;
            if (i != 0) {
                if (i == 1) {
                    Iterator<? extends T> it2 = this.f59944c;
                    if (it2 == null) {
                        C19563ae.m10770a();
                    }
                    if (it2.hasNext()) {
                        this.f59942a = 2;
                        return true;
                    }
                    this.f59944c = null;
                } else if (i == 2 || i == 3) {
                    return true;
                } else {
                    if (i == 4) {
                        return false;
                    }
                    throw m11396c();
                }
            }
            this.f59942a = 5;
            AbstractC19367c<? super C19193bi> cVar = this.f59945d;
            if (cVar == null) {
                C19563ae.m10770a();
            }
            this.f59945d = null;
            cVar.resume(C19193bi.f59810a);
        }
    }

    @Override // java.util.Iterator
    public T next() {
        int i = this.f59942a;
        if (i == 0 || i == 1) {
            return m11397b();
        }
        if (i == 2) {
            this.f59942a = 1;
            Iterator<? extends T> it2 = this.f59944c;
            if (it2 == null) {
                C19563ae.m10770a();
            }
            return it2.next();
        } else if (i == 3) {
            this.f59942a = 0;
            T t = this.f59943b;
            this.f59943b = null;
            return t;
        } else {
            throw m11396c();
        }
    }

    /* renamed from: b */
    private final T m11397b() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    /* renamed from: c */
    private final Throwable m11396c() {
        int i = this.f59942a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f59942a);
    }

    @Override // kotlin.coroutines.experimental.AbstractC19382j
    @AbstractC21187e
    /* renamed from: a */
    public Object mo11401a(T t, @AbstractC21186d AbstractC19367c<? super C19193bi> cVar) {
        this.f59943b = t;
        this.f59942a = 3;
        m11398a(C19383a.m11404a(cVar));
        return C19348a.m11471b();
    }

    @Override // kotlin.coroutines.experimental.AbstractC19382j
    @AbstractC21187e
    /* renamed from: a */
    public Object mo11400a(@AbstractC21186d Iterator<? extends T> it2, @AbstractC21186d AbstractC19367c<? super C19193bi> cVar) {
        if (!it2.hasNext()) {
            return C19193bi.f59810a;
        }
        this.f59944c = it2;
        this.f59942a = 2;
        m11398a(C19383a.m11404a(cVar));
        return C19348a.m11471b();
    }

    /* renamed from: a */
    public void resume(@AbstractC21186d C19193bi value) {
        C19563ae.m10736f(value, "value");
        this.f59942a = 4;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    public void resumeWithException(@AbstractC21186d Throwable exception) {
        C19563ae.m10736f(exception, "exception");
        throw exception;
    }

    @Override // kotlin.coroutines.experimental.AbstractC19367c
    @AbstractC21186d
    public AbstractC19371e getContext() {
        return C19377g.f59934a;
    }
}
