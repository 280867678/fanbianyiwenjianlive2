package android.support.design.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0221aq;
import android.support.annotation.AbstractC0225au;
import android.support.annotation.AbstractC0242p;
import android.support.design.C0318R;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.view.AbsSavedState;
import android.support.p019v4.view.AccessibilityDelegateCompat;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.accessibility.AccessibilityNodeInfoCompat;
import android.support.p019v4.widget.Space;
import android.support.p019v4.widget.TextViewCompat;
import android.support.p019v4.widget.ViewGroupUtils;
import android.support.p022v7.appcompat.C0865R;
import android.support.p022v7.content.res.AppCompatResources;
import android.support.p022v7.widget.AppCompatDrawableManager;
import android.support.p022v7.widget.AppCompatTextView;
import android.support.p022v7.widget.DrawableUtils;
import android.support.p022v7.widget.TintTypedArray;
import android.support.p022v7.widget.WithHint;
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
import android.view.animation.AccelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alipay.sdk.util.C2794j;

/* loaded from: classes3.dex */
public class TextInputLayout extends LinearLayout implements WithHint {

    /* renamed from: e */
    private static final int f1417e = 200;

    /* renamed from: f */
    private static final int f1418f = -1;

    /* renamed from: g */
    private static final String f1419g = "TextInputLayout";

    /* renamed from: A */
    private Drawable f1420A;

    /* renamed from: B */
    private CharSequence f1421B;

    /* renamed from: C */
    private CheckableImageButton f1422C;

    /* renamed from: D */
    private boolean f1423D;

    /* renamed from: E */
    private Drawable f1424E;

    /* renamed from: F */
    private Drawable f1425F;

    /* renamed from: G */
    private ColorStateList f1426G;

    /* renamed from: H */
    private boolean f1427H;

    /* renamed from: I */
    private PorterDuff.Mode f1428I;

    /* renamed from: J */
    private boolean f1429J;

    /* renamed from: K */
    private ColorStateList f1430K;

    /* renamed from: L */
    private ColorStateList f1431L;

    /* renamed from: M */
    private boolean f1432M;

    /* renamed from: N */
    private boolean f1433N;

    /* renamed from: O */
    private ValueAnimator f1434O;

    /* renamed from: P */
    private boolean f1435P;

    /* renamed from: Q */
    private boolean f1436Q;

    /* renamed from: R */
    private boolean f1437R;

    /* renamed from: a */
    EditText f1438a;

    /* renamed from: b */
    TextView f1439b;

    /* renamed from: c */
    boolean f1440c;

    /* renamed from: d */
    final C0429d f1441d;

    /* renamed from: h */
    private final FrameLayout f1442h;

    /* renamed from: i */
    private CharSequence f1443i;

    /* renamed from: j */
    private boolean f1444j;

    /* renamed from: k */
    private CharSequence f1445k;

    /* renamed from: l */
    private Paint f1446l;

    /* renamed from: m */
    private final Rect f1447m;

    /* renamed from: n */
    private LinearLayout f1448n;

    /* renamed from: o */
    private int f1449o;

    /* renamed from: p */
    private Typeface f1450p;

    /* renamed from: q */
    private boolean f1451q;

    /* renamed from: r */
    private int f1452r;

    /* renamed from: s */
    private boolean f1453s;

    /* renamed from: t */
    private CharSequence f1454t;

    /* renamed from: u */
    private TextView f1455u;

    /* renamed from: v */
    private int f1456v;

    /* renamed from: w */
    private int f1457w;

    /* renamed from: x */
    private int f1458x;

    /* renamed from: y */
    private boolean f1459y;

