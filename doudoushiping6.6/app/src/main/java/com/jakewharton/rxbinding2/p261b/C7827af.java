package com.jakewharton.rxbinding2.p261b;

import android.view.MenuItem;
import android.widget.PopupMenu;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.af */
/* loaded from: classes4.dex */
final class C7827af extends AbstractC18590z<MenuItem> {

    /* renamed from: a */
    private final PopupMenu f25827a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7827af(PopupMenu popupMenu) {
        this.f25827a = popupMenu;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super MenuItem> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7828a aVar = new C7828a(this.f25827a, agVar);
            this.f25827a.setOnMenuItemClickListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.af$a */
    /* loaded from: classes4.dex */
    static final class C7828a extends AbstractC17726a implements PopupMenu.OnMenuItemClickListener {

        /* renamed from: a */
        private final PopupMenu f25828a;

        /* renamed from: b */
        private final AbstractC17742ag<? super MenuItem> f25829b;

        C7828a(PopupMenu popupMenu, AbstractC17742ag<? super MenuItem> agVar) {
            this.f25828a = popupMenu;
            this.f25829b = agVar;
        }

        @Override // android.widget.PopupMenu.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (isDisposed()) {
                return false;
            }
            this.f25829b.onNext(menuItem);
            return true;
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25828a.setOnMenuItemClickListener(null);
        }
    }
}
