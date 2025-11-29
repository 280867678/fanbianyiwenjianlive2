package com.jakewharton.rxbinding2.p261b;

import android.view.View;
import android.widget.AdapterView;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.AbstractC17726a;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: com.jakewharton.rxbinding2.b.h */
/* loaded from: classes4.dex */
final class C7924h extends AbstractC18590z<AbstractC7923g> {

    /* renamed from: a */
    private final AdapterView<?> f25928a;

    /* renamed from: b */
    private final AbstractC17784r<? super AbstractC7923g> f25929b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7924h(AdapterView<?> adapterView, AbstractC17784r<? super AbstractC7923g> rVar) {
        this.f25928a = adapterView;
        this.f25929b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super AbstractC7923g> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7925a aVar = new C7925a(this.f25928a, agVar, this.f25929b);
            agVar.onSubscribe(aVar);
            this.f25928a.setOnItemLongClickListener(aVar);
        }
    }

    /* renamed from: com.jakewharton.rxbinding2.b.h$a */
    /* loaded from: classes4.dex */
    static final class C7925a extends AbstractC17726a implements AdapterView.OnItemLongClickListener {

        /* renamed from: a */
        private final AdapterView<?> f25930a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7923g> f25931b;

        /* renamed from: c */
        private final AbstractC17784r<? super AbstractC7923g> f25932c;

        C7925a(AdapterView<?> adapterView, AbstractC17742ag<? super AbstractC7923g> agVar, AbstractC17784r<? super AbstractC7923g> rVar) {
            this.f25930a = adapterView;
            this.f25931b = agVar;
            this.f25932c = rVar;
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (isDisposed()) {
                return false;
            }
            AbstractC7923g a = AbstractC7923g.m43752a(adapterView, view, i, j);
            try {
                if (!this.f25932c.test(a)) {
                    return false;
                }
                this.f25931b.onNext(a);
                return true;
            } catch (Exception e) {
                this.f25931b.onError(e);
                dispose();
                return false;
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25930a.setOnItemLongClickListener(null);
        }
    }
}
