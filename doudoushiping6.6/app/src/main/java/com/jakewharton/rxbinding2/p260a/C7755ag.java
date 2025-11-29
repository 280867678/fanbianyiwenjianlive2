package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import com.jakewharton.rxbinding2.internal.Notification;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.a.ag */
/* loaded from: classes4.dex */
final class C7755ag extends AbstractC18590z<Object> {

    /* renamed from: a */
    private final View f25711a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7755ag(View view) {
        this.f25711a = view;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnLayoutChangeListenerC7756a aVar = new View$OnLayoutChangeListenerC7756a(this.f25711a, agVar);
            agVar.onSubscribe(aVar);
            this.f25711a.addOnLayoutChangeListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.ag$a */
    /* loaded from: classes4.dex */
    static final class View$OnLayoutChangeListenerC7756a extends AbstractC17726a implements View.OnLayoutChangeListener {

        /* renamed from: a */
        private final View f25712a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Object> f25713b;

        View$OnLayoutChangeListenerC7756a(View view, AbstractC17742ag<? super Object> agVar) {
            this.f25712a = view;
            this.f25713b = agVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (!isDisposed()) {
                this.f25713b.onNext(Notification.INSTANCE);
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25712a.removeOnLayoutChangeListener(this);
        }
    }
}
