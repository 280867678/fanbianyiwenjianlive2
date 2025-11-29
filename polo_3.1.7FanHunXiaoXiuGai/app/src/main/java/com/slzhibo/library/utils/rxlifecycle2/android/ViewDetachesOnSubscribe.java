package com.slzhibo.library.utils.rxlifecycle2.android;

import android.view.View;
import io1.reactivex.ObservableEmitter;
import io1.reactivex.ObservableOnSubscribe;
import io1.reactivex.android.MainThreadDisposable;

/* loaded from: classes2.dex */
public final class ViewDetachesOnSubscribe implements ObservableOnSubscribe<Object> {
    public static final Object SIGNAL = new Object();
    public final View view;

    /* loaded from: classes2.dex */
    public class EmitterListener extends MainThreadDisposable implements View.OnAttachStateChangeListener {
        public final ObservableEmitter<Object> emitter;

        public EmitterListener(ObservableEmitter<Object> nVar) {
            this.emitter = nVar;
        }

        @Override // p481f.p482a.p504x.MainThreadDisposable
        public void onDispose() {
            ViewDetachesOnSubscribe.this.view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.emitter.onNext(ViewDetachesOnSubscribe.SIGNAL);
        }
    }

    public ViewDetachesOnSubscribe(View view) {
        this.view = view;
    }

    @Override // p481f.p482a.ObservableOnSubscribe
    public void subscribe(ObservableEmitter<Object> nVar) throws Exception {
        MainThreadDisposable.verifyMainThread();
        EmitterListener emitterListener = new EmitterListener(nVar);
        nVar.setDisposable(emitterListener);
        this.view.addOnAttachStateChangeListener(emitterListener);
    }
}
