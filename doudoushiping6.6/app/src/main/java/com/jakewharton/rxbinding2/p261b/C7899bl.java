package com.jakewharton.rxbinding2.p261b;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.jakewharton.rxbinding2.AbstractC7743a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.p464a.AbstractC17726a;

/* renamed from: com.jakewharton.rxbinding2.b.bl */
/* loaded from: classes4.dex */
final class C7899bl extends AbstractC7743a<AbstractC7898bk> {

    /* renamed from: a */
    private final TextView f25891a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7899bl(TextView textView) {
        this.f25891a = textView;
    }

    @Override // com.jakewharton.rxbinding2.AbstractC7743a
    /* renamed from: b */
    protected void mo43747b(AbstractC17742ag<? super AbstractC7898bk> agVar) {
        C7900a aVar = new C7900a(this.f25891a, agVar);
        agVar.onSubscribe(aVar);
        this.f25891a.addTextChangedListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public AbstractC7898bk mo43748a() {
        TextView textView = this.f25891a;
        return AbstractC7898bk.m43772a(textView, textView.getText(), 0, 0, 0);
    }

    /* renamed from: com.jakewharton.rxbinding2.b.bl$a */
    /* loaded from: classes4.dex */
    static final class C7900a extends AbstractC17726a implements TextWatcher {

        /* renamed from: a */
        private final TextView f25892a;

        /* renamed from: b */
        private final AbstractC17742ag<? super AbstractC7898bk> f25893b;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        C7900a(TextView textView, AbstractC17742ag<? super AbstractC7898bk> agVar) {
            this.f25892a = textView;
            this.f25893b = agVar;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (!isDisposed()) {
                this.f25893b.onNext(AbstractC7898bk.m43772a(this.f25892a, charSequence, i, i2, i3));
            }
        }

        @Override // io.reactivex.p464a.AbstractC17726a
        protected void onDispose() {
            this.f25892a.removeTextChangedListener(this);
        }
    }
}
