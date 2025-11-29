package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import io.reactivex.u;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TextViewTextObservable.java */
/* renamed from: wg  reason: default package */
/* loaded from: classes.dex */
public final class wg extends sg<CharSequence> {
    private final TextView a;

    /* compiled from: TextViewTextObservable.java */
    /* renamed from: wg$a */
    /* loaded from: classes.dex */
    static final class a extends vr implements TextWatcher {
        private final TextView a;
        private final u<? super CharSequence> b;

        a(TextView textView, u<? super CharSequence> uVar) {
            this.a = textView;
            this.b = uVar;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // defpackage.vr
        protected void onDispose() {
            this.a.removeTextChangedListener(this);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (!isDisposed()) {
                this.b.onNext(charSequence);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public wg(TextView textView) {
        this.a = textView;
    }

    @Override // defpackage.sg
    protected void a(u<? super CharSequence> uVar) {
        a aVar = new a(this.a, uVar);
        uVar.onSubscribe(aVar);
        this.a.addTextChangedListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.sg
    public CharSequence a() {
        return this.a.getText();
    }
}
