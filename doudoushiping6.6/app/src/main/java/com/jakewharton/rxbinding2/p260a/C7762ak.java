package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.a.ak */
/* loaded from: classes4.dex */
final class C7762ak extends AbstractC18590z<Integer> {

    /* renamed from: a */
    private final View f25722a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7762ak(View view) {
        this.f25722a = view;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Integer> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnSystemUiVisibilityChangeListenerC7763a aVar = new View$OnSystemUiVisibilityChangeListenerC7763a(this.f25722a, agVar);
            agVar.onSubscribe(aVar);
            this.f25722a.setOnSystemUiVisibilityChangeListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.ak$a */
    /* loaded from: classes4.dex */
    static final class View$OnSystemUiVisibilityChangeListenerC7763a extends AbstractC17726a implements View.OnSystemUiVisibilityChangeListener {

        /* renamed from: a */
        private final View f25723a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Integer> f25724b;

        View$OnSystemUiVisibilityChangeListenerC7763a(View view, AbstractC17742ag<? super Integer> agVar) {
            this.f25723a = view;
            this.f25724b = agVar;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i) {
            if (!isDisposed()) {
                this.f25724b.onNext(Integer.valueOf(i));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25723a.setOnSystemUiVisibilityChangeListener(null);
        }
    }
}
