package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0240g;
import androidx.appcompat.widget.C0242g0;
import androidx.appcompat.widget.C0268r;
import androidx.core.content.C0464b;
import androidx.core.graphics.drawable.C0485a;
import androidx.core.widget.C0507i;
import com.google.android.material.internal.C4849a;
import com.google.android.material.internal.C4853c;
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.theme.p325a.C5035a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p036j.C1058a;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1135h;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p042i.p043a.AbstractC1171a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2550c;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2614m;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: a */
    private static final int f19329a = C2558k.f11169q;

    /* renamed from: A */
    private CharSequence f19330A;

    /* renamed from: A0 */
    private int f19331A0;

    /* renamed from: B */
    private boolean f19332B;

    /* renamed from: B0 */
    private int f19333B0;

    /* renamed from: C */
    private C2606h f19334C;

    /* renamed from: C0 */
    private int f19335C0;

    /* renamed from: D */
    private C2606h f19336D;

    /* renamed from: D0 */
    private int f19337D0;

    /* renamed from: E0 */
    private int f19338E0;

    /* renamed from: F0 */
    private boolean f19339F0;

    /* renamed from: G */
    private C2614m f19340G;

    /* renamed from: G0 */
    final C4849a f19341G0;

    /* renamed from: H */
    private final int f19342H;

    /* renamed from: H0 */
    private boolean f19343H0;

    /* renamed from: I */
    private int f19344I;

    /* renamed from: I0 */
    private boolean f19345I0;

    /* renamed from: J */
    private int f19346J;

    /* renamed from: J0 */
    private ValueAnimator f19347J0;

    /* renamed from: K */
    private int f19348K;

    /* renamed from: K0 */
    private boolean f19349K0;

    /* renamed from: L */
    private int f19350L;

    /* renamed from: L0 */
    private boolean f19351L0;

    /* renamed from: M */
    private int f19352M;

    /* renamed from: N */
    private int f19353N;

    /* renamed from: O */
    private int f19354O;

    /* renamed from: P */
    private final Rect f19355P;

    /* renamed from: Q */
    private final Rect f19356Q;

    /* renamed from: R */
    private final RectF f19357R;

    /* renamed from: S */
    private Typeface f19358S;

    /* renamed from: T */
    private final CheckableImageButton f19359T;

    /* renamed from: U */
    private ColorStateList f19360U;

    /* renamed from: V */
    private boolean f19361V;

    /* renamed from: W */
    private PorterDuff.Mode f19362W;

    /* renamed from: a0 */
    private boolean f19363a0;

    /* renamed from: b */
    private final FrameLayout f19364b;

    /* renamed from: b0 */
    private Drawable f19365b0;

    /* renamed from: c */
    private final LinearLayout f19366c;

    /* renamed from: c0 */
    private int f19367c0;

    /* renamed from: d */
    private final LinearLayout f19368d;

    /* renamed from: d0 */
    private View.OnLongClickListener f19369d0;

    /* renamed from: e */
    private final FrameLayout f19370e;

    /* renamed from: e0 */
    private final LinkedHashSet<AbstractC4995f> f19371e0;

    /* renamed from: f */
    EditText f19372f;

    /* renamed from: f0 */
    private int f19373f0;

    /* renamed from: g */
    private CharSequence f19374g;

    /* renamed from: g0 */
    private final SparseArray<AbstractC5025e> f19375g0;

    /* renamed from: h */
    private final C5026f f19376h;

    /* renamed from: h0 */
    private final CheckableImageButton f19377h0;

    /* renamed from: i */
    boolean f19378i;

    /* renamed from: i0 */
    private final LinkedHashSet<AbstractC4996g> f19379i0;

    /* renamed from: j */
    private int f19380j;

    /* renamed from: j0 */
    private ColorStateList f19381j0;

    /* renamed from: k */
    private boolean f19382k;

    /* renamed from: k0 */
    private boolean f19383k0;

    /* renamed from: l */
    private TextView f19384l;

    /* renamed from: l0 */
    private PorterDuff.Mode f19385l0;

    /* renamed from: m */
    private int f19386m;

    /* renamed from: m0 */
    private boolean f19387m0;

    /* renamed from: n */
    private int f19388n;

    /* renamed from: n0 */
    private Drawable f19389n0;

    /* renamed from: o */
    private CharSequence f19390o;

    /* renamed from: o0 */
    private int f19391o0;

    /* renamed from: p */
    private boolean f19392p;

    /* renamed from: p0 */
    private Drawable f19393p0;

    /* renamed from: q */
    private TextView f19394q;

    /* renamed from: q0 */
    private View.OnLongClickListener f19395q0;

    /* renamed from: r */
    private ColorStateList f19396r;

    /* renamed from: r0 */
    private View.OnLongClickListener f19397r0;

    /* renamed from: s */
    private int f19398s;

    /* renamed from: s0 */
    private final CheckableImageButton f19399s0;

    /* renamed from: t */
    private ColorStateList f19400t;

    /* renamed from: t0 */
    private ColorStateList f19401t0;

    /* renamed from: u */
    private ColorStateList f19402u;

    /* renamed from: u0 */
    private ColorStateList f19403u0;

    /* renamed from: v */
    private CharSequence f19404v;

    /* renamed from: v0 */
    private ColorStateList f19405v0;

    /* renamed from: w */
    private final TextView f19406w;

    /* renamed from: w0 */
    private int f19407w0;

    /* renamed from: x */
    private CharSequence f19408x;

    /* renamed from: x0 */
    private int f19409x0;

    /* renamed from: y */
    private final TextView f19410y;

    /* renamed from: y0 */
    private int f19411y0;

    /* renamed from: z */
    private boolean f19412z;

    /* renamed from: z0 */
    private ColorStateList f19413z0;

    /* renamed from: com.google.android.material.textfield.TextInputLayout$a */
    /* loaded from: classes.dex */
    public class C4990a implements TextWatcher {
        C4990a() {
            TextInputLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.m8752u0(!textInputLayout.f19351L0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f19378i) {
                textInputLayout2.m8778n0(editable.length());
            }
            if (TextInputLayout.this.f19392p) {
                TextInputLayout.this.m8744y0(editable.length());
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
    class RunnableC4991b implements Runnable {
        RunnableC4991b() {
            TextInputLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f19377h0.performClick();
            TextInputLayout.this.f19377h0.jumpDrawablesToCurrentState();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$c */
    /* loaded from: classes.dex */
    class RunnableC4992c implements Runnable {
        RunnableC4992c() {
            TextInputLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f19372f.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$d */
    /* loaded from: classes.dex */
    public class C4993d implements ValueAnimator.AnimatorUpdateListener {
        C4993d() {
            TextInputLayout.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f19341G0.m9434d0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$e */
    /* loaded from: classes.dex */
    public static class C4994e extends C1083a {

        /* renamed from: d */
        private final TextInputLayout f19418d;

        public C4994e(TextInputLayout textInputLayout) {
            this.f19418d = textInputLayout;
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x0083, code lost:
            if (r3 != null) goto L46;
         */
        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            EditText editText = this.f19418d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f19418d.getHint();
            CharSequence error = this.f19418d.getError();
            CharSequence placeholderText = this.f19418d.getPlaceholderText();
            int counterMaxLength = this.f19418d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f19418d.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !this.f19418d.m8822N();
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String charSequence = z2 ? hint.toString() : "";
            if (z) {
                c1116c.m21747D0(text);
            } else if (!TextUtils.isEmpty(charSequence)) {
                c1116c.m21747D0(charSequence);
                if (z3 && placeholderText != null) {
                    placeholderText = charSequence + ", " + ((Object) placeholderText);
                    c1116c.m21747D0(placeholderText);
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    c1116c.m21693n0(charSequence);
                } else {
                    if (z) {
                        charSequence = ((Object) text) + ", " + charSequence;
                    }
                    c1116c.m21747D0(charSequence);
                }
                c1116c.m21753A0(!z);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c1116c.m21689p0(counterMaxLength);
            if (z5) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                c1116c.m21701j0(error);
            }
            if (Build.VERSION.SDK_INT < 17 || editText == null) {
                return;
            }
            editText.setLabelFor(C2553f.f11049d0);
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$f */
    /* loaded from: classes.dex */
    public interface AbstractC4995f {
        /* renamed from: a */
        void mo8640a(TextInputLayout textInputLayout);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$g */
    /* loaded from: classes.dex */
    public interface AbstractC4996g {
        /* renamed from: a */
        void mo8639a(TextInputLayout textInputLayout, int i);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$h */
    /* loaded from: classes.dex */
    public static class C4997h extends AbstractC1171a {
        public static final Parcelable.Creator<C4997h> CREATOR = new C4998a();

        /* renamed from: c */
        CharSequence f19419c;

        /* renamed from: d */
        boolean f19420d;

        /* renamed from: e */
        CharSequence f19421e;

        /* renamed from: f */
        CharSequence f19422f;

        /* renamed from: g */
        CharSequence f19423g;

        /* renamed from: com.google.android.material.textfield.TextInputLayout$h$a */
        /* loaded from: classes.dex */
        static class C4998a implements Parcelable.ClassLoaderCreator<C4997h> {
            C4998a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4997h createFromParcel(Parcel parcel) {
                return new C4997h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4997h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4997h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4997h[] newArray(int i) {
                return new C4997h[i];
            }
        }

        C4997h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f19419c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f19420d = parcel.readInt() != 1 ? false : true;
            this.f19421e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f19422f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f19423g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        C4997h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f19419c) + " hint=" + ((Object) this.f19421e) + " helperText=" + ((Object) this.f19422f) + " placeholderText=" + ((Object) this.f19423g) + "}";
        }

        @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.f19419c, parcel, i);
            parcel.writeInt(this.f19420d ? 1 : 0);
            TextUtils.writeToParcel(this.f19421e, parcel, i);
            TextUtils.writeToParcel(this.f19422f, parcel, i);
            TextUtils.writeToParcel(this.f19423g, parcel, i);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10891X);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r9), attributeSet, i);
        int i2;
        int i3;
        int colorForState;
        int i4 = f19329a;
        this.f19376h = new C5026f(this);
        this.f19355P = new Rect();
        this.f19356Q = new Rect();
        this.f19357R = new RectF();
        this.f19371e0 = new LinkedHashSet<>();
        this.f19373f0 = 0;
        this.f19375g0 = new SparseArray<>();
        this.f19379i0 = new LinkedHashSet<>();
        C4849a c4849a = new C4849a(this);
        this.f19341G0 = c4849a;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f19364b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f19366c = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f19368d = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f19370e = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = C2560a.f11730a;
        c4849a.m9422j0(timeInterpolator);
        c4849a.m9428g0(timeInterpolator);
        c4849a.m9450R(8388659);
        int[] iArr = C2559l.f11464b8;
        int i5 = C2559l.f11673u8;
        int i6 = C2559l.f11651s8;
        int i7 = C2559l.f11263H8;
        int i8 = C2559l.f11313M8;
        int i9 = C2559l.f11353Q8;
        C0242g0 m9303i = C4883n.m9303i(context2, attributeSet, iArr, i, i4, i5, i6, i7, i8, i9);
        this.f19412z = m9303i.m25721a(C2559l.f11343P8, true);
        setHint(m9303i.m25706p(C2559l.f11497e8));
        this.f19345I0 = m9303i.m25721a(C2559l.f11333O8, true);
        this.f19343H0 = m9303i.m25721a(C2559l.f11283J8, true);
        this.f19340G = C2614m.m16531e(context2, attributeSet, i, i4).m16488m();
        this.f19342H = context2.getResources().getDimensionPixelOffset(C2551d.f10992o0);
        this.f19346J = m9303i.m25717e(C2559l.f11530h8, 0);
        this.f19350L = m9303i.m25716f(C2559l.f11607o8, context2.getResources().getDimensionPixelSize(C2551d.f10994p0));
        this.f19352M = m9303i.m25716f(C2559l.f11618p8, context2.getResources().getDimensionPixelSize(C2551d.f10996q0));
        this.f19348K = this.f19350L;
        float m25718d = m9303i.m25718d(C2559l.f11574l8, -1.0f);
        float m25718d2 = m9303i.m25718d(C2559l.f11563k8, -1.0f);
        float m25718d3 = m9303i.m25718d(C2559l.f11541i8, -1.0f);
        float m25718d4 = m9303i.m25718d(C2559l.f11552j8, -1.0f);
        C2614m.C2616b m16514v = this.f19340G.m16514v();
        if (m25718d >= 0.0f) {
            m16514v.m16506E(m25718d);
        }
        if (m25718d2 >= 0.0f) {
            m16514v.m16502I(m25718d2);
        }
        if (m25718d3 >= 0.0f) {
            m16514v.m16475z(m25718d3);
        }
        if (m25718d4 >= 0.0f) {
            m16514v.m16479v(m25718d4);
        }
        this.f19340G = m16514v.m16488m();
        ColorStateList m16645b = C2587c.m16645b(context2, m9303i, C2559l.f11508f8);
        if (m16645b != null) {
            int defaultColor = m16645b.getDefaultColor();
            this.f19331A0 = defaultColor;
            this.f19354O = defaultColor;
            if (m16645b.isStateful()) {
                this.f19333B0 = m16645b.getColorForState(new int[]{-16842910}, -1);
                i2 = 2;
                this.f19335C0 = m16645b.getColorForState(new int[]{16842908, 16842910}, -1);
                colorForState = m16645b.getColorForState(new int[]{16843623, 16842910}, -1);
            } else {
                i2 = 2;
                this.f19335C0 = this.f19331A0;
                ColorStateList m22741c = C0873a.m22741c(context2, C2550c.f10933m);
                this.f19333B0 = m22741c.getColorForState(new int[]{-16842910}, -1);
                colorForState = m22741c.getColorForState(new int[]{16843623}, -1);
            }
            this.f19337D0 = colorForState;
        } else {
            i2 = 2;
            this.f19354O = 0;
            this.f19331A0 = 0;
            this.f19333B0 = 0;
            this.f19335C0 = 0;
            this.f19337D0 = 0;
        }
        int i10 = C2559l.f11486d8;
        if (m9303i.m25703s(i10)) {
            ColorStateList m25719c = m9303i.m25719c(i10);
            this.f19405v0 = m25719c;
            this.f19403u0 = m25719c;
        }
        int i11 = C2559l.f11585m8;
        ColorStateList m16645b2 = C2587c.m16645b(context2, m9303i, i11);
        this.f19411y0 = m9303i.m25720b(i11, 0);
        this.f19407w0 = C0464b.m24647b(context2, C2550c.f10934n);
        this.f19338E0 = C0464b.m24647b(context2, C2550c.f10935o);
        this.f19409x0 = C0464b.m24647b(context2, C2550c.f10936p);
        if (m16645b2 != null) {
            setBoxStrokeColorStateList(m16645b2);
        }
        int i12 = C2559l.f11596n8;
        if (m9303i.m25703s(i12)) {
            setBoxStrokeErrorColor(C2587c.m16645b(context2, m9303i, i12));
        }
        if (m9303i.m25708n(i9, -1) != -1) {
            setHintTextAppearance(m9303i.m25708n(i9, 0));
        }
        int m25708n = m9303i.m25708n(i7, 0);
        CharSequence m25706p = m9303i.m25706p(C2559l.f11210C8);
        boolean m25721a = m9303i.m25721a(C2559l.f11221D8, false);
        LayoutInflater from = LayoutInflater.from(getContext());
        int i13 = C2555h.f11096m;
        CheckableImageButton checkableImageButton = (CheckableImageButton) from.inflate(i13, (ViewGroup) linearLayout2, false);
        this.f19399s0 = checkableImageButton;
        checkableImageButton.setId(C2553f.f11043a0);
        checkableImageButton.setVisibility(8);
        if (C2587c.m16640g(context2)) {
            C1135h.m21649d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        int i14 = C2559l.f11232E8;
        if (m9303i.m25703s(i14)) {
            setErrorIconDrawable(m9303i.m25715g(i14));
        }
        int i15 = C2559l.f11243F8;
        if (m9303i.m25703s(i15)) {
            setErrorIconTintList(C2587c.m16645b(context2, m9303i, i15));
        }
        int i16 = C2559l.f11253G8;
        if (m9303i.m25703s(i16)) {
            setErrorIconTintMode(C4889s.m9286i(m9303i.m25711k(i16, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(C2557j.f11120f));
        C1150w.m21507y0(checkableImageButton, i2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int m25708n2 = m9303i.m25708n(i8, 0);
        boolean m25721a2 = m9303i.m25721a(C2559l.f11303L8, false);
        CharSequence m25706p2 = m9303i.m25706p(C2559l.f11293K8);
        int m25708n3 = m9303i.m25708n(C2559l.f11433Y8, 0);
        CharSequence m25706p3 = m9303i.m25706p(C2559l.f11423X8);
        int m25708n4 = m9303i.m25708n(C2559l.f11465b9, 0);
        CharSequence m25706p4 = m9303i.m25706p(C2559l.f11454a9);
        int m25708n5 = m9303i.m25708n(C2559l.f11553j9, 0);
        CharSequence m25706p5 = m9303i.m25706p(C2559l.f11542i9);
        boolean m25721a3 = m9303i.m25721a(C2559l.f11629q8, false);
        setCounterMaxLength(m9303i.m25711k(C2559l.f11640r8, -1));
        this.f19388n = m9303i.m25708n(i5, 0);
        this.f19386m = m9303i.m25708n(i6, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C2555h.f11097n, (ViewGroup) this.f19366c, false);
        this.f19359T = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (C2587c.m16640g(context2)) {
            C1135h.m21650c((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        m8757x84472a8(null);
        int i17 = C2559l.f11509f9;
        if (m9303i.m25703s(i17)) {
            setStartIconDrawable(m9303i.m25715g(i17));
            int i18 = C2559l.f11498e9;
            if (m9303i.m25703s(i18)) {
                setStartIconContentDescription(m9303i.m25706p(i18));
            }
            setStartIconCheckable(m9303i.m25721a(C2559l.f11487d9, true));
        }
        int i19 = C2559l.f11520g9;
        if (m9303i.m25703s(i19)) {
            setStartIconTintList(C2587c.m16645b(context2, m9303i, i19));
        }
        int i20 = C2559l.f11531h9;
        if (m9303i.m25703s(i20)) {
            setStartIconTintMode(C4889s.m9286i(m9303i.m25711k(i20, -1), null));
        }
        setBoxBackgroundMode(m9303i.m25711k(C2559l.f11519g8, 0));
        this.f19377h0 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(i13, (ViewGroup) this.f19370e, false);
        this.f19370e.addView(this.f19377h0);
        this.f19377h0.setVisibility(8);
        if (C2587c.m16640g(context2)) {
            i3 = 0;
            C1135h.m21649d((ViewGroup.MarginLayoutParams) this.f19377h0.getLayoutParams(), 0);
        } else {
            i3 = 0;
        }
        this.f19375g0.append(-1, new C5010b(this));
        this.f19375g0.append(i3, new C5028g(this));
        this.f19375g0.append(1, new C5029h(this));
        this.f19375g0.append(2, new C4999a(this));
        this.f19375g0.append(3, new C5012d(this));
        int i21 = C2559l.f11728z8;
        if (m9303i.m25703s(i21)) {
            setEndIconMode(m9303i.m25711k(i21, 0));
            int i22 = C2559l.f11717y8;
            if (m9303i.m25703s(i22)) {
                setEndIconDrawable(m9303i.m25715g(i22));
            }
            int i23 = C2559l.f11706x8;
            if (m9303i.m25703s(i23)) {
                setEndIconContentDescription(m9303i.m25706p(i23));
            }
            setEndIconCheckable(m9303i.m25721a(C2559l.f11695w8, true));
        } else {
            int i24 = C2559l.f11393U8;
            if (m9303i.m25703s(i24)) {
                setEndIconMode(m9303i.m25721a(i24, false) ? 1 : 0);
                setEndIconDrawable(m9303i.m25715g(C2559l.f11383T8));
                setEndIconContentDescription(m9303i.m25706p(C2559l.f11373S8));
                int i25 = C2559l.f11403V8;
                if (m9303i.m25703s(i25)) {
                    setEndIconTintList(C2587c.m16645b(context2, m9303i, i25));
                }
                int i26 = C2559l.f11413W8;
                if (m9303i.m25703s(i26)) {
                    setEndIconTintMode(C4889s.m9286i(m9303i.m25711k(i26, -1), null));
                }
            }
        }
        if (!m9303i.m25703s(C2559l.f11393U8)) {
            int i27 = C2559l.f11188A8;
            if (m9303i.m25703s(i27)) {
                setEndIconTintList(C2587c.m16645b(context2, m9303i, i27));
            }
            int i28 = C2559l.f11199B8;
            if (m9303i.m25703s(i28)) {
                setEndIconTintMode(C4889s.m9286i(m9303i.m25711k(i28, -1), null));
            }
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.f19406w = appCompatTextView;
        appCompatTextView.setId(C2553f.f11053f0);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        C1150w.m21525p0(appCompatTextView, 1);
        this.f19366c.addView(this.f19359T);
        this.f19366c.addView(appCompatTextView);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context2);
        this.f19410y = appCompatTextView2;
        appCompatTextView2.setId(C2553f.f11055g0);
        appCompatTextView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        C1150w.m21525p0(appCompatTextView2, 1);
        this.f19368d.addView(appCompatTextView2);
        this.f19368d.addView(this.f19399s0);
        this.f19368d.addView(this.f19370e);
        setHelperTextEnabled(m25721a2);
        setHelperText(m25706p2);
        setHelperTextTextAppearance(m25708n2);
        setErrorEnabled(m25721a);
        setErrorTextAppearance(m25708n);
        setErrorContentDescription(m25706p);
        setCounterTextAppearance(this.f19388n);
        m8766xb31f61ed(this.f19386m);
        setPlaceholderText(m25706p3);
        setPlaceholderTextAppearance(m25708n3);
        setPrefixText(m25706p4);
        setPrefixTextAppearance(m25708n4);
        setSuffixText(m25706p5);
        setSuffixTextAppearance(m25708n5);
        int i29 = C2559l.f11273I8;
        if (m9303i.m25703s(i29)) {
            setErrorTextColor(m9303i.m25719c(i29));
        }
        int i30 = C2559l.f11323N8;
        if (m9303i.m25703s(i30)) {
            setHelperTextColor(m9303i.m25719c(i30));
        }
        int i31 = C2559l.f11363R8;
        if (m9303i.m25703s(i31)) {
            setHintTextColor(m9303i.m25719c(i31));
        }
        int i32 = C2559l.f11684v8;
        if (m9303i.m25703s(i32)) {
            setCounterTextColor(m9303i.m25719c(i32));
        }
        int i33 = C2559l.f11662t8;
        if (m9303i.m25703s(i33)) {
            setCounterOverflowTextColor(m9303i.m25719c(i33));
        }
        int i34 = C2559l.f11443Z8;
        if (m9303i.m25703s(i34)) {
            setPlaceholderTextColor(m9303i.m25719c(i34));
        }
        int i35 = C2559l.f11476c9;
        if (m9303i.m25703s(i35)) {
            setPrefixTextColor(m9303i.m25719c(i35));
        }
        int i36 = C2559l.f11564k9;
        if (m9303i.m25703s(i36)) {
            setSuffixTextColor(m9303i.m25719c(i36));
        }
        setCounterEnabled(m25721a3);
        setEnabled(m9303i.m25721a(C2559l.f11475c8, true));
        m9303i.m25699w();
        C1150w.m21507y0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            C1150w.m21505z0(this, 1);
        }
    }

    /* renamed from: A */
    private boolean m8840A() {
        return this.f19412z && !TextUtils.isEmpty(this.f19330A) && (this.f19334C instanceof C5011c);
    }

    /* renamed from: A0 */
    private void m8839A0() {
        this.f19406w.setVisibility((this.f19404v == null || m8822N()) ? 8 : 0);
        m8772q0();
    }

    /* renamed from: B */
    private void m8838B() {
        Iterator<AbstractC4995f> it = this.f19371e0.iterator();
        while (it.hasNext()) {
            it.next().mo8640a(this);
        }
    }

    /* renamed from: B0 */
    private void m8837B0(boolean z, boolean z2) {
        int defaultColor = this.f19413z0.getDefaultColor();
        int colorForState = this.f19413z0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.f19413z0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z) {
            this.f19353N = colorForState2;
        } else if (z2) {
            this.f19353N = colorForState;
        } else {
            this.f19353N = defaultColor;
        }
    }

    /* renamed from: C */
    private void m8836C(int i) {
        Iterator<AbstractC4996g> it = this.f19379i0.iterator();
        while (it.hasNext()) {
            it.next().mo8639a(this, i);
        }
    }

    /* renamed from: C0 */
    private void m8835C0() {
        if (this.f19372f == null) {
            return;
        }
        C1150w.m21596C0(this.f19410y, getContext().getResources().getDimensionPixelSize(C2551d.f10942F), this.f19372f.getPaddingTop(), (m8825K() || m8824L()) ? 0 : C1150w.m21591F(this.f19372f), this.f19372f.getPaddingBottom());
    }

    /* renamed from: D */
    private void m8834D(Canvas canvas) {
        C2606h c2606h = this.f19336D;
        if (c2606h != null) {
            Rect bounds = c2606h.getBounds();
            bounds.top = bounds.bottom - this.f19348K;
            this.f19336D.draw(canvas);
        }
    }

    /* renamed from: D0 */
    private void m8833D0() {
        int visibility = this.f19410y.getVisibility();
        int i = 0;
        boolean z = this.f19408x != null && !m8822N();
        TextView textView = this.f19410y;
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
        if (visibility != this.f19410y.getVisibility()) {
            getEndIconDelegate().mo8688c(z);
        }
        m8772q0();
    }

    /* renamed from: E */
    private void m8832E(Canvas canvas) {
        if (this.f19412z) {
            this.f19341G0.m9423j(canvas);
        }
    }

    /* renamed from: F */
    private void m8830F(boolean z) {
        ValueAnimator valueAnimator = this.f19347J0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f19347J0.cancel();
        }
        if (!z || !this.f19345I0) {
            this.f19341G0.m9434d0(0.0f);
        } else {
            m8789i(0.0f);
        }
        if (m8840A() && ((C5011c) this.f19334C).m8729q0()) {
            m8745y();
        }
        this.f19339F0 = true;
        m8826J();
        m8839A0();
        m8833D0();
    }

    /* renamed from: G */
    private int m8829G(int i, boolean z) {
        int compoundPaddingLeft = i + this.f19372f.getCompoundPaddingLeft();
        return (this.f19404v == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.f19406w.getMeasuredWidth()) + this.f19406w.getPaddingLeft();
    }

    /* renamed from: H */
    private int m8828H(int i, boolean z) {
        int compoundPaddingRight = i - this.f19372f.getCompoundPaddingRight();
        return (this.f19404v == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.f19406w.getMeasuredWidth() - this.f19406w.getPaddingRight());
    }

    /* renamed from: I */
    private boolean m8827I() {
        return this.f19373f0 != 0;
    }

    /* renamed from: J */
    private void m8826J() {
        TextView textView = this.f19394q;
        if (textView == null || !this.f19392p) {
            return;
        }
        textView.setText((CharSequence) null);
        this.f19394q.setVisibility(4);
    }

    /* renamed from: L */
    private boolean m8824L() {
        return this.f19399s0.getVisibility() == 0;
    }

    /* renamed from: P */
    private boolean m8820P() {
        return this.f19344I == 1 && (Build.VERSION.SDK_INT < 16 || this.f19372f.getMinLines() <= 1);
    }

    /* renamed from: R */
    private int[] m8818R(CheckableImageButton checkableImageButton) {
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        return copyOf;
    }

    /* renamed from: S */
    private void m8817S() {
        m8775p();
        m8808a0();
        m8831E0();
        m8784k0();
        m8791h();
        if (this.f19344I != 0) {
            m8754t0();
        }
    }

    /* renamed from: T */
    private void m8816T() {
        if (!m8840A()) {
            return;
        }
        RectF rectF = this.f19357R;
        this.f19341G0.m9417m(rectF, this.f19372f.getWidth(), this.f19372f.getGravity());
        m8783l(rectF);
        rectF.offset(-getPaddingLeft(), -getPaddingTop());
        ((C5011c) this.f19334C).m8723w0(rectF);
    }

    /* renamed from: U */
    private static void m8815U(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m8815U((ViewGroup) childAt, z);
            }
        }
    }

    /* renamed from: X */
    private void m8812X(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(m8818R(checkableImageButton), colorStateList.getDefaultColor());
        Drawable mutate = C0485a.m24537r(drawable).mutate();
        C0485a.m24540o(mutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    /* renamed from: Z */
    private void m8810Z() {
        TextView textView = this.f19394q;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: a0 */
    private void m8808a0() {
        if (m8790h0()) {
            C1150w.m21521r0(this.f19372f, this.f19334C);
        }
    }

    /* renamed from: b0 */
    private static void m8806b0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean m21575N = C1150w.m21575N(checkableImageButton);
        boolean z = false;
        int i = 1;
        boolean z2 = onLongClickListener != null;
        if (m21575N || z2) {
            z = true;
        }
        checkableImageButton.setFocusable(z);
        checkableImageButton.setClickable(m21575N);
        checkableImageButton.setPressable(m21575N);
        checkableImageButton.setLongClickable(z2);
        if (!z) {
            i = 2;
        }
        C1150w.m21507y0(checkableImageButton, i);
    }

    /* renamed from: c0 */
    private static void m8804c0(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        m8806b0(checkableImageButton, onLongClickListener);
    }

    /* renamed from: d0 */
    private static void m8802d0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m8806b0(checkableImageButton, onLongClickListener);
    }

    /* renamed from: f0 */
    private boolean m8798f0() {
        return (this.f19399s0.getVisibility() == 0 || ((m8827I() && m8825K()) || this.f19408x != null)) && this.f19368d.getMeasuredWidth() > 0;
    }

    /* renamed from: g */
    private void m8797g() {
        TextView textView = this.f19394q;
        if (textView != null) {
            this.f19364b.addView(textView);
            this.f19394q.setVisibility(0);
        }
    }

    /* renamed from: g0 */
    private boolean m8796g0() {
        return !(getStartIconDrawable() == null && this.f19404v == null) && this.f19366c.getMeasuredWidth() > 0;
    }

    private AbstractC5025e getEndIconDelegate() {
        AbstractC5025e abstractC5025e = this.f19375g0.get(this.f19373f0);
        return abstractC5025e != null ? abstractC5025e : this.f19375g0.get(0);
    }

    /* renamed from: getEndIconToUpdateDummyDrawable */
    private CheckableImageButton m8795x9f45a384() {
        if (this.f19399s0.getVisibility() == 0) {
            return this.f19399s0;
        }
        if (m8827I() && m8825K()) {
            return this.f19377h0;
        }
        return null;
    }

    /* renamed from: h */
    private void m8791h() {
        EditText editText;
        int m21589G;
        int dimensionPixelSize;
        int m21591F;
        Resources resources;
        int i;
        if (this.f19372f == null || this.f19344I != 1) {
            return;
        }
        if (C2587c.m16639h(getContext())) {
            editText = this.f19372f;
            m21589G = C1150w.m21589G(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(C2551d.f11007z);
            m21591F = C1150w.m21591F(this.f19372f);
            resources = getResources();
            i = C2551d.f11006y;
        } else if (!C2587c.m16640g(getContext())) {
            return;
        } else {
            editText = this.f19372f;
            m21589G = C1150w.m21589G(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(C2551d.f11005x);
            m21591F = C1150w.m21591F(this.f19372f);
            resources = getResources();
            i = C2551d.f11004w;
        }
        C1150w.m21596C0(editText, m21589G, dimensionPixelSize, m21591F, resources.getDimensionPixelSize(i));
    }

    /* renamed from: h0 */
    private boolean m8790h0() {
        EditText editText = this.f19372f;
        return (editText == null || this.f19334C == null || editText.getBackground() != null || this.f19344I == 0) ? false : true;
    }

    /* renamed from: i0 */
    private void m8788i0() {
        TextView textView = this.f19394q;
        if (textView == null || !this.f19392p) {
            return;
        }
        textView.setText(this.f19390o);
        this.f19394q.setVisibility(0);
        this.f19394q.bringToFront();
    }

    /* renamed from: j */
    private void m8787j() {
        C2606h c2606h = this.f19334C;
        if (c2606h == null) {
            return;
        }
        c2606h.setShapeAppearanceModel(this.f19340G);
        if (m8749w()) {
            this.f19334C.m16567j0(this.f19348K, this.f19353N);
        }
        int m8773q = m8773q();
        this.f19354O = m8773q;
        this.f19334C.m16585a0(ColorStateList.valueOf(m8773q));
        if (this.f19373f0 == 3) {
            this.f19372f.getBackground().invalidateSelf();
        }
        m8785k();
        invalidate();
    }

    /* renamed from: j0 */
    private void m8786j0(boolean z) {
        if (!z || getEndIconDrawable() == null) {
            m8781m();
            return;
        }
        Drawable mutate = C0485a.m24537r(getEndIconDrawable()).mutate();
        C0485a.m24541n(mutate, this.f19376h.m8657o());
        this.f19377h0.setImageDrawable(mutate);
    }

    /* renamed from: k */
    private void m8785k() {
        if (this.f19336D == null) {
            return;
        }
        if (m8747x()) {
            this.f19336D.m16585a0(ColorStateList.valueOf(this.f19353N));
        }
        invalidate();
    }

    /* renamed from: k0 */
    private void m8784k0() {
        Resources resources;
        int i;
        if (this.f19344I == 1) {
            if (C2587c.m16639h(getContext())) {
                resources = getResources();
                i = C2551d.f10938B;
            } else if (!C2587c.m16640g(getContext())) {
                return;
            } else {
                resources = getResources();
                i = C2551d.f10937A;
            }
            this.f19346J = resources.getDimensionPixelSize(i);
        }
    }

    /* renamed from: l */
    private void m8783l(RectF rectF) {
        float f = rectF.left;
        int i = this.f19342H;
        rectF.left = f - i;
        rectF.top -= i;
        rectF.right += i;
        rectF.bottom += i;
    }

    /* renamed from: l0 */
    private void m8782l0(Rect rect) {
        C2606h c2606h = this.f19336D;
        if (c2606h != null) {
            int i = rect.bottom;
            c2606h.setBounds(rect.left, i - this.f19352M, rect.right, i);
        }
    }

    /* renamed from: m */
    private void m8781m() {
        m8779n(this.f19377h0, this.f19383k0, this.f19381j0, this.f19387m0, this.f19385l0);
    }

    /* renamed from: m0 */
    private void m8780m0() {
        if (this.f19384l != null) {
            EditText editText = this.f19372f;
            m8778n0(editText == null ? 0 : editText.getText().length());
        }
    }

    /* renamed from: n */
    private void m8779n(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = C0485a.m24537r(drawable).mutate();
            if (z) {
                C0485a.m24540o(drawable, colorStateList);
            }
            if (z2) {
                C0485a.m24539p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* renamed from: o */
    private void m8777o() {
        m8779n(this.f19359T, this.f19361V, this.f19360U, this.f19363a0, this.f19362W);
    }

    /* renamed from: o0 */
    private static void m8776o0(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? C2557j.f11117c : C2557j.f11116b, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    /* renamed from: p */
    private void m8775p() {
        int i = this.f19344I;
        if (i == 0) {
            this.f19334C = null;
        } else if (i == 1) {
            this.f19334C = new C2606h(this.f19340G);
            this.f19336D = new C2606h();
            return;
        } else if (i != 2) {
            throw new IllegalArgumentException(this.f19344I + " is illegal; only @BoxBackgroundMode constants are supported.");
        } else {
            this.f19334C = (!this.f19412z || (this.f19334C instanceof C5011c)) ? new C2606h(this.f19340G) : new C5011c(this.f19340G);
        }
        this.f19336D = null;
    }

    /* renamed from: p0 */
    private void m8774p0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f19384l;
        if (textView != null) {
            m8800e0(textView, this.f19382k ? this.f19386m : this.f19388n);
            if (!this.f19382k && (colorStateList2 = this.f19400t) != null) {
                this.f19384l.setTextColor(colorStateList2);
            }
            if (!this.f19382k || (colorStateList = this.f19402u) == null) {
                return;
            }
            this.f19384l.setTextColor(colorStateList);
        }
    }

    /* renamed from: q */
    private int m8773q() {
        return this.f19344I == 1 ? C2577a.m16673f(C2577a.m16674e(this, C2549b.f10913s, 0), this.f19354O) : this.f19354O;
    }

    /* renamed from: q0 */
    private boolean m8772q0() {
        boolean z;
        if (this.f19372f == null) {
            return false;
        }
        boolean z2 = true;
        if (m8796g0()) {
            int measuredWidth = this.f19366c.getMeasuredWidth() - this.f19372f.getPaddingLeft();
            if (this.f19365b0 == null || this.f19367c0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f19365b0 = colorDrawable;
                this.f19367c0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] m24438a = C0507i.m24438a(this.f19372f);
            Drawable drawable = m24438a[0];
            Drawable drawable2 = this.f19365b0;
            if (drawable != drawable2) {
                C0507i.m24427l(this.f19372f, drawable2, m24438a[1], m24438a[2], m24438a[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.f19365b0 != null) {
                Drawable[] m24438a2 = C0507i.m24438a(this.f19372f);
                C0507i.m24427l(this.f19372f, null, m24438a2[1], m24438a2[2], m24438a2[3]);
                this.f19365b0 = null;
                z = true;
            }
            z = false;
        }
        if (m8798f0()) {
            int measuredWidth2 = this.f19410y.getMeasuredWidth() - this.f19372f.getPaddingRight();
            CheckableImageButton m8795x9f45a384 = m8795x9f45a384();
            if (m8795x9f45a384 != null) {
                measuredWidth2 = measuredWidth2 + m8795x9f45a384.getMeasuredWidth() + C1135h.m21651b((ViewGroup.MarginLayoutParams) m8795x9f45a384.getLayoutParams());
            }
            Drawable[] m24438a3 = C0507i.m24438a(this.f19372f);
            Drawable drawable3 = this.f19389n0;
            if (drawable3 == null || this.f19391o0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f19389n0 = colorDrawable2;
                    this.f19391o0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = m24438a3[2];
                Drawable drawable5 = this.f19389n0;
                if (drawable4 != drawable5) {
                    this.f19393p0 = m24438a3[2];
                    C0507i.m24427l(this.f19372f, m24438a3[0], m24438a3[1], drawable5, m24438a3[3]);
                } else {
                    z2 = z;
                }
            } else {
                this.f19391o0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                C0507i.m24427l(this.f19372f, m24438a3[0], m24438a3[1], this.f19389n0, m24438a3[3]);
            }
        } else if (this.f19389n0 == null) {
            return z;
        } else {
            Drawable[] m24438a4 = C0507i.m24438a(this.f19372f);
            if (m24438a4[2] == this.f19389n0) {
                C0507i.m24427l(this.f19372f, m24438a4[0], m24438a4[1], this.f19393p0, m24438a4[3]);
            } else {
                z2 = z;
            }
            this.f19389n0 = null;
        }
        return z2;
    }

    /* renamed from: r */
    private Rect m8771r(Rect rect) {
        int i;
        int i2;
        if (this.f19372f != null) {
            Rect rect2 = this.f19356Q;
            boolean z = C1150w.m21599B(this) == 1;
            rect2.bottom = rect.bottom;
            int i3 = this.f19344I;
            if (i3 == 1) {
                rect2.left = m8829G(rect.left, z);
                i = rect.top + this.f19346J;
            } else if (i3 == 2) {
                rect2.left = rect.left + this.f19372f.getPaddingLeft();
                rect2.top = rect.top - m8751v();
                i2 = rect.right - this.f19372f.getPaddingRight();
                rect2.right = i2;
                return rect2;
            } else {
                rect2.left = m8829G(rect.left, z);
                i = getPaddingTop();
            }
            rect2.top = i;
            i2 = m8828H(rect.right, z);
            rect2.right = i2;
            return rect2;
        }
        throw new IllegalStateException();
    }

    /* renamed from: s */
    private int m8769s(Rect rect, Rect rect2, float f) {
        return m8820P() ? (int) (rect2.top + f) : rect.bottom - this.f19372f.getCompoundPaddingBottom();
    }

    /* renamed from: s0 */
    private boolean m8768s0() {
        int max;
        if (this.f19372f != null && this.f19372f.getMeasuredHeight() < (max = Math.max(this.f19368d.getMeasuredHeight(), this.f19366c.getMeasuredHeight()))) {
            this.f19372f.setMinimumHeight(max);
            return true;
        }
        return false;
    }

    private void setEditText(EditText editText) {
        if (this.f19372f == null) {
            if (this.f19373f0 != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f19372f = editText;
            m8817S();
            m8756x6c63f358(new C4994e(this));
            this.f19341G0.m9420k0(this.f19372f.getTypeface());
            this.f19341G0.m9440a0(this.f19372f.getTextSize());
            int gravity = this.f19372f.getGravity();
            this.f19341G0.m9450R((gravity & (-113)) | 48);
            this.f19341G0.m9442Z(gravity);
            this.f19372f.addTextChangedListener(new C4990a());
            if (this.f19403u0 == null) {
                this.f19403u0 = this.f19372f.getHintTextColors();
            }
            if (this.f19412z) {
                if (TextUtils.isEmpty(this.f19330A)) {
                    CharSequence hint = this.f19372f.getHint();
                    this.f19374g = hint;
                    setHint(hint);
                    this.f19372f.setHint((CharSequence) null);
                }
                this.f19332B = true;
            }
            if (this.f19384l != null) {
                m8778n0(this.f19372f.getText().length());
            }
            m8770r0();
            this.f19376h.m8667e();
            this.f19366c.bringToFront();
            this.f19368d.bringToFront();
            this.f19370e.bringToFront();
            this.f19399s0.bringToFront();
            m8838B();
            m8742z0();
            m8835C0();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            m8750v0(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setErrorIconVisible(boolean z) {
        int i = 0;
        this.f19399s0.setVisibility(z ? 0 : 8);
        FrameLayout frameLayout = this.f19370e;
        if (z) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        m8835C0();
        if (!m8827I()) {
            m8772q0();
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f19330A)) {
            this.f19330A = charSequence;
            this.f19341G0.m9424i0(charSequence);
            if (this.f19339F0) {
                return;
            }
            m8816T();
        }
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.f19392p == z) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f19394q = appCompatTextView;
            appCompatTextView.setId(C2553f.f11051e0);
            C1150w.m21525p0(this.f19394q, 1);
            setPlaceholderTextAppearance(this.f19398s);
            setPlaceholderTextColor(this.f19396r);
            m8797g();
        } else {
            m8810Z();
            this.f19394q = null;
        }
        this.f19392p = z;
    }

    /* renamed from: t */
    private int m8755t(Rect rect, float f) {
        return m8820P() ? (int) (rect.centerY() - (f / 2.0f)) : rect.top + this.f19372f.getCompoundPaddingTop();
    }

    /* renamed from: t0 */
    private void m8754t0() {
        if (this.f19344I != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f19364b.getLayoutParams();
            int m8751v = m8751v();
            if (m8751v == layoutParams.topMargin) {
                return;
            }
            layoutParams.topMargin = m8751v;
            this.f19364b.requestLayout();
        }
    }

    /* renamed from: u */
    private Rect m8753u(Rect rect) {
        if (this.f19372f != null) {
            Rect rect2 = this.f19356Q;
            float m9406x = this.f19341G0.m9406x();
            rect2.left = rect.left + this.f19372f.getCompoundPaddingLeft();
            rect2.top = m8755t(rect, m9406x);
            rect2.right = rect.right - this.f19372f.getCompoundPaddingRight();
            rect2.bottom = m8769s(rect, rect2, m9406x);
            return rect2;
        }
        throw new IllegalStateException();
    }

    /* renamed from: v */
    private int m8751v() {
        float m9414p;
        if (!this.f19412z) {
            return 0;
        }
        int i = this.f19344I;
        if (i == 0 || i == 1) {
            m9414p = this.f19341G0.m9414p();
        } else if (i != 2) {
            return 0;
        } else {
            m9414p = this.f19341G0.m9414p() / 2.0f;
        }
        return (int) m9414p;
    }

    /* renamed from: v0 */
    private void m8750v0(boolean z, boolean z2) {
        ColorStateList colorStateList;
        C4849a c4849a;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f19372f;
        boolean z3 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.f19372f;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean m8661k = this.f19376h.m8661k();
        ColorStateList colorStateList2 = this.f19403u0;
        if (colorStateList2 != null) {
            this.f19341G0.m9451Q(colorStateList2);
            this.f19341G0.m9443Y(this.f19403u0);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f19403u0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f19338E0) : this.f19338E0;
            this.f19341G0.m9451Q(ColorStateList.valueOf(colorForState));
            this.f19341G0.m9443Y(ColorStateList.valueOf(colorForState));
        } else if (m8661k) {
            this.f19341G0.m9451Q(this.f19376h.m8656p());
        } else {
            if (this.f19382k && (textView = this.f19384l) != null) {
                c4849a = this.f19341G0;
                colorStateList = textView.getTextColors();
            } else if (z4 && (colorStateList = this.f19405v0) != null) {
                c4849a = this.f19341G0;
            }
            c4849a.m9451Q(colorStateList);
        }
        if (z3 || !this.f19343H0 || (isEnabled() && z4)) {
            if (!z2 && !this.f19339F0) {
                return;
            }
            m8743z(z);
        } else if (!z2 && this.f19339F0) {
        } else {
            m8830F(z);
        }
    }

    /* renamed from: w */
    private boolean m8749w() {
        return this.f19344I == 2 && m8747x();
    }

    /* renamed from: w0 */
    private void m8748w0() {
        EditText editText;
        if (this.f19394q == null || (editText = this.f19372f) == null) {
            return;
        }
        this.f19394q.setGravity(editText.getGravity());
        this.f19394q.setPadding(this.f19372f.getCompoundPaddingLeft(), this.f19372f.getCompoundPaddingTop(), this.f19372f.getCompoundPaddingRight(), this.f19372f.getCompoundPaddingBottom());
    }

    /* renamed from: x */
    private boolean m8747x() {
        return this.f19348K > -1 && this.f19353N != 0;
    }

    /* renamed from: x0 */
    private void m8746x0() {
        EditText editText = this.f19372f;
        m8744y0(editText == null ? 0 : editText.getText().length());
    }

    /* renamed from: y */
    private void m8745y() {
        if (m8840A()) {
            ((C5011c) this.f19334C).m8726t0();
        }
    }

    /* renamed from: y0 */
    public void m8744y0(int i) {
        if (i != 0 || this.f19339F0) {
            m8826J();
        } else {
            m8788i0();
        }
    }

    /* renamed from: z */
    private void m8743z(boolean z) {
        ValueAnimator valueAnimator = this.f19347J0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f19347J0.cancel();
        }
        if (!z || !this.f19345I0) {
            this.f19341G0.m9434d0(1.0f);
        } else {
            m8789i(1.0f);
        }
        this.f19339F0 = false;
        if (m8840A()) {
            m8816T();
        }
        m8746x0();
        m8839A0();
        m8833D0();
    }

    /* renamed from: z0 */
    private void m8742z0() {
        if (this.f19372f == null) {
            return;
        }
        C1150w.m21596C0(this.f19406w, m8819Q() ? 0 : C1150w.m21589G(this.f19372f), this.f19372f.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(C2551d.f10942F), this.f19372f.getCompoundPaddingBottom());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m8831E0() {
        int i;
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f19334C == null || this.f19344I == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.f19372f) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.f19372f) != null && editText.isHovered());
        if (isEnabled()) {
            if (this.f19376h.m8661k()) {
                if (this.f19413z0 == null) {
                    i = this.f19376h.m8657o();
                }
                m8837B0(z2, z3);
            } else if (!this.f19382k || (textView = this.f19384l) == null) {
                i = z2 ? this.f19411y0 : z3 ? this.f19409x0 : this.f19407w0;
            } else {
                if (this.f19413z0 == null) {
                    i = textView.getCurrentTextColor();
                }
                m8837B0(z2, z3);
            }
            if (getErrorIconDrawable() != null && this.f19376h.m8648x() && this.f19376h.m8661k()) {
                z = true;
            }
            setErrorIconVisible(z);
            m8813W();
            m8811Y();
            m8814V();
            if (getEndIconDelegate().mo8687d()) {
                m8786j0(this.f19376h.m8661k());
            }
            this.f19348K = (z2 || !isEnabled()) ? this.f19350L : this.f19352M;
            if (this.f19344I == 1) {
                this.f19354O = !isEnabled() ? this.f19333B0 : (!z3 || z2) ? z2 ? this.f19335C0 : this.f19331A0 : this.f19337D0;
            }
            m8787j();
        }
        i = this.f19338E0;
        this.f19353N = i;
        if (getErrorIconDrawable() != null) {
            z = true;
        }
        setErrorIconVisible(z);
        m8813W();
        m8811Y();
        m8814V();
        if (getEndIconDelegate().mo8687d()) {
        }
        this.f19348K = (z2 || !isEnabled()) ? this.f19350L : this.f19352M;
        if (this.f19344I == 1) {
        }
        m8787j();
    }

    /* renamed from: K */
    public boolean m8825K() {
        return this.f19370e.getVisibility() == 0 && this.f19377h0.getVisibility() == 0;
    }

    /* renamed from: M */
    public boolean m8823M() {
        return this.f19376h.m8647y();
    }

    /* renamed from: N */
    final boolean m8822N() {
        return this.f19339F0;
    }

    /* renamed from: O */
    public boolean m8821O() {
        return this.f19332B;
    }

    /* renamed from: Q */
    public boolean m8819Q() {
        return this.f19359T.getVisibility() == 0;
    }

    /* renamed from: V */
    public void m8814V() {
        m8812X(this.f19377h0, this.f19381j0);
    }

    /* renamed from: W */
    public void m8813W() {
        m8812X(this.f19399s0, this.f19401t0);
    }

    /* renamed from: Y */
    public void m8811Y() {
        m8812X(this.f19359T, this.f19360U);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f19364b.addView(view, layoutParams2);
        this.f19364b.setLayoutParams(layoutParams);
        m8754t0();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f19372f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f19374g != null) {
            boolean z = this.f19332B;
            this.f19332B = false;
            CharSequence hint = editText.getHint();
            this.f19372f.setHint(this.f19374g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.f19372f.setHint(hint);
                this.f19332B = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.f19364b.getChildCount());
        for (int i2 = 0; i2 < this.f19364b.getChildCount(); i2++) {
            View childAt = this.f19364b.getChildAt(i2);
            ViewStructure newChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(newChild, i);
            if (childAt == this.f19372f) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f19351L0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f19351L0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m8832E(canvas);
        m8834D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f19349K0) {
            return;
        }
        boolean z = true;
        this.f19349K0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C4849a c4849a = this.f19341G0;
        boolean m9426h0 = c4849a != null ? c4849a.m9426h0(drawableState) | false : false;
        if (this.f19372f != null) {
            if (!C1150w.m21565S(this) || !isEnabled()) {
                z = false;
            }
            m8752u0(z);
        }
        m8770r0();
        m8831E0();
        if (m9426h0) {
            invalidate();
        }
        this.f19349K0 = false;
    }

    /* renamed from: e */
    public void m8801e(AbstractC4995f abstractC4995f) {
        this.f19371e0.add(abstractC4995f);
        if (this.f19372f != null) {
            abstractC4995f.mo8640a(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L8;
     */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m8800e0(TextView textView, int i) {
        boolean z = true;
        try {
            C0507i.m24422q(textView, i);
            if (Build.VERSION.SDK_INT >= 23) {
            }
            z = false;
        } catch (Exception unused) {
        }
        if (z) {
            C0507i.m24422q(textView, C2558k.f11154b);
            textView.setTextColor(C0464b.m24647b(getContext(), C2550c.f10922b));
        }
    }

    /* renamed from: f */
    public void m8799f(AbstractC4996g abstractC4996g) {
        this.f19379i0.add(abstractC4996g);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f19372f;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m8751v() : super.getBaseline();
    }

    public C2606h getBoxBackground() {
        int i = this.f19344I;
        if (i == 1 || i == 2) {
            return this.f19334C;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f19354O;
    }

    public int getBoxBackgroundMode() {
        return this.f19344I;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.f19334C.m16552s();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.f19334C.m16551t();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.f19334C.m16602J();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.f19334C.m16603I();
    }

    public int getBoxStrokeColor() {
        return this.f19411y0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f19413z0;
    }

    public int getBoxStrokeWidth() {
        return this.f19350L;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f19352M;
    }

    public int getCounterMaxLength() {
        return this.f19380j;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.f19378i || !this.f19382k || (textView = this.f19384l) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f19400t;
    }

    public ColorStateList getCounterTextColor() {
        return this.f19400t;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f19403u0;
    }

    public EditText getEditText() {
        return this.f19372f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f19377h0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f19377h0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f19373f0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f19377h0;
    }

    public CharSequence getError() {
        if (this.f19376h.m8648x()) {
            return this.f19376h.m8658n();
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f19376h.m8659m();
    }

    public int getErrorCurrentTextColors() {
        return this.f19376h.m8657o();
    }

    public Drawable getErrorIconDrawable() {
        return this.f19399s0.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.f19376h.m8657o();
    }

    public CharSequence getHelperText() {
        if (this.f19376h.m8647y()) {
            return this.f19376h.m8655q();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f19376h.m8654r();
    }

    public CharSequence getHint() {
        if (this.f19412z) {
            return this.f19330A;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f19341G0.m9414p();
    }

    /* renamed from: getHintCurrentCollapsedTextColor */
    final int m8794xe1281a7b() {
        return this.f19341G0.m9410t();
    }

    public ColorStateList getHintTextColor() {
        return this.f19405v0;
    }

    @Deprecated
    /* renamed from: getPasswordVisibilityToggleContentDescription */
    public CharSequence m8793x4c6b8d5a() {
        return this.f19377h0.getContentDescription();
    }

    @Deprecated
    /* renamed from: getPasswordVisibilityToggleDrawable */
    public Drawable m8792x6e5facf5() {
        return this.f19377h0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f19392p) {
            return this.f19390o;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f19398s;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f19396r;
    }

    public CharSequence getPrefixText() {
        return this.f19404v;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f19406w.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f19406w;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f19359T.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f19359T.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f19408x;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f19410y.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f19410y;
    }

    public Typeface getTypeface() {
        return this.f19358S;
    }

    /* renamed from: i */
    void m8789i(float f) {
        if (this.f19341G0.m9404z() == f) {
            return;
        }
        if (this.f19347J0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f19347J0 = valueAnimator;
            valueAnimator.setInterpolator(C2560a.f11731b);
            this.f19347J0.setDuration(167L);
            this.f19347J0.addUpdateListener(new C4993d());
        }
        this.f19347J0.setFloatValues(this.f19341G0.m9404z(), f);
        this.f19347J0.start();
    }

    /* renamed from: n0 */
    void m8778n0(int i) {
        boolean z = this.f19382k;
        int i2 = this.f19380j;
        if (i2 == -1) {
            this.f19384l.setText(String.valueOf(i));
            this.f19384l.setContentDescription(null);
            this.f19382k = false;
        } else {
            this.f19382k = i > i2;
            m8776o0(getContext(), this.f19384l, i, this.f19380j, this.f19382k);
            if (z != this.f19382k) {
                m8774p0();
            }
            this.f19384l.setText(C1058a.m21901c().m21894j(getContext().getString(C2557j.f11118d, Integer.valueOf(i), Integer.valueOf(this.f19380j))));
        }
        if (this.f19372f == null || z == this.f19382k) {
            return;
        }
        m8752u0(false);
        m8831E0();
        m8770r0();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f19372f;
        if (editText != null) {
            Rect rect = this.f19355P;
            C4853c.m9401a(this, editText, rect);
            m8782l0(rect);
            if (!this.f19412z) {
                return;
            }
            this.f19341G0.m9440a0(this.f19372f.getTextSize());
            int gravity = this.f19372f.getGravity();
            this.f19341G0.m9450R((gravity & (-113)) | 48);
            this.f19341G0.m9442Z(gravity);
            this.f19341G0.m9454N(m8771r(rect));
            this.f19341G0.m9446V(m8753u(rect));
            this.f19341G0.m9457K();
            if (!m8840A() || this.f19339F0) {
                return;
            }
            m8816T();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean m8768s0 = m8768s0();
        boolean m8772q0 = m8772q0();
        if (m8768s0 || m8772q0) {
            this.f19372f.post(new RunnableC4992c());
        }
        m8748w0();
        m8742z0();
        m8835C0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4997h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4997h c4997h = (C4997h) parcelable;
        super.onRestoreInstanceState(c4997h.m21450l());
        setError(c4997h.f19419c);
        if (c4997h.f19420d) {
            this.f19377h0.post(new RunnableC4991b());
        }
        setHint(c4997h.f19421e);
        setHelperText(c4997h.f19422f);
        setPlaceholderText(c4997h.f19423g);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C4997h c4997h = new C4997h(super.onSaveInstanceState());
        if (this.f19376h.m8661k()) {
            c4997h.f19419c = getError();
        }
        c4997h.f19420d = m8827I() && this.f19377h0.isChecked();
        c4997h.f19421e = getHint();
        c4997h.f19422f = getHelperText();
        c4997h.f19423g = getPlaceholderText();
        return c4997h;
    }

    /* renamed from: r0 */
    public void m8770r0() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f19372f;
        if (editText == null || this.f19344I != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (C0268r.m25545a(background)) {
            background = background.mutate();
        }
        if (this.f19376h.m8661k()) {
            currentTextColor = this.f19376h.m8657o();
        } else if (!this.f19382k || (textView = this.f19384l) == null) {
            C0485a.m24552c(background);
            this.f19372f.refreshDrawableState();
            return;
        } else {
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(C0240g.m25733e(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f19354O != i) {
            this.f19354O = i;
            this.f19331A0 = i;
            this.f19335C0 = i;
            this.f19337D0 = i;
            m8787j();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(C0464b.m24647b(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f19331A0 = defaultColor;
        this.f19354O = defaultColor;
        this.f19333B0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f19335C0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f19337D0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        m8787j();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.f19344I) {
            return;
        }
        this.f19344I = i;
        if (this.f19372f == null) {
            return;
        }
        m8817S();
    }

    public void setBoxStrokeColor(int i) {
        if (this.f19411y0 != i) {
            this.f19411y0 = i;
            m8831E0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.f19411y0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            m8831E0();
        }
        this.f19407w0 = colorStateList.getDefaultColor();
        this.f19338E0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f19409x0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        defaultColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f19411y0 = defaultColor;
        m8831E0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f19413z0 != colorStateList) {
            this.f19413z0 = colorStateList;
            m8831E0();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f19350L = i;
        m8831E0();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f19352M = i;
        m8831E0();
    }

    /* renamed from: setBoxStrokeWidthFocusedResource */
    public void m8767x2cdc3940(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.f19378i != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f19384l = appCompatTextView;
                appCompatTextView.setId(C2553f.f11045b0);
                Typeface typeface = this.f19358S;
                if (typeface != null) {
                    this.f19384l.setTypeface(typeface);
                }
                this.f19384l.setMaxLines(1);
                this.f19376h.m8668d(this.f19384l, 2);
                C1135h.m21649d((ViewGroup.MarginLayoutParams) this.f19384l.getLayoutParams(), getResources().getDimensionPixelOffset(C2551d.f10998r0));
                m8774p0();
                m8780m0();
            } else {
                this.f19376h.m8646z(this.f19384l, 2);
                this.f19384l = null;
            }
            this.f19378i = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f19380j != i) {
            if (i <= 0) {
                i = -1;
            }
            this.f19380j = i;
            if (!this.f19378i) {
                return;
            }
            m8780m0();
        }
    }

    /* renamed from: setCounterOverflowTextAppearance */
    public void m8766xb31f61ed(int i) {
        if (this.f19386m != i) {
            this.f19386m = i;
            m8774p0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f19402u != colorStateList) {
            this.f19402u = colorStateList;
            m8774p0();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f19388n != i) {
            this.f19388n = i;
            m8774p0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f19400t != colorStateList) {
            this.f19400t = colorStateList;
            m8774p0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f19403u0 = colorStateList;
        this.f19405v0 = colorStateList;
        if (this.f19372f != null) {
            m8752u0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m8815U(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f19377h0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f19377h0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f19377h0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? C0873a.m22740d(getContext(), i) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f19377h0.setImageDrawable(drawable);
        m8814V();
    }

    public void setEndIconMode(int i) {
        int i2 = this.f19373f0;
        this.f19373f0 = i;
        m8836C(i2);
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().mo8689b(this.f19344I)) {
            getEndIconDelegate().mo8645a();
            m8781m();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.f19344I + " is not supported by the end icon mode " + i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        m8804c0(this.f19377h0, onClickListener, this.f19395q0);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f19395q0 = onLongClickListener;
        m8802d0(this.f19377h0, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f19381j0 != colorStateList) {
            this.f19381j0 = colorStateList;
            this.f19383k0 = true;
            m8781m();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f19385l0 != mode) {
            this.f19385l0 = mode;
            this.f19387m0 = true;
            m8781m();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (m8825K() != z) {
            this.f19377h0.setVisibility(z ? 0 : 8);
            m8835C0();
            m8772q0();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f19376h.m8648x()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            setErrorEnabled(true);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.f19376h.m8674M(charSequence);
        } else {
            this.f19376h.m8652t();
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f19376h.m8685B(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.f19376h.m8684C(z);
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? C0873a.m22740d(getContext(), i) : null);
        m8813W();
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f19399s0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f19376h.m8648x());
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        m8804c0(this.f19399s0, onClickListener, this.f19397r0);
    }

    /* renamed from: setErrorIconOnLongClickListener */
    public void m8765x50e6a42(View.OnLongClickListener onLongClickListener) {
        this.f19397r0 = onLongClickListener;
        m8802d0(this.f19399s0, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f19401t0 = colorStateList;
        Drawable drawable = this.f19399s0.getDrawable();
        if (drawable != null) {
            drawable = C0485a.m24537r(drawable).mutate();
            C0485a.m24540o(drawable, colorStateList);
        }
        if (this.f19399s0.getDrawable() != drawable) {
            this.f19399s0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f19399s0.getDrawable();
        if (drawable != null) {
            drawable = C0485a.m24537r(drawable).mutate();
            C0485a.m24539p(drawable, mode);
        }
        if (this.f19399s0.getDrawable() != drawable) {
            this.f19399s0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i) {
        this.f19376h.m8683D(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f19376h.m8682E(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.f19343H0 != z) {
            this.f19343H0 = z;
            m8752u0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (!m8823M()) {
                return;
            }
            setHelperTextEnabled(false);
            return;
        }
        if (!m8823M()) {
            setHelperTextEnabled(true);
        }
        this.f19376h.m8673N(charSequence);
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f19376h.m8679H(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.f19376h.m8680G(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.f19376h.m8681F(i);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f19412z) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f19345I0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f19412z) {
            this.f19412z = z;
            if (!z) {
                this.f19332B = false;
                if (!TextUtils.isEmpty(this.f19330A) && TextUtils.isEmpty(this.f19372f.getHint())) {
                    this.f19372f.setHint(this.f19330A);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f19372f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f19330A)) {
                        setHint(hint);
                    }
                    this.f19372f.setHint((CharSequence) null);
                }
                this.f19332B = true;
            }
            if (this.f19372f == null) {
                return;
            }
            m8754t0();
        }
    }

    public void setHintTextAppearance(int i) {
        this.f19341G0.m9453O(i);
        this.f19405v0 = this.f19341G0.m9416n();
        if (this.f19372f != null) {
            m8752u0(false);
            m8754t0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f19405v0 != colorStateList) {
            if (this.f19403u0 == null) {
                this.f19341G0.m9451Q(colorStateList);
            }
            this.f19405v0 = colorStateList;
            if (this.f19372f == null) {
                return;
            }
            m8752u0(false);
        }
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleContentDescription */
    public void m8764x8bf4ab66(int i) {
        m8763x8bf4ab66(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleContentDescription */
    public void m8763x8bf4ab66(CharSequence charSequence) {
        this.f19377h0.setContentDescription(charSequence);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleDrawable */
    public void m8762x4088aa01(int i) {
        m8761x4088aa01(i != 0 ? C0873a.m22740d(getContext(), i) : null);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleDrawable */
    public void m8761x4088aa01(Drawable drawable) {
        this.f19377h0.setImageDrawable(drawable);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleEnabled */
    public void m8760x9337297e(boolean z) {
        if (z && this.f19373f0 != 1) {
            setEndIconMode(1);
        } else if (z) {
        } else {
            setEndIconMode(0);
        }
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleTintList */
    public void m8759xf87eab9c(ColorStateList colorStateList) {
        this.f19381j0 = colorStateList;
        this.f19383k0 = true;
        m8781m();
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleTintMode */
    public void m8758xf87f34a1(PorterDuff.Mode mode) {
        this.f19385l0 = mode;
        this.f19387m0 = true;
        m8781m();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (!this.f19392p || !TextUtils.isEmpty(charSequence)) {
            if (!this.f19392p) {
                setPlaceholderTextEnabled(true);
            }
            this.f19390o = charSequence;
        } else {
            setPlaceholderTextEnabled(false);
        }
        m8746x0();
    }

    public void setPlaceholderTextAppearance(int i) {
        this.f19398s = i;
        TextView textView = this.f19394q;
        if (textView != null) {
            C0507i.m24422q(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f19396r != colorStateList) {
            this.f19396r = colorStateList;
            TextView textView = this.f19394q;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f19404v = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f19406w.setText(charSequence);
        m8839A0();
    }

    public void setPrefixTextAppearance(int i) {
        C0507i.m24422q(this.f19406w, i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f19406w.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.f19359T.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.f19359T.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? C0873a.m22740d(getContext(), i) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f19359T.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            m8811Y();
            return;
        }
        setStartIconVisible(false);
        setStartIconOnClickListener(null);
        m8757x84472a8(null);
        setStartIconContentDescription((CharSequence) null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        m8804c0(this.f19359T, onClickListener, this.f19369d0);
    }

    /* renamed from: setStartIconOnLongClickListener */
    public void m8757x84472a8(View.OnLongClickListener onLongClickListener) {
        this.f19369d0 = onLongClickListener;
        m8802d0(this.f19359T, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.f19360U != colorStateList) {
            this.f19360U = colorStateList;
            this.f19361V = true;
            m8777o();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f19362W != mode) {
            this.f19362W = mode;
            this.f19363a0 = true;
            m8777o();
        }
    }

    public void setStartIconVisible(boolean z) {
        if (m8819Q() != z) {
            this.f19359T.setVisibility(z ? 0 : 8);
            m8742z0();
            m8772q0();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f19408x = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f19410y.setText(charSequence);
        m8833D0();
    }

    public void setSuffixTextAppearance(int i) {
        C0507i.m24422q(this.f19410y, i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f19410y.setTextColor(colorStateList);
    }

    /* renamed from: setTextInputAccessibilityDelegate */
    public void m8756x6c63f358(C4994e c4994e) {
        EditText editText = this.f19372f;
        if (editText != null) {
            C1150w.m21529n0(editText, c4994e);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f19358S) {
            this.f19358S = typeface;
            this.f19341G0.m9420k0(typeface);
            this.f19376h.m8677J(typeface);
            TextView textView = this.f19384l;
            if (textView == null) {
                return;
            }
            textView.setTypeface(typeface);
        }
    }

    /* renamed from: u0 */
    public void m8752u0(boolean z) {
        m8750v0(z, false);
    }
}
