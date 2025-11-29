package p067e.slzhibo.library.ui.view.widget.rxbinding2.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import p067e.slzhibo.library.ui.view.widget.rxbinding2.InitialValueObservable;
import io1.reactivex.Observer;
import io1.reactivex.android.MainThreadDisposable;

/* renamed from: e.t.a.h.f.k.a0.d.b */
/* loaded from: classes2.dex */
public final class TextViewTextObservable extends InitialValueObservable<CharSequence> {

    /* renamed from: b */
    public final TextView f19065b;

    /* compiled from: TextViewTextObservable.java */
    /* renamed from: e.t.a.h.f.k.a0.d.b$a */
    /* loaded from: classes2.dex */
    public static final class C5794a extends MainThreadDisposable implements TextWatcher {

        /* renamed from: b */
        public final TextView f19066b;

        /* renamed from: c */
        public final Observer<? super CharSequence> f19067c;

        public C5794a(TextView textView, Observer<? super CharSequence> rVar) {
            this.f19066b = textView;
            this.f19067c = rVar;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // p481f.p482a.p504x.MainThreadDisposable
        public void onDispose() {
            this.f19066b.removeTextChangedListener(this);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (!isDisposed()) {
                this.f19067c.onNext(charSequence);
            }
        }
    }

    public TextViewTextObservable(TextView textView) {
        this.f19065b = textView;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p353a0.InitialValueObservable
    /* renamed from: c */
    public void mo2836c(Observer<? super CharSequence> rVar) {
        C5794a aVar = new C5794a(this.f19065b, rVar);
        rVar.onSubscribe(aVar);
        this.f19065b.addTextChangedListener(aVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p353a0.InitialValueObservable
    /* renamed from: l */
    public CharSequence mo2835l() {
        return this.f19065b.getText();
    }
}
