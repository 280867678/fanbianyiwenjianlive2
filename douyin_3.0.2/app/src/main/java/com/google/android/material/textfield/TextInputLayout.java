package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.alipay.sdk.util.C1493g;
import com.google.android.material.C3846R;
import com.google.android.material.internal.C3932e;
import com.google.android.material.internal.C3947l;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p202a.C3850a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: c */
    public static final int f22701c = 0;

    /* renamed from: d */
    public static final int f22702d = 1;

    /* renamed from: e */
    public static final int f22703e = 2;

    /* renamed from: g */
    private static final int f22704g = 167;

    /* renamed from: h */
    private static final int f22705h = -1;

    /* renamed from: i */
    private static final String f22706i = "TextInputLayout";

    /* renamed from: A */
    private float f22707A;

    /* renamed from: B */
    private float f22708B;

    /* renamed from: C */
    private float f22709C;

    /* renamed from: D */
    private int f22710D;

    /* renamed from: E */
    private final int f22711E;

    /* renamed from: F */
    private final int f22712F;
    @ColorInt

    /* renamed from: G */
    private int f22713G;
    @ColorInt

    /* renamed from: H */
    private int f22714H;

    /* renamed from: I */
    private Drawable f22715I;

    /* renamed from: J */
    private final Rect f22716J;

    /* renamed from: K */
    private final RectF f22717K;

    /* renamed from: L */
    private Typeface f22718L;

    /* renamed from: M */
    private boolean f22719M;

    /* renamed from: N */
    private Drawable f22720N;

    /* renamed from: O */
    private CharSequence f22721O;

    /* renamed from: P */
    private CheckableImageButton f22722P;

    /* renamed from: Q */
    private boolean f22723Q;

    /* renamed from: R */
    private Drawable f22724R;

    /* renamed from: S */
    private Drawable f22725S;

    /* renamed from: T */
    private ColorStateList f22726T;

    /* renamed from: U */
    private boolean f22727U;

    /* renamed from: V */
    private PorterDuff.Mode f22728V;

    /* renamed from: W */
    private boolean f22729W;

    /* renamed from: a */
    EditText f22730a;

    /* renamed from: aa */
    private ColorStateList f22731aa;

    /* renamed from: ab */
    private ColorStateList f22732ab;
    @ColorInt

    /* renamed from: ac */
    private final int f22733ac;
    @ColorInt

    /* renamed from: ad */
    private final int f22734ad;
    @ColorInt

    /* renamed from: ae */
    private int f22735ae;
    @ColorInt

    /* renamed from: af */
    private final int f22736af;

    /* renamed from: ag */
    private boolean f22737ag;

    /* renamed from: ah */
    private boolean f22738ah;

    /* renamed from: ai */
    private ValueAnimator f22739ai;

    /* renamed from: aj */
    private boolean f22740aj;

    /* renamed from: ak */
    private boolean f22741ak;

    /* renamed from: al */
    private boolean f22742al;

    /* renamed from: b */
    boolean f22743b;

    /* renamed from: f */
    final CollapsingTextHelper f22744f;

    /* renamed from: j */
    private final FrameLayout f22745j;

    /* renamed from: k */
    private CharSequence f22746k;

    /* renamed from: l */
    private final IndicatorViewController f22747l;

    /* renamed from: m */
    private int f22748m;

    /* renamed from: n */
    private boolean f22749n;

    /* renamed from: o */
    private TextView f22750o;

    /* renamed from: p */
    private final int f22751p;

    /* renamed from: q */
    private final int f22752q;

    /* renamed from: r */
    private boolean f22753r;

    /* renamed from: s */
    private CharSequence f22754s;

    /* renamed from: t */
    private boolean f22755t;

    /* renamed from: u */
    private GradientDrawable f22756u;

    /* renamed from: v */
    private final int f22757v;

    /* renamed from: w */
    private final int f22758w;

    /* renamed from: x */
    private int f22759x;

    /* renamed from: y */
    private final int f22760y;

    /* renamed from: z */
    private float f22761z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BoxBackgroundMode {
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3846R.attr.textInputStyle);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22747l = new IndicatorViewController(this);
        this.f22716J = new Rect();
        this.f22717K = new RectF();
        this.f22744f = new CollapsingTextHelper(this);
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        this.f22745j = new FrameLayout(context);
        this.f22745j.setAddStatesFromChildren(true);
        addView(this.f22745j);
        this.f22744f.m14744a(C3850a.f21677a);
        this.f22744f.m14731b(C3850a.f21677a);
        this.f22744f.m14733b(8388659);
        TintTypedArray b = ThemeEnforcement.m14631b(context, attributeSet, C3846R.styleable.TextInputLayout, i, C3846R.style.Widget_Design_TextInputLayout, new int[0]);
        this.f22753r = b.m37790a(C3846R.styleable.TextInputLayout_hintEnabled, true);
        setHint(b.m37778d(C3846R.styleable.TextInputLayout_android_hint));
        this.f22738ah = b.m37790a(C3846R.styleable.TextInputLayout_hintAnimationEnabled, true);
        this.f22757v = context.getResources().getDimensionPixelOffset(C3846R.dimen.mtrl_textinput_box_bottom_offset);
        this.f22758w = context.getResources().getDimensionPixelOffset(C3846R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f22760y = b.m37777d(C3846R.styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.f22761z = b.m37784b(C3846R.styleable.TextInputLayout_boxCornerRadiusTopStart, 0.0f);
        this.f22707A = b.m37784b(C3846R.styleable.TextInputLayout_boxCornerRadiusTopEnd, 0.0f);
        this.f22708B = b.m37784b(C3846R.styleable.TextInputLayout_boxCornerRadiusBottomEnd, 0.0f);
        this.f22709C = b.m37784b(C3846R.styleable.TextInputLayout_boxCornerRadiusBottomStart, 0.0f);
        this.f22714H = b.m37783b(C3846R.styleable.TextInputLayout_boxBackgroundColor, 0);
        this.f22735ae = b.m37783b(C3846R.styleable.TextInputLayout_boxStrokeColor, 0);
        this.f22711E = context.getResources().getDimensionPixelSize(C3846R.dimen.mtrl_textinput_box_stroke_width_default);
        this.f22712F = context.getResources().getDimensionPixelSize(C3846R.dimen.mtrl_textinput_box_stroke_width_focused);
        this.f22710D = this.f22711E;
        setBoxBackgroundMode(b.m37795a(C3846R.styleable.TextInputLayout_boxBackgroundMode, 0));
        if (b.m37766j(C3846R.styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList g = b.m37770g(C3846R.styleable.TextInputLayout_android_textColorHint);
            this.f22732ab = g;
            this.f22731aa = g;
        }
        this.f22733ac = ContextCompat.m35928c(context, C3846R.color.mtrl_textinput_default_box_stroke_color);
        this.f22736af = ContextCompat.m35928c(context, C3846R.color.mtrl_textinput_disabled_color);
        this.f22734ad = ContextCompat.m35928c(context, C3846R.color.mtrl_textinput_hovered_box_stroke_color);
        if (b.m37769g(C3846R.styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(b.m37769g(C3846R.styleable.TextInputLayout_hintTextAppearance, 0));
        }
        int g2 = b.m37769g(C3846R.styleable.TextInputLayout_errorTextAppearance, 0);
        boolean a = b.m37790a(C3846R.styleable.TextInputLayout_errorEnabled, false);
        int g3 = b.m37769g(C3846R.styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean a2 = b.m37790a(C3846R.styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence d = b.m37778d(C3846R.styleable.TextInputLayout_helperText);
        boolean a3 = b.m37790a(C3846R.styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(b.m37795a(C3846R.styleable.TextInputLayout_counterMaxLength, -1));
        this.f22752q = b.m37769g(C3846R.styleable.TextInputLayout_counterTextAppearance, 0);
        this.f22751p = b.m37769g(C3846R.styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        this.f22719M = b.m37790a(C3846R.styleable.TextInputLayout_passwordToggleEnabled, false);
        this.f22720N = b.m37797a(C3846R.styleable.TextInputLayout_passwordToggleDrawable);
        this.f22721O = b.m37778d(C3846R.styleable.TextInputLayout_passwordToggleContentDescription);
        if (b.m37766j(C3846R.styleable.TextInputLayout_passwordToggleTint)) {
            this.f22727U = true;
            this.f22726T = b.m37770g(C3846R.styleable.TextInputLayout_passwordToggleTint);
        }
        if (b.m37766j(C3846R.styleable.TextInputLayout_passwordToggleTintMode)) {
            this.f22729W = true;
            this.f22728V = C3947l.m14626a(b.m37795a(C3846R.styleable.TextInputLayout_passwordToggleTintMode, -1), null);
        }
        b.m37776e();
        setHelperTextEnabled(a2);
        setHelperText(d);
        setHelperTextTextAppearance(g3);
        setErrorEnabled(a);
        setErrorTextAppearance(g2);
        setCounterEnabled(a3);
        m14435A();
        ViewCompat.m35228e((View) this, 2);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.f22745j.addView(view, layoutParams2);
            this.f22745j.setLayoutParams(layoutParams);
            m14404o();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    @NonNull
    private Drawable getBoxBackground() {
        int i = this.f22759x;
        if (i == 1 || i == 2) {
            return this.f22756u;
        }
        throw new IllegalStateException();
    }

    public void setBoxBackgroundMode(int i) {
        if (i != this.f22759x) {
            this.f22759x = i;
            m14406m();
        }
    }

    /* renamed from: m */
    private void m14406m() {
        m14405n();
        if (this.f22759x != 0) {
            m14404o();
        }
        m14403p();
    }

    /* renamed from: n */
    private void m14405n() {
        int i = this.f22759x;
        if (i == 0) {
            this.f22756u = null;
        } else if (i == 2 && this.f22753r && !(this.f22756u instanceof CutoutDrawable)) {
            this.f22756u = new CutoutDrawable();
        } else if (!(this.f22756u instanceof GradientDrawable)) {
            this.f22756u = new GradientDrawable();
        }
    }

    public void setBoxStrokeColor(@ColorInt int i) {
        if (this.f22735ae != i) {
            this.f22735ae = i;
            m14409j();
        }
    }

    public int getBoxStrokeColor() {
        return this.f22735ae;
    }

    public void setBoxBackgroundColorResource(@ColorRes int i) {
        setBoxBackgroundColor(ContextCompat.m35928c(getContext(), i));
    }

    public void setBoxBackgroundColor(@ColorInt int i) {
        if (this.f22714H != i) {
            this.f22714H = i;
            m14397v();
        }
    }

    public int getBoxBackgroundColor() {
        return this.f22714H;
    }

    /* renamed from: a */
    public void m14427a(@DimenRes int i, @DimenRes int i2, @DimenRes int i3, @DimenRes int i4) {
        m14429a(getContext().getResources().getDimension(i), getContext().getResources().getDimension(i2), getContext().getResources().getDimension(i3), getContext().getResources().getDimension(i4));
    }

    /* renamed from: a */
    public void m14429a(float f, float f2, float f3, float f4) {
        if (this.f22761z != f || this.f22707A != f2 || this.f22708B != f4 || this.f22709C != f3) {
            this.f22761z = f;
            this.f22707A = f2;
            this.f22708B = f4;
            this.f22709C = f3;
            m14397v();
        }
    }

    public float getBoxCornerRadiusTopStart() {
        return this.f22761z;
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.f22707A;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.f22708B;
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.f22709C;
    }

    private float[] getCornerRadiiAsArray() {
        if (!C3947l.m14625a(this)) {
            float f = this.f22761z;
            float f2 = this.f22707A;
            float f3 = this.f22708B;
            float f4 = this.f22709C;
            return new float[]{f, f, f2, f2, f3, f3, f4, f4};
        }
        float f5 = this.f22707A;
        float f6 = this.f22761z;
        float f7 = this.f22709C;
        float f8 = this.f22708B;
        return new float[]{f5, f5, f6, f6, f7, f7, f8, f8};
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.f22718L) {
            this.f22718L = typeface;
            this.f22744f.m14724c(typeface);
            this.f22747l.m14375a(typeface);
            TextView textView = this.f22750o;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    @Nullable
    public Typeface getTypeface() {
        return this.f22718L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText;
        if (this.f22746k == null || (editText = this.f22730a) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        boolean z = this.f22755t;
        this.f22755t = false;
        CharSequence hint = editText.getHint();
        this.f22730a.setHint(this.f22746k);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
        } finally {
            this.f22730a.setHint(hint);
            this.f22755t = z;
        }
    }

    private void setEditText(EditText editText) {
        if (this.f22730a == null) {
            if (!(editText instanceof TextInputEditText)) {
                Log.i(f22706i, "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f22730a = editText;
            m14406m();
            setTextInputAccessibilityDelegate(new C3992a(this));
            if (!m14394y()) {
                this.f22744f.m14724c(this.f22730a.getTypeface());
            }
            this.f22744f.m14750a(this.f22730a.getTextSize());
            int gravity = this.f22730a.getGravity();
            this.f22744f.m14733b((gravity & (-113)) | 48);
            this.f22744f.m14747a(gravity);
            this.f22730a.addTextChangedListener(new TextWatcher() { // from class: com.google.android.material.textfield.TextInputLayout.1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    TextInputLayout textInputLayout = TextInputLayout.this;
                    textInputLayout.m14422a(!textInputLayout.f22742al);
                    if (TextInputLayout.this.f22743b) {
                        TextInputLayout.this.m14428a(editable.length());
                    }
                }
            });
            if (this.f22731aa == null) {
                this.f22731aa = this.f22730a.getHintTextColors();
            }
            if (this.f22753r) {
                if (TextUtils.isEmpty(this.f22754s)) {
                    this.f22746k = this.f22730a.getHint();
                    setHint(this.f22746k);
                    this.f22730a.setHint((CharSequence) null);
                }
                this.f22755t = true;
            }
            if (this.f22750o != null) {
                m14428a(this.f22730a.getText().length());
            }
            this.f22747l.m14354d();
            m14395x();
            m14421a(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    /* renamed from: o */
    private void m14404o() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f22745j.getLayoutParams();
        int r = m14401r();
        if (r != layoutParams.topMargin) {
            layoutParams.topMargin = r;
            this.f22745j.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14422a(boolean z) {
        m14421a(z, false);
    }

    /* renamed from: a */
    private void m14421a(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f22730a;
        boolean z3 = true;
        boolean z4 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.f22730a;
        if (editText2 == null || !editText2.hasFocus()) {
            z3 = false;
        }
        boolean h = this.f22747l.m14347h();
        ColorStateList colorStateList2 = this.f22731aa;
        if (colorStateList2 != null) {
            this.f22744f.m14743a(colorStateList2);
            this.f22744f.m14730b(this.f22731aa);
        }
        if (!isEnabled) {
            this.f22744f.m14743a(ColorStateList.valueOf(this.f22736af));
            this.f22744f.m14730b(ColorStateList.valueOf(this.f22736af));
        } else if (h) {
            this.f22744f.m14743a(this.f22747l.m14341n());
        } else if (this.f22749n && (textView = this.f22750o) != null) {
            this.f22744f.m14743a(textView.getTextColors());
        } else if (z3 && (colorStateList = this.f22732ab) != null) {
            this.f22744f.m14743a(colorStateList);
        }
        if (z4 || (isEnabled() && (z3 || h))) {
            if (z2 || this.f22737ag) {
                m14417c(z);
            }
        } else if (z2 || !this.f22737ag) {
            m14415d(z);
        }
    }

    @Nullable
    public EditText getEditText() {
        return this.f22730a;
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.f22753r) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f22754s)) {
            this.f22754s = charSequence;
            this.f22744f.m14737a(charSequence);
            if (!this.f22737ag) {
                m14433C();
            }
        }
    }

    @Nullable
    public CharSequence getHint() {
        if (this.f22753r) {
            return this.f22754s;
        }
        return null;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f22753r) {
            this.f22753r = z;
            if (!this.f22753r) {
                this.f22755t = false;
                if (!TextUtils.isEmpty(this.f22754s) && TextUtils.isEmpty(this.f22730a.getHint())) {
                    this.f22730a.setHint(this.f22754s);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f22730a.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f22754s)) {
                        setHint(hint);
                    }
                    this.f22730a.setHint((CharSequence) null);
                }
                this.f22755t = true;
            }
            if (this.f22730a != null) {
                m14404o();
            }
        }
    }

    /* renamed from: a */
    public boolean m14431a() {
        return this.f22753r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m14420b() {
        return this.f22755t;
    }

    public void setHintTextAppearance(@StyleRes int i) {
        this.f22744f.m14725c(i);
        this.f22732ab = this.f22744f.m14705p();
        if (this.f22730a != null) {
            m14422a(false);
            m14404o();
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.f22731aa = colorStateList;
        this.f22732ab = colorStateList;
        if (this.f22730a != null) {
            m14422a(false);
        }
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.f22731aa;
    }

    public void setErrorEnabled(boolean z) {
        this.f22747l.m14363a(z);
    }

    public void setErrorTextAppearance(@StyleRes int i) {
        this.f22747l.m14361b(i);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.f22747l.m14376a(colorStateList);
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.f22747l.m14342m();
    }

    public void setHelperTextTextAppearance(@StyleRes int i) {
        this.f22747l.m14355c(i);
    }

    /* renamed from: c */
    public boolean m14418c() {
        return this.f22747l.m14352e();
    }

    public void setHelperTextEnabled(boolean z) {
        this.f22747l.m14357b(z);
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (!m14416d()) {
                setHelperTextEnabled(true);
            }
            this.f22747l.m14365a(charSequence);
        } else if (m14416d()) {
            setHelperTextEnabled(false);
        }
    }

    /* renamed from: d */
    public boolean m14416d() {
        return this.f22747l.m14350f();
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.f22747l.m14360b(colorStateList);
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        return this.f22747l.m14340o();
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.f22747l.m14352e()) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.f22747l.m14358b(charSequence);
        } else {
            this.f22747l.m14362b();
        }
    }

    public void setCounterEnabled(boolean z) {
        if (this.f22743b != z) {
            if (z) {
                this.f22750o = new AppCompatTextView(getContext());
                this.f22750o.setId(C3846R.C3848id.textinput_counter);
                Typeface typeface = this.f22718L;
                if (typeface != null) {
                    this.f22750o.setTypeface(typeface);
                }
                this.f22750o.setMaxLines(1);
                m14424a(this.f22750o, this.f22752q);
                this.f22747l.m14372a(this.f22750o, 2);
                EditText editText = this.f22730a;
                if (editText == null) {
                    m14428a(0);
                } else {
                    m14428a(editText.getText().length());
                }
            } else {
                this.f22747l.m14359b(this.f22750o, 2);
                this.f22750o = null;
            }
            this.f22743b = z;
        }
    }

    /* renamed from: e */
    public boolean m14414e() {
        return this.f22743b;
    }

    public void setCounterMaxLength(int i) {
        if (this.f22748m != i) {
            if (i > 0) {
                this.f22748m = i;
            } else {
                this.f22748m = -1;
            }
            if (this.f22743b) {
                EditText editText = this.f22730a;
                m14428a(editText == null ? 0 : editText.getText().length());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m14425a(this, z);
        super.setEnabled(z);
    }

    /* renamed from: a */
    private static void m14425a(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m14425a((ViewGroup) childAt, z);
            }
        }
    }

    public int getCounterMaxLength() {
        return this.f22748m;
    }

    @Nullable
    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.f22743b || !this.f22749n || (textView = this.f22750o) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    /* renamed from: a */
    void m14428a(int i) {
        boolean z = this.f22749n;
        if (this.f22748m == -1) {
            this.f22750o.setText(String.valueOf(i));
            this.f22750o.setContentDescription(null);
            this.f22749n = false;
        } else {
            if (ViewCompat.m35180v(this.f22750o) == 1) {
                ViewCompat.m35207j((View) this.f22750o, 0);
            }
            this.f22749n = i > this.f22748m;
            boolean z2 = this.f22749n;
            if (z != z2) {
                m14424a(this.f22750o, z2 ? this.f22751p : this.f22752q);
                if (this.f22749n) {
                    ViewCompat.m35207j((View) this.f22750o, 1);
                }
            }
            this.f22750o.setText(getContext().getString(C3846R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.f22748m)));
            this.f22750o.setContentDescription(getContext().getString(C3846R.string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(this.f22748m)));
        }
        if (this.f22730a != null && z != this.f22749n) {
            m14422a(false);
            m14409j();
            m14413f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L_0x001a;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m14424a(android.widget.TextView r3, @androidx.annotation.StyleRes int r4) {
        /*
            r2 = this;
            r0 = 1
            androidx.core.widget.TextViewCompat.m34561a(r3, r4)     // Catch: Exception -> 0x001a
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: Exception -> 0x001a
            r1 = 23
            if (r4 < r1) goto L_0x0018
            android.content.res.ColorStateList r4 = r3.getTextColors()     // Catch: Exception -> 0x001a
            int r4 = r4.getDefaultColor()     // Catch: Exception -> 0x001a
            r1 = -65281(0xffffffffffff00ff, float:NaN)
            if (r4 != r1) goto L_0x0018
            goto L_0x001a
        L_0x0018:
            r4 = 0
            r0 = 0
        L_0x001a:
            if (r0 == 0) goto L_0x002e
            int r4 = com.google.android.material.C3846R.style.TextAppearance_AppCompat_Caption
            androidx.core.widget.TextViewCompat.m34561a(r3, r4)
            android.content.Context r4 = r2.getContext()
            int r0 = com.google.android.material.C3846R.color.design_error
            int r4 = androidx.core.content.ContextCompat.m35928c(r4, r0)
            r3.setTextColor(r4)
        L_0x002e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m14424a(android.widget.TextView, int):void");
    }

    /* renamed from: p */
    private void m14403p() {
        if (this.f22759x != 0 && this.f22756u != null && this.f22730a != null && getRight() != 0) {
            int left = this.f22730a.getLeft();
            int q = m14402q();
            int right = this.f22730a.getRight();
            int bottom = this.f22730a.getBottom() + this.f22757v;
            if (this.f22759x == 2) {
                int i = this.f22712F;
                left += i / 2;
                q -= i / 2;
                right -= i / 2;
                bottom += i / 2;
            }
            this.f22756u.setBounds(left, q, right, bottom);
            m14397v();
            m14399t();
        }
    }

    /* renamed from: q */
    private int m14402q() {
        EditText editText = this.f22730a;
        if (editText == null) {
            return 0;
        }
        switch (this.f22759x) {
            case 1:
                return editText.getTop();
            case 2:
                return editText.getTop() + m14401r();
            default:
                return 0;
        }
    }

    /* renamed from: r */
    private int m14401r() {
        if (!this.f22753r) {
            return 0;
        }
        switch (this.f22759x) {
            case 0:
            case 1:
                return (int) this.f22744f.m14735b();
            case 2:
                return (int) (this.f22744f.m14735b() / 2.0f);
            default:
                return 0;
        }
    }

    /* renamed from: s */
    private int m14400s() {
        switch (this.f22759x) {
            case 1:
                return getBoxBackground().getBounds().top + this.f22760y;
            case 2:
                return getBoxBackground().getBounds().top - m14401r();
            default:
                return getPaddingTop();
        }
    }

    /* renamed from: t */
    private void m14399t() {
        Drawable background;
        EditText editText = this.f22730a;
        if (editText != null && (background = editText.getBackground()) != null) {
            if (DrawableUtils.m37511c(background)) {
                background = background.mutate();
            }
            DescendantOffsetUtils.m14697b(this, this.f22730a, new Rect());
            Rect bounds = background.getBounds();
            if (bounds.left != bounds.right) {
                Rect rect = new Rect();
                background.getPadding(rect);
                background.setBounds(bounds.left - rect.left, bounds.top, bounds.right + (rect.right * 2), this.f22730a.getBottom());
            }
        }
    }

    /* renamed from: u */
    private void m14398u() {
        switch (this.f22759x) {
            case 1:
                this.f22710D = 0;
                return;
            case 2:
                if (this.f22735ae == 0) {
                    this.f22735ae = this.f22732ab.getColorForState(getDrawableState(), this.f22732ab.getDefaultColor());
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: v */
    private void m14397v() {
        int i;
        Drawable drawable;
        if (this.f22756u != null) {
            m14398u();
            EditText editText = this.f22730a;
            if (editText != null && this.f22759x == 2) {
                if (editText.getBackground() != null) {
                    this.f22715I = this.f22730a.getBackground();
                }
                ViewCompat.m35300a(this.f22730a, (Drawable) null);
            }
            EditText editText2 = this.f22730a;
            if (!(editText2 == null || this.f22759x != 1 || (drawable = this.f22715I) == null)) {
                ViewCompat.m35300a(editText2, drawable);
            }
            int i2 = this.f22710D;
            if (i2 > -1 && (i = this.f22713G) != 0) {
                this.f22756u.setStroke(i2, i);
            }
            this.f22756u.setCornerRadii(getCornerRadiiAsArray());
            this.f22756u.setColor(this.f22714H);
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m14413f() {
        Drawable background;
        TextView textView;
        EditText editText = this.f22730a;
        if (editText != null && (background = editText.getBackground()) != null) {
            m14396w();
            if (DrawableUtils.m37511c(background)) {
                background = background.mutate();
            }
            if (this.f22747l.m14347h()) {
                background.setColorFilter(AppCompatDrawableManager.m37690a(this.f22747l.m14342m(), PorterDuff.Mode.SRC_IN));
            } else if (!this.f22749n || (textView = this.f22750o) == null) {
                DrawableCompat.m35678f(background);
                this.f22730a.refreshDrawableState();
            } else {
                background.setColorFilter(AppCompatDrawableManager.m37690a(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    /* renamed from: w */
    private void m14396w() {
        Drawable background;
        int i = Build.VERSION.SDK_INT;
        if ((i == 21 || i == 22) && (background = this.f22730a.getBackground()) != null && !this.f22740aj) {
            Drawable newDrawable = background.getConstantState().newDrawable();
            if (background instanceof DrawableContainer) {
                this.f22740aj = C3932e.m14696a((DrawableContainer) background, newDrawable.getConstantState());
            }
            if (!this.f22740aj) {
                ViewCompat.m35300a(this.f22730a, newDrawable);
                this.f22740aj = true;
                m14406m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.textfield.TextInputLayout.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        CharSequence f22765a;

        /* renamed from: b */
        boolean f22766b;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f22765a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f22766b = parcel.readInt() != 1 ? false : true;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.f22765a, parcel, i);
            parcel.writeInt(this.f22766b ? 1 : 0);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f22765a) + C1493g.f10008d;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.f22747l.m14347h()) {
            savedState.f22765a = getError();
        }
        savedState.f22766b = this.f22723Q;
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.f22765a);
        if (savedState.f22766b) {
            m14419b(true);
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f22742al = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f22742al = false;
    }

    @Nullable
    public CharSequence getError() {
        if (this.f22747l.m14352e()) {
            return this.f22747l.m14344k();
        }
        return null;
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.f22747l.m14350f()) {
            return this.f22747l.m14343l();
        }
        return null;
    }

    /* renamed from: g */
    public boolean m14412g() {
        return this.f22738ah;
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f22738ah = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        GradientDrawable gradientDrawable = this.f22756u;
        if (gradientDrawable != null) {
            gradientDrawable.draw(canvas);
        }
        super.draw(canvas);
        if (this.f22753r) {
            this.f22744f.m14742a(canvas);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m14395x();
        super.onMeasure(i, i2);
    }

    /* renamed from: x */
    private void m14395x() {
        if (this.f22730a != null) {
            if (m14393z()) {
                if (this.f22722P == null) {
                    this.f22722P = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C3846R.C3849layout.design_text_input_password_icon, (ViewGroup) this.f22745j, false);
                    this.f22722P.setImageDrawable(this.f22720N);
                    this.f22722P.setContentDescription(this.f22721O);
                    this.f22745j.addView(this.f22722P);
                    this.f22722P.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.textfield.TextInputLayout.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            TextInputLayout.this.m14419b(false);
                        }
                    });
                }
                EditText editText = this.f22730a;
                if (editText != null && ViewCompat.m35345E(editText) <= 0) {
                    this.f22730a.setMinimumHeight(ViewCompat.m35345E(this.f22722P));
                }
                this.f22722P.setVisibility(0);
                this.f22722P.setChecked(this.f22723Q);
                if (this.f22724R == null) {
                    this.f22724R = new ColorDrawable();
                }
                this.f22724R.setBounds(0, 0, this.f22722P.getMeasuredWidth(), 1);
                Drawable[] c = TextViewCompat.m34545c(this.f22730a);
                if (c[2] != this.f22724R) {
                    this.f22725S = c[2];
                }
                TextViewCompat.m34557a(this.f22730a, c[0], c[1], this.f22724R, c[3]);
                this.f22722P.setPadding(this.f22730a.getPaddingLeft(), this.f22730a.getPaddingTop(), this.f22730a.getPaddingRight(), this.f22730a.getPaddingBottom());
                return;
            }
            CheckableImageButton checkableImageButton = this.f22722P;
            if (checkableImageButton != null && checkableImageButton.getVisibility() == 0) {
                this.f22722P.setVisibility(8);
            }
            if (this.f22724R != null) {
                Drawable[] c2 = TextViewCompat.m34545c(this.f22730a);
                if (c2[2] == this.f22724R) {
                    TextViewCompat.m34557a(this.f22730a, c2[0], c2[1], this.f22725S, c2[3]);
                    this.f22724R = null;
                }
            }
        }
    }

    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? AppCompatResources.m38901b(getContext(), i) : null);
    }

    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.f22720N = drawable;
        CheckableImageButton checkableImageButton = this.f22722P;
        if (checkableImageButton != null) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void setPasswordVisibilityToggleContentDescription(@StringRes int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.f22721O = charSequence;
        CheckableImageButton checkableImageButton = this.f22722P;
        if (checkableImageButton != null) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    @Nullable
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f22720N;
    }

    @Nullable
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f22721O;
    }

    /* renamed from: h */
    public boolean m14411h() {
        return this.f22719M;
    }

    public void setPasswordVisibilityToggleEnabled(boolean z) {
        EditText editText;
        if (this.f22719M != z) {
            this.f22719M = z;
            if (!z && this.f22723Q && (editText = this.f22730a) != null) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.f22723Q = false;
            m14395x();
        }
    }

    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.f22726T = colorStateList;
        this.f22727U = true;
        m14435A();
    }

    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.f22728V = mode;
        this.f22729W = true;
        m14435A();
    }

    /* renamed from: b */
    public void m14419b(boolean z) {
        if (this.f22719M) {
            int selectionEnd = this.f22730a.getSelectionEnd();
            if (m14394y()) {
                this.f22730a.setTransformationMethod(null);
                this.f22723Q = true;
            } else {
                this.f22730a.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.f22723Q = false;
            }
            this.f22722P.setChecked(this.f22723Q);
            if (z) {
                this.f22722P.jumpDrawablesToCurrentState();
            }
            this.f22730a.setSelection(selectionEnd);
        }
    }

    public void setTextInputAccessibilityDelegate(C3992a aVar) {
        EditText editText = this.f22730a;
        if (editText != null) {
            ViewCompat.m35291a(editText, aVar);
        }
    }

    /* renamed from: y */
    private boolean m14394y() {
        EditText editText = this.f22730a;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* renamed from: z */
    private boolean m14393z() {
        return this.f22719M && (m14394y() || this.f22723Q);
    }

    /* renamed from: A */
    private void m14435A() {
        if (this.f22720N == null) {
            return;
        }
        if (this.f22727U || this.f22729W) {
            this.f22720N = DrawableCompat.m35677g(this.f22720N).mutate();
            if (this.f22727U) {
                DrawableCompat.m35688a(this.f22720N, this.f22726T);
            }
            if (this.f22729W) {
                DrawableCompat.m35685a(this.f22720N, this.f22728V);
            }
            CheckableImageButton checkableImageButton = this.f22722P;
            if (checkableImageButton != null) {
                Drawable drawable = checkableImageButton.getDrawable();
                Drawable drawable2 = this.f22720N;
                if (drawable != drawable2) {
                    this.f22722P.setImageDrawable(drawable2);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EditText editText;
        super.onLayout(z, i, i2, i3, i4);
        if (this.f22756u != null) {
            m14403p();
        }
        if (this.f22753r && (editText = this.f22730a) != null) {
            Rect rect = this.f22716J;
            DescendantOffsetUtils.m14697b(this, editText, rect);
            int compoundPaddingLeft = rect.left + this.f22730a.getCompoundPaddingLeft();
            int compoundPaddingRight = rect.right - this.f22730a.getCompoundPaddingRight();
            int s = m14400s();
            this.f22744f.m14745a(compoundPaddingLeft, rect.top + this.f22730a.getCompoundPaddingTop(), compoundPaddingRight, rect.bottom - this.f22730a.getCompoundPaddingBottom());
            this.f22744f.m14732b(compoundPaddingLeft, s, compoundPaddingRight, (i4 - i2) - getPaddingBottom());
            this.f22744f.m14708m();
            if (m14434B() && !this.f22737ag) {
                m14433C();
            }
        }
    }

    /* renamed from: c */
    private void m14417c(boolean z) {
        ValueAnimator valueAnimator = this.f22739ai;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f22739ai.cancel();
        }
        if (!z || !this.f22738ah) {
            this.f22744f.m14726c(1.0f);
        } else {
            m14430a(1.0f);
        }
        this.f22737ag = false;
        if (m14434B()) {
            m14433C();
        }
    }

    /* renamed from: B */
    private boolean m14434B() {
        return this.f22753r && !TextUtils.isEmpty(this.f22754s) && (this.f22756u instanceof CutoutDrawable);
    }

    /* renamed from: C */
    private void m14433C() {
        if (m14434B()) {
            RectF rectF = this.f22717K;
            this.f22744f.m14740a(rectF);
            m14426a(rectF);
            ((CutoutDrawable) this.f22756u).m14386a(rectF);
        }
    }

    /* renamed from: D */
    private void m14432D() {
        if (m14434B()) {
            ((CutoutDrawable) this.f22756u).m14384b();
        }
    }

    /* renamed from: a */
    private void m14426a(RectF rectF) {
        rectF.left -= this.f22758w;
        rectF.top -= this.f22758w;
        rectF.right += this.f22758w;
        rectF.bottom += this.f22758w;
    }

    @VisibleForTesting
    /* renamed from: i */
    boolean m14410i() {
        return m14434B() && ((CutoutDrawable) this.f22756u).m14389a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (!this.f22741ak) {
            boolean z = true;
            this.f22741ak = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            if (!ViewCompat.m35274ae(this) || !isEnabled()) {
                z = false;
            }
            m14422a(z);
            m14413f();
            m14403p();
            m14409j();
            CollapsingTextHelper cVar = this.f22744f;
            if (cVar != null ? cVar.m14736a(drawableState) | false : false) {
                invalidate();
            }
            this.f22741ak = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m14409j() {
        TextView textView;
        if (this.f22756u != null && this.f22759x != 0) {
            EditText editText = this.f22730a;
            boolean z = true;
            boolean z2 = editText != null && editText.hasFocus();
            EditText editText2 = this.f22730a;
            if (editText2 == null || !editText2.isHovered()) {
                z = false;
            }
            if (this.f22759x == 2) {
                if (!isEnabled()) {
                    this.f22713G = this.f22736af;
                } else if (this.f22747l.m14347h()) {
                    this.f22713G = this.f22747l.m14342m();
                } else if (this.f22749n && (textView = this.f22750o) != null) {
                    this.f22713G = textView.getCurrentTextColor();
                } else if (z2) {
                    this.f22713G = this.f22735ae;
                } else if (z) {
                    this.f22713G = this.f22734ad;
                } else {
                    this.f22713G = this.f22733ac;
                }
                if ((z || z2) && isEnabled()) {
                    this.f22710D = this.f22712F;
                } else {
                    this.f22710D = this.f22711E;
                }
                m14397v();
            }
        }
    }

    /* renamed from: d */
    private void m14415d(boolean z) {
        ValueAnimator valueAnimator = this.f22739ai;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f22739ai.cancel();
        }
        if (!z || !this.f22738ah) {
            this.f22744f.m14726c(0.0f);
        } else {
            m14430a(0.0f);
        }
        if (m14434B() && ((CutoutDrawable) this.f22756u).m14389a()) {
            m14432D();
        }
        this.f22737ag = true;
    }

    @VisibleForTesting
    /* renamed from: a */
    void m14430a(float f) {
        if (this.f22744f.m14712i() != f) {
            if (this.f22739ai == null) {
                this.f22739ai = new ValueAnimator();
                this.f22739ai.setInterpolator(C3850a.f21678b);
                this.f22739ai.setDuration(167L);
                this.f22739ai.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.TextInputLayout.3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        TextInputLayout.this.f22744f.m14726c(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                });
            }
            this.f22739ai.setFloatValues(this.f22744f.m14712i(), f);
            this.f22739ai.start();
        }
    }

    @VisibleForTesting
    /* renamed from: k */
    final boolean m14408k() {
        return this.f22737ag;
    }

    @VisibleForTesting
    /* renamed from: l */
    final boolean m14407l() {
        return this.f22747l.m14346i();
    }

    @VisibleForTesting
    final int getHintCurrentCollapsedTextColor() {
        return this.f22744f.m14709l();
    }

    @VisibleForTesting
    final float getHintCollapsedTextHeight() {
        return this.f22744f.m14735b();
    }

    @VisibleForTesting
    final int getErrorTextCurrentColor() {
        return this.f22747l.m14342m();
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$a */
    /* loaded from: classes.dex */
    public static class C3992a extends AccessibilityDelegateCompat {

        /* renamed from: a */
        private final TextInputLayout f22767a;

        public C3992a(TextInputLayout textInputLayout) {
            this.f22767a = textInputLayout;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            EditText editText = this.f22767a.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f22767a.getHint();
            CharSequence error = this.f22767a.getError();
            CharSequence counterOverflowDescription = this.f22767a.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !TextUtils.isEmpty(error);
            boolean z4 = false;
            boolean z5 = z3 || !TextUtils.isEmpty(counterOverflowDescription);
            if (z) {
                dVar.m35056c((CharSequence) text);
            } else if (z2) {
                dVar.m35056c(hint);
            }
            if (z2) {
                dVar.m35033f(hint);
                if (!z && z2) {
                    z4 = true;
                }
                dVar.m34983u(z4);
            }
            if (z5) {
                if (!z3) {
                    error = counterOverflowDescription;
                }
                dVar.m35027g(error);
                dVar.m34997n(true);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            EditText editText = this.f22767a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            if (TextUtils.isEmpty(text)) {
                text = this.f22767a.getHint();
            }
            if (!TextUtils.isEmpty(text)) {
                accessibilityEvent.getText().add(text);
            }
        }
    }
}
