package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.a.t */
/* loaded from: classes4.dex */
final class C7805t extends AbstractC18590z<AbstractC7804s> {

    /* renamed from: a */
    private final View f25786a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7805t(View view) {
        this.f25786a = view;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super AbstractC7804s> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnAttachStateChangeListenerC7806a aVar = new View$OnAttachStateChangeListenerC7806a(this.f25786a, agVar);
            agVar.onSubscribe(aVar);
            this.f25786a.addOnAttachStateChangeListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.t$a */
    /* loaded from: classes4.dex */
    static final class View$OnAttachStateChangeListenerC7806a extends AbstractC17726a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        private final View f25787a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7804s> f25788b;

        View$OnAttachStateChangeListenerC7806a(View view, AbstractC17742ag<? super AbstractC7804s> agVar) {
            this.f25787a = view;
            this.f25788b = agVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (!isDisposed()) {
                this.f25788b.onNext(AbstractC7802q.m43885a(this.f25787a));
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (!isDisposed()) {
                this.f25788b.onNext(AbstractC7803r.m43884a(this.f25787a));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25787a.removeOnAttachStateChangeListener(this);
        }
    }
}
