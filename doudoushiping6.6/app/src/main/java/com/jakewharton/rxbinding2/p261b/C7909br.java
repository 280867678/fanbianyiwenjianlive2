package com.jakewharton.rxbinding2.p261b;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.br */
/* loaded from: classes4.dex */
public final class C7909br extends AbstractC7743a<CharSequence> {

    /* renamed from: a */
    private final TextView f25907a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7909br(TextView textView) {
        this.f25907a = textView;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super CharSequence> agVar) {
        C7910a aVar = new C7910a(this.f25907a, agVar);
        agVar.onSubscribe(aVar);
        this.f25907a.addTextChangedListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public CharSequence mo43748a() {
        return this.f25907a.getText();
    }

    /* renamed from: com.jakewharton.rxbinding2.b.br$a */
    /* loaded from: classes4.dex */
    static final class C7910a extends AbstractC17726a implements TextWatcher {

        /* renamed from: a */
        private final TextView f25908a;

        /* renamed from: b */
        private final AbstractC17742ag<? super CharSequence> f25909b;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        C7910a(TextView textView, AbstractC17742ag<? super CharSequence> agVar) {
            this.f25908a = textView;
            this.f25909b = agVar;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (!isDisposed()) {
                this.f25909b.onNext(charSequence);
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25908a.removeTextChangedListener(this);
        }
    }
}
