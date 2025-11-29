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
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.alipay.sdk.util.C1705g;
import com.google.android.material.C4209R;
import com.google.android.material.internal.C4295e;
import com.google.android.material.internal.C4310l;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p222a.C4213a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: c */
    public static final int f24727c = 0;

    /* renamed from: d */
    public static final int f24728d = 1;

    /* renamed from: e */
    public static final int f24729e = 2;

    /* renamed from: g */
    private static final int f24730g = 167;

    /* renamed from: h */
    private static final int f24731h = -1;

    /* renamed from: i */
    private static final String f24732i = "TextInputLayout";

    /* renamed from: A */
    private float f24733A;

    /* renamed from: B */
    private float f24734B;

    /* renamed from: C */
    private float f24735C;

    /* renamed from: D */
    private int f24736D;

    /* renamed from: E */
    private final int f24737E;

    /* renamed from: F */
    private final int f24738F;
    @ColorInt

    /* renamed from: G */
    private int f24739G;
    @ColorInt

    /* renamed from: H */
    private int f24740H;

    /* renamed from: I */
    private Drawable f24741I;

    /* renamed from: J */
    private final Rect f24742J;

    /* renamed from: K */
    private final RectF f24743K;

    /* renamed from: L */
    private Typeface f24744L;

    /* renamed from: M */
    private boolean f24745M;

    /* renamed from: N */
    private Drawable f24746N;

    /* renamed from: O */
    private CharSequence f24747O;

    /* renamed from: P */
    private CheckableImageButton f24748P;

    /* renamed from: Q */
    private boolean f24749Q;

    /* renamed from: R */
    private Drawable f24750R;

    /* renamed from: S */
    private Drawable f24751S;

    /* renamed from: T */
    private ColorStateList f24752T;

    /* renamed from: U */
    private boolean f24753U;

    /* renamed from: V */
    private PorterDuff.Mode f24754V;

    /* renamed from: W */
    private boolean f24755W;

    /* renamed from: a */
    EditText f24756a;

    /* renamed from: aa */
    private ColorStateList f24757aa;

    /* renamed from: ab */
    private ColorStateList f24758ab;
    @ColorInt

    /* renamed from: ac */
    private final int f24759ac;
    @ColorInt

    /* renamed from: ad */
    private final int f24760ad;
    @ColorInt

    /* renamed from: ae */
    private int f24761ae;
    @ColorInt

    /* renamed from: af */
    private final int f24762af;

    /* renamed from: ag */
    private boolean f24763ag;

    /* renamed from: ah */
    private boolean f24764ah;

    /* renamed from: ai */
    private ValueAnimator f24765ai;

    /* renamed from: aj */
    private boolean f24766aj;

    /* renamed from: ak */
    private boolean f24767ak;

    /* renamed from: al */
    private boolean f24768al;

    /* renamed from: b */
    boolean f24769b;

    /* renamed from: f */
    final CollapsingTextHelper f24770f;

    /* renamed from: j */
    private final FrameLayout f24771j;

    /* renamed from: k */
    private CharSequence f24772k;

    /* renamed from: l */
    private final IndicatorViewController f24773l;

    /* renamed from: m */
    private int f24774m;

    /* renamed from: n */
    private boolean f24775n;

    /* renamed from: o */
    private TextView f24776o;

    /* renamed from: p */
    private final int f24777p;

    /* renamed from: q */
    private final int f24778q;

    /* renamed from: r */
    private boolean f24779r;

    /* renamed from: s */
    private CharSequence f24780s;

    /* renamed from: t */
    private boolean f24781t;

    /* renamed from: u */
    private GradientDrawable f24782u;

    /* renamed from: v */
    private final int f24783v;

    /* renamed from: w */
    private final int f24784w;

    /* renamed from: x */
    private int f24785x;

    /* renamed from: y */
    private final int f24786y;

    /* renamed from: z */
    private float f24787z;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface BoxBackgroundMode {
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4209R.attr.textInputStyle);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24773l = new IndicatorViewController(this);
        this.f24742J = new Rect();
        this.f24743K = new RectF();
        this.f24770f = new CollapsingTextHelper(this);
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        this.f24771j = new FrameLayout(context);
        this.f24771j.setAddStatesFromChildren(true);
        addView(this.f24771j);
        this.f24770f.m17329a(C4213a.f23703a);
        this.f24770f.m17316b(C4213a.f23703a);
        this.f24770f.m17318b(8388659);
        TintTypedArray b = ThemeEnforcement.m17216b(context, attributeSet, C4209R.styleable.TextInputLayout, i, C4209R.style.Widget_Design_TextInputLayout, new int[0]);
        this.f24779r = b.m42711a(C4209R.styleable.TextInputLayout_hintEnabled, true);
        setHint(b.m42699d(C4209R.styleable.TextInputLayout_android_hint));
        this.f24764ah = b.m42711a(C4209R.styleable.TextInputLayout_hintAnimationEnabled, true);
        this.f24783v = context.getResources().getDimensionPixelOffset(C4209R.dimen.mtrl_textinput_box_bottom_offset);
        this.f24784w = context.getResources().getDimensionPixelOffset(C4209R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f24786y = b.m42698d(C4209R.styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.f24787z = b.m42705b(C4209R.styleable.TextInputLayout_boxCornerRadiusTopStart, 0.0f);
        this.f24733A = b.m42705b(C4209R.styleable.TextInputLayout_boxCornerRadiusTopEnd, 0.0f);
        this.f24734B = b.m42705b(C4209R.styleable.TextInputLayout_boxCornerRadiusBottomEnd, 0.0f);
        this.f24735C = b.m42705b(C4209R.styleable.TextInputLayout_boxCornerRadiusBottomStart, 0.0f);
        this.f24740H = b.m42704b(C4209R.styleable.TextInputLayout_boxBackgroundColor, 0);
        this.f24761ae = b.m42704b(C4209R.styleable.TextInputLayout_boxStrokeColor, 0);
        this.f24737E = context.getResources().getDimensionPixelSize(C4209R.dimen.mtrl_textinput_box_stroke_width_default);
        this.f24738F = context.getResources().getDimensionPixelSize(C4209R.dimen.mtrl_textinput_box_stroke_width_focused);
        this.f24736D = this.f24737E;
        setBoxBackgroundMode(b.m42716a(C4209R.styleable.TextInputLayout_boxBackgroundMode, 0));
        if (b.m42686j(C4209R.styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList g = b.m42690g(C4209R.styleable.TextInputLayout_android_textColorHint);
            this.f24758ab = g;
            this.f24757aa = g;
        }
        this.f24759ac = ContextCompat.m39724c(context, C4209R.color.mtrl_textinput_default_box_stroke_color);
        this.f24762af = ContextCompat.m39724c(context, C4209R.color.mtrl_textinput_disabled_color);
        this.f24760ad = ContextCompat.m39724c(context, C4209R.color.mtrl_textinput_hovered_box_stroke_color);
        if (b.m42689g(C4209R.styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(b.m42689g(C4209R.styleable.TextInputLayout_hintTextAppearance, 0));
        }
        int g2 = b.m42689g(C4209R.styleable.TextInputLayout_errorTextAppearance, 0);
        boolean a = b.m42711a(C4209R.styleable.TextInputLayout_errorEnabled, false);
        int g3 = b.m42689g(C4209R.styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean a2 = b.m42711a(C4209R.styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence d = b.m42699d(C4209R.styleable.TextInputLayout_helperText);
        boolean a3 = b.m42711a(C4209R.styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(b.m42716a(C4209R.styleable.TextInputLayout_counterMaxLength, -1));
        this.f24778q = b.m42689g(C4209R.styleable.TextInputLayout_counterTextAppearance, 0);
        this.f24777p = b.m42689g(C4209R.styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        this.f24745M = b.m42711a(C4209R.styleable.TextInputLayout_passwordToggleEnabled, false);
        this.f24746N = b.m42718a(C4209R.styleable.TextInputLayout_passwordToggleDrawable);
        this.f24747O = b.m42699d(C4209R.styleable.TextInputLayout_passwordToggleContentDescription);
        if (b.m42686j(C4209R.styleable.TextInputLayout_passwordToggleTint)) {
            this.f24753U = true;
            this.f24752T = b.m42690g(C4209R.styleable.TextInputLayout_passwordToggleTint);
        }
        if (b.m42686j(C4209R.styleable.TextInputLayout_passwordToggleTintMode)) {
            this.f24755W = true;
            this.f24754V = C4310l.m17211a(b.m42716a(C4209R.styleable.TextInputLayout_passwordToggleTintMode, -1), null);
        }
        b.m42694f();
        setHelperTextEnabled(a2);
        setHelperText(d);
        setHelperTextTextAppearance(g3);
        setErrorEnabled(a);
        setErrorTextAppearance(g2);
        setCounterEnabled(a3);
        m17020A();
        ViewCompat.m38990e((View) this, 2);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.f24771j.addView(view, layoutParams2);
            this.f24771j.setLayoutParams(layoutParams);
            m16989o();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    @NonNull
    private Drawable getBoxBackground() {
        int i = this.f24785x;
        if (i == 1 || i == 2) {
            return this.f24782u;
        }
        throw new IllegalStateException();
    }

    public void setBoxBackgroundMode(int i) {
        if (i != this.f24785x) {
            this.f24785x = i;
            m16991m();
        }
    }

    /* renamed from: m */
    private void m16991m() {
        m16990n();
        if (this.f24785x != 0) {
            m16989o();
        }
        m16988p();
    }

    /* renamed from: n */
    private void m16990n() {
        int i = this.f24785x;
        if (i == 0) {
            this.f24782u = null;
        } else if (i == 2 && this.f24779r && !(this.f24782u instanceof CutoutDrawable)) {
            this.f24782u = new CutoutDrawable();
        } else if (!(this.f24782u instanceof GradientDrawable)) {
            this.f24782u = new GradientDrawable();
        }
    }

    public void setBoxStrokeColor(@ColorInt int i) {
        if (this.f24761ae != i) {
            this.f24761ae = i;
            m16994j();
        }
    }

    public int getBoxStrokeColor() {
        return this.f24761ae;
    }

    public void setBoxBackgroundColorResource(@ColorRes int i) {
        setBoxBackgroundColor(ContextCompat.m39724c(getContext(), i));
    }

    public void setBoxBackgroundColor(@ColorInt int i) {
        if (this.f24740H != i) {
            this.f24740H = i;
            m16982v();
        }
    }

    public int getBoxBackgroundColor() {
        return this.f24740H;
    }

    /* renamed from: a */
    public void m17012a(@DimenRes int i, @DimenRes int i2, @DimenRes int i3, @DimenRes int i4) {
        m17014a(getContext().getResources().getDimension(i), getContext().getResources().getDimension(i2), getContext().getResources().getDimension(i3), getContext().getResources().getDimension(i4));
    }

    /* renamed from: a */
    public void m17014a(float f, float f2, float f3, float f4) {
        if (this.f24787z != f || this.f24733A != f2 || this.f24734B != f4 || this.f24735C != f3) {
            this.f24787z = f;
            this.f24733A = f2;
            this.f24734B = f4;
            this.f24735C = f3;
            m16982v();
        }
    }

    public float getBoxCornerRadiusTopStart() {
        return this.f24787z;
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.f24733A;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.f24734B;
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.f24735C;
    }

    private float[] getCornerRadiiAsArray() {
        if (!C4310l.m17210a(this)) {
            float f = this.f24787z;
            float f2 = this.f24733A;
            float f3 = this.f24734B;
            float f4 = this.f24735C;
            return new float[]{f, f, f2, f2, f3, f3, f4, f4};
        }
        float f5 = this.f24733A;
        float f6 = this.f24787z;
        float f7 = this.f24735C;
        float f8 = this.f24734B;
        return new float[]{f5, f5, f6, f6, f7, f7, f8, f8};
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.f24744L) {
            this.f24744L = typeface;
            this.f24770f.m17309c(typeface);
            this.f24773l.m16960a(typeface);
            TextView textView = this.f24776o;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    @Nullable
    public Typeface getTypeface() {
        return this.f24744L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText;
        if (this.f24772k == null || (editText = this.f24756a) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        boolean z = this.f24781t;
        this.f24781t = false;
        CharSequence hint = editText.getHint();
        this.f24756a.setHint(this.f24772k);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
        } finally {
            this.f24756a.setHint(hint);
            this.f24781t = z;
        }
    }

    private void setEditText(EditText editText) {
        if (this.f24756a == null) {
            if (!(editText instanceof TextInputEditText)) {
                Log.i(f24732i, "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f24756a = editText;
            m16991m();
            setTextInputAccessibilityDelegate(new C4355a(this));
            if (!m16979y()) {
                this.f24770f.m17309c(this.f24756a.getTypeface());
            }
            this.f24770f.m17335a(this.f24756a.getTextSize());
            int gravity = this.f24756a.getGravity();
            this.f24770f.m17318b((gravity & (-113)) | 48);
            this.f24770f.m17332a(gravity);
            this.f24756a.addTextChangedListener(new TextWatcher() { // from class: com.google.android.material.textfield.TextInputLayout.1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    TextInputLayout textInputLayout = TextInputLayout.this;
                    textInputLayout.m17007a(!textInputLayout.f24768al);
                    if (TextInputLayout.this.f24769b) {
                        TextInputLayout.this.m17013a(editable.length());
                    }
                }
            });
            if (this.f24757aa == null) {
                this.f24757aa = this.f24756a.getHintTextColors();
            }
            if (this.f24779r) {
                if (TextUtils.isEmpty(this.f24780s)) {
                    this.f24772k = this.f24756a.getHint();
                    setHint(this.f24772k);
                    this.f24756a.setHint((CharSequence) null);
                }
                this.f24781t = true;
            }
            if (this.f24776o != null) {
                m17013a(this.f24756a.getText().length());
            }
            this.f24773l.m16939d();
            m16980x();
            m17006a(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    /* renamed from: o */
    private void m16989o() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f24771j.getLayoutParams();
        int r = m16986r();
        if (r != layoutParams.topMargin) {
            layoutParams.topMargin = r;
            this.f24771j.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17007a(boolean z) {
        m17006a(z, false);
    }

    /* renamed from: a */
    private void m17006a(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f24756a;
        boolean z3 = true;
        boolean z4 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.f24756a;
        if (editText2 == null || !editText2.hasFocus()) {
            z3 = false;
        }
        boolean h = this.f24773l.m16932h();
        ColorStateList colorStateList2 = this.f24757aa;
        if (colorStateList2 != null) {
            this.f24770f.m17328a(colorStateList2);
            this.f24770f.m17315b(this.f24757aa);
        }
        if (!isEnabled) {
            this.f24770f.m17328a(ColorStateList.valueOf(this.f24762af));
            this.f24770f.m17315b(ColorStateList.valueOf(this.f24762af));
        } else if (h) {
            this.f24770f.m17328a(this.f24773l.m16926n());
        } else if (this.f24775n && (textView = this.f24776o) != null) {
            this.f24770f.m17328a(textView.getTextColors());
        } else if (z3 && (colorStateList = this.f24758ab) != null) {
            this.f24770f.m17328a(colorStateList);
        }
        if (z4 || (isEnabled() && (z3 || h))) {
            if (z2 || this.f24763ag) {
                m17002c(z);
            }
        } else if (z2 || !this.f24763ag) {
            m17000d(z);
        }
    }

    @Nullable
    public EditText getEditText() {
        return this.f24756a;
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.f24779r) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f24780s)) {
            this.f24780s = charSequence;
            this.f24770f.m17322a(charSequence);
            if (!this.f24763ag) {
                m17018C();
            }
        }
    }

    @Nullable
    public CharSequence getHint() {
        if (this.f24779r) {
            return this.f24780s;
        }
        return null;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f24779r) {
            this.f24779r = z;
            if (!this.f24779r) {
                this.f24781t = false;
                if (!TextUtils.isEmpty(this.f24780s) && TextUtils.isEmpty(this.f24756a.getHint())) {
                    this.f24756a.setHint(this.f24780s);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f24756a.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f24780s)) {
                        setHint(hint);
                    }
                    this.f24756a.setHint((CharSequence) null);
                }
                this.f24781t = true;
            }
            if (this.f24756a != null) {
                m16989o();
            }
        }
    }

    /* renamed from: a */
    public boolean m17016a() {
        return this.f24779r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m17005b() {
        return this.f24781t;
    }

    public void setHintTextAppearance(@StyleRes int i) {
        this.f24770f.m17310c(i);
        this.f24758ab = this.f24770f.m17290p();
        if (this.f24756a != null) {
            m17007a(false);
            m16989o();
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.f24757aa = colorStateList;
        this.f24758ab = colorStateList;
        if (this.f24756a != null) {
            m17007a(false);
        }
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.f24757aa;
    }

    public void setErrorEnabled(boolean z) {
        this.f24773l.m16948a(z);
    }

    public void setErrorTextAppearance(@StyleRes int i) {
        this.f24773l.m16946b(i);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.f24773l.m16961a(colorStateList);
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.f24773l.m16927m();
    }

    public void setHelperTextTextAppearance(@StyleRes int i) {
        this.f24773l.m16940c(i);
    }

    /* renamed from: c */
    public boolean m17003c() {
        return this.f24773l.m16937e();
    }

    public void setHelperTextEnabled(boolean z) {
        this.f24773l.m16942b(z);
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (!m17001d()) {
                setHelperTextEnabled(true);
            }
            this.f24773l.m16950a(charSequence);
        } else if (m17001d()) {
            setHelperTextEnabled(false);
        }
    }

    /* renamed from: d */
    public boolean m17001d() {
        return this.f24773l.m16935f();
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.f24773l.m16945b(colorStateList);
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        return this.f24773l.m16925o();
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.f24773l.m16937e()) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.f24773l.m16943b(charSequence);
        } else {
            this.f24773l.m16947b();
        }
    }

    public void setCounterEnabled(boolean z) {
        if (this.f24769b != z) {
            if (z) {
                this.f24776o = new AppCompatTextView(getContext());
                this.f24776o.setId(C4209R.C4211id.textinput_counter);
                Typeface typeface = this.f24744L;
                if (typeface != null) {
                    this.f24776o.setTypeface(typeface);
                }
                this.f24776o.setMaxLines(1);
                m17009a(this.f24776o, this.f24778q);
                this.f24773l.m16957a(this.f24776o, 2);
                EditText editText = this.f24756a;
                if (editText == null) {
                    m17013a(0);
                } else {
                    m17013a(editText.getText().length());
                }
            } else {
                this.f24773l.m16944b(this.f24776o, 2);
                this.f24776o = null;
            }
            this.f24769b = z;
        }
    }

    /* renamed from: e */
    public boolean m16999e() {
        return this.f24769b;
    }

    public void setCounterMaxLength(int i) {
        if (this.f24774m != i) {
            if (i > 0) {
                this.f24774m = i;
            } else {
                this.f24774m = -1;
            }
            if (this.f24769b) {
                EditText editText = this.f24756a;
                m17013a(editText == null ? 0 : editText.getText().length());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m17010a(this, z);
        super.setEnabled(z);
    }

    /* renamed from: a */
    private static void m17010a(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m17010a((ViewGroup) childAt, z);
            }
        }
    }

    public int getCounterMaxLength() {
        return this.f24774m;
    }

    @Nullable
    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.f24769b || !this.f24775n || (textView = this.f24776o) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    /* renamed from: a */
    void m17013a(int i) {
        boolean z = this.f24775n;
        if (this.f24774m == -1) {
            this.f24776o.setText(String.valueOf(i));
            this.f24776o.setContentDescription(null);
            this.f24775n = false;
        } else {
            if (ViewCompat.m38942v(this.f24776o) == 1) {
                ViewCompat.m38969j((View) this.f24776o, 0);
            }
            this.f24775n = i > this.f24774m;
            boolean z2 = this.f24775n;
            if (z != z2) {
                m17009a(this.f24776o, z2 ? this.f24777p : this.f24778q);
                if (this.f24775n) {
                    ViewCompat.m38969j((View) this.f24776o, 1);
                }
            }
            this.f24776o.setText(getContext().getString(C4209R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.f24774m)));
            this.f24776o.setContentDescription(getContext().getString(C4209R.string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(this.f24774m)));
        }
        if (this.f24756a != null && z != this.f24775n) {
            m17007a(false);
            m16994j();
            m16998f();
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
    public void m17009a(android.widget.TextView r3, @androidx.annotation.StyleRes int r4) {
        /*
            r2 = this;
            r0 = 1
            androidx.core.widget.TextViewCompat.m38265a(r3, r4)     // Catch: Exception -> 0x001a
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
            int r4 = com.google.android.material.C4209R.style.TextAppearance_AppCompat_Caption
            androidx.core.widget.TextViewCompat.m38265a(r3, r4)
            android.content.Context r4 = r2.getContext()
            int r0 = com.google.android.material.C4209R.color.design_error
            int r4 = androidx.core.content.ContextCompat.m39724c(r4, r0)
            r3.setTextColor(r4)
        L_0x002e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m17009a(android.widget.TextView, int):void");
    }

    /* renamed from: p */
    private void m16988p() {
        if (this.f24785x != 0 && this.f24782u != null && this.f24756a != null && getRight() != 0) {
            int left = this.f24756a.getLeft();
            int q = m16987q();
            int right = this.f24756a.getRight();
            int bottom = this.f24756a.getBottom() + this.f24783v;
            if (this.f24785x == 2) {
                int i = this.f24738F;
                left += i / 2;
                q -= i / 2;
                right -= i / 2;
                bottom += i / 2;
            }
            this.f24782u.setBounds(left, q, right, bottom);
            m16982v();
            m16984t();
        }
    }

    /* renamed from: q */
    private int m16987q() {
        EditText editText = this.f24756a;
        if (editText == null) {
            return 0;
        }
        switch (this.f24785x) {
            case 1:
                return editText.getTop();
            case 2:
                return editText.getTop() + m16986r();
            default:
                return 0;
        }
    }

    /* renamed from: r */
    private int m16986r() {
        if (!this.f24779r) {
            return 0;
        }
        switch (this.f24785x) {
            case 0:
            case 1:
                return (int) this.f24770f.m17320b();
            case 2:
                return (int) (this.f24770f.m17320b() / 2.0f);
            default:
                return 0;
        }
    }

    /* renamed from: s */
    private int m16985s() {
        switch (this.f24785x) {
            case 1:
                return getBoxBackground().getBounds().top + this.f24786y;
            case 2:
                return getBoxBackground().getBounds().top - m16986r();
            default:
                return getPaddingTop();
        }
    }

    /* renamed from: t */
    private void m16984t() {
        Drawable background;
        EditText editText = this.f24756a;
        if (editText != null && (background = editText.getBackground()) != null) {
            if (DrawableUtils.m42431c(background)) {
                background = background.mutate();
            }
            DescendantOffsetUtils.m17282b(this, this.f24756a, new Rect());
            Rect bounds = background.getBounds();
            if (bounds.left != bounds.right) {
                Rect rect = new Rect();
                background.getPadding(rect);
                background.setBounds(bounds.left - rect.left, bounds.top, bounds.right + (rect.right * 2), this.f24756a.getBottom());
            }
        }
    }

    /* renamed from: u */
    private void m16983u() {
        switch (this.f24785x) {
            case 1:
                this.f24736D = 0;
                return;
            case 2:
                if (this.f24761ae == 0) {
                    this.f24761ae = this.f24758ab.getColorForState(getDrawableState(), this.f24758ab.getDefaultColor());
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: v */
    private void m16982v() {
        int i;
        Drawable drawable;
        if (this.f24782u != null) {
            m16983u();
            EditText editText = this.f24756a;
            if (editText != null && this.f24785x == 2) {
                if (editText.getBackground() != null) {
                    this.f24741I = this.f24756a.getBackground();
                }
                ViewCompat.m39067a(this.f24756a, (Drawable) null);
            }
            EditText editText2 = this.f24756a;
            if (!(editText2 == null || this.f24785x != 1 || (drawable = this.f24741I) == null)) {
                ViewCompat.m39067a(editText2, drawable);
            }
            int i2 = this.f24736D;
            if (i2 > -1 && (i = this.f24739G) != 0) {
                this.f24782u.setStroke(i2, i);
            }
            this.f24782u.setCornerRadii(getCornerRadiiAsArray());
            this.f24782u.setColor(this.f24740H);
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m16998f() {
        Drawable background;
        TextView textView;
        EditText editText = this.f24756a;
        if (editText != null && (background = editText.getBackground()) != null) {
            m16981w();
            if (DrawableUtils.m42431c(background)) {
                background = background.mutate();
            }
            if (this.f24773l.m16932h()) {
                background.setColorFilter(AppCompatDrawableManager.m42611a(this.f24773l.m16927m(), PorterDuff.Mode.SRC_IN));
            } else if (!this.f24775n || (textView = this.f24776o) == null) {
                DrawableCompat.m39477f(background);
                this.f24756a.refreshDrawableState();
            } else {
                background.setColorFilter(AppCompatDrawableManager.m42611a(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    /* renamed from: w */
    private void m16981w() {
        Drawable background;
        int i = Build.VERSION.SDK_INT;
        if ((i == 21 || i == 22) && (background = this.f24756a.getBackground()) != null && !this.f24766aj) {
            Drawable newDrawable = background.getConstantState().newDrawable();
            if (background instanceof DrawableContainer) {
                this.f24766aj = C4295e.m17281a((DrawableContainer) background, newDrawable.getConstantState());
            }
            if (!this.f24766aj) {
                ViewCompat.m39067a(this.f24756a, newDrawable);
                this.f24766aj = true;
                m16991m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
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
        CharSequence f24791a;

        /* renamed from: b */
        boolean f24792b;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f24791a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f24792b = parcel.readInt() != 1 ? false : true;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.f24791a, parcel, i);
            parcel.writeInt(this.f24792b ? 1 : 0);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f24791a) + C1705g.f11538d;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.f24773l.m16932h()) {
            savedState.f24791a = getError();
        }
        savedState.f24792b = this.f24749Q;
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
        setError(savedState.f24791a);
        if (savedState.f24792b) {
            m17004b(true);
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f24768al = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f24768al = false;
    }

    @Nullable
    public CharSequence getError() {
        if (this.f24773l.m16937e()) {
            return this.f24773l.m16929k();
        }
        return null;
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.f24773l.m16935f()) {
            return this.f24773l.m16928l();
        }
        return null;
    }

    /* renamed from: g */
    public boolean m16997g() {
        return this.f24764ah;
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f24764ah = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        GradientDrawable gradientDrawable = this.f24782u;
        if (gradientDrawable != null) {
            gradientDrawable.draw(canvas);
        }
        super.draw(canvas);
        if (this.f24779r) {
            this.f24770f.m17327a(canvas);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m16980x();
        super.onMeasure(i, i2);
    }

    /* renamed from: x */
    private void m16980x() {
        if (this.f24756a != null) {
            if (m16978z()) {
                if (this.f24748P == null) {
                    this.f24748P = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C4209R.C4212layout.design_text_input_password_icon, (ViewGroup) this.f24771j, false);
                    this.f24748P.setImageDrawable(this.f24746N);
                    this.f24748P.setContentDescription(this.f24747O);
                    this.f24771j.addView(this.f24748P);
                    this.f24748P.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.textfield.TextInputLayout.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            TextInputLayout.this.m17004b(false);
                        }
                    });
                }
                EditText editText = this.f24756a;
                if (editText != null && ViewCompat.m39113E(editText) <= 0) {
                    this.f24756a.setMinimumHeight(ViewCompat.m39113E(this.f24748P));
                }
                this.f24748P.setVisibility(0);
                this.f24748P.setChecked(this.f24749Q);
                if (this.f24750R == null) {
                    this.f24750R = new ColorDrawable();
                }
                this.f24750R.setBounds(0, 0, this.f24748P.getMeasuredWidth(), 1);
                Drawable[] c = TextViewCompat.m38249c(this.f24756a);
                if (c[2] != this.f24750R) {
                    this.f24751S = c[2];
                }
                TextViewCompat.m38261a(this.f24756a, c[0], c[1], this.f24750R, c[3]);
                this.f24748P.setPadding(this.f24756a.getPaddingLeft(), this.f24756a.getPaddingTop(), this.f24756a.getPaddingRight(), this.f24756a.getPaddingBottom());
                return;
            }
            CheckableImageButton checkableImageButton = this.f24748P;
            if (checkableImageButton != null && checkableImageButton.getVisibility() == 0) {
                this.f24748P.setVisibility(8);
            }
            if (this.f24750R != null) {
                Drawable[] c2 = TextViewCompat.m38249c(this.f24756a);
                if (c2[2] == this.f24750R) {
                    TextViewCompat.m38261a(this.f24756a, c2[0], c2[1], this.f24751S, c2[3]);
                    this.f24750R = null;
                }
            }
        }
    }

    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? AppCompatResources.m43834b(getContext(), i) : null);
    }

    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.f24746N = drawable;
        CheckableImageButton checkableImageButton = this.f24748P;
        if (checkableImageButton != null) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void setPasswordVisibilityToggleContentDescription(@StringRes int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.f24747O = charSequence;
        CheckableImageButton checkableImageButton = this.f24748P;
        if (checkableImageButton != null) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    @Nullable
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f24746N;
    }

    @Nullable
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f24747O;
    }

    /* renamed from: h */
    public boolean m16996h() {
        return this.f24745M;
    }

    public void setPasswordVisibilityToggleEnabled(boolean z) {
        EditText editText;
        if (this.f24745M != z) {
            this.f24745M = z;
            if (!z && this.f24749Q && (editText = this.f24756a) != null) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.f24749Q = false;
            m16980x();
        }
    }

    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.f24752T = colorStateList;
        this.f24753U = true;
        m17020A();
    }

    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.f24754V = mode;
        this.f24755W = true;
        m17020A();
    }

    /* renamed from: b */
    public void m17004b(boolean z) {
        if (this.f24745M) {
            int selectionEnd = this.f24756a.getSelectionEnd();
            if (m16979y()) {
                this.f24756a.setTransformationMethod(null);
                this.f24749Q = true;
            } else {
                this.f24756a.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.f24749Q = false;
            }
            this.f24748P.setChecked(this.f24749Q);
            if (z) {
                this.f24748P.jumpDrawablesToCurrentState();
            }
            this.f24756a.setSelection(selectionEnd);
        }
    }

    public void setTextInputAccessibilityDelegate(C4355a aVar) {
        EditText editText = this.f24756a;
        if (editText != null) {
            ViewCompat.m39058a(editText, aVar);
        }
    }

    /* renamed from: y */
    private boolean m16979y() {
        EditText editText = this.f24756a;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* renamed from: z */
    private boolean m16978z() {
        return this.f24745M && (m16979y() || this.f24749Q);
    }

    /* renamed from: A */
    private void m17020A() {
        if (this.f24746N == null) {
            return;
        }
        if (this.f24753U || this.f24755W) {
            this.f24746N = DrawableCompat.m39476g(this.f24746N).mutate();
            if (this.f24753U) {
                DrawableCompat.m39487a(this.f24746N, this.f24752T);
            }
            if (this.f24755W) {
                DrawableCompat.m39484a(this.f24746N, this.f24754V);
            }
            CheckableImageButton checkableImageButton = this.f24748P;
            if (checkableImageButton != null) {
                Drawable drawable = checkableImageButton.getDrawable();
                Drawable drawable2 = this.f24746N;
                if (drawable != drawable2) {
                    this.f24748P.setImageDrawable(drawable2);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EditText editText;
        super.onLayout(z, i, i2, i3, i4);
        if (this.f24782u != null) {
            m16988p();
        }
        if (this.f24779r && (editText = this.f24756a) != null) {
            Rect rect = this.f24742J;
            DescendantOffsetUtils.m17282b(this, editText, rect);
            int compoundPaddingLeft = rect.left + this.f24756a.getCompoundPaddingLeft();
            int compoundPaddingRight = rect.right - this.f24756a.getCompoundPaddingRight();
            int s = m16985s();
            this.f24770f.m17330a(compoundPaddingLeft, rect.top + this.f24756a.getCompoundPaddingTop(), compoundPaddingRight, rect.bottom - this.f24756a.getCompoundPaddingBottom());
            this.f24770f.m17317b(compoundPaddingLeft, s, compoundPaddingRight, (i4 - i2) - getPaddingBottom());
            this.f24770f.m17293m();
            if (m17019B() && !this.f24763ag) {
                m17018C();
            }
        }
    }

    /* renamed from: c */
    private void m17002c(boolean z) {
        ValueAnimator valueAnimator = this.f24765ai;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f24765ai.cancel();
        }
        if (!z || !this.f24764ah) {
            this.f24770f.m17311c(1.0f);
        } else {
            m17015a(1.0f);
        }
        this.f24763ag = false;
        if (m17019B()) {
            m17018C();
        }
    }

    /* renamed from: B */
    private boolean m17019B() {
        return this.f24779r && !TextUtils.isEmpty(this.f24780s) && (this.f24782u instanceof CutoutDrawable);
    }

    /* renamed from: C */
    private void m17018C() {
        if (m17019B()) {
            RectF rectF = this.f24743K;
            this.f24770f.m17325a(rectF);
            m17011a(rectF);
            ((CutoutDrawable) this.f24782u).m16971a(rectF);
        }
    }

    /* renamed from: D */
    private void m17017D() {
        if (m17019B()) {
            ((CutoutDrawable) this.f24782u).m16969b();
        }
    }

    /* renamed from: a */
    private void m17011a(RectF rectF) {
        rectF.left -= this.f24784w;
        rectF.top -= this.f24784w;
        rectF.right += this.f24784w;
        rectF.bottom += this.f24784w;
    }

    @VisibleForTesting
    /* renamed from: i */
    boolean m16995i() {
        return m17019B() && ((CutoutDrawable) this.f24782u).m16974a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (!this.f24767ak) {
            boolean z = true;
            this.f24767ak = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            if (!ViewCompat.m39035ag(this) || !isEnabled()) {
                z = false;
            }
            m17007a(z);
            m16998f();
            m16988p();
            m16994j();
            CollapsingTextHelper cVar = this.f24770f;
            if (cVar != null ? cVar.m17321a(drawableState) | false : false) {
                invalidate();
            }
            this.f24767ak = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m16994j() {
        TextView textView;
        if (this.f24782u != null && this.f24785x != 0) {
            EditText editText = this.f24756a;
            boolean z = true;
            boolean z2 = editText != null && editText.hasFocus();
            EditText editText2 = this.f24756a;
            if (editText2 == null || !editText2.isHovered()) {
                z = false;
            }
            if (this.f24785x == 2) {
                if (!isEnabled()) {
                    this.f24739G = this.f24762af;
                } else if (this.f24773l.m16932h()) {
                    this.f24739G = this.f24773l.m16927m();
                } else if (this.f24775n && (textView = this.f24776o) != null) {
                    this.f24739G = textView.getCurrentTextColor();
                } else if (z2) {
                    this.f24739G = this.f24761ae;
                } else if (z) {
                    this.f24739G = this.f24760ad;
                } else {
                    this.f24739G = this.f24759ac;
                }
                if ((z || z2) && isEnabled()) {
                    this.f24736D = this.f24738F;
                } else {
                    this.f24736D = this.f24737E;
                }
                m16982v();
            }
        }
    }

    /* renamed from: d */
    private void m17000d(boolean z) {
        ValueAnimator valueAnimator = this.f24765ai;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f24765ai.cancel();
        }
        if (!z || !this.f24764ah) {
            this.f24770f.m17311c(0.0f);
        } else {
            m17015a(0.0f);
        }
        if (m17019B() && ((CutoutDrawable) this.f24782u).m16974a()) {
            m17017D();
        }
        this.f24763ag = true;
    }

    @VisibleForTesting
    /* renamed from: a */
    void m17015a(float f) {
        if (this.f24770f.m17297i() != f) {
            if (this.f24765ai == null) {
                this.f24765ai = new ValueAnimator();
                this.f24765ai.setInterpolator(C4213a.f23704b);
                this.f24765ai.setDuration(167L);
                this.f24765ai.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.TextInputLayout.3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        TextInputLayout.this.f24770f.m17311c(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                });
            }
            this.f24765ai.setFloatValues(this.f24770f.m17297i(), f);
            this.f24765ai.start();
        }
    }

    @VisibleForTesting
    /* renamed from: k */
    final boolean m16993k() {
        return this.f24763ag;
    }

    @VisibleForTesting
    /* renamed from: l */
    final boolean m16992l() {
        return this.f24773l.m16931i();
    }

    @VisibleForTesting
    final int getHintCurrentCollapsedTextColor() {
        return this.f24770f.m17294l();
    }

    @VisibleForTesting
    final float getHintCollapsedTextHeight() {
        return this.f24770f.m17320b();
    }

    @VisibleForTesting
    final int getErrorTextCurrentColor() {
        return this.f24773l.m16927m();
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$a */
    /* loaded from: classes2.dex */
    public static class C4355a extends AccessibilityDelegateCompat {

        /* renamed from: a */
        private final TextInputLayout f24793a;

        public C4355a(TextInputLayout textInputLayout) {
            this.f24793a = textInputLayout;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            EditText editText = this.f24793a.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f24793a.getHint();
            CharSequence error = this.f24793a.getError();
            CharSequence counterOverflowDescription = this.f24793a.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !TextUtils.isEmpty(error);
            boolean z4 = false;
            boolean z5 = z3 || !TextUtils.isEmpty(counterOverflowDescription);
            if (z) {
                dVar.m38813c((CharSequence) text);
            } else if (z2) {
                dVar.m38813c(hint);
            }
            if (z2) {
                dVar.m38791f(hint);
                if (!z && z2) {
                    z4 = true;
                }
                dVar.m38741u(z4);
            }
            if (z5) {
                if (!z3) {
                    error = counterOverflowDescription;
                }
                dVar.m38785g(error);
                dVar.m38755n(true);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            EditText editText = this.f24793a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            if (TextUtils.isEmpty(text)) {
                text = this.f24793a.getHint();
            }
            if (!TextUtils.isEmpty(text)) {
                accessibilityEvent.getText().add(text);
            }
        }
    }
}
