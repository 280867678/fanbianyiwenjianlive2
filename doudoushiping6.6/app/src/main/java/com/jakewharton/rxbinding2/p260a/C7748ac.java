package com.jakewharton.rxbinding2.p260a;

import android.view.MotionEvent;
import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: com.jakewharton.rxbinding2.a.ac */
/* loaded from: classes4.dex */
final class C7748ac extends AbstractC18590z<MotionEvent> {

    /* renamed from: a */
    private final View f25698a;

    /* renamed from: b */
    private final AbstractC17784r<? super MotionEvent> f25699b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7748ac(View view, AbstractC17784r<? super MotionEvent> rVar) {
        this.f25698a = view;
        this.f25699b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super MotionEvent> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnHoverListenerC7749a aVar = new View$OnHoverListenerC7749a(this.f25698a, this.f25699b, agVar);
            agVar.onSubscribe(aVar);
            this.f25698a.setOnHoverListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.ac$a */
    /* loaded from: classes4.dex */
    static final class View$OnHoverListenerC7749a extends AbstractC17726a implements View.OnHoverListener {

        /* renamed from: a */
        private final View f25700a;

        /* renamed from: b */
        private final AbstractC17784r<? super MotionEvent> f25701b;

        /* renamed from: c */
        private final AbstractC17742ag<? super MotionEvent> f25702c;

        View$OnHoverListenerC7749a(View view, AbstractC17784r<? super MotionEvent> rVar, AbstractC17742ag<? super MotionEvent> agVar) {
            this.f25700a = view;
            this.f25701b = rVar;
            this.f25702c = agVar;
        }

        @Override // android.view.View.OnHoverListener
        public boolean onHover(View view, MotionEvent motionEvent) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.f25701b.test(motionEvent)) {
                    return false;
                }
                this.f25702c.onNext(motionEvent);
                return true;
            } catch (Exception e) {
                this.f25702c.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25700a.setOnHoverListener(null);
        }
    }
}
