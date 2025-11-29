package b.b.a.a.b0;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class a extends m {

    /* renamed from: d  reason: collision with root package name */
    public final TextWatcher f1973d = new C0036a();

    /* renamed from: e  reason: collision with root package name */
    public final View.OnFocusChangeListener f1974e = new b();

    /* renamed from: f  reason: collision with root package name */
    public final TextInputLayout.f f1975f = new c();

    /* renamed from: g  reason: collision with root package name */
    public final TextInputLayout.g f1976g = new d();
    public AnimatorSet h;
    public ValueAnimator i;

    /* renamed from: b.b.a.a.b0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0036a implements TextWatcher {
        public C0036a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (a.this.f2003a.getSuffixText() == null) {
                a.this.e(editable.length() > 0);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            boolean z2 = true;
            boolean z3 = !TextUtils.isEmpty(((EditText) view).getText());
            a aVar = a.this;
            if (!z3 || !z) {
                z2 = false;
            }
            aVar.e(z2);
        }
    }

    /* loaded from: classes.dex */
    public class c implements TextInputLayout.f {
        public c() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
            if ((r0.getText().length() > 0) != false) goto L_0x001d;
         */
        @Override // com.google.android.material.textfield.TextInputLayout.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(com.google.android.material.textfield.TextInputLayout r5) {
            /*
                r4 = this;
                android.widget.EditText r0 = r5.getEditText()
                boolean r1 = r0.hasFocus()
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L_0x001c
                android.text.Editable r1 = r0.getText()
                int r1 = r1.length()
                if (r1 <= 0) goto L_0x0018
                r1 = 1
                goto L_0x0019
            L_0x0018:
                r1 = 0
            L_0x0019:
                if (r1 == 0) goto L_0x001c
                goto L_0x001d
            L_0x001c:
                r2 = 0
            L_0x001d:
                r5.setEndIconVisible(r2)
                r5.setEndIconCheckable(r3)
                b.b.a.a.b0.a r5 = b.b.a.a.b0.a.this
                android.view.View$OnFocusChangeListener r5 = r5.f1974e
                r0.setOnFocusChangeListener(r5)
                b.b.a.a.b0.a r5 = b.b.a.a.b0.a.this
                android.text.TextWatcher r5 = r5.f1973d
                r0.removeTextChangedListener(r5)
                b.b.a.a.b0.a r5 = b.b.a.a.b0.a.this
                android.text.TextWatcher r5 = r5.f1973d
                r0.addTextChangedListener(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: b.b.a.a.b0.a.c.a(com.google.android.material.textfield.TextInputLayout):void");
        }
    }

    /* loaded from: classes.dex */
    public class d implements TextInputLayout.g {
        public d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText != null && i == 2) {
                editText.removeTextChangedListener(a.this.f1973d);
                if (editText.getOnFocusChangeListener() == a.this.f1974e) {
                    editText.setOnFocusChangeListener(null);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Editable text = a.this.f2003a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
        }
    }

    public a(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    @Override // b.b.a.a.b0.m
    public void a() {
        this.f2003a.setEndIconDrawable(a.b.d.a.a.b(this.f2004b, R.drawable.mtrl_ic_cancel));
        TextInputLayout textInputLayout = this.f2003a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.clear_text_end_icon_content_description));
        this.f2003a.setEndIconOnClickListener(new e());
        this.f2003a.a(this.f1975f);
        this.f2003a.g0.add(this.f1976g);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(b.b.a.a.c.a.f2032d);
        ofFloat.setDuration(150L);
        ofFloat.addUpdateListener(new b.b.a.a.b0.e(this));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = b.b.a.a.c.a.f2029a;
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(100L);
        ofFloat2.addUpdateListener(new b.b.a.a.b0.d(this));
        AnimatorSet animatorSet = new AnimatorSet();
        this.h = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2);
        this.h.addListener(new b.b.a.a.b0.b(this));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration(100L);
        ofFloat3.addUpdateListener(new b.b.a.a.b0.d(this));
        this.i = ofFloat3;
        ofFloat3.addListener(new b.b.a.a.b0.c(this));
    }

    @Override // b.b.a.a.b0.m
    public void c(boolean z) {
        if (this.f2003a.getSuffixText() != null) {
            e(z);
        }
    }

    public final void e(boolean z) {
        boolean z2 = this.f2003a.l() == z;
        if (z) {
            this.i.cancel();
            this.h.start();
            if (z2) {
                this.h.end();
                return;
            }
            return;
        }
        this.h.cancel();
        this.i.start();
        if (z2) {
            this.i.end();
        }
    }
}
