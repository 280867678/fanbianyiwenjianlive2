package com.jakewharton.rxbinding2.p261b;

import android.view.View;
import android.widget.AdapterView;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.f */
/* loaded from: classes4.dex */
final class C7921f extends AbstractC18590z<Integer> {

    /* renamed from: a */
    private final AdapterView<?> f25925a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7921f(AdapterView<?> adapterView) {
        this.f25925a = adapterView;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Integer> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7922a aVar = new C7922a(this.f25925a, agVar);
            agVar.onSubscribe(aVar);
            this.f25925a.setOnItemClickListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.f$a */
    /* loaded from: classes4.dex */
    static final class C7922a extends AbstractC17726a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        private final AdapterView<?> f25926a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Integer> f25927b;

        C7922a(AdapterView<?> adapterView, AbstractC17742ag<? super Integer> agVar) {
            this.f25926a = adapterView;
            this.f25927b = agVar;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (!isDisposed()) {
                this.f25927b.onNext(Integer.valueOf(i));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25926a.setOnItemClickListener(null);
        }
    }
}
