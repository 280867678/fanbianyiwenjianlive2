package com.jakewharton.rxbinding2.p261b;

import android.widget.PopupMenu;
import com.jakewharton.rxbinding2.internal.C7951c;
import com.jakewharton.rxbinding2.internal.Notification;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.ae */
/* loaded from: classes4.dex */
final class C7825ae extends AbstractC18590z<Object> {

    /* renamed from: a */
    private final PopupMenu f25824a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7825ae(PopupMenu popupMenu) {
        this.f25824a = popupMenu;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7826a aVar = new C7826a(this.f25824a, agVar);
            this.f25824a.setOnDismissListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.ae$a */
    /* loaded from: classes4.dex */
    static final class C7826a extends AbstractC17726a implements PopupMenu.OnDismissListener {

        /* renamed from: a */
        private final PopupMenu f25825a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Object> f25826b;

        C7826a(PopupMenu popupMenu, AbstractC17742ag<? super Object> agVar) {
            this.f25825a = popupMenu;
            this.f25826b = agVar;
        }

        @Override // android.widget.PopupMenu.OnDismissListener
        public void onDismiss(PopupMenu popupMenu) {
            if (!isDisposed()) {
                this.f25826b.onNext(Notification.INSTANCE);
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25825a.setOnDismissListener(null);
        }
    }
}
