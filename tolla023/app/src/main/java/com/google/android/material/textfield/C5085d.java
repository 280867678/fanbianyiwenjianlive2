package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.internal.C4955m;
import com.google.android.material.textfield.TextInputLayout;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2576e;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.d */
/* loaded from: classes.dex */
public class C5085d extends AbstractC5098e {

    /* renamed from: d */
    private static final boolean f19617d;

    /* renamed from: e */
    private final TextWatcher f19618e = new C5086a();

    /* renamed from: f */
    private final View.OnFocusChangeListener f19619f = new View$OnFocusChangeListenerC5089c();

    /* renamed from: g */
    private final TextInputLayout.C5067e f19620g = new C5090d(this.f19646a);

    /* renamed from: h */
    private final TextInputLayout.AbstractC5068f f19621h = new C5091e();
    @SuppressLint({"ClickableViewAccessibility"})

    /* renamed from: i */
    private final TextInputLayout.AbstractC5069g f19622i = new C5092f();

    /* renamed from: j */
    private boolean f19623j = false;

    /* renamed from: k */
    private boolean f19624k = false;

    /* renamed from: l */
    private long f19625l = Long.MAX_VALUE;

    /* renamed from: m */
    private StateListDrawable f19626m;

    /* renamed from: n */
    private C2630h f19627n;

    /* renamed from: o */
    private AccessibilityManager f19628o;

    /* renamed from: p */
    private ValueAnimator f19629p;

    /* renamed from: q */
    private ValueAnimator f19630q;

    /* renamed from: com.google.android.material.textfield.d$a */
    /* loaded from: classes.dex */
    class C5086a extends C4955m {

        /* renamed from: com.google.android.material.textfield.d$a$a */
        /* loaded from: classes.dex */
        class RunnableC5087a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ AutoCompleteTextView f19632a;

            RunnableC5087a(AutoCompleteTextView autoCompleteTextView) {
                this.f19632a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean isPopupShowing = this.f19632a.isPopupShowing();
                C5085d.this.m9626E(isPopupShowing);
                C5085d.this.f19623j = isPopupShowing;
            }
        }

        C5086a() {
        }

        @Override // com.google.android.material.internal.C4955m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView m9602y = C5085d.m9602y(C5085d.this.f19646a.getEditText());
            if (C5085d.this.f19628o.isTouchExplorationEnabled() && C5085d.m9627D(m9602y) && !C5085d.this.f19648c.hasFocus()) {
                m9602y.dismissDropDown();
            }
            m9602y.post(new RunnableC5087a(m9602y));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$b */
    /* loaded from: classes.dex */
    public class C5088b implements ValueAnimator.AnimatorUpdateListener {
        C5088b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C5085d.this.f19648c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.textfield.d$c */
    /* loaded from: classes.dex */
    class View$OnFocusChangeListenerC5089c implements View.OnFocusChangeListener {
        View$OnFocusChangeListenerC5089c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            C5085d.this.f19646a.setEndIconActivated(z);
            if (!z) {
                C5085d.this.m9626E(false);
                C5085d.this.f19623j = false;
            }
        }
    }

    /* renamed from: com.google.android.material.textfield.d$d */
    /* loaded from: classes.dex */
    class C5090d extends TextInputLayout.C5067e {
        C5090d(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.C5067e, p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            if (!C5085d.m9627D(C5085d.this.f19646a.getEditText())) {
                c1124c.m22760c0(Spinner.class.getName());
            }
            if (c1124c.m22779M()) {
                c1124c.m22738n0(null);
            }
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: h */
        public void mo9600h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo9600h(view, accessibilityEvent);
            AutoCompleteTextView m9602y = C5085d.m9602y(C5085d.this.f19646a.getEditText());
            if (accessibilityEvent.getEventType() != 1 || !C5085d.this.f19628o.isTouchExplorationEnabled() || C5085d.m9627D(C5085d.this.f19646a.getEditText())) {
                return;
            }
            C5085d.this.m9623H(m9602y);
        }
    }

