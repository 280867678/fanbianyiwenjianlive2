package com.jakewharton.rxbinding2.p260a;

import android.view.MenuItem;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: com.jakewharton.rxbinding2.a.k */
/* loaded from: classes4.dex */
final class C7781k extends AbstractC18590z<AbstractC7780j> {

    /* renamed from: a */
    private final MenuItem f25762a;

    /* renamed from: b */
    private final AbstractC17784r<? super AbstractC7780j> f25763b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7781k(MenuItem menuItem, AbstractC17784r<? super AbstractC7780j> rVar) {
        this.f25762a = menuItem;
        this.f25763b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super AbstractC7780j> agVar) {
        if (C7951c.m43716a(agVar)) {
            MenuItem$OnActionExpandListenerC7782a aVar = new MenuItem$OnActionExpandListenerC7782a(this.f25762a, this.f25763b, agVar);
            agVar.onSubscribe(aVar);
            this.f25762a.setOnActionExpandListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.a.k$a */
    /* loaded from: classes4.dex */
    static final class MenuItem$OnActionExpandListenerC7782a extends AbstractC17726a implements MenuItem.OnActionExpandListener {

        /* renamed from: a */
        private final MenuItem f25764a;

        /* renamed from: b */
        private final AbstractC17784r<? super AbstractC7780j> f25765b;

        /* renamed from: c */
        private final AbstractC17742ag<? super AbstractC7780j> f25766c;

        MenuItem$OnActionExpandListenerC7782a(MenuItem menuItem, AbstractC17784r<? super AbstractC7780j> rVar, AbstractC17742ag<? super AbstractC7780j> agVar) {
            this.f25764a = menuItem;
            this.f25765b = rVar;
            this.f25766c = agVar;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return m43941a(AbstractC7783l.m43940a(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return m43941a(AbstractC7779i.m43943a(menuItem));
        }

        /* renamed from: a */
        private boolean m43941a(AbstractC7780j jVar) {
            if (isDisposed()) {
                return false;
            }
            try {
                if (!this.f25765b.test(jVar)) {
                    return false;
                }
                this.f25766c.onNext(jVar);
                return true;
            } catch (Exception e) {
                this.f25766c.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25764a.setOnActionExpandListener(null);
        }
    }
}
