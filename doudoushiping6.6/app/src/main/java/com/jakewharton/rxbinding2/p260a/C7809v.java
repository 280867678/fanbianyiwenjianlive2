package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import com.jakewharton.rxbinding2.internal.Notification;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.a.v */
/* loaded from: classes4.dex */
public final class C7809v extends AbstractC18590z<Object> {

    /* renamed from: a */
    private final View f25794a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7809v(View view) {
        this.f25794a = view;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnClickListenerC7810a aVar = new View$OnClickListenerC7810a(this.f25794a, agVar);
            agVar.onSubscribe(aVar);
            this.f25794a.setOnClickListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.v$a */
    /* loaded from: classes4.dex */
    static final class View$OnClickListenerC7810a extends AbstractC17726a implements View.OnClickListener {

        /* renamed from: a */
        private final View f25795a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Object> f25796b;

        View$OnClickListenerC7810a(View view, AbstractC17742ag<? super Object> agVar) {
            this.f25795a = view;
            this.f25796b = agVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!isDisposed()) {
                this.f25796b.onNext(Notification.INSTANCE);
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25795a.setOnClickListener(null);
        }
    }
}
