package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import android.view.ViewTreeObserver;
import com.jakewharton.rxbinding2.internal.C7951c;
import com.jakewharton.rxbinding2.internal.Notification;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import java.util.concurrent.Callable;

/* renamed from: com.jakewharton.rxbinding2.a.ao */
/* loaded from: classes4.dex */
final class C7770ao extends AbstractC18590z<Object> {

    /* renamed from: a */
    private final View f25736a;

    /* renamed from: b */
    private final Callable<Boolean> f25737b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7770ao(View view, Callable<Boolean> callable) {
        this.f25736a = view;
        this.f25737b = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        if (C7951c.m43716a(agVar)) {
            ViewTreeObserver$OnPreDrawListenerC7771a aVar = new ViewTreeObserver$OnPreDrawListenerC7771a(this.f25736a, this.f25737b, agVar);
            agVar.onSubscribe(aVar);
            this.f25736a.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.ao$a */
    /* loaded from: classes4.dex */
    static final class ViewTreeObserver$OnPreDrawListenerC7771a extends AbstractC17726a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        private final View f25738a;

        /* renamed from: b */
        private final Callable<Boolean> f25739b;

        /* renamed from: c */
        private final AbstractC17742ag<? super Object> f25740c;

        ViewTreeObserver$OnPreDrawListenerC7771a(View view, Callable<Boolean> callable, AbstractC17742ag<? super Object> agVar) {
            this.f25738a = view;
            this.f25739b = callable;
            this.f25740c = agVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (isDisposed()) {
                return true;
            }
            this.f25740c.onNext(Notification.INSTANCE);
            try {
                return this.f25739b.call().booleanValue();
            } catch (Exception e) {
                this.f25740c.onError(e);
                dispose();
                return true;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25738a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
    }
}
