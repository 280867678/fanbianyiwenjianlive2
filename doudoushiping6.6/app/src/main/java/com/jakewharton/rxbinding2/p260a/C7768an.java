package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import android.view.ViewTreeObserver;
import com.jakewharton.rxbinding2.internal.C7951c;
import com.jakewharton.rxbinding2.internal.Notification;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.a.an */
/* loaded from: classes4.dex */
final class C7768an extends AbstractC18590z<Object> {

    /* renamed from: a */
    private final View f25733a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7768an(View view) {
        this.f25733a = view;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        if (C7951c.m43716a(agVar)) {
            ViewTreeObserver$OnGlobalLayoutListenerC7769a aVar = new ViewTreeObserver$OnGlobalLayoutListenerC7769a(this.f25733a, agVar);
            agVar.onSubscribe(aVar);
            this.f25733a.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.an$a */
    /* loaded from: classes4.dex */
    static final class ViewTreeObserver$OnGlobalLayoutListenerC7769a extends AbstractC17726a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        private final View f25734a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Object> f25735b;

        ViewTreeObserver$OnGlobalLayoutListenerC7769a(View view, AbstractC17742ag<? super Object> agVar) {
            this.f25734a = view;
            this.f25735b = agVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!isDisposed()) {
                this.f25735b.onNext(Notification.INSTANCE);
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25734a.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }
}
