package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import com.jakewharton.rxbinding2.AbstractC7743a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.a.x */
/* loaded from: classes4.dex */
final class C7813x extends AbstractC7743a<Boolean> {

    /* renamed from: a */
    private final View f25802a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7813x(View view) {
        this.f25802a = view;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super Boolean> agVar) {
        View$OnFocusChangeListenerC7814a aVar = new View$OnFocusChangeListenerC7814a(this.f25802a, agVar);
        agVar.onSubscribe(aVar);
        this.f25802a.setOnFocusChangeListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Boolean mo43748a() {
        return Boolean.valueOf(this.f25802a.hasFocus());
    }

    /* renamed from: com.jakewharton.rxbinding2.a.x$a */
    /* loaded from: classes4.dex */
    static final class View$OnFocusChangeListenerC7814a extends AbstractC17726a implements View.OnFocusChangeListener {

        /* renamed from: a */
        private final View f25803a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Boolean> f25804b;

        View$OnFocusChangeListenerC7814a(View view, AbstractC17742ag<? super Boolean> agVar) {
            this.f25803a = view;
            this.f25804b = agVar;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            if (!isDisposed()) {
                this.f25804b.onNext(Boolean.valueOf(z));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25803a.setOnFocusChangeListener(null);
        }
    }
}
