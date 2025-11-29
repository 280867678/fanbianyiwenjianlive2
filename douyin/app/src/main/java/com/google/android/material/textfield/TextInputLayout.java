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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.f;
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.p;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.alipay.sdk.util.g;
import com.google.android.material.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.e;
import com.google.android.material.internal.k;
import com.google.android.material.internal.l;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    private static final int r1 = 167;
    private static final int s1 = -1;
    private static final String t1 = "TextInputLayout";
    public static final int u1 = 0;
    public static final int v1 = 1;
    public static final int w1 = 2;
    private boolean A0;
    private GradientDrawable B0;
    private final int C0;
    private final int D0;
    private int E0;
    private final int F0;
    private float G0;
    private float H0;
    private float I0;
    private float J0;
    private int K0;
    private final int L0;
    private final int M0;
    @ColorInt
    private int N0;
    @ColorInt
    private int O0;
    private Drawable P0;
    private final Rect Q0;
    private final RectF R0;
    private Typeface S0;
    private boolean T0;
    private Drawable U0;
    private CharSequence V0;
    private CheckableImageButton W0;
    private boolean X0;
    private Drawable Y0;
    private Drawable Z0;
    private ColorStateList a1;
    private boolean b1;
    private PorterDuff.Mode c1;
    private boolean d1;
    private ColorStateList e1;
    private ColorStateList f1;
    @ColorInt
    private final int g1;
    @ColorInt
    private final int h1;
    @ColorInt
    private int i1;
    @ColorInt
    private final int j1;
    private boolean k1;
    final com.google.android.material.internal.c l1;
    private boolean m1;
    private ValueAnimator n1;
    private final FrameLayout o0;
    private boolean o1;
    EditText p0;
    private boolean p1;
    private CharSequence q0;
    private boolean q1;
    private final com.google.android.material.textfield.b r0;
    boolean s0;
    private int t0;
    private boolean u0;
    private TextView v0;
    private final int w0;
    private final int x0;
    private boolean y0;
    private CharSequence z0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface BoxBackgroundMode {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        CharSequence o0;
        boolean p0;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.o0) + g.f3195d;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.o0, parcel, i);
            parcel.writeInt(this.p0 ? 1 : 0);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.p0 = parcel.readInt() != 1 ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.b(!textInputLayout.q1);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.s0) {
                textInputLayout2.a(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TextInputLayout.this.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.l1.c(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes.dex */
    public static class d extends androidx.core.view.a {

        /* renamed from: a  reason: collision with root package name */
        private final TextInputLayout f6962a;

        public d(TextInputLayout textInputLayout) {
            this.f6962a = textInputLayout;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.o0.d dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            EditText editText = this.f6962a.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f6962a.getHint();
            CharSequence error = this.f6962a.getError();
            CharSequence counterOverflowDescription = this.f6962a.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !TextUtils.isEmpty(error);
            boolean z4 = false;
            boolean z5 = z3 || !TextUtils.isEmpty(counterOverflowDescription);
            if (z) {
                dVar.h(text);
            } else if (z2) {
                dVar.h(hint);
            }
            if (z2) {
                dVar.d(hint);
                if (!z && z2) {
                    z4 = true;
                }
                dVar.u(z4);
            }
            if (z5) {
                if (!z3) {
                    error = counterOverflowDescription;
                }
                dVar.c(error);
                dVar.f(true);
            }
        }

        @Override // androidx.core.view.a
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            EditText editText = this.f6962a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            if (TextUtils.isEmpty(text)) {
                text = this.f6962a.getHint();
            }
            if (!TextUtils.isEmpty(text)) {
                accessibilityEvent.getText().add(text);
            }
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    private void A() {
        Drawable background;
        EditText editText = this.p0;
        if (editText != null && (background = editText.getBackground()) != null) {
            if (p.a(background)) {
                background = background.mutate();
            }
            com.google.android.material.internal.d.a(this, this.p0, new Rect());
            Rect bounds = background.getBounds();
            if (bounds.left != bounds.right) {
                Rect rect = new Rect();
                background.getPadding(rect);
                background.setBounds(bounds.left - rect.left, bounds.top, bounds.right + (rect.right * 2), this.p0.getBottom());
            }
        }
    }

    private void B() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.o0.getLayoutParams();
        int r = r();
        if (r != layoutParams.topMargin) {
            layoutParams.topMargin = r;
            this.o0.requestLayout();
        }
    }

    private void C() {
        if (this.p0 != null) {
            if (z()) {
                if (this.W0 == null) {
                    this.W0 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_password_icon, (ViewGroup) this.o0, false);
                    this.W0.setImageDrawable(this.U0);
                    this.W0.setContentDescription(this.V0);
                    this.o0.addView(this.W0);
                    this.W0.setOnClickListener(new b());
                }
                EditText editText = this.p0;
                if (editText != null && ViewCompat.D(editText) <= 0) {
                    this.p0.setMinimumHeight(ViewCompat.D(this.W0));
                }
                this.W0.setVisibility(0);
                this.W0.setChecked(this.X0);
                if (this.Y0 == null) {
                    this.Y0 = new ColorDrawable();
                }
                this.Y0.setBounds(0, 0, this.W0.getMeasuredWidth(), 1);
                Drawable[] h = TextViewCompat.h(this.p0);
                if (h[2] != this.Y0) {
                    this.Z0 = h[2];
                }
                TextViewCompat.a(this.p0, h[0], h[1], this.Y0, h[3]);
                this.W0.setPadding(this.p0.getPaddingLeft(), this.p0.getPaddingTop(), this.p0.getPaddingRight(), this.p0.getPaddingBottom());
                return;
            }
            CheckableImageButton checkableImageButton = this.W0;
            if (checkableImageButton != null && checkableImageButton.getVisibility() == 0) {
                this.W0.setVisibility(8);
            }
            if (this.Y0 != null) {
                Drawable[] h2 = TextViewCompat.h(this.p0);
                if (h2[2] == this.Y0) {
                    TextViewCompat.a(this.p0, h2[0], h2[1], this.Z0, h2[3]);
                    this.Y0 = null;
                }
            }
        }
    }

    private void D() {
        if (this.E0 != 0 && this.B0 != null && this.p0 != null && getRight() != 0) {
            int left = this.p0.getLeft();
            int p = p();
            int right = this.p0.getRight();
            int bottom = this.p0.getBottom() + this.C0;
            if (this.E0 == 2) {
                int i = this.M0;
                left += i / 2;
                p -= i / 2;
                right -= i / 2;
                bottom += i / 2;
            }
            this.B0.setBounds(left, p, right, bottom);
            m();
            A();
        }
    }

    private void d(boolean z) {
        ValueAnimator valueAnimator = this.n1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.n1.cancel();
        }
        if (!z || !this.m1) {
            this.l1.c(0.0f);
        } else {
            a(0.0f);
        }
        if (t() && ((com.google.android.material.textfield.a) this.B0).a()) {
            s();
        }
        this.k1 = true;
    }

    @NonNull
    private Drawable getBoxBackground() {
        int i = this.E0;
        if (i == 1 || i == 2) {
            return this.B0;
        }
        throw new IllegalStateException();
    }

    private float[] getCornerRadiiAsArray() {
        if (!l.a(this)) {
            float f = this.G0;
            float f2 = this.H0;
            float f3 = this.I0;
            float f4 = this.J0;
            return new float[]{f, f, f2, f2, f3, f3, f4, f4};
        }
        float f5 = this.H0;
        float f6 = this.G0;
        float f7 = this.J0;
        float f8 = this.I0;
        return new float[]{f5, f5, f6, f6, f7, f7, f8, f8};
    }

    private void m() {
        int i;
        Drawable drawable;
        if (this.B0 != null) {
            y();
            EditText editText = this.p0;
            if (editText != null && this.E0 == 2) {
                if (editText.getBackground() != null) {
                    this.P0 = this.p0.getBackground();
                }
                ViewCompat.a(this.p0, (Drawable) null);
            }
            EditText editText2 = this.p0;
            if (!(editText2 == null || this.E0 != 1 || (drawable = this.P0) == null)) {
                ViewCompat.a(editText2, drawable);
            }
            int i2 = this.K0;
            if (i2 > -1 && (i = this.N0) != 0) {
                this.B0.setStroke(i2, i);
            }
            this.B0.setCornerRadii(getCornerRadiiAsArray());
            this.B0.setColor(this.O0);
            invalidate();
        }
    }

    private void n() {
        if (this.U0 == null) {
            return;
        }
        if (this.b1 || this.d1) {
            this.U0 = androidx.core.graphics.drawable.a.i(this.U0).mutate();
            if (this.b1) {
                androidx.core.graphics.drawable.a.a(this.U0, this.a1);
            }
            if (this.d1) {
                androidx.core.graphics.drawable.a.a(this.U0, this.c1);
            }
            CheckableImageButton checkableImageButton = this.W0;
            if (checkableImageButton != null) {
                Drawable drawable = checkableImageButton.getDrawable();
                Drawable drawable2 = this.U0;
                if (drawable != drawable2) {
                    this.W0.setImageDrawable(drawable2);
                }
            }
        }
    }

    private void o() {
        int i = this.E0;
        if (i == 0) {
            this.B0 = null;
        } else if (i == 2 && this.y0 && !(this.B0 instanceof com.google.android.material.textfield.a)) {
            this.B0 = new com.google.android.material.textfield.a();
        } else if (!(this.B0 instanceof GradientDrawable)) {
            this.B0 = new GradientDrawable();
        }
    }

    private int p() {
        EditText editText = this.p0;
        if (editText == null) {
            return 0;
        }
        int i = this.E0;
        if (i == 1) {
            return editText.getTop();
        }
        if (i != 2) {
            return 0;
        }
        return editText.getTop() + r();
    }

    private int q() {
        int i = this.E0;
        if (i == 1) {
            return getBoxBackground().getBounds().top + this.F0;
        }
        if (i != 2) {
            return getPaddingTop();
        }
        return getBoxBackground().getBounds().top - r();
    }

    private int r() {
        float d2;
        if (!this.y0) {
            return 0;
        }
        int i = this.E0;
        if (i == 0 || i == 1) {
            d2 = this.l1.d();
        } else if (i != 2) {
            return 0;
        } else {
            d2 = this.l1.d() / 2.0f;
        }
        return (int) d2;
    }

    private void s() {
        if (t()) {
            ((com.google.android.material.textfield.a) this.B0).b();
        }
    }

    private void setEditText(EditText editText) {
        if (this.p0 == null) {
            if (!(editText instanceof TextInputEditText)) {
                Log.i(t1, "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.p0 = editText;
            w();
            setTextInputAccessibilityDelegate(new d(this));
            if (!v()) {
                this.l1.c(this.p0.getTypeface());
            }
            this.l1.b(this.p0.getTextSize());
            int gravity = this.p0.getGravity();
            this.l1.b((gravity & (-113)) | 48);
            this.l1.d(gravity);
            this.p0.addTextChangedListener(new a());
            if (this.e1 == null) {
                this.e1 = this.p0.getHintTextColors();
            }
            if (this.y0) {
                if (TextUtils.isEmpty(this.z0)) {
                    this.q0 = this.p0.getHint();
                    setHint(this.q0);
                    this.p0.setHint((CharSequence) null);
                }
                this.A0 = true;
            }
            if (this.v0 != null) {
                a(this.p0.getText().length());
            }
            this.r0.a();
            C();
            a(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.z0)) {
            this.z0 = charSequence;
            this.l1.a(charSequence);
            if (!this.k1) {
                x();
            }
        }
    }

    private boolean t() {
        return this.y0 && !TextUtils.isEmpty(this.z0) && (this.B0 instanceof com.google.android.material.textfield.a);
    }

    private void u() {
        Drawable background;
        int i = Build.VERSION.SDK_INT;
        if ((i == 21 || i == 22) && (background = this.p0.getBackground()) != null && !this.o1) {
            Drawable newDrawable = background.getConstantState().newDrawable();
            if (background instanceof DrawableContainer) {
                this.o1 = e.a((DrawableContainer) background, newDrawable.getConstantState());
            }
            if (!this.o1) {
                ViewCompat.a(this.p0, newDrawable);
                this.o1 = true;
                w();
            }
        }
    }

    private boolean v() {
        EditText editText = this.p0;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private void w() {
        o();
        if (this.E0 != 0) {
            B();
        }
        D();
    }

    private void x() {
        if (t()) {
            RectF rectF = this.R0;
            this.l1.a(rectF);
            a(rectF);
            ((com.google.android.material.textfield.a) this.B0).a(rectF);
        }
    }

    private void y() {
        int i = this.E0;
        if (i == 1) {
            this.K0 = 0;
        } else if (i == 2 && this.i1 == 0) {
            this.i1 = this.f1.getColorForState(getDrawableState(), this.f1.getDefaultColor());
        }
    }

    private boolean z() {
        return this.T0 && (v() || this.X0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.o0.addView(view, layoutParams2);
            this.o0.setLayoutParams(layoutParams);
            B();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        a(z, false);
    }

    public boolean c() {
        return this.r0.o();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText;
        if (this.q0 == null || (editText = this.p0) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        boolean z = this.A0;
        this.A0 = false;
        CharSequence hint = editText.getHint();
        this.p0.setHint(this.q0);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
        } finally {
            this.p0.setHint(hint);
            this.A0 = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.q1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.q1 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        GradientDrawable gradientDrawable = this.B0;
        if (gradientDrawable != null) {
            gradientDrawable.draw(canvas);
        }
        super.draw(canvas);
        if (this.y0) {
            this.l1.a(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (!this.p1) {
            boolean z = true;
            this.p1 = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            if (!ViewCompat.q0(this) || !isEnabled()) {
                z = false;
            }
            b(z);
            k();
            D();
            l();
            com.google.android.material.internal.c cVar = this.l1;
            if (cVar != null ? cVar.a(drawableState) | false : false) {
                invalidate();
            }
            this.p1 = false;
        }
    }

    public boolean e() {
        return this.r0.p();
    }

    public boolean f() {
        return this.m1;
    }

    public boolean g() {
        return this.y0;
    }

    public int getBoxBackgroundColor() {
        return this.O0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.I0;
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.J0;
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.H0;
    }

    public float getBoxCornerRadiusTopStart() {
        return this.G0;
    }

    public int getBoxStrokeColor() {
        return this.i1;
    }

    public int getCounterMaxLength() {
        return this.t0;
    }

    @Nullable
    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.s0 || !this.u0 || (textView = this.v0) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.e1;
    }

    @Nullable
    public EditText getEditText() {
        return this.p0;
    }

    @Nullable
    public CharSequence getError() {
        if (this.r0.o()) {
            return this.r0.e();
        }
        return null;
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.r0.f();
    }

    @VisibleForTesting
    final int getErrorTextCurrentColor() {
        return this.r0.f();
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.r0.p()) {
            return this.r0.h();
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        return this.r0.j();
    }

    @Nullable
    public CharSequence getHint() {
        if (this.y0) {
            return this.z0;
        }
        return null;
    }

    @VisibleForTesting
    final float getHintCollapsedTextHeight() {
        return this.l1.d();
    }

    @VisibleForTesting
    final int getHintCurrentCollapsedTextColor() {
        return this.l1.g();
    }

    @Nullable
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.V0;
    }

    @Nullable
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.U0;
    }

    @Nullable
    public Typeface getTypeface() {
        return this.S0;
    }

    @VisibleForTesting
    final boolean h() {
        return this.k1;
    }

    public boolean i() {
        return this.T0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        return this.A0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        Drawable background;
        TextView textView;
        EditText editText = this.p0;
        if (editText != null && (background = editText.getBackground()) != null) {
            u();
            if (p.a(background)) {
                background = background.mutate();
            }
            if (this.r0.d()) {
                background.setColorFilter(f.a(this.r0.f(), PorterDuff.Mode.SRC_IN));
            } else if (!this.u0 || (textView = this.v0) == null) {
                androidx.core.graphics.drawable.a.b(background);
                this.p0.refreshDrawableState();
            } else {
                background.setColorFilter(f.a(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        TextView textView;
        if (this.B0 != null && this.E0 != 0) {
            EditText editText = this.p0;
            boolean z = true;
            boolean z2 = editText != null && editText.hasFocus();
            EditText editText2 = this.p0;
            if (editText2 == null || !editText2.isHovered()) {
                z = false;
            }
            if (this.E0 == 2) {
                if (!isEnabled()) {
                    this.N0 = this.j1;
                } else if (this.r0.d()) {
                    this.N0 = this.r0.f();
                } else if (this.u0 && (textView = this.v0) != null) {
                    this.N0 = textView.getCurrentTextColor();
                } else if (z2) {
                    this.N0 = this.i1;
                } else if (z) {
                    this.N0 = this.h1;
                } else {
                    this.N0 = this.g1;
                }
                if ((z || z2) && isEnabled()) {
                    this.K0 = this.M0;
                } else {
                    this.K0 = this.L0;
                }
                m();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EditText editText;
        super.onLayout(z, i, i2, i3, i4);
        if (this.B0 != null) {
            D();
        }
        if (this.y0 && (editText = this.p0) != null) {
            Rect rect = this.Q0;
            com.google.android.material.internal.d.a(this, editText, rect);
            int compoundPaddingLeft = rect.left + this.p0.getCompoundPaddingLeft();
            int compoundPaddingRight = rect.right - this.p0.getCompoundPaddingRight();
            int q = q();
            this.l1.b(compoundPaddingLeft, rect.top + this.p0.getCompoundPaddingTop(), compoundPaddingRight, rect.bottom - this.p0.getCompoundPaddingBottom());
            this.l1.a(compoundPaddingLeft, q, compoundPaddingRight, (i4 - i2) - getPaddingBottom());
            this.l1.p();
            if (t() && !this.k1) {
                x();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        C();
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.o0);
        if (savedState.p0) {
            a(true);
        }
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.r0.d()) {
            savedState.o0 = getError();
        }
        savedState.p0 = this.X0;
        return savedState;
    }

    public void setBoxBackgroundColor(@ColorInt int i) {
        if (this.O0 != i) {
            this.O0 = i;
            m();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i) {
        setBoxBackgroundColor(androidx.core.content.c.a(getContext(), i));
    }

    public void setBoxBackgroundMode(int i) {
        if (i != this.E0) {
            this.E0 = i;
            w();
        }
    }

    public void setBoxStrokeColor(@ColorInt int i) {
        if (this.i1 != i) {
            this.i1 = i;
            l();
        }
    }

    public void setCounterEnabled(boolean z) {
        if (this.s0 != z) {
            if (z) {
                this.v0 = new AppCompatTextView(getContext());
                this.v0.setId(R.id.textinput_counter);
                Typeface typeface = this.S0;
                if (typeface != null) {
                    this.v0.setTypeface(typeface);
                }
                this.v0.setMaxLines(1);
                a(this.v0, this.x0);
                this.r0.a(this.v0, 2);
                EditText editText = this.p0;
                if (editText == null) {
                    a(0);
                } else {
                    a(editText.getText().length());
                }
            } else {
                this.r0.b(this.v0, 2);
                this.v0 = null;
            }
            this.s0 = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.t0 != i) {
            if (i > 0) {
                this.t0 = i;
            } else {
                this.t0 = -1;
            }
            if (this.s0) {
                EditText editText = this.p0;
                a(editText == null ? 0 : editText.getText().length());
            }
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.e1 = colorStateList;
        this.f1 = colorStateList;
        if (this.p0 != null) {
            b(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        a(this, z);
        super.setEnabled(z);
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.r0.o()) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.r0.a(charSequence);
        } else {
            this.r0.m();
        }
    }

    public void setErrorEnabled(boolean z) {
        this.r0.a(z);
    }

    public void setErrorTextAppearance(@StyleRes int i) {
        this.r0.b(i);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.r0.a(colorStateList);
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (!e()) {
                setHelperTextEnabled(true);
            }
            this.r0.b(charSequence);
        } else if (e()) {
            setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.r0.b(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.r0.b(z);
    }

    public void setHelperTextTextAppearance(@StyleRes int i) {
        this.r0.c(i);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.y0) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.m1 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.y0) {
            this.y0 = z;
            if (!this.y0) {
                this.A0 = false;
                if (!TextUtils.isEmpty(this.z0) && TextUtils.isEmpty(this.p0.getHint())) {
                    this.p0.setHint(this.z0);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.p0.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.z0)) {
                        setHint(hint);
                    }
                    this.p0.setHint((CharSequence) null);
                }
                this.A0 = true;
            }
            if (this.p0 != null) {
                B();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i) {
        this.l1.a(i);
        this.f1 = this.l1.b();
        if (this.p0 != null) {
            b(false);
            B();
        }
    }

    public void setPasswordVisibilityToggleContentDescription(@StringRes int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? androidx.appcompat.a.a.a.c(getContext(), i) : null);
    }

    public void setPasswordVisibilityToggleEnabled(boolean z) {
        EditText editText;
        if (this.T0 != z) {
            this.T0 = z;
            if (!z && this.X0 && (editText = this.p0) != null) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            this.X0 = false;
            C();
        }
    }

    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.a1 = colorStateList;
        this.b1 = true;
        n();
    }

    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.c1 = mode;
        this.d1 = true;
        n();
    }

    public void setTextInputAccessibilityDelegate(d dVar) {
        EditText editText = this.p0;
        if (editText != null) {
            ViewCompat.a(editText, dVar);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.S0) {
            this.S0 = typeface;
            this.l1.c(typeface);
            this.r0.a(typeface);
            TextView textView = this.v0;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textInputStyle);
    }

    private void c(boolean z) {
        ValueAnimator valueAnimator = this.n1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.n1.cancel();
        }
        if (!z || !this.m1) {
            this.l1.c(1.0f);
        } else {
            a(1.0f);
        }
        this.k1 = false;
        if (t()) {
            x();
        }
    }

    public void a(@DimenRes int i, @DimenRes int i2, @DimenRes int i3, @DimenRes int i4) {
        a(getContext().getResources().getDimension(i), getContext().getResources().getDimension(i2), getContext().getResources().getDimension(i3), getContext().getResources().getDimension(i4));
    }

    public boolean b() {
        return this.s0;
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r0 = new com.google.android.material.textfield.b(this);
        this.Q0 = new Rect();
        this.R0 = new RectF();
        this.l1 = new com.google.android.material.internal.c(this);
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        this.o0 = new FrameLayout(context);
        this.o0.setAddStatesFromChildren(true);
        addView(this.o0);
        this.l1.b(com.google.android.material.a.a.f6756a);
        this.l1.a(com.google.android.material.a.a.f6756a);
        this.l1.b(8388659);
        f0 d2 = k.d(context, attributeSet, R.styleable.TextInputLayout, i, R.style.Widget_Design_TextInputLayout, new int[0]);
        this.y0 = d2.a(R.styleable.TextInputLayout_hintEnabled, true);
        setHint(d2.g(R.styleable.TextInputLayout_android_hint));
        this.m1 = d2.a(R.styleable.TextInputLayout_hintAnimationEnabled, true);
        this.C0 = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_bottom_offset);
        this.D0 = context.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.F0 = d2.b(R.styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.G0 = d2.a(R.styleable.TextInputLayout_boxCornerRadiusTopStart, 0.0f);
        this.H0 = d2.a(R.styleable.TextInputLayout_boxCornerRadiusTopEnd, 0.0f);
        this.I0 = d2.a(R.styleable.TextInputLayout_boxCornerRadiusBottomEnd, 0.0f);
        this.J0 = d2.a(R.styleable.TextInputLayout_boxCornerRadiusBottomStart, 0.0f);
        this.O0 = d2.a(R.styleable.TextInputLayout_boxBackgroundColor, 0);
        this.i1 = d2.a(R.styleable.TextInputLayout_boxStrokeColor, 0);
        this.L0 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default);
        this.M0 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused);
        this.K0 = this.L0;
        setBoxBackgroundMode(d2.d(R.styleable.TextInputLayout_boxBackgroundMode, 0));
        if (d2.j(R.styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList a2 = d2.a(R.styleable.TextInputLayout_android_textColorHint);
            this.f1 = a2;
            this.e1 = a2;
        }
        this.g1 = androidx.core.content.c.a(context, R.color.mtrl_textinput_default_box_stroke_color);
        this.j1 = androidx.core.content.c.a(context, R.color.mtrl_textinput_disabled_color);
        this.h1 = androidx.core.content.c.a(context, R.color.mtrl_textinput_hovered_box_stroke_color);
        if (d2.g(R.styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(d2.g(R.styleable.TextInputLayout_hintTextAppearance, 0));
        }
        int g = d2.g(R.styleable.TextInputLayout_errorTextAppearance, 0);
        boolean a3 = d2.a(R.styleable.TextInputLayout_errorEnabled, false);
        int g2 = d2.g(R.styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean a4 = d2.a(R.styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence g3 = d2.g(R.styleable.TextInputLayout_helperText);
        boolean a5 = d2.a(R.styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(d2.d(R.styleable.TextInputLayout_counterMaxLength, -1));
        this.x0 = d2.g(R.styleable.TextInputLayout_counterTextAppearance, 0);
        this.w0 = d2.g(R.styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        this.T0 = d2.a(R.styleable.TextInputLayout_passwordToggleEnabled, false);
        this.U0 = d2.b(R.styleable.TextInputLayout_passwordToggleDrawable);
        this.V0 = d2.g(R.styleable.TextInputLayout_passwordToggleContentDescription);
        if (d2.j(R.styleable.TextInputLayout_passwordToggleTint)) {
            this.b1 = true;
            this.a1 = d2.a(R.styleable.TextInputLayout_passwordToggleTint);
        }
        if (d2.j(R.styleable.TextInputLayout_passwordToggleTintMode)) {
            this.d1 = true;
            this.c1 = l.a(d2.d(R.styleable.TextInputLayout_passwordToggleTintMode, -1), null);
        }
        d2.g();
        setHelperTextEnabled(a4);
        setHelperText(g3);
        setHelperTextTextAppearance(g2);
        setErrorEnabled(a3);
        setErrorTextAppearance(g);
        setCounterEnabled(a5);
        n();
        ViewCompat.l((View) this, 2);
    }

    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.V0 = charSequence;
        CheckableImageButton checkableImageButton = this.W0;
        if (checkableImageButton != null) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.U0 = drawable;
        CheckableImageButton checkableImageButton = this.W0;
        if (checkableImageButton != null) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void a(float f, float f2, float f3, float f4) {
        if (this.G0 != f || this.H0 != f2 || this.I0 != f4 || this.J0 != f3) {
            this.G0 = f;
            this.H0 = f2;
            this.I0 = f4;
            this.J0 = f3;
            m();
        }
    }

    @VisibleForTesting
    final boolean d() {
        return this.r0.k();
    }

    private void a(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.p0;
        boolean z3 = true;
        boolean z4 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.p0;
        if (editText2 == null || !editText2.hasFocus()) {
            z3 = false;
        }
        boolean d2 = this.r0.d();
        ColorStateList colorStateList2 = this.e1;
        if (colorStateList2 != null) {
            this.l1.a(colorStateList2);
            this.l1.b(this.e1);
        }
        if (!isEnabled) {
            this.l1.a(ColorStateList.valueOf(this.j1));
            this.l1.b(ColorStateList.valueOf(this.j1));
        } else if (d2) {
            this.l1.a(this.r0.g());
        } else if (this.u0 && (textView = this.v0) != null) {
            this.l1.a(textView.getTextColors());
        } else if (z3 && (colorStateList = this.f1) != null) {
            this.l1.a(colorStateList);
        }
        if (z4 || (isEnabled() && (z3 || d2))) {
            if (z2 || this.k1) {
                c(z);
            }
        } else if (z2 || !this.k1) {
            d(z);
        }
    }

    private static void a(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt, z);
            }
        }
    }

    void a(int i) {
        boolean z = this.u0;
        if (this.t0 == -1) {
            this.v0.setText(String.valueOf(i));
            this.v0.setContentDescription(null);
            this.u0 = false;
        } else {
            if (ViewCompat.i(this.v0) == 1) {
                ViewCompat.k((View) this.v0, 0);
            }
            this.u0 = i > this.t0;
            boolean z2 = this.u0;
            if (z != z2) {
                a(this.v0, z2 ? this.w0 : this.x0);
                if (this.u0) {
                    ViewCompat.k((View) this.v0, 1);
                }
            }
            this.v0.setText(getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.t0)));
            this.v0.setContentDescription(getContext().getString(R.string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(this.t0)));
        }
        if (this.p0 != null && z != this.u0) {
            b(false);
            l();
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L_0x001c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.widget.TextView r3, @androidx.annotation.StyleRes int r4) {
        /*
            r2 = this;
            r0 = 1
            androidx.core.widget.TextViewCompat.e(r3, r4)     // Catch: Exception -> 0x001b
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: Exception -> 0x001b
            r1 = 23
            if (r4 < r1) goto L_0x0018
            android.content.res.ColorStateList r4 = r3.getTextColors()     // Catch: Exception -> 0x001b
            int r4 = r4.getDefaultColor()     // Catch: Exception -> 0x001b
            r1 = -65281(0xffffffffffff00ff, float:NaN)
            if (r4 != r1) goto L_0x0018
            goto L_0x001c
        L_0x0018:
            r4 = 0
            r0 = 0
            goto L_0x001c
        L_0x001b:
        L_0x001c:
            if (r0 == 0) goto L_0x0030
            int r4 = com.google.android.material.R.style.TextAppearance_AppCompat_Caption
            androidx.core.widget.TextViewCompat.e(r3, r4)
            android.content.Context r4 = r2.getContext()
            int r0 = com.google.android.material.R.color.design_error
            int r4 = androidx.core.content.c.a(r4, r0)
            r3.setTextColor(r4)
        L_0x0030:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.a(android.widget.TextView, int):void");
    }

    public void a(boolean z) {
        if (this.T0) {
            int selectionEnd = this.p0.getSelectionEnd();
            if (v()) {
                this.p0.setTransformationMethod(null);
                this.X0 = true;
            } else {
                this.p0.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.X0 = false;
            }
            this.W0.setChecked(this.X0);
            if (z) {
                this.W0.jumpDrawablesToCurrentState();
            }
            this.p0.setSelection(selectionEnd);
        }
    }

    private void a(RectF rectF) {
        float f = rectF.left;
        int i = this.D0;
        rectF.left = f - i;
        rectF.top -= i;
        rectF.right += i;
        rectF.bottom += i;
    }

    @VisibleForTesting
    boolean a() {
        return t() && ((com.google.android.material.textfield.a) this.B0).a();
    }

    @VisibleForTesting
    void a(float f) {
        if (this.l1.l() != f) {
            if (this.n1 == null) {
                this.n1 = new ValueAnimator();
                this.n1.setInterpolator(com.google.android.material.a.a.f6757b);
                this.n1.setDuration(167L);
                this.n1.addUpdateListener(new c());
            }
            this.n1.setFloatValues(this.l1.l(), f);
            this.n1.start();
        }
    }
}
