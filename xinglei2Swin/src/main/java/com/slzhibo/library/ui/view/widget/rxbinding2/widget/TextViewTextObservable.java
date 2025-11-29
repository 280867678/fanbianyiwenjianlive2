package com.slzhibo.library.ui.view.widget.rxbinding2.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.slzhibo.library.ui.view.widget.rxbinding2.InitialValueObservable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

final class TextViewTextObservable extends InitialValueObservable<CharSequence> {
    private final TextView view;

    static final class Listener extends MainThreadDisposable implements TextWatcher {
        private final Observer<? super CharSequence> observer;
        private final TextView view;

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        Listener(TextView textView, Observer<? super CharSequence> observer) {
            this.view = textView;
            this.observer = observer;
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (isDisposed() == 0) {
                this.observer.onNext(charSequence);
            }
        }

        protected void onDispose() {
            this.view.removeTextChangedListener(this);
        }
    }

    TextViewTextObservable(TextView textView) {
        this.view = textView;
    }

    protected void subscribeListener(Observer<? super CharSequence> observer) {
        Object listener = new Listener(this.view, observer);
        observer.onSubscribe(listener);
        this.view.addTextChangedListener(listener);
    }

    protected CharSequence getInitialValue() {
        return this.view.getText();
    }
}
