package com.jakewharton.rxbinding2.p260a;

import android.view.DragEvent;
import android.view.View;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: com.jakewharton.rxbinding2.a.w */
/* loaded from: classes4.dex */
final class C7811w extends AbstractC18590z<DragEvent> {

    /* renamed from: a */
    private final View f25797a;

    /* renamed from: b */
    private final AbstractC17784r<? super DragEvent> f25798b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7811w(View view, AbstractC17784r<? super DragEvent> rVar) {
        this.f25797a = view;
        this.f25798b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super DragEvent> agVar) {
        if (C7951c.m43716a(agVar)) {
            View$OnDragListenerC7812a aVar = new View$OnDragListenerC7812a(this.f25797a, this.f25798b, agVar);
            agVar.onSubscribe(aVar);
            this.f25797a.setOnDragListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.w$a */
    /* loaded from: classes4.dex */
    static final class View$OnDragListenerC7812a extends AbstractC17726a implements View.OnDragListener {

        /* renamed from: a */
        private final View f25799a;

        /* renamed from: b */
        private final AbstractC17784r<? super DragEvent> f25800b;

        /* renamed from: c */
        private final AbstractC17742ag<? super DragEvent> f25801c;

        View$OnDragListenerC7812a(View view, AbstractC17784r<? super DragEvent> rVar, AbstractC17742ag<? super DragEvent> agVar) {
            this.f25799a = view;
            this.f25800b = rVar;
            this.f25801c = agVar;
        }

        @Override // android.view.View.OnDragListener
        public boolean onDrag(View view, DragEvent dragEvent) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.f25800b.test(dragEvent)) {
                    return false;
                }
                this.f25801c.onNext(dragEvent);
                return true;
            } catch (Exception e) {
                this.f25801c.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25799a.setOnDragListener(null);
        }
    }
}
