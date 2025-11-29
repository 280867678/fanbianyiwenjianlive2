package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17774h;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20359b;

/* loaded from: classes.dex */
public final class SingleInternalHelper {
    private SingleInternalHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum NoSuchElementCallable implements Callable<NoSuchElementException> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public NoSuchElementException call() throws Exception {
            return new NoSuchElementException();
        }
    }

    /* renamed from: a */
    public static <T> Callable<NoSuchElementException> m16673a() {
        return NoSuchElementCallable.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum ToFlowable implements AbstractC17774h<AbstractC17761ao, AbstractC20359b> {
        INSTANCE;

        public AbstractC20359b apply(AbstractC17761ao aoVar) {
            return new SingleToFlowable(aoVar);
        }
    }

    /* renamed from: b */
    public static <T> AbstractC17774h<AbstractC17761ao<? extends T>, AbstractC20359b<? extends T>> m16671b() {
        return ToFlowable.INSTANCE;
    }

    /* renamed from: io.reactivex.internal.operators.single.SingleInternalHelper$b */
    /* loaded from: classes.dex */
    static final class C18429b<T> implements Iterator<AbstractC18536j<T>> {

        /* renamed from: a */
        private final Iterator<? extends AbstractC17761ao<? extends T>> f58668a;

        C18429b(Iterator<? extends AbstractC17761ao<? extends T>> it2) {
            this.f58668a = it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f58668a.hasNext();
        }

        /* renamed from: a */
        public AbstractC18536j<T> next() {
            return new SingleToFlowable(this.f58668a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: io.reactivex.internal.operators.single.SingleInternalHelper$a */
    /* loaded from: classes.dex */
    static final class C18428a<T> implements Iterable<AbstractC18536j<T>> {

        /* renamed from: a */
        private final Iterable<? extends AbstractC17761ao<? extends T>> f58667a;

        C18428a(Iterable<? extends AbstractC17761ao<? extends T>> iterable) {
            this.f58667a = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<AbstractC18536j<T>> iterator() {
            return new C18429b(this.f58667a.iterator());
        }
    }

    /* renamed from: a */
    public static <T> Iterable<? extends AbstractC18536j<T>> m16672a(Iterable<? extends AbstractC17761ao<? extends T>> iterable) {
        return new C18428a(iterable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum ToObservable implements AbstractC17774h<AbstractC17761ao, AbstractC18590z> {
        INSTANCE;

        public AbstractC18590z apply(AbstractC17761ao aoVar) {
            return new SingleToObservable(aoVar);
        }
    }

    /* renamed from: c */
    public static <T> AbstractC17774h<AbstractC17761ao<? extends T>, AbstractC18590z<? extends T>> m16670c() {
        return ToObservable.INSTANCE;
    }
}
