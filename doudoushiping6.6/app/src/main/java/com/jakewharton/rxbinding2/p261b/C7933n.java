package com.jakewharton.rxbinding2.p261b;

import android.view.View;
import android.widget.AdapterView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.n */
/* loaded from: classes4.dex */
final class C7933n extends AbstractC7743a<AbstractC7932m> {

    /* renamed from: a */
    private final AdapterView<?> f25941a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7933n(AdapterView<?> adapterView) {
        this.f25941a = adapterView;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super AbstractC7932m> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7934a aVar = new C7934a(this.f25941a, agVar);
            this.f25941a.setOnItemSelectedListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public AbstractC7932m mo43748a() {
        int selectedItemPosition = this.f25941a.getSelectedItemPosition();
        if (selectedItemPosition == -1) {
            return AbstractC7931l.m43749a(this.f25941a);
        }
        return AbstractC7928j.m43751a(this.f25941a, this.f25941a.getSelectedView(), selectedItemPosition, this.f25941a.getSelectedItemId());
    }

    /* renamed from: com.jakewharton.rxbinding2.b.n$a */
    /* loaded from: classes4.dex */
    static final class C7934a extends AbstractC17726a implements AdapterView.OnItemSelectedListener {

        /* renamed from: a */
        private final AdapterView<?> f25942a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7932m> f25943b;

        C7934a(AdapterView<?> adapterView, AbstractC17742ag<? super AbstractC7932m> agVar) {
            this.f25942a = adapterView;
            this.f25943b = agVar;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            if (!isDisposed()) {
                this.f25943b.onNext(AbstractC7928j.m43751a(adapterView, view, i, j));
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
            if (!isDisposed()) {
                this.f25943b.onNext(AbstractC7931l.m43749a(adapterView));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25942a.setOnItemSelectedListener(null);
        }
    }
}
