package com.jakewharton.rxbinding2.p261b;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.bq */
/* loaded from: classes4.dex */
final class C7907bq extends AbstractC7743a<AbstractC7906bp> {

    /* renamed from: a */
    private final TextView f25904a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7907bq(TextView textView) {
        this.f25904a = textView;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super AbstractC7906bp> agVar) {
        C7908a aVar = new C7908a(this.f25904a, agVar);
        agVar.onSubscribe(aVar);
        this.f25904a.addTextChangedListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public AbstractC7906bp mo43748a() {
        TextView textView = this.f25904a;
        return AbstractC7906bp.m43761a(textView, textView.getText(), 0, 0, 0);
    }

    /* renamed from: com.jakewharton.rxbinding2.b.bq$a */
    /* loaded from: classes4.dex */
    static final class C7908a extends AbstractC17726a implements TextWatcher {

        /* renamed from: a */
        private final TextView f25905a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7906bp> f25906b;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        C7908a(TextView textView, AbstractC17742ag<? super AbstractC7906bp> agVar) {
            this.f25905a = textView;
            this.f25906b = agVar;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (!isDisposed()) {
                this.f25906b.onNext(AbstractC7906bp.m43761a(this.f25905a, charSequence, i, i2, i3));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25905a.removeTextChangedListener(this);
        }
    }
}
