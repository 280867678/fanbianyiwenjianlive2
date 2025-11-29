package rxc.internal.operators;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import rxc.Completable;
import rxc.CompletableSubscriber;
import rxc.Subscription;
import rxc.subscriptions.CompositeSubscription;

/* loaded from: classes6.dex */
public final class CompletableOnSubscribeMergeDelayErrorArray implements Completable.OnSubscribe {
    final Completable[] sources;

    public CompletableOnSubscribeMergeDelayErrorArray(Completable[] completableArr) {
        this.sources = completableArr;
    }

    public void call(final CompletableSubscriber completableSubscriber) {
        Completable[] completableArr;
        final CompositeSubscription compositeSubscription = new CompositeSubscription();
        final AtomicInteger atomicInteger = new AtomicInteger(this.sources.length + 1);
        final ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        completableSubscriber.onSubscribe(compositeSubscription);
        for (Completable completable : this.sources) {
            if (!compositeSubscription.isUnsubscribed()) {
                if (completable == null) {
                    concurrentLinkedQueue.offer(new NullPointerException(CryptoBox.decrypt("9940403353038CE4B4F6B2265B1C0FA0EF4F9ABF9F20C50F06714032F246BB82")));
                    atomicInteger.decrementAndGet();
                } else {
                    completable.unsafeSubscribe(new CompletableSubscriber() { // from class: rxc.internal.operators.CompletableOnSubscribeMergeDelayErrorArray.1
                        @Override // rxc.CompletableSubscriber
                        public void onSubscribe(Subscription subscription) {
                            compositeSubscription.add(subscription);
                        }

                        @Override // rxc.CompletableSubscriber
                        public void onError(Throwable th) {
                            concurrentLinkedQueue.offer(th);
                            tryTerminate();
                        }

                        @Override // rxc.CompletableSubscriber
                        public void onCompleted() {
                            tryTerminate();
                        }

                        void tryTerminate() {
                            if (atomicInteger.decrementAndGet() != 0) {
                                return;
                            }
                            if (concurrentLinkedQueue.isEmpty()) {
                                completableSubscriber.onCompleted();
                            } else {
                                completableSubscriber.onError(CompletableOnSubscribeMerge.collectErrors(concurrentLinkedQueue));
                            }
                        }
                    });
                }
            } else {
                return;
            }
        }
        if (atomicInteger.decrementAndGet() != 0) {
            return;
        }
        if (concurrentLinkedQueue.isEmpty()) {
            completableSubscriber.onCompleted();
        } else {
            completableSubscriber.onError(CompletableOnSubscribeMerge.collectErrors(concurrentLinkedQueue));
        }
    }
}
