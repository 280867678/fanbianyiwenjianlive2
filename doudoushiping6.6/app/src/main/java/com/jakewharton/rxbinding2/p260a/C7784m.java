package com.jakewharton.rxbinding2.p260a;

import android.view.MenuItem;
import com.jakewharton.rxbinding2.internal.C7951c;
import com.jakewharton.rxbinding2.internal.Notification;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: com.jakewharton.rxbinding2.a.m */
/* loaded from: classes4.dex */
final class C7784m extends AbstractC18590z<Object> {

    /* renamed from: a */
    private final MenuItem f25767a;

    /* renamed from: b */
    private final AbstractC17784r<? super MenuItem> f25768b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7784m(MenuItem menuItem, AbstractC17784r<? super MenuItem> rVar) {
        this.f25767a = menuItem;
        this.f25768b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        if (C7951c.m43716a(agVar)) {
            MenuItem$OnMenuItemClickListenerC7785a aVar = new MenuItem$OnMenuItemClickListenerC7785a(this.f25767a, this.f25768b, agVar);
            agVar.onSubscribe(aVar);
            this.f25767a.setOnMenuItemClickListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.m$a */
    /* loaded from: classes4.dex */
    static final class MenuItem$OnMenuItemClickListenerC7785a extends AbstractC17726a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        private final MenuItem f25769a;

        /* renamed from: b */
        private final AbstractC17784r<? super MenuItem> f25770b;

        /* renamed from: c */
        private final AbstractC17742ag<? super Object> f25771c;

        MenuItem$OnMenuItemClickListenerC7785a(MenuItem menuItem, AbstractC17784r<? super MenuItem> rVar, AbstractC17742ag<? super Object> agVar) {
            this.f25769a = menuItem;
            this.f25770b = rVar;
            this.f25771c = agVar;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.f25770b.test(this.f25769a)) {
                    return false;
                }
                this.f25771c.onNext(Notification.INSTANCE);
                return true;
            } catch (Exception e) {
                this.f25771c.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25769a.setOnMenuItemClickListener(null);
        }
    }
}
