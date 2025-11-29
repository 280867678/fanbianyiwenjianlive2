package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;

/* loaded from: classes2.dex */
public final class SingleInternalHelper {

    /* loaded from: classes2.dex */
    enum NoSuchElementCallable implements Callable<NoSuchElementException> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public NoSuchElementException call() throws Exception {
            return new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum ToFlowable implements Function<SingleSource, Publisher> {
        INSTANCE;

        /* renamed from: a */
        public Publisher apply(SingleSource singleSource) {
            return new SingleToFlowable(singleSource);
        }
    }

    /* loaded from: classes2.dex */
    static final class ToFlowableIterable<T> implements Iterable<Flowable<T>> {

        /* renamed from: a */
        public final Iterable<? extends SingleSource<? extends T>> f39507a;

        @Override // java.lang.Iterable
        public Iterator<Flowable<T>> iterator() {
            return new ToFlowableIterator(this.f39507a.iterator());
        }
    }

    /* loaded from: classes2.dex */
    static final class ToFlowableIterator<T> implements Iterator<Flowable<T>> {

        /* renamed from: a */
        public final Iterator<? extends SingleSource<? extends T>> f39508a;

        public ToFlowableIterator(Iterator<? extends SingleSource<? extends T>> it) {
            this.f39508a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f39508a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public Flowable<T> next() {
            return new SingleToFlowable(this.f39508a.next());
        }
    }

    /* loaded from: classes2.dex */
    enum ToObservable implements Function<SingleSource, Observable> {
        INSTANCE;

        /* renamed from: a */
        public Observable apply(SingleSource singleSource) {
            return new SingleToObservable(singleSource);
        }
    }

    public SingleInternalHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T> Function<SingleSource<? extends T>, Publisher<? extends T>> m4833a() {
        return ToFlowable.INSTANCE;
    }
}
