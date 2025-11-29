package kotlin.sequences;

import android.support.p014f.C0460a;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.C19147ag;
import kotlin.C19193bi;
import kotlin.Result;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.AbstractC19342e;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.C19397a;
import kotlin.coroutines.jvm.internal.C19405f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\t\u0010\u0018\u001a\u00020\u0019H\u0096\u0002J\u000e\u0010\u001a\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001bJ\r\u0010\u001c\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0016ø\u0001\u0000¢\u0006\u0002\u0010 J\u0019\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010#J\u001f\u0010$\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010&R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u0012\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, m10020e = {"Lkotlin/sequences/SequenceBuilderIterator;", C0460a.f1912er, "Lkotlin/sequences/SequenceScope;", "", "Lkotlin/coroutines/Continuation;", "", "()V", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "nextIterator", "nextStep", "getNextStep", "()Lkotlin/coroutines/Continuation;", "setNextStep", "(Lkotlin/coroutines/Continuation;)V", "nextValue", "Ljava/lang/Object;", TransferTable.f7661e, "", "Lkotlin/sequences/State;", "exceptionalState", "", "hasNext", "", "next", "()Ljava/lang/Object;", "nextNotReady", "resumeWith", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "yield", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "yieldAll", "iterator", "(Ljava/util/Iterator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.n */
/* loaded from: classes.dex */
final class C19711n<T> extends AbstractC19712o<T> implements Iterator<T>, AbstractC19336b<C19193bi>, AbstractC19550a {

    /* renamed from: a */
    private int f60274a;

    /* renamed from: b */
    private T f60275b;

    /* renamed from: c */
    private Iterator<? extends T> f60276c;
    @AbstractC21187e

    /* renamed from: d */
    private AbstractC19336b<? super C19193bi> f60277d;

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @AbstractC21187e
    /* renamed from: a */
    public final AbstractC19336b<C19193bi> m10227a() {
        return this.f60277d;
    }

    /* renamed from: a */
    public final void m10226a(@AbstractC21187e AbstractC19336b<? super C19193bi> bVar) {
        this.f60277d = bVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i = this.f60274a;
            if (i != 0) {
                if (i == 1) {
                    Iterator<? extends T> it2 = this.f60276c;
                    if (it2 == null) {
                        C19563ae.m10770a();
                    }
                    if (it2.hasNext()) {
                        this.f60274a = 2;
                        return true;
                    }
                    this.f60276c = null;
                } else if (i == 2 || i == 3) {
                    return true;
                } else {
                    if (i == 4) {
                        return false;
                    }
                    throw m10224c();
                }
            }
            this.f60274a = 5;
            AbstractC19336b<? super C19193bi> bVar = this.f60277d;
            if (bVar == null) {
                C19563ae.m10770a();
            }
            this.f60277d = null;
            C19193bi biVar = C19193bi.f59810a;
            Result.C19115a aVar = Result.Companion;
            bVar.resumeWith(Result.m73603constructorimpl(biVar));
        }
    }

    @Override // java.util.Iterator
    public T next() {
        int i = this.f60274a;
        if (i == 0 || i == 1) {
            return m10225b();
        }
        if (i == 2) {
            this.f60274a = 1;
            Iterator<? extends T> it2 = this.f60276c;
            if (it2 == null) {
                C19563ae.m10770a();
            }
            return it2.next();
        } else if (i == 3) {
            this.f60274a = 0;
            T t = this.f60275b;
            this.f60275b = null;
            return t;
        } else {
            throw m10224c();
        }
    }

    /* renamed from: b */
    private final T m10225b() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    /* renamed from: c */
    private final Throwable m10224c() {
        int i = this.f60274a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f60274a);
    }

    @Override // kotlin.sequences.AbstractC19712o
    @AbstractC21187e
    /* renamed from: a */
    public Object mo10222a(T t, @AbstractC21186d AbstractC19336b<? super C19193bi> bVar) {
        this.f60275b = t;
        this.f60274a = 3;
        m10226a(bVar);
        Object b = C19397a.m11384b();
        if (b == C19397a.m11384b()) {
            C19405f.m11359c(bVar);
        }
        return b;
    }

    @Override // kotlin.sequences.AbstractC19712o
    @AbstractC21187e
    /* renamed from: a */
    public Object mo10221a(@AbstractC21186d Iterator<? extends T> it2, @AbstractC21186d AbstractC19336b<? super C19193bi> bVar) {
        if (!it2.hasNext()) {
            return C19193bi.f59810a;
        }
        this.f60276c = it2;
        this.f60274a = 2;
        m10226a(bVar);
        Object b = C19397a.m11384b();
        if (b == C19397a.m11384b()) {
            C19405f.m11359c(bVar);
        }
        return b;
    }

    @Override // kotlin.coroutines.AbstractC19336b
    public void resumeWith(@AbstractC21186d Object obj) {
        C19147ag.m14498a(obj);
        this.f60274a = 4;
    }

    @Override // kotlin.coroutines.AbstractC19336b
    @AbstractC21186d
    public AbstractC19342e getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }
}
