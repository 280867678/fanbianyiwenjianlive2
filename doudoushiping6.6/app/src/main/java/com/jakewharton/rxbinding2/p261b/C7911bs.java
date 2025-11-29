package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0213ak;
import android.view.MenuItem;
import android.widget.Toolbar;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

@AbstractC0213ak(m72229a = 21)
/* renamed from: com.jakewharton.rxbinding2.b.bs */
/* loaded from: classes4.dex */
final class C7911bs extends AbstractC18590z<MenuItem> {

    /* renamed from: a */
    private final Toolbar f25910a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7911bs(Toolbar toolbar) {
        this.f25910a = toolbar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super MenuItem> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7912a aVar = new C7912a(this.f25910a, agVar);
            agVar.onSubscribe(aVar);
            this.f25910a.setOnMenuItemClickListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.bs$a */
    /* loaded from: classes4.dex */
    static final class C7912a extends AbstractC17726a implements Toolbar.OnMenuItemClickListener {

        /* renamed from: a */
        private final Toolbar f25911a;

        /* renamed from: b */
        private final AbstractC17742ag<? super MenuItem> f25912b;

        C7912a(Toolbar toolbar, AbstractC17742ag<? super MenuItem> agVar) {
            this.f25911a = toolbar;
            this.f25912b = agVar;
        }

        @Override // android.widget.Toolbar.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (isDisposed()) {
                return false;
            }
            this.f25912b.onNext(menuItem);
            return true;
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25911a.setOnMenuItemClickListener(null);
        }
    }
}
