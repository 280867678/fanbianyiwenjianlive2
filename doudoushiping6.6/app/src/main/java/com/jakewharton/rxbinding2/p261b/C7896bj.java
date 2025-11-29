package com.jakewharton.rxbinding2.p261b;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.bj */
/* loaded from: classes4.dex */
final class C7896bj extends AbstractC7743a<AbstractC7895bi> {

    /* renamed from: a */
    private final TextView f25888a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7896bj(TextView textView) {
        this.f25888a = textView;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super AbstractC7895bi> agVar) {
        C7897a aVar = new C7897a(this.f25888a, agVar);
        agVar.onSubscribe(aVar);
        this.f25888a.addTextChangedListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public AbstractC7895bi mo43748a() {
        TextView textView = this.f25888a;
        return AbstractC7895bi.m43775a(textView, textView.getEditableText());
    }

    /* renamed from: com.jakewharton.rxbinding2.b.bj$a */
    /* loaded from: classes4.dex */
    static final class C7897a extends AbstractC17726a implements TextWatcher {

        /* renamed from: a */
        private final TextView f25889a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7895bi> f25890b;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        C7897a(TextView textView, AbstractC17742ag<? super AbstractC7895bi> agVar) {
            this.f25889a = textView;
            this.f25890b = agVar;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.f25890b.onNext(AbstractC7895bi.m43775a(this.f25889a, editable));
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25889a.removeTextChangedListener(this);
        }
    }
}
