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
import com.google.android.material.internal.C4858m;
import com.google.android.material.textfield.TextInputLayout;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2534e;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.textfield.d */
/* loaded from: classes.dex */
public class C4988d extends AbstractC5001e {

    /* renamed from: d */
    private static final boolean f19431d;

    /* renamed from: e */
    private final TextWatcher f19432e = new C4989a();

    /* renamed from: f */
    private final View.OnFocusChangeListener f19433f = new View$OnFocusChangeListenerC4992c();

    /* renamed from: g */
    private final TextInputLayout.C4970e f19434g = new C4993d(this.f19460a);

    /* renamed from: h */
    private final TextInputLayout.AbstractC4971f f19435h = new C4994e();
    @SuppressLint({"ClickableViewAccessibility"})

    /* renamed from: i */
    private final TextInputLayout.AbstractC4972g f19436i = new C4995f();

    /* renamed from: j */
    private boolean f19437j = false;

    /* renamed from: k */
    private boolean f19438k = false;

    /* renamed from: l */
    private long f19439l = Long.MAX_VALUE;

    /* renamed from: m */
    private StateListDrawable f19440m;

    /* renamed from: n */
    private C2588h f19441n;

    /* renamed from: o */
    private AccessibilityManager f19442o;

    /* renamed from: p */
    private ValueAnimator f19443p;

    /* renamed from: q */
    private ValueAnimator f19444q;

    /* renamed from: com.google.android.material.textfield.d$a */
    /* loaded from: classes.dex */
    class C4989a extends C4858m {

        /* renamed from: com.google.android.material.textfield.d$a$a */
        /* loaded from: classes.dex */
        class RunnableC4990a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ AutoCompleteTextView f19446a;

            RunnableC4990a(AutoCompleteTextView autoCompleteTextView) {
                this.f19446a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean isPopupShowing = this.f19446a.isPopupShowing();
                C4988d.this.m22362E(isPopupShowing);
                C4988d.this.f19437j = isPopupShowing;
            }
        }

        C4989a() {
        }

        @Override // com.google.android.material.internal.C4858m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView m22386y = C4988d.m22386y(C4988d.this.f19460a.getEditText());
            if (C4988d.this.f19442o.isTouchExplorationEnabled() && C4988d.m22361D(m22386y) && !C4988d.this.f19462c.hasFocus()) {
                m22386y.dismissDropDown();
            }
            m22386y.post(new RunnableC4990a(m22386y));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$b */
    /* loaded from: classes.dex */
    public class C4991b implements ValueAnimator.AnimatorUpdateListener {
        C4991b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C4988d.this.f19462c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.textfield.d$c */
    /* loaded from: classes.dex */
    class View$OnFocusChangeListenerC4992c implements View.OnFocusChangeListener {
        View$OnFocusChangeListenerC4992c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            C4988d.this.f19460a.setEndIconActivated(z);
            if (!z) {
                C4988d.this.m22362E(false);
                C4988d.this.f19437j = false;
            }
        }
    }

    /* renamed from: com.google.android.material.textfield.d$d */
    /* loaded from: classes.dex */
    class C4993d extends TextInputLayout.C4970e {
        C4993d(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.C4970e, p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            if (!C4988d.m22361D(C4988d.this.f19460a.getEditText())) {
                c1098c.mo6018c0(Spinner.class.getName());
            }
            if (c1098c.mo6004M()) {
                c1098c.mo6037n0(null);
            }
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: h */
        public void mo4555h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo4555h(view, accessibilityEvent);
            AutoCompleteTextView m22386y = C4988d.m22386y(C4988d.this.f19460a.getEditText());
            if (accessibilityEvent.getEventType() != 1 || !C4988d.this.f19442o.isTouchExplorationEnabled() || C4988d.m22361D(C4988d.this.f19460a.getEditText())) {
                return;
            }
            C4988d.this.m22365H(m22386y);
        }
    }

