package com.jakewharton.rxbinding2.p260a;

import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import com.jakewharton.rxbinding2.internal.Notification;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import java.util.concurrent.Callable;

/* renamed from: com.jakewharton.rxbinding2.a.ah */
/* loaded from: classes4.dex */
final class C7757ah extends AbstractC18590z<Object> {

    /* renamed from: a */
    private final View f25714a;

    /* renamed from: b */
    private final Callable<Boolean> f25715b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7757ah(View view, Callable<Boolean> callable) {
        this.f25714a = view;
        this.f25715b = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnLongClickListenerC7758a aVar = new View$OnLongClickListenerC7758a(this.f25714a, this.f25715b, agVar);
            agVar.onSubscribe(aVar);
            this.f25714a.setOnLongClickListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.ah$a */
    /* loaded from: classes4.dex */
    static final class View$OnLongClickListenerC7758a extends AbstractC17726a implements View.OnLongClickListener {

        /* renamed from: a */
        private final View f25716a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Object> f25717b;

        /* renamed from: c */
        private final Callable<Boolean> f25718c;

        View$OnLongClickListenerC7758a(View view, Callable<Boolean> callable, AbstractC17742ag<? super Object> agVar) {
            this.f25716a = view;
            this.f25717b = agVar;
            this.f25718c = callable;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.f25718c.call().booleanValue()) {
                    return false;
                }
                this.f25717b.onNext(Notification.INSTANCE);
                return true;
            } catch (Exception e) {
                this.f25717b.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25716a.setOnLongClickListener(null);
        }
    }
}
