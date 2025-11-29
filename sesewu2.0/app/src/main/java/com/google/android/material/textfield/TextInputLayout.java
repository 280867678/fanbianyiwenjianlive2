package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.qq.ssw6.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p179f0.ContextCompat;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.CollapsingTextHelper;
import tencent.p342k8.DescendantOffsetUtils;
import tencent.p342k8.ThemeEnforcement;
import tencent.p396m0.BidiFormatter;
import tencent.p396m0.TextDirectionHeuristicCompat;
import tencent.p458o0.AccessibilityDelegateCompat;
import tencent.p458o0.ViewCompat;
import tencent.p488p.AppCompatDrawableManager;
import tencent.p488p.DrawableUtils;
import tencent.p488p.TintTypedArray;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p559r8.AbsoluteCornerSize;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p583s1.outline;
import tencent.p613t0.AbsSavedState;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimationUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p714w8.ClearTextEndIconDelegate;
import tencent.p714w8.CustomEndIconDelegate;
import tencent.p714w8.CutoutDrawable;
import tencent.p714w8.DropdownMenuEndIconDelegate;
import tencent.p714w8.EndIconDelegate;
import tencent.p714w8.IndicatorViewController;
import tencent.p714w8.NoEndIconDelegate;
import tencent.p714w8.PasswordToggleEndIconDelegate;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: A */
    public boolean f2465A;

    /* renamed from: A0 */
    public View.OnLongClickListener f2466A0;

    /* renamed from: B */
    public CharSequence f2467B;

    /* renamed from: B0 */
    public View.OnLongClickListener f2468B0;

    /* renamed from: C */
    public boolean f2469C;

    /* renamed from: C0 */
    public final CheckableImageButton f2470C0;

    /* renamed from: D */
    public MaterialShapeDrawable f2471D;

    /* renamed from: D0 */
    public ColorStateList f2472D0;

    /* renamed from: E0 */
    public ColorStateList f2473E0;

    /* renamed from: F0 */
    public ColorStateList f2474F0;

    /* renamed from: G0 */
    public int f2475G0;

    /* renamed from: H0 */
    public int f2476H0;

    /* renamed from: I0 */
    public int f2477I0;

    /* renamed from: J0 */
    public ColorStateList f2478J0;

    /* renamed from: K0 */
    public int f2479K0;

    /* renamed from: L0 */
    public int f2480L0;

    /* renamed from: M0 */
    public int f2481M0;

    /* renamed from: N0 */
    public int f2482N0;

    /* renamed from: O */
    public MaterialShapeDrawable f2483O;

    /* renamed from: O0 */
    public int f2484O0;

    /* renamed from: P */
    public ShapeAppearanceModel f2485P;

    /* renamed from: P0 */
    public boolean f2486P0;

    /* renamed from: Q */
    public final int f2487Q;

    /* renamed from: Q0 */
    public final CollapsingTextHelper f2488Q0;

    /* renamed from: R */
    public int f2489R;

    /* renamed from: R0 */
    public boolean f2490R0;

    /* renamed from: S */
    public int f2491S;

    /* renamed from: S0 */
    public boolean f2492S0;

    /* renamed from: T */
    public int f2493T;

    /* renamed from: T0 */
    public ValueAnimator f2494T0;

    /* renamed from: U */
    public int f2495U;

    /* renamed from: U0 */
    public boolean f2496U0;

    /* renamed from: V */
    public int f2497V;

    /* renamed from: V0 */
    public boolean f2498V0;

    /* renamed from: W */
    public int f2499W;

    /* renamed from: a */
    public final FrameLayout f2500a;

    /* renamed from: a0 */
    public int f2501a0;

    /* renamed from: b */
    public final LinearLayout f2502b;

    /* renamed from: b0 */
    public int f2503b0;

    /* renamed from: c */
    public final LinearLayout f2504c;

    /* renamed from: c0 */
    public final Rect f2505c0;

    /* renamed from: d */
    public final FrameLayout f2506d;

    /* renamed from: d0 */
    public final Rect f2507d0;

    /* renamed from: e */
    public EditText f2508e;

    /* renamed from: e0 */
    public final RectF f2509e0;

    /* renamed from: f */
    public CharSequence f2510f;

    /* renamed from: f0 */
    public Typeface f2511f0;

    /* renamed from: g */
    public int f2512g;

    /* renamed from: g0 */
    public final CheckableImageButton f2513g0;

    /* renamed from: h */
    public int f2514h;

    /* renamed from: h0 */
    public ColorStateList f2515h0;

    /* renamed from: i */
    public final IndicatorViewController f2516i;

    /* renamed from: i0 */
    public boolean f2517i0;

    /* renamed from: j */
    public boolean f2518j;

    /* renamed from: j0 */
    public PorterDuff.Mode f2519j0;

    /* renamed from: k */
    public int f2520k;

    /* renamed from: k0 */
    public boolean f2521k0;

    /* renamed from: l */
    public boolean f2522l;

    /* renamed from: l0 */
    public Drawable f2523l0;

    /* renamed from: m */
    public TextView f2524m;

    /* renamed from: m0 */
    public int f2525m0;

    /* renamed from: n */
    public int f2526n;

    /* renamed from: n0 */
    public View.OnLongClickListener f2527n0;

    /* renamed from: o */
    public int f2528o;

    /* renamed from: o0 */
    public final LinkedHashSet<AbstractC0440f> f2529o0;

    /* renamed from: p */
    public CharSequence f2530p;

    /* renamed from: p0 */
    public int f2531p0;

    /* renamed from: q */
    public boolean f2532q;

    /* renamed from: q0 */
    public final SparseArray<EndIconDelegate> f2533q0;

    /* renamed from: r */
    public TextView f2534r;

    /* renamed from: r0 */
    public final CheckableImageButton f2535r0;

    /* renamed from: s */
    public ColorStateList f2536s;

    /* renamed from: s0 */
    public final LinkedHashSet<AbstractC0441g> f2537s0;

    /* renamed from: t */
    public int f2538t;

    /* renamed from: t0 */
    public ColorStateList f2539t0;

    /* renamed from: u */
    public ColorStateList f2540u;

    /* renamed from: u0 */
    public boolean f2541u0;

    /* renamed from: v */
    public ColorStateList f2542v;

    /* renamed from: v0 */
    public PorterDuff.Mode f2543v0;

    /* renamed from: w */
    public CharSequence f2544w;

    /* renamed from: w0 */
    public boolean f2545w0;

    /* renamed from: x */
    public final TextView f2546x;

    /* renamed from: x0 */
    public Drawable f2547x0;

    /* renamed from: y */
    public CharSequence f2548y;

    /* renamed from: y0 */
    public int f2549y0;

    /* renamed from: z */
    public final TextView f2550z;

    /* renamed from: z0 */
    public Drawable f2551z0;

    /* renamed from: com.google.android.material.textfield.TextInputLayout$a */
    /* loaded from: classes.dex */
    public class C0435a implements TextWatcher {
        public C0435a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.m11664y(!textInputLayout.f2498V0, false);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f2518j) {
                textInputLayout2.m11669t(editable.length());
            }
            TextInputLayout textInputLayout3 = TextInputLayout.this;
            if (textInputLayout3.f2532q) {
                textInputLayout3.m11663z(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC0436b implements Runnable {
        public RunnableC0436b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f2535r0.performClick();
            TextInputLayout.this.f2535r0.jumpDrawablesToCurrentState();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$c */
    /* loaded from: classes.dex */
    public class RunnableC0437c implements Runnable {
        public RunnableC0437c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f2508e.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$d */
    /* loaded from: classes.dex */
    public class C0438d implements ValueAnimator.AnimatorUpdateListener {
        public C0438d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f2488Q0.m7421w(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$e */
    /* loaded from: classes.dex */
    public static class C0439e extends AccessibilityDelegateCompat {

        /* renamed from: d */
        public final TextInputLayout f2552d;

        public C0439e(TextInputLayout textInputLayout) {
            this.f2552d = textInputLayout;
        }

        @Override // tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            this.f15228a.onInitializeAccessibilityNodeInfo(view, bVar.f16854a);
            EditText editText = this.f2552d.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f2552d.getHint();
            CharSequence error = this.f2552d.getError();
            CharSequence placeholderText = this.f2552d.getPlaceholderText();
            int counterMaxLength = this.f2552d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f2552d.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !this.f2552d.f2486P0;
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String charSequence = z2 ? hint.toString() : "";
            if (z) {
                bVar.f16854a.setText(text);
            } else if (!TextUtils.isEmpty(charSequence)) {
                bVar.f16854a.setText(charSequence);
                if (z3 && placeholderText != null) {
                    bVar.f16854a.setText(charSequence + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                bVar.f16854a.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(charSequence)) {
                bVar.f16854a.setHintText(charSequence);
                bVar.f16854a.setShowingHintText(!z);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            bVar.f16854a.setMaxTextLength(counterMaxLength);
            if (z5) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                bVar.f16854a.setError(error);
            }
            if (editText != null) {
                editText.setLabelFor(R.id.textinput_helper_text);
            }
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$f */
    /* loaded from: classes.dex */
    public interface AbstractC0440f {
        /* renamed from: a */
        void mo1802a(TextInputLayout textInputLayout);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$g */
    /* loaded from: classes.dex */
    public interface AbstractC0441g {
        /* renamed from: a */
        void mo1801a(TextInputLayout textInputLayout, int i);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$h */
    /* loaded from: classes.dex */
    public static class C0442h extends AbsSavedState {
        public static final Parcelable.Creator<C0442h> CREATOR = new C0443a();

        /* renamed from: c */
        public CharSequence f2553c;

        /* renamed from: d */
        public boolean f2554d;

        /* renamed from: e */
        public CharSequence f2555e;

        /* renamed from: f */
        public CharSequence f2556f;

        /* renamed from: g */
        public CharSequence f2557g;

        /* renamed from: com.google.android.material.textfield.TextInputLayout$h$a */
        /* loaded from: classes.dex */
        public static class C0443a implements Parcelable.ClassLoaderCreator<C0442h> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0442h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0442h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0442h[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0442h(parcel, null);
            }
        }

        public C0442h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder T = outline.m3646T("TextInputLayout.SavedState{");
            T.append(Integer.toHexString(System.identityHashCode(this)));
            T.append(" error=");
            T.append((Object) this.f2553c);
            T.append(" hint=");
            T.append((Object) this.f2555e);
            T.append(" helperText=");
            T.append((Object) this.f2556f);
            T.append(" placeholderText=");
            T.append((Object) this.f2557g);
            T.append("}");
            return T.toString();
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            TextUtils.writeToParcel(this.f2553c, parcel, i);
            parcel.writeInt(this.f2554d ? 1 : 0);
            TextUtils.writeToParcel(this.f2555e, parcel, i);
            TextUtils.writeToParcel(this.f2556f, parcel, i);
            TextUtils.writeToParcel(this.f2557g, parcel, i);
        }

        public C0442h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2553c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2554d = parcel.readInt() != 1 ? false : true;
            this.f2555e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2556f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2557g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    private EndIconDelegate getEndIconDelegate() {
        EndIconDelegate mVar = this.f2533q0.get(this.f2531p0);
        return mVar != null ? mVar : this.f2533q0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.f2470C0.getVisibility() == 0) {
            return this.f2470C0;
        }
        if (!m11679j() || !m11678k()) {
            return null;
        }
        return this.f2535r0;
    }

    /* renamed from: n */
    public static void m11675n(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m11675n((ViewGroup) childAt, z);
            }
        }
    }

    /* renamed from: q */
    public static void m11672q(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = false;
        int i = 1;
        boolean z2 = onLongClickListener != null;
        if (hasOnClickListeners || z2) {
            z = true;
        }
        checkableImageButton.setFocusable(z);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z2);
        if (!z) {
            i = 2;
        }
        checkableImageButton.setImportantForAccessibility(i);
    }

    private void setEditText(EditText editText) {
        if (this.f2508e == null) {
            if (this.f2531p0 != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f2508e = editText;
            setMinWidth(this.f2512g);
            setMaxWidth(this.f2514h);
            m11677l();
            setTextInputAccessibilityDelegate(new C0439e(this));
            this.f2488Q0.m7445A(this.f2508e.getTypeface());
            CollapsingTextHelper aVar = this.f2488Q0;
            float textSize = this.f2508e.getTextSize();
            if (aVar.f12664m != textSize) {
                aVar.f12664m = textSize;
                aVar.m7431m(false);
            }
            int gravity = this.f2508e.getGravity();
            this.f2488Q0.m7427q((gravity & (-113)) | 48);
            this.f2488Q0.m7423u(gravity);
            this.f2508e.addTextChangedListener(new C0435a());
            if (this.f2473E0 == null) {
                this.f2473E0 = this.f2508e.getHintTextColors();
            }
            if (this.f2465A) {
                if (TextUtils.isEmpty(this.f2467B)) {
                    CharSequence hint = this.f2508e.getHint();
                    this.f2510f = hint;
                    setHint(hint);
                    this.f2508e.setHint((CharSequence) null);
                }
                this.f2469C = true;
            }
            if (this.f2524m != null) {
                m11669t(this.f2508e.getText().length());
            }
            m11666w();
            this.f2516i.m1815b();
            this.f2502b.bringToFront();
            this.f2504c.bringToFront();
            this.f2506d.bringToFront();
            this.f2470C0.bringToFront();
            Iterator<AbstractC0440f> it = this.f2529o0.iterator();
            while (it.hasNext()) {
                it.next().mo1802a(this);
            }
            m11694A();
            m11691D();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            m11664y(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setErrorIconVisible(boolean z) {
        int i = 0;
        this.f2470C0.setVisibility(z ? 0 : 8);
        FrameLayout frameLayout = this.f2506d;
        if (z) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        m11691D();
        if (!m11679j()) {
            m11667v();
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f2467B)) {
            this.f2467B = charSequence;
            this.f2488Q0.m7418z(charSequence);
            if (!this.f2486P0) {
                m11676m();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.f2532q != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f2534r = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_placeholder);
                TextView textView = this.f2534r;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                textView.setAccessibilityLiveRegion(1);
                setPlaceholderTextAppearance(this.f2538t);
                setPlaceholderTextColor(this.f2536s);
                TextView textView2 = this.f2534r;
                if (textView2 != null) {
                    this.f2500a.addView(textView2);
                    this.f2534r.setVisibility(0);
                }
            } else {
                TextView textView3 = this.f2534r;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                this.f2534r = null;
            }
            this.f2532q = z;
        }
    }

    /* renamed from: A */
    public final void m11694A() {
        if (this.f2508e != null) {
            int i = 0;
            if (!(this.f2513g0.getVisibility() == 0)) {
                EditText editText = this.f2508e;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                i = editText.getPaddingStart();
            }
            TextView textView = this.f2546x;
            int compoundPaddingTop = this.f2508e.getCompoundPaddingTop();
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
            int compoundPaddingBottom = this.f2508e.getCompoundPaddingBottom();
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            textView.setPaddingRelative(i, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
        }
    }

    /* renamed from: B */
    public final void m11693B() {
        this.f2546x.setVisibility((this.f2544w == null || this.f2486P0) ? 8 : 0);
        m11667v();
    }

    /* renamed from: C */
    public final void m11692C(boolean z, boolean z2) {
        int defaultColor = this.f2478J0.getDefaultColor();
        int colorForState = this.f2478J0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.f2478J0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z) {
            this.f2501a0 = colorForState2;
        } else if (z2) {
            this.f2501a0 = colorForState;
        } else {
            this.f2501a0 = defaultColor;
        }
    }

    /* renamed from: D */
    public final void m11691D() {
        if (this.f2508e != null) {
            int i = 0;
            if (!m11678k()) {
                if (!(this.f2470C0.getVisibility() == 0)) {
                    EditText editText = this.f2508e;
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    i = editText.getPaddingEnd();
                }
            }
            TextView textView = this.f2550z;
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
            int paddingTop = this.f2508e.getPaddingTop();
            int paddingBottom = this.f2508e.getPaddingBottom();
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            textView.setPaddingRelative(dimensionPixelSize, paddingTop, i, paddingBottom);
        }
    }

    /* renamed from: E */
    public final void m11690E() {
        int visibility = this.f2550z.getVisibility();
        int i = 0;
        boolean z = this.f2548y != null && !this.f2486P0;
        TextView textView = this.f2550z;
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
        if (visibility != this.f2550z.getVisibility()) {
            getEndIconDelegate().mo1818c(z);
        }
        m11667v();
    }

    /* renamed from: F */
    public void m11689F() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f2471D != null && this.f2491S != 0) {
            boolean z = false;
            boolean z2 = isFocused() || ((editText2 = this.f2508e) != null && editText2.hasFocus());
            boolean z3 = isHovered() || ((editText = this.f2508e) != null && editText.isHovered());
            if (!isEnabled()) {
                this.f2501a0 = this.f2484O0;
            } else if (this.f2516i.m1812e()) {
                if (this.f2478J0 != null) {
                    m11692C(z2, z3);
                } else {
                    this.f2501a0 = this.f2516i.m1810g();
                }
            } else if (!this.f2522l || (textView = this.f2524m) == null) {
                if (z2) {
                    this.f2501a0 = this.f2477I0;
                } else if (z3) {
                    this.f2501a0 = this.f2476H0;
                } else {
                    this.f2501a0 = this.f2475G0;
                }
            } else if (this.f2478J0 != null) {
                m11692C(z2, z3);
            } else {
                this.f2501a0 = textView.getCurrentTextColor();
            }
            if (getErrorIconDrawable() != null) {
                IndicatorViewController nVar = this.f2516i;
                if (nVar.f23644k && nVar.m1812e()) {
                    z = true;
                }
            }
            setErrorIconVisible(z);
            m11673p(this.f2470C0, this.f2472D0);
            m11673p(this.f2513g0, this.f2515h0);
            m11674o();
            if (getEndIconDelegate().mo1817d()) {
                if (!this.f2516i.m1812e() || getEndIconDrawable() == null) {
                    m11685d();
                } else {
                    Drawable mutate = getEndIconDrawable().mutate();
                    mutate.setTint(this.f2516i.m1810g());
                    this.f2535r0.setImageDrawable(mutate);
                }
            }
            if (!z2 || !isEnabled()) {
                this.f2495U = this.f2497V;
            } else {
                this.f2495U = this.f2499W;
            }
            if (this.f2491S == 2 && m11682g() && !this.f2486P0 && this.f2489R != this.f2495U) {
                if (m11682g()) {
                    ((CutoutDrawable) this.f2471D).m1827C(0.0f, 0.0f, 0.0f, 0.0f);
                }
                m11676m();
            }
            if (this.f2491S == 1) {
                if (!isEnabled()) {
                    this.f2503b0 = this.f2480L0;
                } else if (z3 && !z2) {
                    this.f2503b0 = this.f2482N0;
                } else if (z2) {
                    this.f2503b0 = this.f2481M0;
                } else {
                    this.f2503b0 = this.f2479K0;
                }
            }
            m11686c();
        }
    }

    /* renamed from: a */
    public void m11688a(AbstractC0440f fVar) {
        this.f2529o0.add(fVar);
        if (this.f2508e != null) {
            fVar.mo1802a(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.f2500a.addView(view, layoutParams2);
            this.f2500a.setLayoutParams(layoutParams);
            m11665x();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    /* renamed from: b */
    public void m11687b(float f) {
        if (this.f2488Q0.f12649c != f) {
            if (this.f2494T0 == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.f2494T0 = valueAnimator;
                valueAnimator.setInterpolator(AnimationUtils.f22476b);
                this.f2494T0.setDuration(167L);
                this.f2494T0.addUpdateListener(new C0438d());
            }
            this.f2494T0.setFloatValues(this.f2488Q0.f12649c, f);
            this.f2494T0.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m11686c() {
        /*
            r6 = this;
            tencent.r8.h r0 = r6.f2471D
            if (r0 != 0) goto L5
            return
        L5:
            tencent.r8.l r1 = r6.f2485P
            r0.setShapeAppearanceModel(r1)
            int r0 = r6.f2491S
            r1 = 2
            r2 = -1
            r3 = 0
            r4 = 1
            if (r0 != r1) goto L21
            int r0 = r6.f2495U
            if (r0 <= r2) goto L1c
            int r0 = r6.f2501a0
            if (r0 == 0) goto L1c
            r0 = r4
            goto L1d
        L1c:
            r0 = r3
        L1d:
            if (r0 == 0) goto L21
            r0 = r4
            goto L22
        L21:
            r0 = r3
        L22:
            if (r0 == 0) goto L2e
            tencent.r8.h r0 = r6.f2471D
            int r1 = r6.f2495U
            float r1 = (float) r1
            int r5 = r6.f2501a0
            r0.m3857v(r1, r5)
        L2e:
            int r0 = r6.f2503b0
            int r1 = r6.f2491S
            if (r1 != r4) goto L45
            r0 = 2130968823(0x7f0400f7, float:1.754631E38)
            android.content.Context r1 = r6.getContext()
            int r0 = tencent.p682v7.AnimatorSetCompat.m2370K(r1, r0, r3)
            int r1 = r6.f2503b0
            int r0 = tencent.p241h0.ColorUtils.m8384a(r1, r0)
        L45:
            r6.f2503b0 = r0
            tencent.r8.h r1 = r6.f2471D
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1.m3862q(r0)
            int r0 = r6.f2531p0
            r1 = 3
            if (r0 != r1) goto L5e
            android.widget.EditText r0 = r6.f2508e
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            r0.invalidateSelf()
        L5e:
            tencent.r8.h r0 = r6.f2483O
            if (r0 != 0) goto L63
            goto L7a
        L63:
            int r1 = r6.f2495U
            if (r1 <= r2) goto L6c
            int r1 = r6.f2501a0
            if (r1 == 0) goto L6c
            r3 = r4
        L6c:
            if (r3 == 0) goto L77
            int r1 = r6.f2501a0
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.m3862q(r1)
        L77:
            r6.invalidate()
        L7a:
            r6.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.m11686c():void");
    }

    /* renamed from: d */
    public final void m11685d() {
        m11684e(this.f2535r0, this.f2541u0, this.f2539t0, this.f2545w0, this.f2543v0);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f2508e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f2510f != null) {
            boolean z = this.f2469C;
            this.f2469C = false;
            CharSequence hint = editText.getHint();
            this.f2508e.setHint(this.f2510f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
            } finally {
                this.f2508e.setHint(hint);
                this.f2469C = z;
            }
        } else {
            viewStructure.setAutofillId(getAutofillId());
            onProvideAutofillStructure(viewStructure, i);
            onProvideAutofillVirtualStructure(viewStructure, i);
            viewStructure.setChildCount(this.f2500a.getChildCount());
            for (int i2 = 0; i2 < this.f2500a.getChildCount(); i2++) {
                View childAt = this.f2500a.getChildAt(i2);
                ViewStructure newChild = viewStructure.newChild(i2);
                childAt.dispatchProvideAutofillStructure(newChild, i);
                if (childAt == this.f2508e) {
                    newChild.setHint(getHint());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f2498V0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f2498V0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f2465A) {
            this.f2488Q0.m7437g(canvas);
        }
        MaterialShapeDrawable hVar = this.f2483O;
        if (hVar != null) {
            Rect bounds = hVar.getBounds();
            bounds.top = bounds.bottom - this.f2495U;
            this.f2483O.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (!this.f2496U0) {
            boolean z = true;
            this.f2496U0 = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            CollapsingTextHelper aVar = this.f2488Q0;
            boolean y = aVar != null ? aVar.m7419y(drawableState) | false : false;
            if (this.f2508e != null) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (!isLaidOut() || !isEnabled()) {
                    z = false;
                }
                m11664y(z, false);
            }
            m11666w();
            m11689F();
            if (y) {
                invalidate();
            }
            this.f2496U0 = false;
        }
    }

    /* renamed from: e */
    public final void m11684e(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = drawable.mutate();
            if (z) {
                drawable.setTintList(colorStateList);
            }
            if (z2) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* renamed from: f */
    public final int m11683f() {
        float h;
        if (!this.f2465A) {
            return 0;
        }
        int i = this.f2491S;
        if (i == 0 || i == 1) {
            h = this.f2488Q0.m7436h();
        } else if (i != 2) {
            return 0;
        } else {
            h = this.f2488Q0.m7436h() / 2.0f;
        }
        return (int) h;
    }

    /* renamed from: g */
    public final boolean m11682g() {
        return this.f2465A && !TextUtils.isEmpty(this.f2467B) && (this.f2471D instanceof CutoutDrawable);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f2508e;
        if (editText == null) {
            return super.getBaseline();
        }
        return m11683f() + getPaddingTop() + editText.getBaseline();
    }

    public MaterialShapeDrawable getBoxBackground() {
        int i = this.f2491S;
        if (i == 1 || i == 2) {
            return this.f2471D;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f2503b0;
    }

    public int getBoxBackgroundMode() {
        return this.f2491S;
    }

    public float getBoxCornerRadiusBottomEnd() {
        MaterialShapeDrawable hVar = this.f2471D;
        return hVar.f19615a.f19637a.f19670h.mo3851a(hVar.m3871h());
    }

    public float getBoxCornerRadiusBottomStart() {
        MaterialShapeDrawable hVar = this.f2471D;
        return hVar.f19615a.f19637a.f19669g.mo3851a(hVar.m3871h());
    }

    public float getBoxCornerRadiusTopEnd() {
        MaterialShapeDrawable hVar = this.f2471D;
        return hVar.f19615a.f19637a.f19668f.mo3851a(hVar.m3871h());
    }

    public float getBoxCornerRadiusTopStart() {
        return this.f2471D.m3867l();
    }

    public int getBoxStrokeColor() {
        return this.f2477I0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f2478J0;
    }

    public int getBoxStrokeWidth() {
        return this.f2497V;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f2499W;
    }

    public int getCounterMaxLength() {
        return this.f2520k;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.f2518j || !this.f2522l || (textView = this.f2524m) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f2540u;
    }

    public ColorStateList getCounterTextColor() {
        return this.f2540u;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f2473E0;
    }

    public EditText getEditText() {
        return this.f2508e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f2535r0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f2535r0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f2531p0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f2535r0;
    }

    public CharSequence getError() {
        IndicatorViewController nVar = this.f2516i;
        if (nVar.f23644k) {
            return nVar.f23643j;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f2516i.f23646m;
    }

    public int getErrorCurrentTextColors() {
        return this.f2516i.m1810g();
    }

    public Drawable getErrorIconDrawable() {
        return this.f2470C0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        return this.f2516i.m1810g();
    }

    public CharSequence getHelperText() {
        IndicatorViewController nVar = this.f2516i;
        if (nVar.f23650q) {
            return nVar.f23649p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        TextView textView = this.f2516i.f23651r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f2465A) {
            return this.f2467B;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f2488Q0.m7436h();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.f2488Q0.m7435i();
    }

    public ColorStateList getHintTextColor() {
        return this.f2474F0;
    }

    public int getMaxWidth() {
        return this.f2514h;
    }

    public int getMinWidth() {
        return this.f2512g;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f2535r0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f2535r0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f2532q) {
            return this.f2530p;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f2538t;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f2536s;
    }

    public CharSequence getPrefixText() {
        return this.f2544w;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f2546x.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f2546x;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f2513g0.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f2513g0.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f2548y;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f2550z.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f2550z;
    }

    public Typeface getTypeface() {
        return this.f2511f0;
    }

    /* renamed from: h */
    public final int m11681h(int i, boolean z) {
        int compoundPaddingLeft = this.f2508e.getCompoundPaddingLeft() + i;
        return (this.f2544w == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.f2546x.getMeasuredWidth()) + this.f2546x.getPaddingLeft();
    }

    /* renamed from: i */
    public final int m11680i(int i, boolean z) {
        int compoundPaddingRight = i - this.f2508e.getCompoundPaddingRight();
        return (this.f2544w == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.f2546x.getMeasuredWidth() - this.f2546x.getPaddingRight());
    }

    /* renamed from: j */
    public final boolean m11679j() {
        return this.f2531p0 != 0;
    }

    /* renamed from: k */
    public boolean m11678k() {
        return this.f2506d.getVisibility() == 0 && this.f2535r0.getVisibility() == 0;
    }

    /* renamed from: l */
    public final void m11677l() {
        int i = this.f2491S;
        if (i == 0) {
            this.f2471D = null;
            this.f2483O = null;
        } else if (i == 1) {
            this.f2471D = new MaterialShapeDrawable(this.f2485P);
            this.f2483O = new MaterialShapeDrawable();
        } else if (i == 2) {
            if (!this.f2465A || (this.f2471D instanceof CutoutDrawable)) {
                this.f2471D = new MaterialShapeDrawable(this.f2485P);
            } else {
                this.f2471D = new CutoutDrawable(this.f2485P);
            }
            this.f2483O = null;
        } else {
            throw new IllegalArgumentException(outline.m3656J(new StringBuilder(), this.f2491S, " is illegal; only @BoxBackgroundMode constants are supported."));
        }
        EditText editText = this.f2508e;
        if ((editText == null || this.f2471D == null || editText.getBackground() != null || this.f2491S == 0) ? false : true) {
            EditText editText2 = this.f2508e;
            MaterialShapeDrawable hVar = this.f2471D;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            editText2.setBackground(hVar);
        }
        m11689F();
        if (this.f2491S == 1) {
            if (AnimatorSetCompat.m2351b0(getContext())) {
                this.f2493T = getResources().getDimensionPixelSize(R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (AnimatorSetCompat.m2353a0(getContext())) {
                this.f2493T = getResources().getDimensionPixelSize(R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f2508e != null && this.f2491S == 1) {
            if (AnimatorSetCompat.m2351b0(getContext())) {
                EditText editText3 = this.f2508e;
                AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top), this.f2508e.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (AnimatorSetCompat.m2353a0(getContext())) {
                EditText editText4 = this.f2508e;
                AtomicInteger atomicInteger3 = ViewCompat.f15283a;
                editText4.setPaddingRelative(editText4.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top), this.f2508e.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f2491S != 0) {
            m11665x();
        }
    }

    /* renamed from: m */
    public final void m11676m() {
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        float f5;
        int i2;
        if (m11682g()) {
            RectF rectF = this.f2509e0;
            CollapsingTextHelper aVar = this.f2488Q0;
            int width = this.f2508e.getWidth();
            int gravity = this.f2508e.getGravity();
            boolean c = aVar.m7441c(aVar.f12620B);
            aVar.f12622D = c;
            if (gravity == 17 || (gravity & 7) == 1) {
                f5 = width / 2.0f;
                f4 = aVar.m7442b() / 2.0f;
            } else {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (c) {
                        i2 = aVar.f12660i.left;
                        f = i2;
                    } else {
                        f5 = aVar.f12660i.right;
                        f4 = aVar.m7442b();
                    }
                } else if (c) {
                    f5 = aVar.f12660i.right;
                    f4 = aVar.m7442b();
                } else {
                    i2 = aVar.f12660i.left;
                    f = i2;
                }
                rectF.left = f;
                Rect rect = aVar.f12660i;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f2 = (width / 2.0f) + (aVar.m7442b() / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (aVar.f12622D) {
                        f3 = aVar.m7442b();
                        f2 = f3 + f;
                    } else {
                        i = rect.right;
                        f2 = i;
                    }
                } else if (aVar.f12622D) {
                    i = rect.right;
                    f2 = i;
                } else {
                    f3 = aVar.m7442b();
                    f2 = f3 + f;
                }
                rectF.right = f2;
                rectF.bottom = aVar.m7436h() + aVar.f12660i.top;
                float f6 = rectF.left;
                float f7 = this.f2487Q;
                rectF.left = f6 - f7;
                rectF.right += f7;
                int i3 = this.f2495U;
                this.f2489R = i3;
                rectF.top = 0.0f;
                rectF.bottom = i3;
                rectF.offset(-getPaddingLeft(), 0.0f);
                CutoutDrawable gVar = (CutoutDrawable) this.f2471D;
                Objects.requireNonNull(gVar);
                gVar.m1827C(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
            f = f5 - f4;
            rectF.left = f;
            Rect rect2 = aVar.f12660i;
            rectF.top = rect2.top;
            if (gravity != 17) {
            }
            f2 = (width / 2.0f) + (aVar.m7442b() / 2.0f);
            rectF.right = f2;
            rectF.bottom = aVar.m7436h() + aVar.f12660i.top;
            float f62 = rectF.left;
            float f72 = this.f2487Q;
            rectF.left = f62 - f72;
            rectF.right += f72;
            int i32 = this.f2495U;
            this.f2489R = i32;
            rectF.top = 0.0f;
            rectF.bottom = i32;
            rectF.offset(-getPaddingLeft(), 0.0f);
            CutoutDrawable gVar2 = (CutoutDrawable) this.f2471D;
            Objects.requireNonNull(gVar2);
            gVar2.m1827C(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    /* renamed from: o */
    public void m11674o() {
        m11673p(this.f2535r0, this.f2539t0);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f2508e;
        if (editText != null) {
            Rect rect = this.f2505c0;
            DescendantOffsetUtils.m7417a(this, editText, rect);
            MaterialShapeDrawable hVar = this.f2483O;
            if (hVar != null) {
                int i7 = rect.bottom;
                hVar.setBounds(rect.left, i7 - this.f2499W, rect.right, i7);
            }
            if (this.f2465A) {
                CollapsingTextHelper aVar = this.f2488Q0;
                float textSize = this.f2508e.getTextSize();
                if (aVar.f12664m != textSize) {
                    aVar.f12664m = textSize;
                    aVar.m7431m(false);
                }
                int gravity = this.f2508e.getGravity();
                this.f2488Q0.m7427q((gravity & (-113)) | 48);
                this.f2488Q0.m7423u(gravity);
                CollapsingTextHelper aVar2 = this.f2488Q0;
                if (this.f2508e != null) {
                    Rect rect2 = this.f2507d0;
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    boolean z2 = getLayoutDirection() == 1;
                    rect2.bottom = rect.bottom;
                    int i8 = this.f2491S;
                    if (i8 == 1) {
                        rect2.left = m11681h(rect.left, z2);
                        rect2.top = rect.top + this.f2493T;
                        rect2.right = m11680i(rect.right, z2);
                    } else if (i8 != 2) {
                        rect2.left = m11681h(rect.left, z2);
                        rect2.top = getPaddingTop();
                        rect2.right = m11680i(rect.right, z2);
                    } else {
                        rect2.left = this.f2508e.getPaddingLeft() + rect.left;
                        rect2.top = rect.top - m11683f();
                        rect2.right = rect.right - this.f2508e.getPaddingRight();
                    }
                    Objects.requireNonNull(aVar2);
                    int i9 = rect2.left;
                    int i10 = rect2.top;
                    int i11 = rect2.right;
                    int i12 = rect2.bottom;
                    if (!CollapsingTextHelper.m7430n(aVar2.f12660i, i9, i10, i11, i12)) {
                        aVar2.f12660i.set(i9, i10, i11, i12);
                        aVar2.f12628J = true;
                        aVar2.m7432l();
                    }
                    CollapsingTextHelper aVar3 = this.f2488Q0;
                    if (this.f2508e != null) {
                        Rect rect3 = this.f2507d0;
                        TextPaint textPaint = aVar3.f12630L;
                        textPaint.setTextSize(aVar3.f12664m);
                        textPaint.setTypeface(aVar3.f12675x);
                        textPaint.setLetterSpacing(aVar3.f12642X);
                        float f = -aVar3.f12630L.ascent();
                        rect3.left = this.f2508e.getCompoundPaddingLeft() + rect.left;
                        if (this.f2491S == 1 && this.f2508e.getMinLines() <= 1) {
                            i5 = (int) (rect.centerY() - (f / 2.0f));
                        } else {
                            i5 = rect.top + this.f2508e.getCompoundPaddingTop();
                        }
                        rect3.top = i5;
                        rect3.right = rect.right - this.f2508e.getCompoundPaddingRight();
                        if (this.f2491S == 1 && this.f2508e.getMinLines() <= 1) {
                            i6 = (int) (rect3.top + f);
                        } else {
                            i6 = rect.bottom - this.f2508e.getCompoundPaddingBottom();
                        }
                        rect3.bottom = i6;
                        int i13 = rect3.left;
                        int i14 = rect3.top;
                        int i15 = rect3.right;
                        if (!CollapsingTextHelper.m7430n(aVar3.f12659h, i13, i14, i15, i6)) {
                            aVar3.f12659h.set(i13, i14, i15, i6);
                            aVar3.f12628J = true;
                            aVar3.m7432l();
                        }
                        this.f2488Q0.m7431m(false);
                        if (m11682g() && !this.f2486P0) {
                            m11676m();
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException();
                }
                throw new IllegalStateException();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        EditText editText;
        int max;
        super.onMeasure(i, i2);
        boolean z = false;
        if (this.f2508e != null && this.f2508e.getMeasuredHeight() < (max = Math.max(this.f2504c.getMeasuredHeight(), this.f2502b.getMeasuredHeight()))) {
            this.f2508e.setMinimumHeight(max);
            z = true;
        }
        boolean v = m11667v();
        if (z || v) {
            this.f2508e.post(new RunnableC0437c());
        }
        if (!(this.f2534r == null || (editText = this.f2508e) == null)) {
            this.f2534r.setGravity(editText.getGravity());
            this.f2534r.setPadding(this.f2508e.getCompoundPaddingLeft(), this.f2508e.getCompoundPaddingTop(), this.f2508e.getCompoundPaddingRight(), this.f2508e.getCompoundPaddingBottom());
        }
        m11694A();
        m11691D();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0442h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0442h hVar = (C0442h) parcelable;
        super.onRestoreInstanceState(hVar.f20428a);
        setError(hVar.f2553c);
        if (hVar.f2554d) {
            this.f2535r0.post(new RunnableC0436b());
        }
        setHint(hVar.f2555e);
        setHelperText(hVar.f2556f);
        setPlaceholderText(hVar.f2557g);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0442h hVar = new C0442h(super.onSaveInstanceState());
        if (this.f2516i.m1812e()) {
            hVar.f2553c = getError();
        }
        hVar.f2554d = m11679j() && this.f2535r0.isChecked();
        hVar.f2555e = getHint();
        hVar.f2556f = getHelperText();
        hVar.f2557g = getPlaceholderText();
        return hVar;
    }

    /* renamed from: p */
    public final void m11673p(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int[] drawableState = getDrawableState();
            int[] drawableState2 = checkableImageButton.getDrawableState();
            int length = drawableState.length;
            int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
            System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
            int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
            Drawable mutate = drawable.mutate();
            mutate.setTintList(ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    /* renamed from: r */
    public void m11671r(TextView textView, int i) {
        boolean z = true;
        try {
            textView.setTextAppearance(i);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                z = false;
            }
        } catch (Exception unused) {
        }
        if (z) {
            textView.setTextAppearance(2131755427);
            Context context = getContext();
            Object obj = ContextCompat.f8603a;
            textView.setTextColor(context.getColor(R.color.design_error));
        }
    }

    /* renamed from: s */
    public final void m11670s() {
        if (this.f2524m != null) {
            EditText editText = this.f2508e;
            m11669t(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f2503b0 != i) {
            this.f2503b0 = i;
            this.f2479K0 = i;
            this.f2481M0 = i;
            this.f2482N0 = i;
            m11686c();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        setBoxBackgroundColor(context.getColor(i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f2479K0 = defaultColor;
        this.f2503b0 = defaultColor;
        this.f2480L0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f2481M0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f2482N0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        m11686c();
    }

    public void setBoxBackgroundMode(int i) {
        if (i != this.f2491S) {
            this.f2491S = i;
            if (this.f2508e != null) {
                m11677l();
            }
        }
    }

    public void setBoxStrokeColor(int i) {
        if (this.f2477I0 != i) {
            this.f2477I0 = i;
            m11689F();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f2475G0 = colorStateList.getDefaultColor();
            this.f2484O0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f2476H0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            this.f2477I0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else if (this.f2477I0 != colorStateList.getDefaultColor()) {
            this.f2477I0 = colorStateList.getDefaultColor();
        }
        m11689F();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f2478J0 != colorStateList) {
            this.f2478J0 = colorStateList;
            m11689F();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f2497V = i;
        m11689F();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f2499W = i;
        m11689F();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.f2518j != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f2524m = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_counter);
                Typeface typeface = this.f2511f0;
                if (typeface != null) {
                    this.f2524m.setTypeface(typeface);
                }
                this.f2524m.setMaxLines(1);
                this.f2516i.m1816a(this.f2524m, 2);
                ((ViewGroup.MarginLayoutParams) this.f2524m.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                m11668u();
                m11670s();
            } else {
                this.f2516i.m1807j(this.f2524m, 2);
                this.f2524m = null;
            }
            this.f2518j = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f2520k != i) {
            if (i > 0) {
                this.f2520k = i;
            } else {
                this.f2520k = -1;
            }
            if (this.f2518j) {
                m11670s();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.f2526n != i) {
            this.f2526n = i;
            m11668u();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f2542v != colorStateList) {
            this.f2542v = colorStateList;
            m11668u();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f2528o != i) {
            this.f2528o = i;
            m11668u();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f2540u != colorStateList) {
            this.f2540u = colorStateList;
            m11668u();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f2473E0 = colorStateList;
        this.f2474F0 = colorStateList;
        if (this.f2508e != null) {
            m11664y(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m11675n(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f2535r0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f2535r0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? AppCompatResources.m7561a(getContext(), i) : null);
    }

    public void setEndIconMode(int i) {
        int i2 = this.f2531p0;
        this.f2531p0 = i;
        Iterator<AbstractC0441g> it = this.f2537s0.iterator();
        while (it.hasNext()) {
            it.next().mo1801a(this, i2);
        }
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().mo1819b(this.f2491S)) {
            getEndIconDelegate().mo1804a();
            m11685d();
            return;
        }
        StringBuilder T = outline.m3646T("The current box background mode ");
        T.append(this.f2491S);
        T.append(" is not supported by the end icon mode ");
        T.append(i);
        throw new IllegalStateException(T.toString());
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.f2535r0;
        View.OnLongClickListener onLongClickListener = this.f2466A0;
        checkableImageButton.setOnClickListener(onClickListener);
        m11672q(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2466A0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f2535r0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m11672q(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f2539t0 != colorStateList) {
            this.f2539t0 = colorStateList;
            this.f2541u0 = true;
            m11685d();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f2543v0 != mode) {
            this.f2543v0 = mode;
            this.f2545w0 = true;
            m11685d();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (m11678k() != z) {
            this.f2535r0.setVisibility(z ? 0 : 8);
            m11691D();
            m11667v();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f2516i.f23644k) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            IndicatorViewController nVar = this.f2516i;
            nVar.m1814c();
            nVar.f23643j = charSequence;
            nVar.f23645l.setText(charSequence);
            int i = nVar.f23641h;
            if (i != 1) {
                nVar.f23642i = 1;
            }
            nVar.m1805l(i, nVar.f23642i, nVar.m1806k(nVar.f23645l, charSequence));
            return;
        }
        this.f2516i.m1808i();
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        IndicatorViewController nVar = this.f2516i;
        nVar.f23646m = charSequence;
        TextView textView = nVar.f23645l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        IndicatorViewController nVar = this.f2516i;
        if (nVar.f23644k != z) {
            nVar.m1814c();
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(nVar.f23634a);
                nVar.f23645l = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_error);
                nVar.f23645l.setTextAlignment(5);
                Typeface typeface = nVar.f23654u;
                if (typeface != null) {
                    nVar.f23645l.setTypeface(typeface);
                }
                int i = nVar.f23647n;
                nVar.f23647n = i;
                TextView textView = nVar.f23645l;
                if (textView != null) {
                    nVar.f23635b.m11671r(textView, i);
                }
                ColorStateList colorStateList = nVar.f23648o;
                nVar.f23648o = colorStateList;
                TextView textView2 = nVar.f23645l;
                if (!(textView2 == null || colorStateList == null)) {
                    textView2.setTextColor(colorStateList);
                }
                CharSequence charSequence = nVar.f23646m;
                nVar.f23646m = charSequence;
                TextView textView3 = nVar.f23645l;
                if (textView3 != null) {
                    textView3.setContentDescription(charSequence);
                }
                nVar.f23645l.setVisibility(4);
                TextView textView4 = nVar.f23645l;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                textView4.setAccessibilityLiveRegion(1);
                nVar.m1816a(nVar.f23645l, 0);
            } else {
                nVar.m1808i();
                nVar.m1807j(nVar.f23645l, 0);
                nVar.f23645l = null;
                nVar.f23635b.m11666w();
                nVar.f23635b.m11689F();
            }
            nVar.f23644k = z;
        }
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? AppCompatResources.m7561a(getContext(), i) : null);
        m11673p(this.f2470C0, this.f2472D0);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.f2470C0;
        View.OnLongClickListener onLongClickListener = this.f2468B0;
        checkableImageButton.setOnClickListener(onClickListener);
        m11672q(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2468B0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f2470C0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m11672q(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f2472D0 = colorStateList;
        Drawable drawable = this.f2470C0.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            drawable.setTintList(colorStateList);
        }
        if (this.f2470C0.getDrawable() != drawable) {
            this.f2470C0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f2470C0.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            drawable.setTintMode(mode);
        }
        if (this.f2470C0.getDrawable() != drawable) {
            this.f2470C0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i) {
        IndicatorViewController nVar = this.f2516i;
        nVar.f23647n = i;
        TextView textView = nVar.f23645l;
        if (textView != null) {
            nVar.f23635b.m11671r(textView, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        IndicatorViewController nVar = this.f2516i;
        nVar.f23648o = colorStateList;
        TextView textView = nVar.f23645l;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.f2490R0 != z) {
            this.f2490R0 = z;
            m11664y(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (!this.f2516i.f23650q) {
                setHelperTextEnabled(true);
            }
            IndicatorViewController nVar = this.f2516i;
            nVar.m1814c();
            nVar.f23649p = charSequence;
            nVar.f23651r.setText(charSequence);
            int i = nVar.f23641h;
            if (i != 2) {
                nVar.f23642i = 2;
            }
            nVar.m1805l(i, nVar.f23642i, nVar.m1806k(nVar.f23651r, charSequence));
        } else if (this.f2516i.f23650q) {
            setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        IndicatorViewController nVar = this.f2516i;
        nVar.f23653t = colorStateList;
        TextView textView = nVar.f23651r;
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setHelperTextEnabled(boolean z) {
        IndicatorViewController nVar = this.f2516i;
        if (nVar.f23650q != z) {
            nVar.m1814c();
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(nVar.f23634a);
                nVar.f23651r = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_helper_text);
                nVar.f23651r.setTextAlignment(5);
                Typeface typeface = nVar.f23654u;
                if (typeface != null) {
                    nVar.f23651r.setTypeface(typeface);
                }
                nVar.f23651r.setVisibility(4);
                TextView textView = nVar.f23651r;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                textView.setAccessibilityLiveRegion(1);
                int i = nVar.f23652s;
                nVar.f23652s = i;
                TextView textView2 = nVar.f23651r;
                if (textView2 != null) {
                    textView2.setTextAppearance(i);
                }
                ColorStateList colorStateList = nVar.f23653t;
                nVar.f23653t = colorStateList;
                TextView textView3 = nVar.f23651r;
                if (!(textView3 == null || colorStateList == null)) {
                    textView3.setTextColor(colorStateList);
                }
                nVar.m1816a(nVar.f23651r, 1);
            } else {
                nVar.m1814c();
                int i2 = nVar.f23641h;
                if (i2 == 2) {
                    nVar.f23642i = 0;
                }
                nVar.m1805l(i2, nVar.f23642i, nVar.m1806k(nVar.f23651r, null));
                nVar.m1807j(nVar.f23651r, 1);
                nVar.f23651r = null;
                nVar.f23635b.m11666w();
                nVar.f23635b.m11689F();
            }
            nVar.f23650q = z;
        }
    }

    public void setHelperTextTextAppearance(int i) {
        IndicatorViewController nVar = this.f2516i;
        nVar.f23652s = i;
        TextView textView = nVar.f23651r;
        if (textView != null) {
            textView.setTextAppearance(i);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f2465A) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f2492S0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f2465A) {
            this.f2465A = z;
            if (!z) {
                this.f2469C = false;
                if (!TextUtils.isEmpty(this.f2467B) && TextUtils.isEmpty(this.f2508e.getHint())) {
                    this.f2508e.setHint(this.f2467B);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f2508e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f2467B)) {
                        setHint(hint);
                    }
                    this.f2508e.setHint((CharSequence) null);
                }
                this.f2469C = true;
            }
            if (this.f2508e != null) {
                m11665x();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        this.f2488Q0.m7429o(i);
        this.f2474F0 = this.f2488Q0.f12667p;
        if (this.f2508e != null) {
            m11664y(false, false);
            m11665x();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f2474F0 != colorStateList) {
            if (this.f2473E0 == null) {
                CollapsingTextHelper aVar = this.f2488Q0;
                if (aVar.f12667p != colorStateList) {
                    aVar.f12667p = colorStateList;
                    aVar.m7431m(false);
                }
            }
            this.f2474F0 = colorStateList;
            if (this.f2508e != null) {
                m11664y(false, false);
            }
        }
    }

    public void setMaxWidth(int i) {
        this.f2514h = i;
        EditText editText = this.f2508e;
        if (editText != null && i != -1) {
            editText.setMaxWidth(i);
        }
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinWidth(int i) {
        this.f2512g = i;
        EditText editText = this.f2508e;
        if (editText != null && i != -1) {
            editText.setMinWidth(i);
        }
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? AppCompatResources.m7561a(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.f2531p0 != 1) {
            setEndIconMode(1);
        } else if (!z) {
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f2539t0 = colorStateList;
        this.f2541u0 = true;
        m11685d();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f2543v0 = mode;
        this.f2545w0 = true;
        m11685d();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        int i = 0;
        if (!this.f2532q || !TextUtils.isEmpty(charSequence)) {
            if (!this.f2532q) {
                setPlaceholderTextEnabled(true);
            }
            this.f2530p = charSequence;
        } else {
            setPlaceholderTextEnabled(false);
        }
        EditText editText = this.f2508e;
        if (editText != null) {
            i = editText.getText().length();
        }
        m11663z(i);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.f2538t = i;
        TextView textView = this.f2534r;
        if (textView != null) {
            textView.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f2536s != colorStateList) {
            this.f2536s = colorStateList;
            TextView textView = this.f2534r;
            if (textView != null && colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f2544w = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f2546x.setText(charSequence);
        m11693B();
    }

    public void setPrefixTextAppearance(int i) {
        this.f2546x.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f2546x.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.f2513g0.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? AppCompatResources.m7561a(getContext(), i) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.f2513g0;
        View.OnLongClickListener onLongClickListener = this.f2527n0;
        checkableImageButton.setOnClickListener(onClickListener);
        m11672q(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2527n0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f2513g0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m11672q(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.f2515h0 != colorStateList) {
            this.f2515h0 = colorStateList;
            this.f2517i0 = true;
            m11684e(this.f2513g0, true, colorStateList, this.f2521k0, this.f2519j0);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f2519j0 != mode) {
            this.f2519j0 = mode;
            this.f2521k0 = true;
            m11684e(this.f2513g0, this.f2517i0, this.f2515h0, true, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        int i = 0;
        if ((this.f2513g0.getVisibility() == 0) != z) {
            CheckableImageButton checkableImageButton = this.f2513g0;
            if (!z) {
                i = 8;
            }
            checkableImageButton.setVisibility(i);
            m11694A();
            m11667v();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f2548y = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f2550z.setText(charSequence);
        m11690E();
    }

    public void setSuffixTextAppearance(int i) {
        this.f2550z.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f2550z.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C0439e eVar) {
        EditText editText = this.f2508e;
        if (editText != null) {
            ViewCompat.m6522q(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f2511f0) {
            this.f2511f0 = typeface;
            this.f2488Q0.m7445A(typeface);
            IndicatorViewController nVar = this.f2516i;
            if (typeface != nVar.f23654u) {
                nVar.f23654u = typeface;
                TextView textView = nVar.f23645l;
                if (textView != null) {
                    textView.setTypeface(typeface);
                }
                TextView textView2 = nVar.f23651r;
                if (textView2 != null) {
                    textView2.setTypeface(typeface);
                }
            }
            TextView textView3 = this.f2524m;
            if (textView3 != null) {
                textView3.setTypeface(typeface);
            }
        }
    }

    /* renamed from: t */
    public void m11669t(int i) {
        boolean z = this.f2522l;
        int i2 = this.f2520k;
        String str = null;
        if (i2 == -1) {
            this.f2524m.setText(String.valueOf(i));
            this.f2524m.setContentDescription(null);
            this.f2522l = false;
        } else {
            this.f2522l = i > i2;
            Context context = getContext();
            this.f2524m.setContentDescription(context.getString(this.f2522l ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(this.f2520k)));
            if (z != this.f2522l) {
                m11668u();
            }
            BidiFormatter c = BidiFormatter.m7084c();
            TextView textView = this.f2524m;
            String string = getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.f2520k));
            TextDirectionHeuristicCompat cVar = c.f13616c;
            if (string != null) {
                str = c.m7083d(string, cVar, true).toString();
            }
            textView.setText(str);
        }
        if (this.f2508e != null && z != this.f2522l) {
            m11664y(false, false);
            m11689F();
            m11666w();
        }
    }

    /* renamed from: u */
    public final void m11668u() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f2524m;
        if (textView != null) {
            m11671r(textView, this.f2522l ? this.f2526n : this.f2528o);
            if (!this.f2522l && (colorStateList2 = this.f2540u) != null) {
                this.f2524m.setTextColor(colorStateList2);
            }
            if (this.f2522l && (colorStateList = this.f2542v) != null) {
                this.f2524m.setTextColor(colorStateList);
            }
        }
    }

    /* renamed from: v */
    public final boolean m11667v() {
        boolean z;
        if (this.f2508e == null) {
            return false;
        }
        boolean z2 = true;
        if (!(getStartIconDrawable() == null && this.f2544w == null) && this.f2502b.getMeasuredWidth() > 0) {
            int measuredWidth = this.f2502b.getMeasuredWidth() - this.f2508e.getPaddingLeft();
            if (this.f2523l0 == null || this.f2525m0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f2523l0 = colorDrawable;
                this.f2525m0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f2508e.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.f2523l0;
            if (drawable != drawable2) {
                this.f2508e.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.f2523l0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f2508e.getCompoundDrawablesRelative();
                this.f2508e.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.f2523l0 = null;
                z = true;
            }
            z = false;
        }
        if ((this.f2470C0.getVisibility() == 0 || ((m11679j() && m11678k()) || this.f2548y != null)) && this.f2504c.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.f2550z.getMeasuredWidth() - this.f2508e.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()).getMarginStart() + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative3 = this.f2508e.getCompoundDrawablesRelative();
            Drawable drawable3 = this.f2547x0;
            if (drawable3 == null || this.f2549y0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f2547x0 = colorDrawable2;
                    this.f2549y0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = compoundDrawablesRelative3[2];
                Drawable drawable5 = this.f2547x0;
                if (drawable4 != drawable5) {
                    this.f2551z0 = compoundDrawablesRelative3[2];
                    this.f2508e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                } else {
                    z2 = z;
                }
            } else {
                this.f2549y0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f2508e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f2547x0, compoundDrawablesRelative3[3]);
            }
        } else if (this.f2547x0 == null) {
            return z;
        } else {
            Drawable[] compoundDrawablesRelative4 = this.f2508e.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.f2547x0) {
                this.f2508e.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f2551z0, compoundDrawablesRelative4[3]);
            } else {
                z2 = z;
            }
            this.f2547x0 = null;
        }
        return z2;
    }

    /* renamed from: w */
    public void m11666w() {
        Drawable background;
        TextView textView;
        EditText editText = this.f2508e;
        if (editText != null && this.f2491S == 0 && (background = editText.getBackground()) != null) {
            if (DrawableUtils.m5083a(background)) {
                background = background.mutate();
            }
            if (this.f2516i.m1812e()) {
                background.setColorFilter(AppCompatDrawableManager.m5191c(this.f2516i.m1810g(), PorterDuff.Mode.SRC_IN));
            } else if (!this.f2522l || (textView = this.f2524m) == null) {
                background.clearColorFilter();
                this.f2508e.refreshDrawableState();
            } else {
                background.setColorFilter(AppCompatDrawableManager.m5191c(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    /* renamed from: x */
    public final void m11665x() {
        if (this.f2491S != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2500a.getLayoutParams();
            int f = m11683f();
            if (f != layoutParams.topMargin) {
                layoutParams.topMargin = f;
                this.f2500a.requestLayout();
            }
        }
    }

    /* renamed from: y */
    public final void m11664y(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f2508e;
        int i = 0;
        boolean z3 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.f2508e;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean e = this.f2516i.m1812e();
        ColorStateList colorStateList2 = this.f2473E0;
        if (colorStateList2 != null) {
            this.f2488Q0.m7428p(colorStateList2);
            this.f2488Q0.m7424t(this.f2473E0);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f2473E0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f2484O0) : this.f2484O0;
            this.f2488Q0.m7428p(ColorStateList.valueOf(colorForState));
            this.f2488Q0.m7424t(ColorStateList.valueOf(colorForState));
        } else if (e) {
            CollapsingTextHelper aVar = this.f2488Q0;
            TextView textView2 = this.f2516i.f23645l;
            aVar.m7428p(textView2 != null ? textView2.getTextColors() : null);
        } else if (this.f2522l && (textView = this.f2524m) != null) {
            this.f2488Q0.m7428p(textView.getTextColors());
        } else if (z4 && (colorStateList = this.f2474F0) != null) {
            this.f2488Q0.m7428p(colorStateList);
        }
        if (z3 || !this.f2490R0 || (isEnabled() && z4)) {
            if (z2 || this.f2486P0) {
                ValueAnimator valueAnimator = this.f2494T0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f2494T0.cancel();
                }
                if (!z || !this.f2492S0) {
                    this.f2488Q0.m7421w(1.0f);
                } else {
                    m11687b(1.0f);
                }
                this.f2486P0 = false;
                if (m11682g()) {
                    m11676m();
                }
                EditText editText3 = this.f2508e;
                if (editText3 != null) {
                    i = editText3.getText().length();
                }
                m11663z(i);
                m11693B();
                m11690E();
            }
        } else if (z2 || !this.f2486P0) {
            ValueAnimator valueAnimator2 = this.f2494T0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f2494T0.cancel();
            }
            if (!z || !this.f2492S0) {
                this.f2488Q0.m7421w(0.0f);
            } else {
                m11687b(0.0f);
            }
            if (m11682g() && (!((CutoutDrawable) this.f2471D).f23614z.isEmpty()) && m11682g()) {
                ((CutoutDrawable) this.f2471D).m1827C(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f2486P0 = true;
            TextView textView3 = this.f2534r;
            if (textView3 != null && this.f2532q) {
                textView3.setText((CharSequence) null);
                this.f2534r.setVisibility(4);
            }
            m11693B();
            m11690E();
        }
    }

    /* renamed from: z */
    public final void m11663z(int i) {
        if (i != 0 || this.f2486P0) {
            TextView textView = this.f2534r;
            if (textView != null && this.f2532q) {
                textView.setText((CharSequence) null);
                this.f2534r.setVisibility(4);
                return;
            }
            return;
        }
        TextView textView2 = this.f2534r;
        if (textView2 != null && this.f2532q) {
            textView2.setText(this.f2530p);
            this.f2534r.setVisibility(0);
            this.f2534r.bringToFront();
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textInputStyle);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f2535r0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f2535r0.setImageDrawable(drawable);
        m11674o();
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.f2513g0.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f2513g0.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            m11673p(this.f2513g0, this.f2515h0);
            return;
        }
        setStartIconVisible(false);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        setStartIconContentDescription((CharSequence) null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755724), attributeSet, i);
        this.f2512g = -1;
        this.f2514h = -1;
        this.f2516i = new IndicatorViewController(this);
        this.f2505c0 = new Rect();
        this.f2507d0 = new Rect();
        this.f2509e0 = new RectF();
        this.f2529o0 = new LinkedHashSet<>();
        this.f2531p0 = 0;
        SparseArray<EndIconDelegate> sparseArray = new SparseArray<>();
        this.f2533q0 = sparseArray;
        this.f2537s0 = new LinkedHashSet<>();
        CollapsingTextHelper aVar = new CollapsingTextHelper(this);
        this.f2488Q0 = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f2500a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f2502b = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f2504c = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f2506d = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = AnimationUtils.f22475a;
        aVar.f12632N = timeInterpolator;
        aVar.m7431m(false);
        aVar.f12631M = timeInterpolator;
        aVar.m7431m(false);
        aVar.m7427q(8388659);
        TintTypedArray e = ThemeEnforcement.m7400e(context2, attributeSet, C5582a.f21236Z, i, 2131755724, 20, 18, 33, 38, 42);
        this.f2465A = e.m5174a(41, true);
        setHint(e.m5160o(4));
        this.f2492S0 = e.m5174a(40, true);
        this.f2490R0 = e.m5174a(35, true);
        if (e.m5159p(3)) {
            setMinWidth(e.m5169f(3, -1));
        }
        if (e.m5159p(2)) {
            setMaxWidth(e.m5169f(2, -1));
        }
        this.f2485P = ShapeAppearanceModel.m3848b(context2, attributeSet, i, 2131755724, new AbsoluteCornerSize(0)).m3844a();
        this.f2487Q = context2.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f2493T = e.m5170e(7, 0);
        this.f2497V = e.m5169f(14, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f2499W = e.m5169f(15, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f2495U = this.f2497V;
        float d = e.m5171d(11, -1.0f);
        float d2 = e.m5171d(10, -1.0f);
        float d3 = e.m5171d(8, -1.0f);
        float d4 = e.m5171d(9, -1.0f);
        ShapeAppearanceModel lVar = this.f2485P;
        Objects.requireNonNull(lVar);
        ShapeAppearanceModel.C5079b bVar = new ShapeAppearanceModel.C5079b(lVar);
        if (d >= 0.0f) {
            bVar.m3839f(d);
        }
        if (d2 >= 0.0f) {
            bVar.m3838g(d2);
        }
        if (d3 >= 0.0f) {
            bVar.m3840e(d3);
        }
        if (d4 >= 0.0f) {
            bVar.m3841d(d4);
        }
        this.f2485P = bVar.m3844a();
        ColorStateList N = AnimatorSetCompat.m2367N(context2, e, 5);
        if (N != null) {
            int defaultColor = N.getDefaultColor();
            this.f2479K0 = defaultColor;
            this.f2503b0 = defaultColor;
            if (N.isStateful()) {
                this.f2480L0 = N.getColorForState(new int[]{-16842910}, -1);
                this.f2481M0 = N.getColorForState(new int[]{16842908, 16842910}, -1);
                this.f2482N0 = N.getColorForState(new int[]{16843623, 16842910}, -1);
            } else {
                this.f2481M0 = this.f2479K0;
                ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
                ColorStateList colorStateList = context2.getColorStateList(R.color.mtrl_filled_background_color);
                this.f2480L0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.f2482N0 = colorStateList.getColorForState(new int[]{16843623}, -1);
            }
        } else {
            this.f2503b0 = 0;
            this.f2479K0 = 0;
            this.f2480L0 = 0;
            this.f2481M0 = 0;
            this.f2482N0 = 0;
        }
        if (e.m5159p(1)) {
            ColorStateList c = e.m5172c(1);
            this.f2474F0 = c;
            this.f2473E0 = c;
        }
        ColorStateList N2 = AnimatorSetCompat.m2367N(context2, e, 12);
        this.f2477I0 = e.m5173b(12, 0);
        Object obj = ContextCompat.f8603a;
        this.f2475G0 = context2.getColor(R.color.mtrl_textinput_default_box_stroke_color);
        this.f2484O0 = context2.getColor(R.color.mtrl_textinput_disabled_color);
        this.f2476H0 = context2.getColor(R.color.mtrl_textinput_hovered_box_stroke_color);
        if (N2 != null) {
            setBoxStrokeColorStateList(N2);
        }
        if (e.m5159p(13)) {
            setBoxStrokeErrorColor(AnimatorSetCompat.m2367N(context2, e, 13));
        }
        if (e.m5162m(42, -1) != -1) {
            setHintTextAppearance(e.m5162m(42, 0));
        }
        int m = e.m5162m(33, 0);
        CharSequence o = e.m5160o(28);
        boolean a = e.m5174a(29, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) linearLayout2, false);
        this.f2470C0 = checkableImageButton;
        checkableImageButton.setId(R.id.text_input_error_icon);
        checkableImageButton.setVisibility(8);
        if (AnimatorSetCompat.m2353a0(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        if (e.m5159p(30)) {
            setErrorIconDrawable(e.m5168g(30));
        }
        if (e.m5159p(31)) {
            setErrorIconTintList(AnimatorSetCompat.m2367N(context2, e, 31));
        }
        if (e.m5159p(32)) {
            setErrorIconTintMode(AnimatorSetCompat.m2335j0(e.m5165j(32, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int m2 = e.m5162m(38, 0);
        boolean a2 = e.m5174a(37, false);
        CharSequence o2 = e.m5160o(36);
        int m3 = e.m5162m(50, 0);
        CharSequence o3 = e.m5160o(49);
        int m4 = e.m5162m(53, 0);
        CharSequence o4 = e.m5160o(52);
        int m5 = e.m5162m(63, 0);
        CharSequence o5 = e.m5160o(62);
        boolean a3 = e.m5174a(16, false);
        setCounterMaxLength(e.m5165j(17, -1));
        this.f2528o = e.m5162m(20, 0);
        this.f2526n = e.m5162m(18, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) linearLayout, false);
        this.f2513g0 = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (AnimatorSetCompat.m2353a0(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginEnd(0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (e.m5159p(59)) {
            setStartIconDrawable(e.m5168g(59));
            if (e.m5159p(58)) {
                setStartIconContentDescription(e.m5160o(58));
            }
            setStartIconCheckable(e.m5174a(57, true));
        }
        if (e.m5159p(60)) {
            setStartIconTintList(AnimatorSetCompat.m2367N(context2, e, 60));
        }
        if (e.m5159p(61)) {
            setStartIconTintMode(AnimatorSetCompat.m2335j0(e.m5165j(61, -1), null));
        }
        setBoxBackgroundMode(e.m5165j(6, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.f2535r0 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        if (AnimatorSetCompat.m2353a0(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton3.getLayoutParams()).setMarginStart(0);
        }
        sparseArray.append(-1, new CustomEndIconDelegate(this));
        sparseArray.append(0, new NoEndIconDelegate(this));
        sparseArray.append(1, new PasswordToggleEndIconDelegate(this));
        sparseArray.append(2, new ClearTextEndIconDelegate(this));
        sparseArray.append(3, new DropdownMenuEndIconDelegate(this));
        if (e.m5159p(25)) {
            setEndIconMode(e.m5165j(25, 0));
            if (e.m5159p(24)) {
                setEndIconDrawable(e.m5168g(24));
            }
            if (e.m5159p(23)) {
                setEndIconContentDescription(e.m5160o(23));
            }
            setEndIconCheckable(e.m5174a(22, true));
        } else if (e.m5159p(46)) {
            setEndIconMode(e.m5174a(46, false) ? 1 : 0);
            setEndIconDrawable(e.m5168g(45));
            setEndIconContentDescription(e.m5160o(44));
            if (e.m5159p(47)) {
                setEndIconTintList(AnimatorSetCompat.m2367N(context2, e, 47));
            }
            if (e.m5159p(48)) {
                setEndIconTintMode(AnimatorSetCompat.m2335j0(e.m5165j(48, -1), null));
            }
        }
        if (!e.m5159p(46)) {
            if (e.m5159p(26)) {
                setEndIconTintList(AnimatorSetCompat.m2367N(context2, e, 26));
            }
            if (e.m5159p(27)) {
                setEndIconTintMode(AnimatorSetCompat.m2335j0(e.m5165j(27, -1), null));
            }
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.f2546x = appCompatTextView;
        appCompatTextView.setId(R.id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        appCompatTextView.setAccessibilityLiveRegion(1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(appCompatTextView);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context2);
        this.f2550z = appCompatTextView2;
        appCompatTextView2.setId(R.id.textinput_suffix_text);
        appCompatTextView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        appCompatTextView2.setAccessibilityLiveRegion(1);
        linearLayout2.addView(appCompatTextView2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(a2);
        setHelperText(o2);
        setHelperTextTextAppearance(m2);
        setErrorEnabled(a);
        setErrorTextAppearance(m);
        setErrorContentDescription(o);
        setCounterTextAppearance(this.f2528o);
        setCounterOverflowTextAppearance(this.f2526n);
        setPlaceholderText(o3);
        setPlaceholderTextAppearance(m3);
        setPrefixText(o4);
        setPrefixTextAppearance(m4);
        setSuffixText(o5);
        setSuffixTextAppearance(m5);
        if (e.m5159p(34)) {
            setErrorTextColor(e.m5172c(34));
        }
        if (e.m5159p(39)) {
            setHelperTextColor(e.m5172c(39));
        }
        if (e.m5159p(43)) {
            setHintTextColor(e.m5172c(43));
        }
        if (e.m5159p(21)) {
            setCounterTextColor(e.m5172c(21));
        }
        if (e.m5159p(19)) {
            setCounterOverflowTextColor(e.m5172c(19));
        }
        if (e.m5159p(51)) {
            setPlaceholderTextColor(e.m5172c(51));
        }
        if (e.m5159p(54)) {
            setPrefixTextColor(e.m5172c(54));
        }
        if (e.m5159p(64)) {
            setSuffixTextColor(e.m5172c(64));
        }
        setCounterEnabled(a3);
        setEnabled(e.m5174a(0, true));
        e.f16731b.recycle();
        setImportantForAccessibility(2);
        setImportantForAutofill(1);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f2470C0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f2516i.f23644k);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f2535r0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f2535r0.setImageDrawable(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }
}
