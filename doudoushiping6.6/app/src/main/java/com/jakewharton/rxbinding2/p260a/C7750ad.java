package com.jakewharton.rxbinding2.p260a;

import android.view.KeyEvent;
import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: com.jakewharton.rxbinding2.a.ad */
/* loaded from: classes4.dex */
final class C7750ad extends AbstractC18590z<KeyEvent> {

    /* renamed from: a */
    private final View f25703a;

    /* renamed from: b */
    private final AbstractC17784r<? super KeyEvent> f25704b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7750ad(View view, AbstractC17784r<? super KeyEvent> rVar) {
        this.f25703a = view;
        this.f25704b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super KeyEvent> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnKeyListenerC7751a aVar = new View$OnKeyListenerC7751a(this.f25703a, this.f25704b, agVar);
            agVar.onSubscribe(aVar);
            this.f25703a.setOnKeyListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.ad$a */
    /* loaded from: classes4.dex */
    static final class View$OnKeyListenerC7751a extends AbstractC17726a implements View.OnKeyListener {

        /* renamed from: a */
        private final View f25705a;

        /* renamed from: b */
        private final AbstractC17784r<? super KeyEvent> f25706b;

        /* renamed from: c */
        private final AbstractC17742ag<? super KeyEvent> f25707c;

        View$OnKeyListenerC7751a(View view, AbstractC17784r<? super KeyEvent> rVar, AbstractC17742ag<? super KeyEvent> agVar) {
            this.f25705a = view;
            this.f25706b = rVar;
            this.f25707c = agVar;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.f25706b.test(keyEvent)) {
                    return false;
                }
                this.f25707c.onNext(keyEvent);
                return true;
            } catch (Exception e) {
                this.f25707c.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25705a.setOnKeyListener(null);
        }
    }
}
