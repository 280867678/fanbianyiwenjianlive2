package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import com.jakewharton.rxbinding2.internal.Notification;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.a.u */
/* loaded from: classes4.dex */
final class C7807u extends AbstractC18590z<Object> {

    /* renamed from: a */
    private final boolean f25789a;

    /* renamed from: b */
    private final View f25790b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7807u(View view, boolean z) {
        this.f25790b = view;
        this.f25789a = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnAttachStateChangeListenerC7808a aVar = new View$OnAttachStateChangeListenerC7808a(this.f25790b, this.f25789a, agVar);
            agVar.onSubscribe(aVar);
            this.f25790b.addOnAttachStateChangeListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.u$a */
    /* loaded from: classes4.dex */
    static final class View$OnAttachStateChangeListenerC7808a extends AbstractC17726a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        private final View f25791a;

        /* renamed from: b */
        private final boolean f25792b;

        /* renamed from: c */
        private final AbstractC17742ag<? super Object> f25793c;

        View$OnAttachStateChangeListenerC7808a(View view, boolean z, AbstractC17742ag<? super Object> agVar) {
            this.f25791a = view;
            this.f25792b = z;
            this.f25793c = agVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (this.f25792b && !isDisposed()) {
                this.f25793c.onNext(Notification.INSTANCE);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (!this.f25792b && !isDisposed()) {
                this.f25793c.onNext(Notification.INSTANCE);
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25791a.removeOnAttachStateChangeListener(this);
        }
    }
}
