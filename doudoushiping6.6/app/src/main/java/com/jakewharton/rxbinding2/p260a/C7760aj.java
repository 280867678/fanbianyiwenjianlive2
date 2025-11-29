package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0213ak;
import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

@AbstractC0213ak(m72229a = 23)
/* renamed from: com.jakewharton.rxbinding2.a.aj */
/* loaded from: classes4.dex */
final class C7760aj extends AbstractC18590z<AbstractC7759ai> {

    /* renamed from: a */
    private final View f25719a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7760aj(View view) {
        this.f25719a = view;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super AbstractC7759ai> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnScrollChangeListenerC7761a aVar = new View$OnScrollChangeListenerC7761a(this.f25719a, agVar);
            agVar.onSubscribe(aVar);
            this.f25719a.setOnScrollChangeListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.aj$a */
    /* loaded from: classes4.dex */
    static final class View$OnScrollChangeListenerC7761a extends AbstractC17726a implements View.OnScrollChangeListener {

        /* renamed from: a */
        private final View f25720a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7759ai> f25721b;

        View$OnScrollChangeListenerC7761a(View view, AbstractC17742ag<? super AbstractC7759ai> agVar) {
            this.f25720a = view;
            this.f25721b = agVar;
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            if (!isDisposed()) {
                this.f25721b.onNext(AbstractC7759ai.m43958a(view, i, i2, i3, i4));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25720a.setOnScrollChangeListener(null);
        }
    }
}
