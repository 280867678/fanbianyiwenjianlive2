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
import com.google.android.material.internal.C4882m;
import com.google.android.material.textfield.TextInputLayout;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2552e;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.d */
/* loaded from: classes.dex */
public class C5012d extends AbstractC5025e {

    /* renamed from: d */
    private static final boolean f19444d;

    /* renamed from: e */
    private final TextWatcher f19445e = new C5013a();

    /* renamed from: f */
    private final View.OnFocusChangeListener f19446f = new View$OnFocusChangeListenerC5016c();

    /* renamed from: g */
    private final TextInputLayout.C4994e f19447g = new C5017d(this.f19473a);

    /* renamed from: h */
    private final TextInputLayout.AbstractC4995f f19448h = new C5018e();
    @SuppressLint({"ClickableViewAccessibility"})

    /* renamed from: i */
    private final TextInputLayout.AbstractC4996g f19449i = new C5019f();

    /* renamed from: j */
    private boolean f19450j = false;

    /* renamed from: k */
    private boolean f19451k = false;

    /* renamed from: l */
    private long f19452l = Long.MAX_VALUE;

    /* renamed from: m */
    private StateListDrawable f19453m;

    /* renamed from: n */
    private C2606h f19454n;

    /* renamed from: o */
    private AccessibilityManager f19455o;

    /* renamed from: p */
    private ValueAnimator f19456p;

    /* renamed from: q */
    private ValueAnimator f19457q;

    /* renamed from: com.google.android.material.textfield.d$a */
    /* loaded from: classes.dex */
    class C5013a extends C4882m {

        /* renamed from: com.google.android.material.textfield.d$a$a */
        /* loaded from: classes.dex */
        class RunnableC5014a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ AutoCompleteTextView f19459a;

            RunnableC5014a(AutoCompleteTextView autoCompleteTextView) {
                this.f19459a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean isPopupShowing = this.f19459a.isPopupShowing();
                C5012d.this.m8716E(isPopupShowing);
                C5012d.this.f19450j = isPopupShowing;
            }
        }

        C5013a() {
        }

        @Override // com.google.android.material.internal.C4882m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView m8692y = C5012d.m8692y(C5012d.this.f19473a.getEditText());
            if (C5012d.this.f19455o.isTouchExplorationEnabled() && C5012d.m8717D(m8692y) && !C5012d.this.f19475c.hasFocus()) {
                m8692y.dismissDropDown();
            }
            m8692y.post(new RunnableC5014a(m8692y));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$b */
    /* loaded from: classes.dex */
    public class C5015b implements ValueAnimator.AnimatorUpdateListener {
        C5015b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C5012d.this.f19475c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.textfield.d$c */
    /* loaded from: classes.dex */
    class View$OnFocusChangeListenerC5016c implements View.OnFocusChangeListener {
        View$OnFocusChangeListenerC5016c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            C5012d.this.f19473a.setEndIconActivated(z);
            if (!z) {
                C5012d.this.m8716E(false);
                C5012d.this.f19450j = false;
            }
        }
    }

    /* renamed from: com.google.android.material.textfield.d$d */
    /* loaded from: classes.dex */
    class C5017d extends TextInputLayout.C4994e {
        C5017d(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.C4994e, p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            if (!C5012d.m8717D(C5012d.this.f19473a.getEditText())) {
                c1116c.m21715c0(Spinner.class.getName());
            }
            if (c1116c.m21734M()) {
                c1116c.m21693n0(null);
            }
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: h */
        public void mo8690h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo8690h(view, accessibilityEvent);
            AutoCompleteTextView m8692y = C5012d.m8692y(C5012d.this.f19473a.getEditText());
            if (accessibilityEvent.getEventType() != 1 || !C5012d.this.f19455o.isTouchExplorationEnabled() || C5012d.m8717D(C5012d.this.f19473a.getEditText())) {
                return;
            }
            C5012d.this.m8713H(m8692y);
        }
    }

