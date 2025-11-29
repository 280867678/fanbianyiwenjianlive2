package com.jakewharton.rxbinding2.p261b;

import android.widget.RadioGroup;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.ag */
/* loaded from: classes4.dex */
final class C7829ag extends AbstractC7743a<Integer> {

    /* renamed from: a */
    private final RadioGroup f25830a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7829ag(RadioGroup radioGroup) {
        this.f25830a = radioGroup;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super Integer> agVar) {
        if (C7951c.m43716a(agVar)) {
            C7830a aVar = new C7830a(this.f25830a, agVar);
            this.f25830a.setOnCheckedChangeListener(aVar);
            agVar.onSubscribe(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Integer mo43748a() {
        return Integer.valueOf(this.f25830a.getCheckedRadioButtonId());
    }

    /* renamed from: com.jakewharton.rxbinding2.b.ag$a */
    /* loaded from: classes4.dex */
    static final class C7830a extends AbstractC17726a implements RadioGroup.OnCheckedChangeListener {

        /* renamed from: a */
        private final RadioGroup f25831a;

        /* renamed from: b */
        private final AbstractC17742ag<? super Integer> f25832b;

        /* renamed from: c */
        private int f25833c = -1;

        C7830a(RadioGroup radioGroup, AbstractC17742ag<? super Integer> agVar) {
            this.f25831a = radioGroup;
            this.f25832b = agVar;
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            if (!isDisposed() && i != this.f25833c) {
                this.f25833c = i;
                this.f25832b.onNext(Integer.valueOf(i));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25831a.setOnCheckedChangeListener(null);
        }
    }
}
