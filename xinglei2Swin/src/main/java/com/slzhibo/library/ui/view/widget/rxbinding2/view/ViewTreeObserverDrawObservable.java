package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import android.view.ViewTreeObserver.OnDrawListener;
import androidx.annotation.RequiresApi;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Notification;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

@RequiresApi(16)
final class ViewTreeObserverDrawObservable extends Observable<Object> {
    private final View view;

    static final class Listener extends MainThreadDisposable implements OnDrawListener {
        private final Observer<? super Object> observer;
        private final View view;

        Listener(View view, Observer<? super Object> observer) {
            this.view = view;
            this.observer = observer;
        }

        public void onDraw() {
            if (!isDisposed()) {
                this.observer.onNext(Notification.INSTANCE);
            }
        }

        protected void onDispose() {
            this.view.getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    ViewTreeObserverDrawObservable(View view) {
        this.view = view;
    }

    protected void subscribeActual(Observer<? super Object> observer) {
        if (Preconditions.checkMainThread(observer)) {
            Object listener = new Listener(this.view, observer);
            observer.onSubscribe(listener);
            this.view.getViewTreeObserver().addOnDrawListener(listener);
        }
    }
}
