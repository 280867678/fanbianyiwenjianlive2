package com.jakewharton.rxbinding2.p261b;

import android.widget.SearchView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.az */
/* loaded from: classes4.dex */
final class C7880az extends AbstractC7743a<AbstractC7886bb> {

    /* renamed from: a */
    private final SearchView f25870a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7880az(SearchView searchView) {
        this.f25870a = searchView;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super AbstractC7886bb> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7881a aVar = new C7881a(this.f25870a, agVar);
            this.f25870a.setOnQueryTextListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public AbstractC7886bb mo43748a() {
        SearchView searchView = this.f25870a;
        return AbstractC7886bb.m43781a(searchView, searchView.getQuery(), false);
    }

    /* renamed from: com.jakewharton.rxbinding2.b.az$a */
    /* loaded from: classes4.dex */
    static final class C7881a extends AbstractC17726a implements SearchView.OnQueryTextListener {

        /* renamed from: a */
        private final SearchView f25871a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7886bb> f25872b;

        C7881a(SearchView searchView, AbstractC17742ag<? super AbstractC7886bb> agVar) {
            this.f25871a = searchView;
            this.f25872b = agVar;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            if (isDisposed()) {
                return false;
            }
            this.f25872b.onNext(AbstractC7886bb.m43781a(this.f25871a, str, false));
            return true;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            if (isDisposed()) {
                return false;
            }
            this.f25872b.onNext(AbstractC7886bb.m43781a(this.f25871a, str, true));
            return true;
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25871a.setOnQueryTextListener(null);
        }
    }
}
