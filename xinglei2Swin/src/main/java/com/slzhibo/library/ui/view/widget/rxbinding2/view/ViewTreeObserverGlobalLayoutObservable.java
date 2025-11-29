package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Notification;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

final class ViewTreeObserverGlobalLayoutObservable extends Observable<Object> {
    private final View view;

    static final class Listener extends MainThreadDisposable implements OnGlobalLayoutListener {
        private final Observer<? super Object> observer;
        private final View view;

        Listener(View view, Observer<? super Object> observer) {
            this.view = view;
            this.observer = observer;
        }

        public void onGlobalLayout() {
            if (!isDisposed()) {
                this.observer.onNext(Notification.INSTANCE);
            }
        }

        protected void onDispose() {
            this.view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    ViewTreeObserverGlobalLayoutObservable(View view) {
        this.view = view;
    }

    protected void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.checkMainThread(observer)) {
            Object listener = new Listener(this.view, observer);
            observer.onSubscribe(listener);
            this.view.getViewTreeObserver().addOnGlobalLayoutListener(listener);
        }
    }
}
