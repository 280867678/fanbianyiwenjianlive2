package com.jakewharton.rxbinding2.p260a;

import android.view.MotionEvent;
import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: com.jakewharton.rxbinding2.a.al */
/* loaded from: classes4.dex */
final class C7764al extends AbstractC18590z<MotionEvent> {

    /* renamed from: a */
    private final View f25725a;

    /* renamed from: b */
    private final AbstractC17784r<? super MotionEvent> f25726b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7764al(View view, AbstractC17784r<? super MotionEvent> rVar) {
        this.f25725a = view;
        this.f25726b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super MotionEvent> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnTouchListenerC7765a aVar = new View$OnTouchListenerC7765a(this.f25725a, this.f25726b, agVar);
            agVar.onSubscribe(aVar);
            this.f25725a.setOnTouchListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.al$a */
    /* loaded from: classes4.dex */
    static final class View$OnTouchListenerC7765a extends AbstractC17726a implements View.OnTouchListener {

        /* renamed from: a */
        private final View f25727a;

        /* renamed from: b */
        private final AbstractC17784r<? super MotionEvent> f25728b;

        /* renamed from: c */
        private final AbstractC17742ag<? super MotionEvent> f25729c;

        View$OnTouchListenerC7765a(View view, AbstractC17784r<? super MotionEvent> rVar, AbstractC17742ag<? super MotionEvent> agVar) {
            this.f25727a = view;
            this.f25728b = rVar;
            this.f25729c = agVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.f25728b.test(motionEvent)) {
                    return false;
                }
                this.f25729c.onNext(motionEvent);
                return true;
            } catch (Exception e) {
                this.f25729c.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25727a.setOnTouchListener(null);
        }
    }
}