    /* renamed from: com.google.android.material.textfield.d$e */
    /* loaded from: classes.dex */
    class C5091e implements TextInputLayout.AbstractC5068f {
        C5091e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC5068f
        /* renamed from: a */
        public void mo9550a(TextInputLayout textInputLayout) {
            AutoCompleteTextView m9602y = C5085d.m9602y(textInputLayout.getEditText());
            C5085d.this.m9625F(m9602y);
            C5085d.this.m9605v(m9602y);
            C5085d.this.m9624G(m9602y);
            m9602y.setThreshold(0);
            m9602y.removeTextChangedListener(C5085d.this.f19618e);
            m9602y.addTextChangedListener(C5085d.this.f19618e);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!C5085d.m9627D(m9602y)) {
                C1158w.m22552y0(C5085d.this.f19648c, 2);
            }
            textInputLayout.m9666x6c63f358(C5085d.this.f19620g);
            textInputLayout.setEndIconVisible(true);
        }
    }

    /* renamed from: com.google.android.material.textfield.d$f */
    /* loaded from: classes.dex */
    class C5092f implements TextInputLayout.AbstractC5069g {

        /* renamed from: com.google.android.material.textfield.d$f$a */
        /* loaded from: classes.dex */
        class RunnableC5093a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ AutoCompleteTextView f19639a;

            RunnableC5093a(AutoCompleteTextView autoCompleteTextView) {
                this.f19639a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f19639a.removeTextChangedListener(C5085d.this.f19618e);
            }
        }

        C5092f() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC5069g
        /* renamed from: a */
        public void mo9549a(TextInputLayout textInputLayout, int i) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i != 3) {
                return;
            }
            autoCompleteTextView.post(new RunnableC5093a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == C5085d.this.f19619f) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            if (!C5085d.f19617d) {
                return;
            }
            autoCompleteTextView.setOnDismissListener(null);
        }
    }

    /* renamed from: com.google.android.material.textfield.d$g */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5094g implements View.OnClickListener {
        View$OnClickListenerC5094g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5085d.this.m9623H((AutoCompleteTextView) C5085d.this.f19646a.getEditText());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$h */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC5095h implements View.OnTouchListener {

        /* renamed from: a */
        final /* synthetic */ AutoCompleteTextView f19642a;

        View$OnTouchListenerC5095h(AutoCompleteTextView autoCompleteTextView) {
            this.f19642a = autoCompleteTextView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                if (C5085d.this.m9628C()) {
                    C5085d.this.f19623j = false;
                }
                C5085d.this.m9623H(this.f19642a);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$i */
    /* loaded from: classes.dex */
    public class C5096i implements AutoCompleteTextView.OnDismissListener {
        C5096i() {
        }

        @Override // android.widget.AutoCompleteTextView.OnDismissListener
        public void onDismiss() {
            C5085d.this.f19623j = true;
            C5085d.this.f19625l = System.currentTimeMillis();
            C5085d.this.m9626E(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$j */
    /* loaded from: classes.dex */
    public class C5097j extends AnimatorListenerAdapter {
        C5097j() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5085d c5085d = C5085d.this;
            c5085d.f19648c.setChecked(c5085d.f19624k);
            C5085d.this.f19630q.start();
        }
    }

    static {
        f19617d = Build.VERSION.SDK_INT >= 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5085d(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* renamed from: A */
    private C2630h m9630A(float f, float f2, float f3, int i) {
        C2638m m17495m = C2638m.m17542a().m17513E(f).m17509I(f).m17486v(f2).m17482z(f2).m17495m();
        C2630h m17569m = C2630h.m17569m(this.f19647b, f3);
        m17569m.setShapeAppearanceModel(m17495m);
        m17569m.m17588c0(0, i, 0, i);
        return m17569m;
    }

    /* renamed from: B */
    private void m9629B() {
        this.f19630q = m9601z(67, 0.0f, 1.0f);
        ValueAnimator m9601z = m9601z(50, 1.0f, 0.0f);
        this.f19629p = m9601z;
        m9601z.addListener(new C5097j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public boolean m9628C() {
        long currentTimeMillis = System.currentTimeMillis() - this.f19625l;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public static boolean m9627D(EditText editText) {
        return editText.getKeyListener() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void m9626E(boolean z) {
        if (this.f19624k != z) {
            this.f19624k = z;
            this.f19630q.cancel();
            this.f19629p.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public void m9625F(AutoCompleteTextView autoCompleteTextView) {
        Drawable drawable;
        if (f19617d) {
            int boxBackgroundMode = this.f19646a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                drawable = this.f19627n;
            } else if (boxBackgroundMode != 1) {
                return;
            } else {
                drawable = this.f19626m;
            }
            autoCompleteTextView.setDropDownBackgroundDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: G */
    public void m9624G(AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new View$OnTouchListenerC5095h(autoCompleteTextView));
        autoCompleteTextView.setOnFocusChangeListener(this.f19619f);
        if (f19617d) {
            autoCompleteTextView.setOnDismissListener(new C5096i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public void m9623H(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        if (m9628C()) {
            this.f19623j = false;
        }
        if (this.f19623j) {
            this.f19623j = false;
            return;
        }
        if (f19617d) {
            m9626E(!this.f19624k);
        } else {
            this.f19624k = !this.f19624k;
            this.f19648c.toggle();
        }
        if (!this.f19624k) {
            autoCompleteTextView.dismissDropDown();
            return;
        }
        autoCompleteTextView.requestFocus();
        autoCompleteTextView.showDropDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m9605v(AutoCompleteTextView autoCompleteTextView) {
        if (m9627D(autoCompleteTextView)) {
            return;
        }
        int boxBackgroundMode = this.f19646a.getBoxBackgroundMode();
        C2630h boxBackground = this.f19646a.getBoxBackground();
        int m17682d = C2601a.m17682d(autoCompleteTextView, C2573b.f10936n);
        int[][] iArr = {new int[]{16842919}, new int[0]};
        if (boxBackgroundMode == 2) {
            m9603x(autoCompleteTextView, m17682d, iArr, boxBackground);
        } else if (boxBackgroundMode != 1) {
        } else {
            m9604w(autoCompleteTextView, m17682d, iArr, boxBackground);
        }
    }

    /* renamed from: w */
    private void m9604w(AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, C2630h c2630h) {
        int boxBackgroundColor = this.f19646a.getBoxBackgroundColor();
        int[] iArr2 = {C2601a.m17679g(i, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f19617d) {
            C1158w.m22566r0(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), c2630h, c2630h));
            return;
        }
        C2630h c2630h2 = new C2630h(c2630h.m17615D());
        c2630h2.m17592a0(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c2630h, c2630h2});
        int m22634G = C1158w.m22634G(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int m22636F = C1158w.m22636F(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        C1158w.m22566r0(autoCompleteTextView, layerDrawable);
        C1158w.m22641C0(autoCompleteTextView, m22634G, paddingTop, m22636F, paddingBottom);
    }

    /* renamed from: x */
    private void m9603x(AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, C2630h c2630h) {
        LayerDrawable layerDrawable;
        int m17682d = C2601a.m17682d(autoCompleteTextView, C2573b.f10941s);
        C2630h c2630h2 = new C2630h(c2630h.m17615D());
        int m17679g = C2601a.m17679g(i, m17682d, 0.1f);
        c2630h2.m17592a0(new ColorStateList(iArr, new int[]{m17679g, 0}));
        if (f19617d) {
            c2630h2.setTint(m17682d);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{m17679g, m17682d});
            C2630h c2630h3 = new C2630h(c2630h.m17615D());
            c2630h3.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c2630h2, c2630h3), c2630h});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{c2630h2, c2630h});
        }
        C1158w.m22566r0(autoCompleteTextView, layerDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public static AutoCompleteTextView m9602y(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* renamed from: z */
    private ValueAnimator m9601z(int i, float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2584a.f11758a);
        ofFloat.setDuration(i);
        ofFloat.addUpdateListener(new C5088b());
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5098e
    /* renamed from: a */
    public void mo9555a() {
        float dimensionPixelOffset = this.f19647b.getResources().getDimensionPixelOffset(C2575d.f11004g0);
        float dimensionPixelOffset2 = this.f19647b.getResources().getDimensionPixelOffset(C2575d.f10990Z);
        int dimensionPixelOffset3 = this.f19647b.getResources().getDimensionPixelOffset(C2575d.f10992a0);
        C2630h m9630A = m9630A(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        C2630h m9630A2 = m9630A(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f19627n = m9630A;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f19626m = stateListDrawable;
        stateListDrawable.addState(new int[]{16842922}, m9630A);
        this.f19626m.addState(new int[0], m9630A2);
        this.f19646a.setEndIconDrawable(C0881a.m23785d(this.f19647b, f19617d ? C2576e.f11040e : C2576e.f11041f));
        TextInputLayout textInputLayout = this.f19646a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2581j.f11149g));
        this.f19646a.setEndIconOnClickListener(new View$OnClickListenerC5094g());
        this.f19646a.m9711e(this.f19621h);
        this.f19646a.m9709f(this.f19622i);
        m9629B();
        this.f19628o = (AccessibilityManager) this.f19647b.getSystemService("accessibility");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5098e
    /* renamed from: b */
    public boolean mo9599b(int i) {
        return i != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5098e
    /* renamed from: d */
    public boolean mo9597d() {
        return true;
    }
}
