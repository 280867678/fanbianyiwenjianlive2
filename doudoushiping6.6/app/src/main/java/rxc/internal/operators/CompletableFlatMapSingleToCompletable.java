package rxc.internal.operators;

import rxc.Completable;
import rxc.CompletableSubscriber;
import rxc.Single;
import rxc.SingleSubscriber;
import rxc.Subscription;
import rxc.exceptions.Exceptions;
import rxc.functions.Func1;

/* loaded from: classes6.dex */
public final class CompletableFlatMapSingleToCompletable<T> implements Completable.OnSubscribe {
    final Func1<? super T, ? extends Completable> mapper;
    final Single<T> source;

    public CompletableFlatMapSingleToCompletable(Single<T> single, Func1<? super T, ? extends Completable> func1) {
        this.source = single;
        this.mapper = func1;
    }

    public void call(CompletableSubscriber completableSubscriber) {
        SourceSubscriber sourceSubscriber = new SourceSubscriber(completableSubscriber, this.mapper);
        completableSubscriber.onSubscribe(sourceSubscriber);
        this.source.subscribe(sourceSubscriber);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class SourceSubscriber<T> extends SingleSubscriber<T> implements CompletableSubscriber {
        final CompletableSubscriber actual;
        final Func1<? super T, ? extends Completable> mapper;

        public SourceSubscriber(CompletableSubscriber completableSubscriber, Func1<? super T, ? extends Completable> func1) {
            this.actual = completableSubscriber;
            this.mapper = func1;
        }

        @Override // rxc.SingleSubscriber
        public void onSuccess(T t) {
            try {
                Completable call = this.mapper.call(t);
                if (call == null) {
                    onError(new NullPointerException(CryptoBox.decrypt("3843E37C16BBC210E8AA25BE33ED7A56714CF0CE9C879737AEF7B3D055A9DA62B74081FF5504A312")));
                } else {
                    call.subscribe(this);
                }
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                onError(th);
            }
        }

        @Override // rxc.SingleSubscriber
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // rxc.CompletableSubscriber
        public void onCompleted() {
            this.actual.onCompleted();
        }

        @Override // rxc.CompletableSubscriber
        public void onSubscribe(Subscription subscription) {
            add(subscription);
        }
    }
}
