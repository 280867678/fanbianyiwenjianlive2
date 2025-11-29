package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0213ak;
import android.view.View;
import android.widget.Toolbar;
import com.jakewharton.rxbinding2.internal.C7951c;
import com.jakewharton.rxbinding2.internal.Notification;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

@AbstractC0213ak(m72229a = 21)
/* renamed from: com.jakewharton.rxbinding2.b.bt */
/* loaded from: classes4.dex */
final class C7913bt extends AbstractC18590z<Object> {

    /* renamed from: a */
    private final Toolbar f25913a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7913bt(Toolbar toolbar) {
        this.f25913a = toolbar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnClickListenerC7914a aVar = new View$OnClickListenerC7914a(this.f25913a, agVar);
            agVar.onSubscribe(aVar);
            this.f25913a.setNavigationOnClickListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.bt$a */
    /* loaded from: classes4.dex */
    static final class View$OnClickListenerC7914a extends AbstractC17726a implements View.OnClickListener {

        /* renamed from: a */
        private final Toolbar f25914a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Object> f25915b;

        View$OnClickListenerC7914a(Toolbar toolbar, AbstractC17742ag<? super Object> agVar) {
            this.f25914a = toolbar;
            this.f25915b = agVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!isDisposed()) {
                this.f25915b.onNext(Notification.INSTANCE);
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25914a.setNavigationOnClickListener(null);
        }
    }
}
