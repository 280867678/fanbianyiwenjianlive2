package rxc.internal.util;

import rxc.Notification;
import rxc.Observer;
import rxc.functions.Action1;

/* loaded from: classes6.dex */
public final class ActionNotificationObserver<T> implements Observer<T> {
    final Action1<Notification<? super T>> onNotification;

    public ActionNotificationObserver(Action1<Notification<? super T>> action1) {
        this.onNotification = action1;
    }

    @Override // rxc.Observer
    public void onNext(T t) {
        this.onNotification.call(Notification.createOnNext(t));
    }

    @Override // rxc.Observer
    public void onError(Throwable th) {
        this.onNotification.call(Notification.createOnError(th));
    }

    @Override // rxc.Observer
    public void onCompleted() {
        this.onNotification.call(Notification.createOnCompleted());
    }
}
