package rxc.internal.operators;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import rxc.Completable;
import rxc.CompletableSubscriber;
import rxc.Subscription;
import rxc.subscriptions.SerialSubscription;
import rxc.subscriptions.Subscriptions;

/* loaded from: classes6.dex */
public final class CompletableOnSubscribeConcatIterable implements Completable.OnSubscribe {
    final Iterable<? extends Completable> sources;

    public CompletableOnSubscribeConcatIterable(Iterable<? extends Completable> iterable) {
        this.sources = iterable;
    }

    public void call(CompletableSubscriber completableSubscriber) {
        try {
            Iterator<? extends Completable> it2 = this.sources.iterator();
            if (it2 == null) {
                completableSubscriber.onSubscribe(Subscriptions.unsubscribed());
                completableSubscriber.onError(new NullPointerException(CryptoBox.decrypt("311526F589A2640AA4CCDEE66ACCA1FDE0A7CBC06081B2F9AC8373DAE3036FA5")));
                return;
            }
            ConcatInnerSubscriber concatInnerSubscriber = new ConcatInnerSubscriber(completableSubscriber, it2);
            completableSubscriber.onSubscribe(concatInnerSubscriber.f67595sd);
            concatInnerSubscriber.next();
        } catch (Throwable th) {
            completableSubscriber.onSubscribe(Subscriptions.unsubscribed());
            completableSubscriber.onError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class ConcatInnerSubscriber extends AtomicInteger implements CompletableSubscriber {
        private static final long serialVersionUID = -7965400327305809232L;
        final CompletableSubscriber actual;

        /* renamed from: sd */
        final SerialSubscription f67595sd = new SerialSubscription();
        final Iterator<? extends Completable> sources;

        public ConcatInnerSubscriber(CompletableSubscriber completableSubscriber, Iterator<? extends Completable> it2) {
            this.actual = completableSubscriber;
            this.sources = it2;
        }

        @Override // rxc.CompletableSubscriber
        public void onSubscribe(Subscription subscription) {
            this.f67595sd.set(subscription);
        }

        @Override // rxc.CompletableSubscriber
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // rxc.CompletableSubscriber
        public void onCompleted() {
            next();
        }

        void next() {
            if (!this.f67595sd.isUnsubscribed() && getAndIncrement() == 0) {
                Iterator<? extends Completable> it2 = this.sources;
                while (!this.f67595sd.isUnsubscribed()) {
                    try {
                        if (!it2.hasNext()) {
                            this.actual.onCompleted();
                            return;
                        }
                        try {
                            Completable next = it2.next();
                            if (next == null) {
                                this.actual.onError(new NullPointerException(CryptoBox.decrypt("C743CE2D506B19132D5A9CBBAEB9F48521D4364883AB72975F8BA86C8804011371A0DBCE1038A50B")));
                                return;
                            }
                            next.unsafeSubscribe(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th) {
                            this.actual.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        this.actual.onError(th2);
                        return;
                    }
                }
            }
        }
    }
}
