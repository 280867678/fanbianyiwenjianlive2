package com.jakewharton.rxbinding2.p261b;

import android.widget.SearchView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.ba */
/* loaded from: classes4.dex */
final class C7884ba extends AbstractC7743a<CharSequence> {

    /* renamed from: a */
    private final SearchView f25877a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7884ba(SearchView searchView) {
        this.f25877a = searchView;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super CharSequence> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7885a aVar = new C7885a(this.f25877a, agVar);
            this.f25877a.setOnQueryTextListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public CharSequence mo43748a() {
        return this.f25877a.getQuery();
    }

    /* renamed from: com.jakewharton.rxbinding2.b.ba$a */
    /* loaded from: classes4.dex */
    static final class C7885a extends AbstractC17726a implements SearchView.OnQueryTextListener {

        /* renamed from: a */
        private final SearchView f25878a;

        /* renamed from: b */
        private final AbstractC17742ag<? super CharSequence> f25879b;

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            return false;
        }

        C7885a(SearchView searchView, AbstractC17742ag<? super CharSequence> agVar) {
            this.f25878a = searchView;
            this.f25879b = agVar;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            if (isDisposed()) {
                return false;
            }
            this.f25879b.onNext(str);
            return true;
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25878a.setOnQueryTextListener(null);
        }
    }
}
