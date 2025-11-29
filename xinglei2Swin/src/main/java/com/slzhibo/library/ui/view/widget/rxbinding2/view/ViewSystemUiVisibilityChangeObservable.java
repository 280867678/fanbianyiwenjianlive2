package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import android.view.View.OnSystemUiVisibilityChangeListener;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

final class ViewSystemUiVisibilityChangeObservable extends Observable<Integer> {
    private final View view;

    static final class Listener extends MainThreadDisposable implements OnSystemUiVisibilityChangeListener {
        private final Observer<? super Integer> observer;
        private final View view;

        Listener(View view, Observer<? super Integer> observer) {
            this.view = view;
            this.observer = observer;
        }

        public void onSystemUiVisibilityChange(int i) {
            if (!isDisposed()) {
                this.observer.onNext(Integer.valueOf(i));
            }
        }

        protected void onDispose() {
            this.view.setOnSystemUiVisibilityChangeListener(null);
        }
    }

    ViewSystemUiVisibilityChangeObservable(View view) {
        this.view = view;
    }

    protected void subscribeActual(Observer<? super Integer> observer) {
        if (Preconditions.checkMainThread(observer)) {
            Object listener = new Listener(this.view, observer);
            observer.onSubscribe(listener);
            this.view.setOnSystemUiVisibilityChangeListener(listener);
        }
    }
}
