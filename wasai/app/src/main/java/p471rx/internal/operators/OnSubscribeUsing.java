package p471rx.internal.operators;

import java.util.concurrent.atomic.AtomicBoolean;
import p471rx.Observable;
import p471rx.Subscriber;
import p471rx.Subscription;
import p471rx.exceptions.Exceptions;
import p471rx.functions.Action0;
import p471rx.functions.Action1;
import p471rx.functions.Func0;
import p471rx.functions.Func1;
import p471rx.observers.Subscribers;

/* renamed from: rx.internal.operators.OnSubscribeUsing */
/* loaded from: classes2.dex */
public final class OnSubscribeUsing<T, Resource> implements Observable.OnSubscribe<T> {
    private final Action1<? super Resource> dispose;
    private final boolean disposeEagerly;
    private final Func1<? super Resource, ? extends Observable<? extends T>> observableFactory;
    private final Func0<Resource> resourceFactory;

    @Override // p471rx.functions.Action1
    public /* bridge */ /* synthetic */ void call(Object obj) {
        call((Subscriber) ((Subscriber) obj));
    }

    public OnSubscribeUsing(Func0<Resource> func0, Func1<? super Resource, ? extends Observable<? extends T>> func1, Action1<? super Resource> action1, boolean z) {
        this.resourceFactory = func0;
        this.observableFactory = func1;
        this.dispose = action1;
        this.disposeEagerly = z;
    }

    public void call(Subscriber<? super T> subscriber) {
        Observable<T> observable;
        try {
            Resource call = this.resourceFactory.call();
            DisposeAction disposeAction = new DisposeAction(this.dispose, call);
            subscriber.add(disposeAction);
            Observable observable2 = (Observable) this.observableFactory.call(call);
            if (this.disposeEagerly) {
                observable = observable2.doOnTerminate(disposeAction);
            } else {
                observable = observable2.doAfterTerminate(disposeAction);
            }
            observable.unsafeSubscribe(Subscribers.wrap(subscriber));
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, subscriber);
        }
    }

    private Throwable dispose(Action0 action0) {
        try {
            action0.call();
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.internal.operators.OnSubscribeUsing$DisposeAction */
    /* loaded from: classes2.dex */
    public static final class DisposeAction<Resource> extends AtomicBoolean implements Subscription, Action0 {
        private static final long serialVersionUID = 4262875056400218316L;
        private Action1<? super Resource> dispose;
        private Resource resource;

        DisposeAction(Action1<? super Resource> action1, Resource resource) {
            this.dispose = action1;
            this.resource = resource;
            lazySet(false);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [Resource, rx.functions.Action1<? super Resource>] */
        /* JADX WARN: Unknown variable types count: 1 */
        @Override // p471rx.functions.Action0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void call() {
            /*
                r3 = this;
                r0 = 0
                r1 = 1
                boolean r0 = r3.compareAndSet(r0, r1)
                if (r0 == 0) goto L_0x001b
                r0 = 0
                rx.functions.Action1<? super Resource> r1 = r3.dispose     // Catch: all -> 0x0015
                Resource r2 = r3.resource     // Catch: all -> 0x0015
                r1.call(r2)     // Catch: all -> 0x0015
                r3.resource = r0
                r3.dispose = r0
                goto L_0x001b
            L_0x0015:
                r1 = move-exception
                r3.resource = r0
                r3.dispose = r0
                throw r1
            L_0x001b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p471rx.internal.operators.OnSubscribeUsing.DisposeAction.call():void");
        }

        @Override // p471rx.Subscription
        public boolean isUnsubscribed() {
            return get();
        }

        @Override // p471rx.Subscription
        public void unsubscribe() {
            call();
        }
    }
}
