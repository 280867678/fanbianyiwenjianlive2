package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.View;
import android.view.View.OnFocusChangeListener;
import com.slzhibo.library.ui.view.widget.rxbinding2.InitialValueObservable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

final class ViewFocusChangeObservable extends InitialValueObservable<Boolean> {
    private final View view;

    static final class Listener extends MainThreadDisposable implements OnFocusChangeListener {
        private final Observer<? super Boolean> observer;
        private final View view;

        Listener(View view, Observer<? super Boolean> observer) {
            this.view = view;
            this.observer = observer;
        }

        public void onFocusChange(View view, boolean z) {
            if (isDisposed() == null) {
                this.observer.onNext(Boolean.valueOf(z));
            }
        }

        protected void onDispose() {
            this.view.setOnFocusChangeListener(null);
        }
    }

    ViewFocusChangeObservable(View view) {
        this.view = view;
    }

    protected void subscribeListener(Observer<? super Boolean> observer) {
        Object listener = new Listener(this.view, observer);
        observer.onSubscribe(listener);
        this.view.setOnFocusChangeListener(listener);
    }

    protected Boolean getInitialValue() {
        return Boolean.valueOf(this.view.hasFocus());
    }
}
