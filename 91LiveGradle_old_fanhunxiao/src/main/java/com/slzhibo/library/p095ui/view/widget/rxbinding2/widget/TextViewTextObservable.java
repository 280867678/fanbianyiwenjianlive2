package com.slzhibo.library.p095ui.view.widget.rxbinding2.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.slzhibo.library.p095ui.view.widget.rxbinding2.InitialValueObservable;
import p114io.reactivex.Observer;
import p114io.reactivex.android.MainThreadDisposable;

/* access modifiers changed from: package-private */
/* renamed from: com.slzhibo.library.ui.view.widget.rxbinding2.widget.TextViewTextObservable */
public final class TextViewTextObservable extends InitialValueObservable<CharSequence> {
    private final TextView view;

    TextViewTextObservable(TextView textView) {
        this.view = textView;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.widget.rxbinding2.InitialValueObservable
    public void subscribeListener(Observer<? super CharSequence> observer) {
        Listener listener = new Listener(this.view, observer);
        observer.onSubscribe(listener);
        this.view.addTextChangedListener(listener);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.widget.rxbinding2.InitialValueObservable
    public CharSequence getInitialValue() {
        return this.view.getText();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.rxbinding2.widget.TextViewTextObservable$Listener */
    static final class Listener extends MainThreadDisposable implements TextWatcher {
        private final Observer<? super CharSequence> observer;
        private final TextView view;

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        Listener(TextView textView, Observer<? super CharSequence> observer2) {
            this.view = textView;
            this.observer = observer2;
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (!isDisposed()) {
                this.observer.onNext(charSequence);
            }
        }

        /* access modifiers changed from: protected */
        @Override // p114io.reactivex.android.MainThreadDisposable
        public void onDispose() {
            this.view.removeTextChangedListener(this);
        }
    }
}
