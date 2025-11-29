package com.jakewharton.rxbinding2.p261b;

import android.view.View;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.o */
/* loaded from: classes4.dex */
final class C7935o extends AbstractC18590z<AbstractC7918d> {

    /* renamed from: a */
    private final AutoCompleteTextView f25944a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7935o(AutoCompleteTextView autoCompleteTextView) {
        this.f25944a = autoCompleteTextView;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super AbstractC7918d> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7936a aVar = new C7936a(this.f25944a, agVar);
            agVar.onSubscribe(aVar);
            this.f25944a.setOnItemClickListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.o$a */
    /* loaded from: classes4.dex */
    static final class C7936a extends AbstractC17726a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        private final AutoCompleteTextView f25945a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7918d> f25946b;

        C7936a(AutoCompleteTextView autoCompleteTextView, AbstractC17742ag<? super AbstractC7918d> agVar) {
            this.f25945a = autoCompleteTextView;
            this.f25946b = agVar;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (!isDisposed()) {
                this.f25946b.onNext(AbstractC7918d.m43753a(adapterView, view, i, j));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25945a.setOnItemClickListener(null);
        }
    }
}
