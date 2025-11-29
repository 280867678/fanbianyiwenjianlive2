package com.slzhibo.library.ui.view.widget.rxbinding2.view;

import android.view.DragEvent;
import android.view.View;
import android.view.View.OnDragListener;
import com.slzhibo.library.ui.view.widget.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.functions.Predicate;

final class ViewDragObservable extends Observable<DragEvent> {
    private final Predicate<? super DragEvent> handled;
    private final View view;

    static final class Listener extends MainThreadDisposable implements OnDragListener {
        private final Predicate<? super DragEvent> handled;
        private final Observer<? super DragEvent> observer;
        private final View view;

        Listener(View view, Predicate<? super DragEvent> predicate, Observer<? super DragEvent> observer) {
            this.view = view;
            this.handled = predicate;
            this.observer = observer;
        }

        public boolean onDrag(View view, DragEvent dragEvent) {
            if (isDisposed() == null) {
                try {
                    if (this.handled.test(dragEvent) != null) {
                        this.observer.onNext(dragEvent);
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
            this.view.setOnDragListener(null);
        }
    }

    ViewDragObservable(View view, Predicate<? super DragEvent> predicate) {
        this.view = view;
        this.handled = predicate;
    }

    protected void subscribeActual(Observer<? super DragEvent> observer) {
        if (Preconditions.checkMainThread(observer)) {
            Object listener = new Listener(this.view, this.handled, observer);
            observer.onSubscribe(listener);
            this.view.setOnDragListener(listener);
        }
    }
}
