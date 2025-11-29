package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import android.view.View.OnClickListener;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Notification;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

final class ViewClickObservable extends Observable<Object> {
    private final View view;

    static final class Listener extends MainThreadDisposable implements OnClickListener {
        private final Observer<? super Object> observer;
        private final View view;

        Listener(View view, Observer<? super Object> observer) {
            this.view = view;
            this.observer = observer;
        }

        public void onClick(View view) {
            if (isDisposed() == null) {
                this.observer.onNext(Notification.INSTANCE);
            }
        }

        protected void onDispose() {
            this.view.setOnClickListener(null);
        }
    }

    ViewClickObservable(View view) {
        this.view = view;
    }

    protected void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.checkMainThread(observer)) {
            Object listener = new Listener(this.view, observer);
            observer.onSubscribe(listener);
            this.view.setOnClickListener(listener);
        }
    }
}
