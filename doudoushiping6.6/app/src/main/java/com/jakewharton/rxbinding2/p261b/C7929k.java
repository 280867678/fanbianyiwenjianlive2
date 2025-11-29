package com.jakewharton.rxbinding2.p261b;

import android.view.View;
import android.widget.AdapterView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.k */
/* loaded from: classes4.dex */
final class C7929k extends AbstractC7743a<Integer> {

    /* renamed from: a */
    private final AdapterView<?> f25938a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7929k(AdapterView<?> adapterView) {
        this.f25938a = adapterView;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super Integer> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7930a aVar = new C7930a(this.f25938a, agVar);
            this.f25938a.setOnItemSelectedListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Integer mo43748a() {
        return Integer.valueOf(this.f25938a.getSelectedItemPosition());
    }

    /* renamed from: com.jakewharton.rxbinding2.b.k$a */
    /* loaded from: classes4.dex */
    static final class C7930a extends AbstractC17726a implements AdapterView.OnItemSelectedListener {

        /* renamed from: a */
        private final AdapterView<?> f25939a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Integer> f25940b;

        C7930a(AdapterView<?> adapterView, AbstractC17742ag<? super Integer> agVar) {
            this.f25939a = adapterView;
            this.f25940b = agVar;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            if (!isDisposed()) {
                this.f25940b.onNext(Integer.valueOf(i));
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
            if (!isDisposed()) {
                this.f25940b.onNext(-1);
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25939a.setOnItemSelectedListener(null);
        }
    }
}
