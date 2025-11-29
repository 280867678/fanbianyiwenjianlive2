package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.a.af */
/* loaded from: classes4.dex */
final class C7753af extends AbstractC18590z<AbstractC7752ae> {

    /* renamed from: a */
    private final View f25708a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7753af(View view) {
        this.f25708a = view;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super AbstractC7752ae> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnLayoutChangeListenerC7754a aVar = new View$OnLayoutChangeListenerC7754a(this.f25708a, agVar);
            agVar.onSubscribe(aVar);
            this.f25708a.addOnLayoutChangeListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.af$a */
    /* loaded from: classes4.dex */
    static final class View$OnLayoutChangeListenerC7754a extends AbstractC17726a implements View.OnLayoutChangeListener {

        /* renamed from: a */
        private final View f25709a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7752ae> f25710b;

        View$OnLayoutChangeListenerC7754a(View view, AbstractC17742ag<? super AbstractC7752ae> agVar) {
            this.f25709a = view;
            this.f25710b = agVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (!isDisposed()) {
                this.f25710b.onNext(AbstractC7752ae.m43959a(view, i, i2, i3, i4, i5, i6, i7, i8));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25709a.removeOnLayoutChangeListener(this);
        }
    }
}
