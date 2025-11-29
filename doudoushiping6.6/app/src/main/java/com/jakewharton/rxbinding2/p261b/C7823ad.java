package com.jakewharton.rxbinding2.p261b;

import android.widget.CompoundButton;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.ad */
/* loaded from: classes4.dex */
final class C7823ad extends AbstractC7743a<Boolean> {

    /* renamed from: a */
    private final CompoundButton f25821a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7823ad(CompoundButton compoundButton) {
        this.f25821a = compoundButton;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super Boolean> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7824a aVar = new C7824a(this.f25821a, agVar);
            agVar.onSubscribe(aVar);
            this.f25821a.setOnCheckedChangeListener(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Boolean mo43748a() {
        return Boolean.valueOf(this.f25821a.isChecked());
    }

    /* renamed from: com.jakewharton.rxbinding2.b.ad$a */
    /* loaded from: classes4.dex */
    static final class C7824a extends AbstractC17726a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        private final CompoundButton f25822a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Boolean> f25823b;

        C7824a(CompoundButton compoundButton, AbstractC17742ag<? super Boolean> agVar) {
            this.f25822a = compoundButton;
            this.f25823b = agVar;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!isDisposed()) {
                this.f25823b.onNext(Boolean.valueOf(z));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25822a.setOnCheckedChangeListener(null);
        }
    }
}
