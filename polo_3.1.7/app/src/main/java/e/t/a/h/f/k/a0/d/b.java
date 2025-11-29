package e.t.a.h.f.k.a0.d;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import f.a.r;

/* compiled from: TextViewTextObservable.java */
/* loaded from: classes2.dex */
public final class b extends e.t.a.h.f.k.a0.a<CharSequence> {

    /* renamed from: b  reason: collision with root package name */
    public final TextView f13142b;

    /* compiled from: TextViewTextObservable.java */
    /* loaded from: classes2.dex */
    public static final class a extends f.a.x.a implements TextWatcher {

        /* renamed from: b  reason: collision with root package name */
        public final TextView f13143b;

        /* renamed from: c  reason: collision with root package name */
        public final r<? super CharSequence> f13144c;

        public a(TextView textView, r<? super CharSequence> rVar) {
            this.f13143b = textView;
            this.f13144c = rVar;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // f.a.x.a
        public void onDispose() {
            this.f13143b.removeTextChangedListener(this);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            if (!isDisposed()) {
                this.f13144c.onNext(charSequence);
            }
        }
    }

    public b(TextView textView) {
        this.f13142b = textView;
    }

    @Override // e.t.a.h.f.k.a0.a
    public void c(r<? super CharSequence> rVar) {
        a aVar = new a(this.f13142b, rVar);
        rVar.onSubscribe(aVar);
        this.f13142b.addTextChangedListener(aVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.t.a.h.f.k.a0.a
    public CharSequence l() {
        return this.f13142b.getText();
    }
}
