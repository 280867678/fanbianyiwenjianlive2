package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnHoverListener;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

final class ViewHoverObservable extends Observable<MotionEvent> {
    private final Predicate<? super MotionEvent> handled;
    private final View view;

    static final class Listener extends MainThreadDisposable implements OnHoverListener {
        private final Predicate<? super MotionEvent> handled;
        private final Observer<? super MotionEvent> observer;
        private final View view;

        Listener(View view, Predicate<? super MotionEvent> predicate, Observer<? super MotionEvent> observer) {
            this.view = view;
            this.handled = predicate;
            this.observer = observer;
        }

        public boolean onHover(View view, MotionEvent motionEvent) {
            if (isDisposed() == null) {
                try {
                    if (this.handled.test(motionEvent) != null) {
                        this.observer.onNext(motionEvent);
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
            this.view.setOnHoverListener(null);
        }
    }

    ViewHoverObservable(View view, Predicate<? super MotionEvent> predicate) {
        this.view = view;
        this.handled = predicate;
    }

    protected void subscribeActual(Observer<? super MotionEvent> observer) {
        if (Preconditions.checkMainThread(observer)) {
            Object listener = new Listener(this.view, this.handled, observer);
            observer.onSubscribe(listener);
            this.view.setOnHoverListener(listener);
        }
    }
}