    /* renamed from: com.google.android.material.textfield.d$e */
    /* loaded from: classes.dex */
    class C5018e implements TextInputLayout.AbstractC4995f {
        C5018e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4995f
        /* renamed from: a */
        public void mo8640a(TextInputLayout textInputLayout) {
            AutoCompleteTextView m8692y = C5012d.m8692y(textInputLayout.getEditText());
            C5012d.this.m8715F(m8692y);
            C5012d.this.m8695v(m8692y);
            C5012d.this.m8714G(m8692y);
            m8692y.setThreshold(0);
            m8692y.removeTextChangedListener(C5012d.this.f19445e);
            m8692y.addTextChangedListener(C5012d.this.f19445e);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!C5012d.m8717D(m8692y)) {
                C1150w.m21507y0(C5012d.this.f19475c, 2);
            }
            textInputLayout.m8756x6c63f358(C5012d.this.f19447g);
            textInputLayout.setEndIconVisible(true);
        }
    }

    /* renamed from: com.google.android.material.textfield.d$f */
    /* loaded from: classes.dex */
    class C5019f implements TextInputLayout.AbstractC4996g {

        /* renamed from: com.google.android.material.textfield.d$f$a */
        /* loaded from: classes.dex */
        class RunnableC5020a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ AutoCompleteTextView f19466a;

            RunnableC5020a(AutoCompleteTextView autoCompleteTextView) {
                this.f19466a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f19466a.removeTextChangedListener(C5012d.this.f19445e);
            }
        }

        C5019f() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4996g
        /* renamed from: a */
        public void mo8639a(TextInputLayout textInputLayout, int i) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i != 3) {
                return;
            }
            autoCompleteTextView.post(new RunnableC5020a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == C5012d.this.f19446f) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            if (!C5012d.f19444d) {
                return;
            }
            autoCompleteTextView.setOnDismissListener(null);
        }
    }

    /* renamed from: com.google.android.material.textfield.d$g */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5021g implements View.OnClickListener {
        View$OnClickListenerC5021g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5012d.this.m8713H((AutoCompleteTextView) C5012d.this.f19473a.getEditText());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$h */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC5022h implements View.OnTouchListener {

        /* renamed from: a */
        final /* synthetic */ AutoCompleteTextView f19469a;

        View$OnTouchListenerC5022h(AutoCompleteTextView autoCompleteTextView) {
            this.f19469a = autoCompleteTextView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                if (C5012d.this.m8718C()) {
                    C5012d.this.f19450j = false;
                }
                C5012d.this.m8713H(this.f19469a);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$i */
    /* loaded from: classes.dex */
    public class C5023i implements AutoCompleteTextView.OnDismissListener {
        C5023i() {
        }

        @Override // android.widget.AutoCompleteTextView.OnDismissListener
        public void onDismiss() {
            C5012d.this.f19450j = true;
            C5012d.this.f19452l = System.currentTimeMillis();
            C5012d.this.m8716E(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$j */
    /* loaded from: classes.dex */
    public class C5024j extends AnimatorListenerAdapter {
        C5024j() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5012d c5012d = C5012d.this;
            c5012d.f19475c.setChecked(c5012d.f19451k);
            C5012d.this.f19457q.start();
        }
    }

    static {
        f19444d = Build.VERSION.SDK_INT >= 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5012d(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* renamed from: A */
    private C2606h m8720A(float f, float f2, float f3, int i) {
        C2614m m16488m = C2614m.m16535a().m16506E(f).m16502I(f).m16479v(f2).m16475z(f2).m16488m();
        C2606h m16562m = C2606h.m16562m(this.f19474b, f3);
        m16562m.setShapeAppearanceModel(m16488m);
        m16562m.m16581c0(0, i, 0, i);
        return m16562m;
    }

    /* renamed from: B */
    private void m8719B() {
        this.f19457q = m8691z(67, 0.0f, 1.0f);
        ValueAnimator m8691z = m8691z(50, 1.0f, 0.0f);
        this.f19456p = m8691z;
        m8691z.addListener(new C5024j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public boolean m8718C() {
        long currentTimeMillis = System.currentTimeMillis() - this.f19452l;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public static boolean m8717D(EditText editText) {
        return editText.getKeyListener() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void m8716E(boolean z) {
        if (this.f19451k != z) {
            this.f19451k = z;
            this.f19457q.cancel();
            this.f19456p.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public void m8715F(AutoCompleteTextView autoCompleteTextView) {
        Drawable drawable;
        if (f19444d) {
            int boxBackgroundMode = this.f19473a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                drawable = this.f19454n;
            } else if (boxBackgroundMode != 1) {
                return;
            } else {
                drawable = this.f19453m;
            }
            autoCompleteTextView.setDropDownBackgroundDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: G */
    public void m8714G(AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new View$OnTouchListenerC5022h(autoCompleteTextView));
        autoCompleteTextView.setOnFocusChangeListener(this.f19446f);
        if (f19444d) {
            autoCompleteTextView.setOnDismissListener(new C5023i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public void m8713H(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        if (m8718C()) {
            this.f19450j = false;
        }
        if (this.f19450j) {
            this.f19450j = false;
            return;
        }
        if (f19444d) {
            m8716E(!this.f19451k);
        } else {
            this.f19451k = !this.f19451k;
            this.f19475c.toggle();
        }
        if (!this.f19451k) {
            autoCompleteTextView.dismissDropDown();
            return;
        }
        autoCompleteTextView.requestFocus();
        autoCompleteTextView.showDropDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m8695v(AutoCompleteTextView autoCompleteTextView) {
        if (m8717D(autoCompleteTextView)) {
            return;
        }
        int boxBackgroundMode = this.f19473a.getBoxBackgroundMode();
        C2606h boxBackground = this.f19473a.getBoxBackground();
        int m16675d = C2577a.m16675d(autoCompleteTextView, C2549b.f10908n);
        int[][] iArr = {new int[]{16842919}, new int[0]};
        if (boxBackgroundMode == 2) {
            m8693x(autoCompleteTextView, m16675d, iArr, boxBackground);
        } else if (boxBackgroundMode != 1) {
        } else {
            m8694w(autoCompleteTextView, m16675d, iArr, boxBackground);
        }
    }

    /* renamed from: w */
    private void m8694w(AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, C2606h c2606h) {
        int boxBackgroundColor = this.f19473a.getBoxBackgroundColor();
        int[] iArr2 = {C2577a.m16672g(i, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f19444d) {
            C1150w.m21521r0(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), c2606h, c2606h));
            return;
        }
        C2606h c2606h2 = new C2606h(c2606h.m16608D());
        c2606h2.m16585a0(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c2606h, c2606h2});
        int m21589G = C1150w.m21589G(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int m21591F = C1150w.m21591F(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        C1150w.m21521r0(autoCompleteTextView, layerDrawable);
        C1150w.m21596C0(autoCompleteTextView, m21589G, paddingTop, m21591F, paddingBottom);
    }

    /* renamed from: x */
    private void m8693x(AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, C2606h c2606h) {
        LayerDrawable layerDrawable;
        int m16675d = C2577a.m16675d(autoCompleteTextView, C2549b.f10913s);
        C2606h c2606h2 = new C2606h(c2606h.m16608D());
        int m16672g = C2577a.m16672g(i, m16675d, 0.1f);
        c2606h2.m16585a0(new ColorStateList(iArr, new int[]{m16672g, 0}));
        if (f19444d) {
            c2606h2.setTint(m16675d);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{m16672g, m16675d});
            C2606h c2606h3 = new C2606h(c2606h.m16608D());
            c2606h3.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c2606h2, c2606h3), c2606h});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{c2606h2, c2606h});
        }
        C1150w.m21521r0(autoCompleteTextView, layerDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public static AutoCompleteTextView m8692y(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* renamed from: z */
    private ValueAnimator m8691z(int i, float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2560a.f11730a);
        ofFloat.setDuration(i);
        ofFloat.addUpdateListener(new C5015b());
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5025e
    /* renamed from: a */
    public void mo8645a() {
        float dimensionPixelOffset = this.f19474b.getResources().getDimensionPixelOffset(C2551d.f10976g0);
        float dimensionPixelOffset2 = this.f19474b.getResources().getDimensionPixelOffset(C2551d.f10962Z);
        int dimensionPixelOffset3 = this.f19474b.getResources().getDimensionPixelOffset(C2551d.f10964a0);
        C2606h m8720A = m8720A(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        C2606h m8720A2 = m8720A(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f19454n = m8720A;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f19453m = stateListDrawable;
        stateListDrawable.addState(new int[]{16842922}, m8720A);
        this.f19453m.addState(new int[0], m8720A2);
        this.f19473a.setEndIconDrawable(C0873a.m22740d(this.f19474b, f19444d ? C2552e.f11012e : C2552e.f11013f));
        TextInputLayout textInputLayout = this.f19473a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2557j.f11121g));
        this.f19473a.setEndIconOnClickListener(new View$OnClickListenerC5021g());
        this.f19473a.m8801e(this.f19448h);
        this.f19473a.m8799f(this.f19449i);
        m8719B();
        this.f19455o = (AccessibilityManager) this.f19474b.getSystemService("accessibility");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5025e
    /* renamed from: b */
    public boolean mo8689b(int i) {
        return i != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5025e
    /* renamed from: d */
    public boolean mo8687d() {
        return true;
    }
}
