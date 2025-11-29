package rxc.internal.operators;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rxc.Observable;
import rxc.Observer;
import rxc.Subscriber;
import rxc.functions.Func1;
import rxc.observers.SerializedObserver;
import rxc.observers.SerializedSubscriber;
import rxc.subjects.UnicastSubject;
import rxc.subscriptions.CompositeSubscription;

/* loaded from: classes6.dex */
public final class OperatorWindowWithStartEndObservable<T, U, V> implements Observable.Operator<Observable<T>, T> {
    final Func1<? super U, ? extends Observable<? extends V>> windowClosingSelector;
    final Observable<? extends U> windowOpenings;

    @Override // rxc.functions.Func1
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        return call((Subscriber) ((Subscriber) obj));
    }

    public OperatorWindowWithStartEndObservable(Observable<? extends U> observable, Func1<? super U, ? extends Observable<? extends V>> func1) {
        this.windowOpenings = observable;
        this.windowClosingSelector = func1;
    }

    public Subscriber<? super T> call(Subscriber<? super Observable<T>> subscriber) {
        CompositeSubscription compositeSubscription = new CompositeSubscription();
        subscriber.add(compositeSubscription);
        final SourceSubscriber sourceSubscriber = new SourceSubscriber(subscriber, compositeSubscription);
        Subscriber<U> subscriber2 = new Subscriber<U>() { // from class: rxc.internal.operators.OperatorWindowWithStartEndObservable.1
            @Override // rxc.Subscriber
            public void onStart() {
                request(Long.MAX_VALUE);
            }

            @Override // rxc.Observer
            public void onNext(U u) {
                sourceSubscriber.beginWindow(u);
            }

            @Override // rxc.Observer
            public void onError(Throwable th) {
                sourceSubscriber.onError(th);
            }

            @Override // rxc.Observer
            public void onCompleted() {
                sourceSubscriber.onCompleted();
            }
        };
        compositeSubscription.add(sourceSubscriber);
        compositeSubscription.add(subscriber2);
        this.windowOpenings.unsafeSubscribe(subscriber2);
        return sourceSubscriber;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class SerializedSubject<T> {
        final Observer<T> consumer;
        final Observable<T> producer;

        public SerializedSubject(Observer<T> observer, Observable<T> observable) {
            this.consumer = new SerializedObserver(observer);
            this.producer = observable;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class SourceSubscriber extends Subscriber<T> {
        final Subscriber<? super Observable<T>> child;
        final CompositeSubscription composite;
        boolean done;
        final Object guard = new Object();
        final List<SerializedSubject<T>> chunks = new LinkedList();

        public SourceSubscriber(Subscriber<? super Observable<T>> subscriber, CompositeSubscription compositeSubscription) {
            this.child = new SerializedSubscriber(subscriber);
            this.composite = compositeSubscription;
        }

        @Override // rxc.Subscriber
        public void onStart() {
            request(Long.MAX_VALUE);
        }

        @Override // rxc.Observer
        public void onNext(T t) {
            synchronized (this.guard) {
                if (!this.done) {
                    for (SerializedSubject serializedSubject : new ArrayList(this.chunks)) {
                        serializedSubject.consumer.onNext(t);
                    }
                }
            }
        }

        @Override // rxc.Observer
        public void onError(Throwable th) {
            try {
                synchronized (this.guard) {
                    if (!this.done) {
                        this.done = true;
                        ArrayList<SerializedSubject> arrayList = new ArrayList(this.chunks);
                        this.chunks.clear();
                        for (SerializedSubject serializedSubject : arrayList) {
                            serializedSubject.consumer.onError(th);
                        }
                        this.child.onError(th);
                    }
                }
            } finally {
                this.composite.unsubscribe();
            }
        }

        @Override // rxc.Observer
        public void onCompleted() {
            try {
                synchronized (this.guard) {
                    if (!this.done) {
                        this.done = true;
                        ArrayList<SerializedSubject> arrayList = new ArrayList(this.chunks);
                        this.chunks.clear();
                        for (SerializedSubject serializedSubject : arrayList) {
                            serializedSubject.consumer.onCompleted();
                        }
                        this.child.onCompleted();
                    }
                }
            } finally {
                this.composite.unsubscribe();
            }
        }

        void beginWindow(U u) {
            final SerializedSubject<T> createSerializedSubject = createSerializedSubject();
            synchronized (this.guard) {
                if (!this.done) {
                    this.chunks.add(createSerializedSubject);
                    this.child.onNext(createSerializedSubject.producer);
                    try {
                        Observable<? extends V> call = OperatorWindowWithStartEndObservable.this.windowClosingSelector.call(u);
                        Subscriber<V> subscriber = new Subscriber<V>() { // from class: rxc.internal.operators.OperatorWindowWithStartEndObservable.SourceSubscriber.1
                            boolean once = true;

                            @Override // rxc.Observer
                            public void onNext(V v) {
                                onCompleted();
                            }

                            @Override // rxc.Observer
                            public void onError(Throwable th) {
                                SourceSubscriber.this.onError(th);
                            }

                            @Override // rxc.Observer
                            public void onCompleted() {
                                if (this.once) {
                                    this.once = false;
                                    SourceSubscriber.this.endWindow(createSerializedSubject);
                                    SourceSubscriber.this.composite.remove(this);
                                }
                            }
                        };
                        this.composite.add(subscriber);
                        call.unsafeSubscribe(subscriber);
                    } catch (Throwable th) {
                        onError(th);
                    }
                }
            }
        }

        void endWindow(SerializedSubject<T> serializedSubject) {
            boolean z;
            synchronized (this.guard) {
                if (!this.done) {
                    Iterator<SerializedSubject<T>> it2 = this.chunks.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (it2.next() == serializedSubject) {
                                z = true;
                                it2.remove();
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (z) {
                        serializedSubject.consumer.onCompleted();
                    }
                }
            }
        }

        SerializedSubject<T> createSerializedSubject() {
            UnicastSubject create = UnicastSubject.create();
            return new SerializedSubject<>(create, create);
        }
    }
}
