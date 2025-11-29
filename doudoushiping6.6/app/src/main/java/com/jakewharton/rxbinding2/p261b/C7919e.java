package com.jakewharton.rxbinding2.p261b;

import android.view.View;
import android.widget.AdapterView;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.e */
/* loaded from: classes4.dex */
final class C7919e extends AbstractC18590z<AbstractC7918d> {

    /* renamed from: a */
    private final AdapterView<?> f25922a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7919e(AdapterView<?> adapterView) {
        this.f25922a = adapterView;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super AbstractC7918d> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7920a aVar = new C7920a(this.f25922a, agVar);
            agVar.onSubscribe(aVar);
            this.f25922a.setOnItemClickListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.e$a */
    /* loaded from: classes4.dex */
    static final class C7920a extends AbstractC17726a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        private final AdapterView<?> f25923a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7918d> f25924b;

        C7920a(AdapterView<?> adapterView, AbstractC17742ag<? super AbstractC7918d> agVar) {
            this.f25923a = adapterView;
            this.f25924b = agVar;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (!isDisposed()) {
                this.f25924b.onNext(AbstractC7918d.m43753a(adapterView, view, i, j));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25923a.setOnItemClickListener(null);
        }
    }
}
