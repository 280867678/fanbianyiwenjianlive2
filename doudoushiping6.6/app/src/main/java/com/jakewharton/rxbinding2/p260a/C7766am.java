package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0213ak;
import android.view.View;
import android.view.ViewTreeObserver;
import com.jakewharton.rxbinding2.internal.C7951c;
import com.jakewharton.rxbinding2.internal.Notification;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

@AbstractC0213ak(m72229a = 16)
/* renamed from: com.jakewharton.rxbinding2.a.am */
/* loaded from: classes4.dex */
final class C7766am extends AbstractC18590z<Object> {

    /* renamed from: a */
    private final View f25730a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7766am(View view) {
        this.f25730a = view;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        if (C7951c.m43716a(agVar)) {
            ViewTreeObserver$OnDrawListenerC7767a aVar = new ViewTreeObserver$OnDrawListenerC7767a(this.f25730a, agVar);
            agVar.onSubscribe(aVar);
            this.f25730a.getViewTreeObserver().addOnDrawListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.am$a */
    /* loaded from: classes4.dex */
    static final class ViewTreeObserver$OnDrawListenerC7767a extends AbstractC17726a implements ViewTreeObserver.OnDrawListener {

        /* renamed from: a */
        private final View f25731a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Object> f25732b;

        ViewTreeObserver$OnDrawListenerC7767a(View view, AbstractC17742ag<? super Object> agVar) {
            this.f25731a = view;
            this.f25732b = agVar;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            if (!isDisposed()) {
                this.f25732b.onNext(Notification.INSTANCE);
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25731a.getViewTreeObserver().removeOnDrawListener(this);
        }
    }
}