    /* renamed from: com.google.android.material.textfield.d$e */
    /* loaded from: classes.dex */
    class C4994e implements TextInputLayout.AbstractC4971f {
        C4994e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4971f
        /* renamed from: a */
        public void mo18235a(TextInputLayout textInputLayout) {
            AutoCompleteTextView m22386y = C4988d.m22386y(textInputLayout.getEditText());
            C4988d.this.m22363F(m22386y);
            C4988d.this.m22383v(m22386y);
            C4988d.this.m22364G(m22386y);
            m22386y.setThreshold(0);
            m22386y.removeTextChangedListener(C4988d.this.f19432e);
            m22386y.addTextChangedListener(C4988d.this.f19432e);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!C4988d.m22361D(m22386y)) {
                C1132w.m6341y0(C4988d.this.f19462c, 2);
            }
            textInputLayout.m32930x6c63f358(C4988d.this.f19434g);
            textInputLayout.setEndIconVisible(true);
        }
    }

    /* renamed from: com.google.android.material.textfield.d$f */
    /* loaded from: classes.dex */
    class C4995f implements TextInputLayout.AbstractC4972g {

        /* renamed from: com.google.android.material.textfield.d$f$a */
        /* loaded from: classes.dex */
        class RunnableC4996a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ AutoCompleteTextView f19453a;

            RunnableC4996a(AutoCompleteTextView autoCompleteTextView) {
                this.f19453a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f19453a.removeTextChangedListener(C4988d.this.f19432e);
            }
        }

        C4995f() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.AbstractC4972g
        /* renamed from: a */
        public void mo18236a(TextInputLayout textInputLayout, int i) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i != 3) {
                return;
            }
            autoCompleteTextView.post(new RunnableC4996a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == C4988d.this.f19433f) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            if (!C4988d.f19431d) {
                return;
            }
            autoCompleteTextView.setOnDismissListener(null);
        }
    }

    /* renamed from: com.google.android.material.textfield.d$g */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4997g implements View.OnClickListener {
        View$OnClickListenerC4997g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C4988d.this.m22365H((AutoCompleteTextView) C4988d.this.f19460a.getEditText());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$h */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC4998h implements View.OnTouchListener {

        /* renamed from: a */
        final /* synthetic */ AutoCompleteTextView f19456a;

        View$OnTouchListenerC4998h(AutoCompleteTextView autoCompleteTextView) {
            this.f19456a = autoCompleteTextView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                if (C4988d.this.m22360C()) {
                    C4988d.this.f19437j = false;
                }
                C4988d.this.m22365H(this.f19456a);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$i */
    /* loaded from: classes.dex */
    public class C4999i implements AutoCompleteTextView.OnDismissListener {
        C4999i() {
        }

        @Override // android.widget.AutoCompleteTextView.OnDismissListener
        public void onDismiss() {
            C4988d.this.f19437j = true;
            C4988d.this.f19439l = System.currentTimeMillis();
            C4988d.this.m22362E(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.textfield.d$j */
    /* loaded from: classes.dex */
    public class C5000j extends AnimatorListenerAdapter {
        C5000j() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4988d c4988d = C4988d.this;
            c4988d.f19462c.setChecked(c4988d.f19438k);
            C4988d.this.f19444q.start();
        }
    }

    static {
        f19431d = Build.VERSION.SDK_INT >= 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4988d(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    /* renamed from: A */
    private C2588h m22358A(float f, float f2, float f3, int i) {
        C2596m mo9370m = C2596m.m12904a().mo9364E(f).mo9368I(f).mo9378v(f2).mo9382z(f2).mo9370m();
        C2588h m12841m = C2588h.m12841m(this.f19461b, f3);
        m12841m.setShapeAppearanceModel(mo9370m);
        m12841m.mo9305c0(0, i, 0, i);
        return m12841m;
    }

    /* renamed from: B */
    private void m22359B() {
        this.f19444q = m22387z(67, 0.0f, 1.0f);
        ValueAnimator m22387z = m22387z(50, 1.0f, 0.0f);
        this.f19443p = m22387z;
        m22387z.addListener(new C5000j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public boolean m22360C() {
        long currentTimeMillis = System.currentTimeMillis() - this.f19439l;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public static boolean m22361D(EditText editText) {
        return editText.getKeyListener() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void m22362E(boolean z) {
        if (this.f19438k != z) {
            this.f19438k = z;
            this.f19444q.cancel();
            this.f19443p.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public void m22363F(AutoCompleteTextView autoCompleteTextView) {
        Drawable drawable;
        if (f19431d) {
            int boxBackgroundMode = this.f19460a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                drawable = this.f19441n;
            } else if (boxBackgroundMode != 1) {
                return;
            } else {
                drawable = this.f19440m;
            }
            autoCompleteTextView.setDropDownBackgroundDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: G */
    public void m22364G(AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new View$OnTouchListenerC4998h(autoCompleteTextView));
        autoCompleteTextView.setOnFocusChangeListener(this.f19433f);
        if (f19431d) {
            autoCompleteTextView.setOnDismissListener(new C4999i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public void m22365H(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        if (m22360C()) {
            this.f19437j = false;
        }
        if (this.f19437j) {
            this.f19437j = false;
            return;
        }
        if (f19431d) {
            m22362E(!this.f19438k);
        } else {
            this.f19438k = !this.f19438k;
            this.f19462c.toggle();
        }
        if (!this.f19438k) {
            autoCompleteTextView.dismissDropDown();
            return;
        }
        autoCompleteTextView.requestFocus();
        autoCompleteTextView.showDropDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m22383v(AutoCompleteTextView autoCompleteTextView) {
        if (m22361D(autoCompleteTextView)) {
            return;
        }
        int boxBackgroundMode = this.f19460a.getBoxBackgroundMode();
        C2588h boxBackground = this.f19460a.getBoxBackground();
        int m12741d = C2559a.m12741d(autoCompleteTextView, C2531b.f10902n);
        int[][] iArr = {new int[]{16842919}, new int[0]};
        if (boxBackgroundMode == 2) {
            m22385x(autoCompleteTextView, m12741d, iArr, boxBackground);
        } else if (boxBackgroundMode != 1) {
        } else {
            m22384w(autoCompleteTextView, m12741d, iArr, boxBackground);
        }
    }

    /* renamed from: w */
    private void m22384w(AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, C2588h c2588h) {
        int boxBackgroundColor = this.f19460a.getBoxBackgroundColor();
        int[] iArr2 = {C2559a.m12744g(i, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f19431d) {
            C1132w.m6327r0(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), c2588h, c2588h));
            return;
        }
        C2588h c2588h2 = new C2588h(c2588h.mo9288D());
        c2588h2.mo9303a0(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c2588h, c2588h2});
        int m6259G = C1132w.m6259G(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int m6257F = C1132w.m6257F(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        C1132w.m6327r0(autoCompleteTextView, layerDrawable);
        C1132w.m6252C0(autoCompleteTextView, m6259G, paddingTop, m6257F, paddingBottom);
    }

    /* renamed from: x */
    private void m22385x(AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, C2588h c2588h) {
        LayerDrawable layerDrawable;
        int m12741d = C2559a.m12741d(autoCompleteTextView, C2531b.f10907s);
        C2588h c2588h2 = new C2588h(c2588h.mo9288D());
        int m12744g = C2559a.m12744g(i, m12741d, 0.1f);
        c2588h2.mo9303a0(new ColorStateList(iArr, new int[]{m12744g, 0}));
        if (f19431d) {
            c2588h2.setTint(m12741d);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{m12744g, m12741d});
            C2588h c2588h3 = new C2588h(c2588h.mo9288D());
            c2588h3.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c2588h2, c2588h3), c2588h});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{c2588h2, c2588h});
        }
        C1132w.m6327r0(autoCompleteTextView, layerDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public static AutoCompleteTextView m22386y(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* renamed from: z */
    private ValueAnimator m22387z(int i, float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(C2542a.f11724a);
        ofFloat.setDuration(i);
        ofFloat.addUpdateListener(new C4991b());
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5001e
    /* renamed from: a */
    public void mo18244a() {
        float dimensionPixelOffset = this.f19461b.getResources().getDimensionPixelOffset(C2533d.f10970g0);
        float dimensionPixelOffset2 = this.f19461b.getResources().getDimensionPixelOffset(C2533d.f10956Z);
        int dimensionPixelOffset3 = this.f19461b.getResources().getDimensionPixelOffset(C2533d.f10958a0);
        C2588h m22358A = m22358A(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        C2588h m22358A2 = m22358A(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f19441n = m22358A;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f19440m = stateListDrawable;
        stateListDrawable.addState(new int[]{16842922}, m22358A);
        this.f19440m.addState(new int[0], m22358A2);
        this.f19460a.setEndIconDrawable(C0855a.m4860d(this.f19461b, f19431d ? C2534e.f11006e : C2534e.f11007f));
        TextInputLayout textInputLayout = this.f19460a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(C2539j.f11115g));
        this.f19460a.setEndIconOnClickListener(new View$OnClickListenerC4997g());
        this.f19460a.mo18090e(this.f19435h);
        this.f19460a.mo18092f(this.f19436i);
        m22359B();
        this.f19442o = (AccessibilityManager) this.f19461b.getSystemService("accessibility");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5001e
    /* renamed from: b */
    public boolean mo18260b(int i) {
        return i != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.AbstractC5001e
    /* renamed from: d */
    public boolean mo18261d() {
        return true;
    }
}
