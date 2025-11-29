package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import android.view.View.OnLongClickListener;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Notification;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import java.util.concurrent.Callable;

final class ViewLongClickObservable extends Observable<Object> {
    private final Callable<Boolean> handled;
    private final View view;

    static final class Listener extends MainThreadDisposable implements OnLongClickListener {
        private final Callable<Boolean> handled;
        private final Observer<? super Object> observer;
        private final View view;

        Listener(View view, Callable<Boolean> callable, Observer<? super Object> observer) {
            this.view = view;
            this.observer = observer;
            this.handled = callable;
        }

        public boolean onLongClick(View view) {
            if (isDisposed() == null) {
                try {
                    if (((Boolean) this.handled.call()).booleanValue() != null) {
                        this.observer.onNext(Notification.INSTANCE);
                        return true;
                    }
                } catch (View view2) {
                    this.observer.onError(view2);
                    dispose();
                }
            }
            return null;
        }

        protected void onDispose() {
            this.view.setOnLongClickListener(null);
        }
    }

    ViewLongClickObservable(View view, Callable<Boolean> callable) {
        this.view = view;
        this.handled = callable;
    }

    protected void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.checkMainThread(observer)) {
            Object listener = new Listener(this.view, this.handled, observer);
            observer.onSubscribe(listener);
            this.view.setOnLongClickListener(listener);
        }
    }
}
