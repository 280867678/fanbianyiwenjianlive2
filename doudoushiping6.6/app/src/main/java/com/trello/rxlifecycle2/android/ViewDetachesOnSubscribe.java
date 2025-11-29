package com.trello.rxlifecycle2.android;

import android.view.View;
import io.reactivex.AbstractC17737ab;
import io.reactivex.AbstractC17738ac;
import io.reactivex.p464a.AbstractC17726a;

/* loaded from: classes5.dex */
final class ViewDetachesOnSubscribe implements AbstractC17738ac<Object> {
    static final Object SIGNAL = new Object();
    final View view;

    public ViewDetachesOnSubscribe(View view) {
        this.view = view;
    }

    @Override // io.reactivex.AbstractC17738ac
    public void subscribe(AbstractC17737ab<Object> abVar) throws Exception {
        AbstractC17726a.verifyMainThread();
        EmitterListener emitterListener = new EmitterListener(abVar);
        abVar.setDisposable(emitterListener);
        this.view.addOnAttachStateChangeListener(emitterListener);
    }

    /* loaded from: classes5.dex */
    class EmitterListener extends AbstractC17726a implements View.OnAttachStateChangeListener {
        final AbstractC17737ab<Object> emitter;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        public EmitterListener(AbstractC17737ab<Object> abVar) {
            this.emitter = abVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.emitter.onNext(ViewDetachesOnSubscribe.SIGNAL);
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            ViewDetachesOnSubscribe.this.view.removeOnAttachStateChangeListener(this);
        }
    }
}