    /* renamed from: z */
    private boolean f1460z;

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.f1447m = new Rect();
        this.f1441d = new C0429d(this);
        C0451l.m71142a(context);
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        this.f1442h = new FrameLayout(context);
        this.f1442h.setAddStatesFromChildren(true);
        addView(this.f1442h);
        this.f1441d.m71260a(C0426a.f1475b);
        this.f1441d.m71251b(new AccelerateInterpolator());
        this.f1441d.m71255b(8388659);
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, C0318R.styleable.TextInputLayout, i, C0318R.style.Widget_Design_TextInputLayout);
        this.f1444j = obtainStyledAttributes.getBoolean(C0318R.styleable.TextInputLayout_hintEnabled, true);
        setHint(obtainStyledAttributes.getText(C0318R.styleable.TextInputLayout_android_hint));
        this.f1433N = obtainStyledAttributes.getBoolean(C0318R.styleable.TextInputLayout_hintAnimationEnabled, true);
        if (obtainStyledAttributes.hasValue(C0318R.styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(C0318R.styleable.TextInputLayout_android_textColorHint);
            this.f1431L = colorStateList;
            this.f1430K = colorStateList;
        }
        if (obtainStyledAttributes.getResourceId(C0318R.styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(obtainStyledAttributes.getResourceId(C0318R.styleable.TextInputLayout_hintTextAppearance, 0));
        }
        this.f1452r = obtainStyledAttributes.getResourceId(C0318R.styleable.TextInputLayout_errorTextAppearance, 0);
        boolean z = obtainStyledAttributes.getBoolean(C0318R.styleable.TextInputLayout_errorEnabled, false);
        boolean z2 = obtainStyledAttributes.getBoolean(C0318R.styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(obtainStyledAttributes.getInt(C0318R.styleable.TextInputLayout_counterMaxLength, -1));
        this.f1457w = obtainStyledAttributes.getResourceId(C0318R.styleable.TextInputLayout_counterTextAppearance, 0);
        this.f1458x = obtainStyledAttributes.getResourceId(C0318R.styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        this.f1460z = obtainStyledAttributes.getBoolean(C0318R.styleable.TextInputLayout_passwordToggleEnabled, false);
        this.f1420A = obtainStyledAttributes.getDrawable(C0318R.styleable.TextInputLayout_passwordToggleDrawable);
        this.f1421B = obtainStyledAttributes.getText(C0318R.styleable.TextInputLayout_passwordToggleContentDescription);
        if (obtainStyledAttributes.hasValue(C0318R.styleable.TextInputLayout_passwordToggleTint)) {
            this.f1427H = true;
            this.f1426G = obtainStyledAttributes.getColorStateList(C0318R.styleable.TextInputLayout_passwordToggleTint);
        }
        if (obtainStyledAttributes.hasValue(C0318R.styleable.TextInputLayout_passwordToggleTintMode)) {
            this.f1429J = true;
            this.f1428I = C0453n.m71133a(obtainStyledAttributes.getInt(C0318R.styleable.TextInputLayout_passwordToggleTintMode, -1), null);
        }
        obtainStyledAttributes.recycle();
        setErrorEnabled(z);
        setCounterEnabled(z2);
        m71289n();
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
        ViewCompat.setAccessibilityDelegate(this, new C0425a());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.f1442h.addView(view, layoutParams2);
            this.f1442h.setLayoutParams(layoutParams);
            m71296g();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    public void setTypeface(@AbstractC0209ag Typeface typeface) {
        Typeface typeface2 = this.f1450p;
        if ((typeface2 != null && !typeface2.equals(typeface)) || (this.f1450p == null && typeface != null)) {
            this.f1450p = typeface;
            this.f1441d.m71246c(typeface);
            TextView textView = this.f1455u;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
            TextView textView2 = this.f1439b;
            if (textView2 != null) {
                textView2.setTypeface(typeface);
            }
        }
    }

    @AbstractC0208af
    public Typeface getTypeface() {
        return this.f1450p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText;
        if (this.f1443i == null || (editText = this.f1438a) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        CharSequence hint = editText.getHint();
        this.f1438a.setHint(this.f1443i);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
        } finally {
            this.f1438a.setHint(hint);
        }
    }

    private void setEditText(EditText editText) {
        if (this.f1438a == null) {
            if (!(editText instanceof TextInputEditText)) {
                Log.i(f1419g, "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f1438a = editText;
            if (!m71291l()) {
                this.f1441d.m71246c(this.f1438a.getTypeface());
            }
            this.f1441d.m71271a(this.f1438a.getTextSize());
            int gravity = this.f1438a.getGravity();
            this.f1441d.m71255b((gravity & (-113)) | 48);
            this.f1441d.m71268a(gravity);
            this.f1438a.addTextChangedListener(new TextWatcher() { // from class: android.support.design.widget.TextInputLayout.1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    TextInputLayout textInputLayout = TextInputLayout.this;
                    textInputLayout.m71307a(!textInputLayout.f1437R);
                    if (TextInputLayout.this.f1440c) {
                        TextInputLayout.this.m71314a(editable.length());
                    }
                }
            });
            if (this.f1430K == null) {
                this.f1430K = this.f1438a.getHintTextColors();
            }
            if (this.f1444j && TextUtils.isEmpty(this.f1445k)) {
                this.f1443i = this.f1438a.getHint();
                setHint(this.f1443i);
                this.f1438a.setHint((CharSequence) null);
            }
            if (this.f1455u != null) {
                m71314a(this.f1438a.getText().length());
            }
            if (this.f1448n != null) {
                m71295h();
            }
            m71292k();
            m71306a(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    /* renamed from: g */
    private void m71296g() {
        int i;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1442h.getLayoutParams();
        if (this.f1444j) {
            if (this.f1446l == null) {
                this.f1446l = new Paint();
            }
            this.f1446l.setTypeface(this.f1441d.m71245d());
            this.f1446l.setTextSize(this.f1441d.m71235h());
            i = (int) (-this.f1446l.ascent());
        } else {
            i = 0;
        }
        if (i != layoutParams.topMargin) {
            layoutParams.topMargin = i;
            this.f1442h.requestLayout();
        }
    }

    /* renamed from: a */
    void m71307a(boolean z) {
        m71306a(z, false);
    }

    /* renamed from: a */
    void m71306a(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f1438a;
        boolean z3 = editText != null && !TextUtils.isEmpty(editText.getText());
        boolean a = m71305a(getDrawableState(), 16842908);
        boolean isEmpty = true ^ TextUtils.isEmpty(getError());
        ColorStateList colorStateList2 = this.f1430K;
        if (colorStateList2 != null) {
            this.f1441d.m71253b(colorStateList2);
        }
        if (isEnabled && this.f1459y && (textView = this.f1455u) != null) {
            this.f1441d.m71265a(textView.getTextColors());
        } else if (!isEnabled || !a || (colorStateList = this.f1431L) == null) {
            ColorStateList colorStateList3 = this.f1430K;
            if (colorStateList3 != null) {
                this.f1441d.m71265a(colorStateList3);
            }
        } else {
            this.f1441d.m71265a(colorStateList);
        }
        if (z3 || (isEnabled() && (a || isEmpty))) {
            if (z2 || this.f1432M) {
                m71301c(z);
            }
        } else if (z2 || !this.f1432M) {
            m71299d(z);
        }
    }

    @AbstractC0209ag
    public EditText getEditText() {
        return this.f1438a;
    }

    public void setHint(@AbstractC0209ag CharSequence charSequence) {
        if (this.f1444j) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        this.f1445k = charSequence;
        this.f1441d.m71259a(charSequence);
    }

    @Override // android.support.p022v7.widget.WithHint
    @AbstractC0209ag
    public CharSequence getHint() {
        if (this.f1444j) {
            return this.f1445k;
        }
        return null;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f1444j) {
            this.f1444j = z;
            CharSequence hint = this.f1438a.getHint();
            if (!this.f1444j) {
                if (!TextUtils.isEmpty(this.f1445k) && TextUtils.isEmpty(hint)) {
                    this.f1438a.setHint(this.f1445k);
                }
                setHintInternal(null);
            } else if (!TextUtils.isEmpty(hint)) {
                if (TextUtils.isEmpty(this.f1445k)) {
                    setHint(hint);
                }
                this.f1438a.setHint((CharSequence) null);
            }
            if (this.f1438a != null) {
                m71296g();
            }
        }
    }

    /* renamed from: a */
    public boolean m71316a() {
        return this.f1444j;
    }

    public void setHintTextAppearance(@AbstractC0221aq int i) {
        this.f1441d.m71247c(i);
        this.f1431L = this.f1441d.m71230m();
        if (this.f1438a != null) {
            m71307a(false);
            m71296g();
        }
    }

    /* renamed from: a */
    private void m71309a(TextView textView, int i) {
        if (this.f1448n == null) {
            this.f1448n = new LinearLayout(getContext());
            this.f1448n.setOrientation(0);
            addView(this.f1448n, -1, -2);
            this.f1448n.addView(new Space(getContext()), new LinearLayout.LayoutParams(0, 0, 1.0f));
            if (this.f1438a != null) {
                m71295h();
            }
        }
        this.f1448n.setVisibility(0);
        this.f1448n.addView(textView, i);
        this.f1449o++;
    }

    /* renamed from: h */
    private void m71295h() {
        ViewCompat.setPaddingRelative(this.f1448n, ViewCompat.getPaddingStart(this.f1438a), 0, ViewCompat.getPaddingEnd(this.f1438a), this.f1438a.getPaddingBottom());
    }

    /* renamed from: a */
    private void m71310a(TextView textView) {
        LinearLayout linearLayout = this.f1448n;
        if (linearLayout != null) {
            linearLayout.removeView(textView);
            int i = this.f1449o - 1;
            this.f1449o = i;
            if (i == 0) {
                this.f1448n.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        if (r5.f1439b.getTextColors().getDefaultColor() == (-65281)) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setErrorEnabled(boolean r6) {
        /*
            r5 = this;
            boolean r0 = r5.f1451q
            if (r0 == r6) goto L86
            android.widget.TextView r0 = r5.f1439b
            if (r0 == 0) goto Lf
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r0.cancel()
        Lf:
            r0 = 0
            if (r6 == 0) goto L77
            android.support.v7.widget.AppCompatTextView r1 = new android.support.v7.widget.AppCompatTextView
            android.content.Context r2 = r5.getContext()
            r1.<init>(r2)
            r5.f1439b = r1
            android.widget.TextView r1 = r5.f1439b
            int r2 = android.support.design.C0318R.C0321id.textinput_error
            r1.setId(r2)
            android.graphics.Typeface r1 = r5.f1450p
            if (r1 == 0) goto L2d
            android.widget.TextView r2 = r5.f1439b
            r2.setTypeface(r1)
        L2d:
            r1 = 1
            android.widget.TextView r2 = r5.f1439b     // Catch: java.lang.Exception -> L4d
            int r3 = r5.f1452r     // Catch: java.lang.Exception -> L4d
            android.support.p019v4.widget.TextViewCompat.setTextAppearance(r2, r3)     // Catch: java.lang.Exception -> L4d
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L4d
            r3 = 23
            if (r2 < r3) goto L4b
            android.widget.TextView r2 = r5.f1439b     // Catch: java.lang.Exception -> L4d
            android.content.res.ColorStateList r2 = r2.getTextColors()     // Catch: java.lang.Exception -> L4d
            int r2 = r2.getDefaultColor()     // Catch: java.lang.Exception -> L4d
            r3 = -65281(0xffffffffffff00ff, float:NaN)
            if (r2 != r3) goto L4b
            goto L4d
        L4b:
            r2 = 0
            goto L4e
        L4d:
            r2 = 1
        L4e:
            if (r2 == 0) goto L66
            android.widget.TextView r2 = r5.f1439b
            int r3 = android.support.p022v7.appcompat.C0865R.style.TextAppearance_AppCompat_Caption
            android.support.p019v4.widget.TextViewCompat.setTextAppearance(r2, r3)
            android.widget.TextView r2 = r5.f1439b
            android.content.Context r3 = r5.getContext()
            int r4 = android.support.p022v7.appcompat.C0865R.color.error_color_material
            int r3 = android.support.p019v4.content.ContextCompat.getColor(r3, r4)
            r2.setTextColor(r3)
        L66:
            android.widget.TextView r2 = r5.f1439b
            r3 = 4
            r2.setVisibility(r3)
            android.widget.TextView r2 = r5.f1439b
            android.support.p019v4.view.ViewCompat.setAccessibilityLiveRegion(r2, r1)
            android.widget.TextView r1 = r5.f1439b
            r5.m71309a(r1, r0)
            goto L84
        L77:
            r5.f1453s = r0
            r5.m71294i()
            android.widget.TextView r0 = r5.f1439b
            r5.m71310a(r0)
            r0 = 0
            r5.f1439b = r0
        L84:
            r5.f1451q = r6
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.TextInputLayout.setErrorEnabled(boolean):void");
    }

    public void setErrorTextAppearance(@AbstractC0221aq int i) {
        this.f1452r = i;
        TextView textView = this.f1439b;
        if (textView != null) {
            TextViewCompat.setTextAppearance(textView, i);
        }
    }

    /* renamed from: b */
    public boolean m71304b() {
        return this.f1451q;
    }

    public void setError(@AbstractC0209ag CharSequence charSequence) {
        TextView textView;
        m71308a(charSequence, ViewCompat.isLaidOut(this) && isEnabled() && ((textView = this.f1439b) == null || !TextUtils.equals(textView.getText(), charSequence)));
    }

    /* renamed from: a */
    private void m71308a(@AbstractC0209ag final CharSequence charSequence, boolean z) {
        this.f1454t = charSequence;
        if (!this.f1451q) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        this.f1453s = !TextUtils.isEmpty(charSequence);
        this.f1439b.animate().cancel();
        if (this.f1453s) {
            this.f1439b.setText(charSequence);
            this.f1439b.setVisibility(0);
            if (z) {
                if (this.f1439b.getAlpha() == 1.0f) {
                    this.f1439b.setAlpha(0.0f);
                }
                this.f1439b.animate().alpha(1.0f).setDuration(200L).setInterpolator(C0426a.f1477d).setListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.TextInputLayout.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        TextInputLayout.this.f1439b.setVisibility(0);
                    }
                }).start();
            } else {
                this.f1439b.setAlpha(1.0f);
            }
        } else if (this.f1439b.getVisibility() == 0) {
            if (z) {
                this.f1439b.animate().alpha(0.0f).setDuration(200L).setInterpolator(C0426a.f1476c).setListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.TextInputLayout.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        TextInputLayout.this.f1439b.setText(charSequence);
                        TextInputLayout.this.f1439b.setVisibility(4);
                    }
                }).start();
            } else {
                this.f1439b.setText(charSequence);
                this.f1439b.setVisibility(4);
            }
        }
        m71294i();
        m71307a(z);
    }

    public void setCounterEnabled(boolean z) {
        if (this.f1440c != z) {
            if (z) {
                this.f1455u = new AppCompatTextView(getContext());
                this.f1455u.setId(C0318R.C0321id.textinput_counter);
                Typeface typeface = this.f1450p;
                if (typeface != null) {
                    this.f1455u.setTypeface(typeface);
                }
                this.f1455u.setMaxLines(1);
                try {
                    TextViewCompat.setTextAppearance(this.f1455u, this.f1457w);
                } catch (Exception unused) {
                    TextViewCompat.setTextAppearance(this.f1455u, C0865R.style.TextAppearance_AppCompat_Caption);
                    this.f1455u.setTextColor(ContextCompat.getColor(getContext(), C0865R.color.error_color_material));
                }
                m71309a(this.f1455u, -1);
                EditText editText = this.f1438a;
                if (editText == null) {
                    m71314a(0);
                } else {
                    m71314a(editText.getText().length());
                }
            } else {
                m71310a(this.f1455u);
                this.f1455u = null;
            }
            this.f1440c = z;
        }
    }

    /* renamed from: c */
    public boolean m71302c() {
        return this.f1440c;
    }

    public void setCounterMaxLength(int i) {
        if (this.f1456v != i) {
            if (i > 0) {
                this.f1456v = i;
            } else {
                this.f1456v = -1;
            }
            if (this.f1440c) {
                EditText editText = this.f1438a;
                m71314a(editText == null ? 0 : editText.getText().length());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m71311a((ViewGroup) this, z);
        super.setEnabled(z);
    }

    /* renamed from: a */
    private static void m71311a(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m71311a((ViewGroup) childAt, z);
            }
        }
    }

    public int getCounterMaxLength() {
        return this.f1456v;
    }

    /* renamed from: a */
    void m71314a(int i) {
        boolean z = this.f1459y;
        int i2 = this.f1456v;
        if (i2 == -1) {
            this.f1455u.setText(String.valueOf(i));
            this.f1459y = false;
        } else {
            this.f1459y = i > i2;
            boolean z2 = this.f1459y;
            if (z != z2) {
                TextViewCompat.setTextAppearance(this.f1455u, z2 ? this.f1458x : this.f1457w);
            }
            this.f1455u.setText(getContext().getString(C0318R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.f1456v)));
        }
        if (this.f1438a != null && z != this.f1459y) {
            m71307a(false);
            m71294i();
        }
    }

    /* renamed from: i */
    private void m71294i() {
        Drawable background;
        TextView textView;
        TextView textView2;
        EditText editText = this.f1438a;
        if (editText != null && (background = editText.getBackground()) != null) {
            m71293j();
            if (DrawableUtils.canSafelyMutateDrawable(background)) {
                background = background.mutate();
            }
            if (this.f1453s && (textView2 = this.f1439b) != null) {
                background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(textView2.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            } else if (!this.f1459y || (textView = this.f1455u) == null) {
                DrawableCompat.clearColorFilter(background);
                this.f1438a.refreshDrawableState();
            } else {
                background.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    /* renamed from: j */
    private void m71293j() {
        Drawable background;
        int i = Build.VERSION.SDK_INT;
        if ((i == 21 || i == 22) && (background = this.f1438a.getBackground()) != null && !this.f1435P) {
            Drawable newDrawable = background.getConstantState().newDrawable();
            if (background instanceof DrawableContainer) {
                this.f1435P = C0430e.m71223a((DrawableContainer) background, newDrawable.getConstantState());
            }
            if (!this.f1435P) {
                ViewCompat.setBackground(this.f1438a, newDrawable);
                this.f1435P = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.TextInputLayout.SavedState.1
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
        CharSequence f1467a;

        /* renamed from: b */
        boolean f1468b;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1467a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f1468b = parcel.readInt() != 1 ? false : true;
        }

        @Override // android.support.p019v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.f1467a, parcel, i);
            parcel.writeInt(this.f1468b ? 1 : 0);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f1467a) + C2794j.f5766d;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.f1453s) {
            savedState.f1467a = getError();
        }
        savedState.f1468b = this.f1423D;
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
        setError(savedState.f1467a);
        if (savedState.f1468b) {
            m71303b(true);
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f1437R = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f1437R = false;
    }

    @AbstractC0209ag
    public CharSequence getError() {
        if (this.f1451q) {
            return this.f1454t;
        }
        return null;
    }

    /* renamed from: d */
    public boolean m71300d() {
        return this.f1433N;
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f1433N = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f1444j) {
            this.f1441d.m71264a(canvas);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m71292k();
        super.onMeasure(i, i2);
    }

    /* renamed from: k */
    private void m71292k() {
        if (this.f1438a != null) {
            if (m71290m()) {
                if (this.f1422C == null) {
                    this.f1422C = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C0318R.C0322layout.design_text_input_password_icon, (ViewGroup) this.f1442h, false);
                    this.f1422C.setImageDrawable(this.f1420A);
                    this.f1422C.setContentDescription(this.f1421B);
                    this.f1442h.addView(this.f1422C);
                    this.f1422C.setOnClickListener(new View.OnClickListener() { // from class: android.support.design.widget.TextInputLayout.4
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            TextInputLayout.this.m71303b(false);
                        }
                    });
                }
                EditText editText = this.f1438a;
                if (editText != null && ViewCompat.getMinimumHeight(editText) <= 0) {
                    this.f1438a.setMinimumHeight(ViewCompat.getMinimumHeight(this.f1422C));
                }
                this.f1422C.setVisibility(0);
                this.f1422C.setChecked(this.f1423D);
                if (this.f1424E == null) {
                    this.f1424E = new ColorDrawable();
                }
                this.f1424E.setBounds(0, 0, this.f1422C.getMeasuredWidth(), 1);
                Drawable[] compoundDrawablesRelative = TextViewCompat.getCompoundDrawablesRelative(this.f1438a);
                if (compoundDrawablesRelative[2] != this.f1424E) {
                    this.f1425F = compoundDrawablesRelative[2];
                }
                TextViewCompat.setCompoundDrawablesRelative(this.f1438a, compoundDrawablesRelative[0], compoundDrawablesRelative[1], this.f1424E, compoundDrawablesRelative[3]);
                this.f1422C.setPadding(this.f1438a.getPaddingLeft(), this.f1438a.getPaddingTop(), this.f1438a.getPaddingRight(), this.f1438a.getPaddingBottom());
                return;
            }
            CheckableImageButton checkableImageButton = this.f1422C;
            if (checkableImageButton != null && checkableImageButton.getVisibility() == 0) {
                this.f1422C.setVisibility(8);
            }
            if (this.f1424E != null) {
                Drawable[] compoundDrawablesRelative2 = TextViewCompat.getCompoundDrawablesRelative(this.f1438a);
                if (compoundDrawablesRelative2[2] == this.f1424E) {
                    TextViewCompat.setCompoundDrawablesRelative(this.f1438a, compoundDrawablesRelative2[0], compoundDrawablesRelative2[1], this.f1425F, compoundDrawablesRelative2[3]);
                    this.f1424E = null;
                }
            }
        }
    }

    public void setPasswordVisibilityToggleDrawable(@AbstractC0242p int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? AppCompatResources.getDrawable(getContext(), i) : null);
    }

    public void setPasswordVisibilityToggleDrawable(@AbstractC0209ag Drawable drawable) {
        this.f1420A = drawable;
        CheckableImageButton checkableImageButton = this.f1422C;
        if (checkableImageButton != null) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void setPasswordVisibilityToggleContentDescription(@AbstractC0220ap int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setPasswordVisibilityToggleContentDescription(@AbstractC0209ag CharSequence charSequence) {
        this.f1421B = charSequence;
        CheckableImageButton checkableImageButton = this.f1422C;
        if (checkableImageButton != null) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    @AbstractC0209ag
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f1420A;
    }

    @AbstractC0209ag
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f1421B;
    }

    /* renamed from: e */
    public boolean m71298e() {
        return this.f1460z;
    }

    public void setPasswordVisibilityToggleEnabled(boolean z) {
        EditText editText;
        if (this.f1460z != z) {
            this.f1460z = z;
            if (!z && this.f1423D && (editText = this.f1438a) != null) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.f1423D = false;
            m71292k();
        }
    }

    public void setPasswordVisibilityToggleTintList(@AbstractC0209ag ColorStateList colorStateList) {
        this.f1426G = colorStateList;
        this.f1427H = true;
        m71289n();
    }

    public void setPasswordVisibilityToggleTintMode(@AbstractC0209ag PorterDuff.Mode mode) {
        this.f1428I = mode;
        this.f1429J = true;
        m71289n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m71303b(boolean z) {
        if (this.f1460z) {
            int selectionEnd = this.f1438a.getSelectionEnd();
            if (m71291l()) {
                this.f1438a.setTransformationMethod(null);
                this.f1423D = true;
            } else {
                this.f1438a.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.f1423D = false;
            }
            this.f1422C.setChecked(this.f1423D);
            if (z) {
                this.f1422C.jumpDrawablesToCurrentState();
            }
            this.f1438a.setSelection(selectionEnd);
        }
    }

    /* renamed from: l */
    private boolean m71291l() {
        EditText editText = this.f1438a;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* renamed from: m */
    private boolean m71290m() {
        return this.f1460z && (m71291l() || this.f1423D);
    }

    /* renamed from: n */
    private void m71289n() {
        if (this.f1420A == null) {
            return;
        }
        if (this.f1427H || this.f1429J) {
            this.f1420A = DrawableCompat.wrap(this.f1420A).mutate();
            if (this.f1427H) {
                DrawableCompat.setTintList(this.f1420A, this.f1426G);
            }
            if (this.f1429J) {
                DrawableCompat.setTintMode(this.f1420A, this.f1428I);
            }
            CheckableImageButton checkableImageButton = this.f1422C;
            if (checkableImageButton != null) {
                Drawable drawable = checkableImageButton.getDrawable();
                Drawable drawable2 = this.f1420A;
                if (drawable != drawable2) {
                    this.f1422C.setImageDrawable(drawable2);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EditText editText;
        super.onLayout(z, i, i2, i3, i4);
        if (this.f1444j && (editText = this.f1438a) != null) {
            Rect rect = this.f1447m;
            ViewGroupUtils.getDescendantRect(this, editText, rect);
            int compoundPaddingLeft = rect.left + this.f1438a.getCompoundPaddingLeft();
            int compoundPaddingRight = rect.right - this.f1438a.getCompoundPaddingRight();
            this.f1441d.m71266a(compoundPaddingLeft, rect.top + this.f1438a.getCompoundPaddingTop(), compoundPaddingRight, rect.bottom - this.f1438a.getCompoundPaddingBottom());
            this.f1441d.m71254b(compoundPaddingLeft, getPaddingTop(), compoundPaddingRight, (i4 - i2) - getPaddingBottom());
            this.f1441d.m71233j();
        }
    }

    /* renamed from: c */
    private void m71301c(boolean z) {
        ValueAnimator valueAnimator = this.f1434O;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f1434O.cancel();
        }
        if (!z || !this.f1433N) {
            this.f1441d.m71248c(1.0f);
        } else {
            m71315a(1.0f);
        }
        this.f1432M = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (!this.f1436Q) {
            boolean z = true;
            this.f1436Q = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            if (!ViewCompat.isLaidOut(this) || !isEnabled()) {
                z = false;
            }
            m71307a(z);
            m71294i();
            C0429d dVar = this.f1441d;
            if (dVar != null ? dVar.m71258a(drawableState) | false : false) {
                invalidate();
            }
            this.f1436Q = false;
        }
    }

    /* renamed from: d */
    private void m71299d(boolean z) {
        ValueAnimator valueAnimator = this.f1434O;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f1434O.cancel();
        }
        if (!z || !this.f1433N) {
            this.f1441d.m71248c(0.0f);
        } else {
            m71315a(0.0f);
        }
        this.f1432M = true;
    }

    @AbstractC0225au
    /* renamed from: a */
    void m71315a(float f) {
        if (this.f1441d.m71237g() != f) {
            if (this.f1434O == null) {
                this.f1434O = new ValueAnimator();
                this.f1434O.setInterpolator(C0426a.f1474a);
                this.f1434O.setDuration(200L);
                this.f1434O.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.TextInputLayout.5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        TextInputLayout.this.f1441d.m71248c(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                });
            }
            this.f1434O.setFloatValues(this.f1441d.m71237g(), f);
            this.f1434O.start();
        }
    }

    @AbstractC0225au
    /* renamed from: f */
    final boolean m71297f() {
        return this.f1432M;
    }

    /* renamed from: android.support.design.widget.TextInputLayout$a */
    /* loaded from: classes3.dex */
    private class C0425a extends AccessibilityDelegateCompat {
        C0425a() {
        }

        @Override // android.support.p019v4.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(TextInputLayout.class.getSimpleName());
        }

        @Override // android.support.p019v4.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            CharSequence k = TextInputLayout.this.f1441d.m71232k();
            if (!TextUtils.isEmpty(k)) {
                accessibilityEvent.getText().add(k);
            }
        }

        @Override // android.support.p019v4.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName(TextInputLayout.class.getSimpleName());
            CharSequence k = TextInputLayout.this.f1441d.m71232k();
            if (!TextUtils.isEmpty(k)) {
                accessibilityNodeInfoCompat.setText(k);
            }
            if (TextInputLayout.this.f1438a != null) {
                accessibilityNodeInfoCompat.setLabelFor(TextInputLayout.this.f1438a);
            }
            CharSequence text = TextInputLayout.this.f1439b != null ? TextInputLayout.this.f1439b.getText() : null;
            if (!TextUtils.isEmpty(text)) {
                accessibilityNodeInfoCompat.setContentInvalid(true);
                accessibilityNodeInfoCompat.setError(text);
            }
        }
    }

    /* renamed from: a */
    private static boolean m71305a(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
