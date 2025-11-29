package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public class ClearTextEndIconDelegate extends EndIconDelegate {

    /* renamed from: d */
    public final TextWatcher f23726d = new TextWatcher() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.1
        @Override // android.text.TextWatcher
        public void afterTextChanged(@NonNull Editable editable) {
            if (ClearTextEndIconDelegate.this.f23753a.getSuffixText() == null) {
                ClearTextEndIconDelegate clearTextEndIconDelegate = ClearTextEndIconDelegate.this;
                clearTextEndIconDelegate.m19718b(clearTextEndIconDelegate.f23753a.hasFocus() && ClearTextEndIconDelegate.m19720b(editable));
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    };

    /* renamed from: e */
    public final View.OnFocusChangeListener f23727e = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.2
        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            boolean z2 = true;
            boolean z3 = !TextUtils.isEmpty(((EditText) view).getText());
            ClearTextEndIconDelegate clearTextEndIconDelegate = ClearTextEndIconDelegate.this;
            if (!z3 || !z) {
                z2 = false;
            }
            clearTextEndIconDelegate.m19718b(z2);
        }
    };

    /* renamed from: f */
    public final TextInputLayout.OnEditTextAttachedListener f23728f = new TextInputLayout.OnEditTextAttachedListener() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.3
        @Override // com.google.android.material.textfield.TextInputLayout.OnEditTextAttachedListener
        /* renamed from: a */
        public void mo19536a(@NonNull TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(editText.hasFocus() && ClearTextEndIconDelegate.m19720b(editText.getText()));
            textInputLayout.setEndIconCheckable(false);
            editText.setOnFocusChangeListener(ClearTextEndIconDelegate.this.f23727e);
            editText.removeTextChangedListener(ClearTextEndIconDelegate.this.f23726d);
            editText.addTextChangedListener(ClearTextEndIconDelegate.this.f23726d);
        }
    };

    /* renamed from: g */
    public final TextInputLayout.OnEndIconChangedListener f23729g = new TextInputLayout.OnEndIconChangedListener() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.4
        @Override // com.google.android.material.textfield.TextInputLayout.OnEndIconChangedListener
        /* renamed from: a */
        public void mo19535a(@NonNull TextInputLayout textInputLayout, int i) {
            final EditText editText = textInputLayout.getEditText();
            if (editText != null && i == 2) {
                editText.post(new Runnable() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        editText.removeTextChangedListener(ClearTextEndIconDelegate.this.f23726d);
                    }
                });
                if (editText.getOnFocusChangeListener() == ClearTextEndIconDelegate.this.f23727e) {
                    editText.setOnFocusChangeListener(null);
                }
            }
        }
    };

    /* renamed from: h */
    public AnimatorSet f23730h;

    /* renamed from: i */
    public ValueAnimator f23731i;

    public ClearTextEndIconDelegate(@NonNull TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* renamed from: c */
    public final ValueAnimator m19717c() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(AnimationUtils.f22135d);
        ofFloat.setDuration(150L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ClearTextEndIconDelegate.this.f23755c.setScaleX(floatValue);
                ClearTextEndIconDelegate.this.f23755c.setScaleY(floatValue);
            }
        });
        return ofFloat;
    }

    /* renamed from: d */
    public final void m19716d() {
        ValueAnimator c = m19717c();
        ValueAnimator a = m19721a(0.0f, 1.0f);
        this.f23730h = new AnimatorSet();
        this.f23730h.playTogether(c, a);
        this.f23730h.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ClearTextEndIconDelegate.this.f23753a.setEndIconVisible(true);
            }
        });
        this.f23731i = m19721a(1.0f, 0.0f);
        this.f23731i.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ClearTextEndIconDelegate.this.f23753a.setEndIconVisible(false);
            }
        });
    }

    /* renamed from: b */
    public final void m19718b(boolean z) {
        boolean z2 = this.f23753a.m19546q() == z;
        if (z && !this.f23730h.isRunning()) {
            this.f23731i.cancel();
            this.f23730h.start();
            if (z2) {
                this.f23730h.end();
            }
        } else if (!z) {
            this.f23730h.cancel();
            this.f23731i.start();
            if (z2) {
                this.f23731i.end();
            }
        }
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* renamed from: a */
    public void mo19626a() {
        this.f23753a.setEndIconDrawable(AppCompatResources.m42475c(this.f23754b, C3162R.C3165drawable.mtrl_ic_cancel));
        TextInputLayout textInputLayout = this.f23753a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C3162R.string.clear_text_end_icon_content_description));
        this.f23753a.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Editable text = ClearTextEndIconDelegate.this.f23753a.getEditText().getText();
                if (text != null) {
                    text.clear();
                }
                ClearTextEndIconDelegate.this.f23753a.m19537z();
            }
        });
        this.f23753a.m19580a(this.f23728f);
        this.f23753a.m19579a(this.f23729g);
        m19716d();
    }

    /* renamed from: b */
    public static boolean m19720b(@NonNull Editable editable) {
        return editable.length() > 0;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* renamed from: a */
    public void mo19674a(boolean z) {
        if (this.f23753a.getSuffixText() != null) {
            m19718b(z);
        }
    }

    /* renamed from: a */
    public final ValueAnimator m19721a(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(AnimationUtils.f22132a);
        ofFloat.setDuration(100L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                ClearTextEndIconDelegate.this.f23755c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        return ofFloat;
    }
}
