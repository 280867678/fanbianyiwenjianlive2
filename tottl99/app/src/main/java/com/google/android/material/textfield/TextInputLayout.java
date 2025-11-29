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
import androidx.appcompat.widget.C0229g;
import androidx.appcompat.widget.C0231g0;
import androidx.appcompat.widget.C0257r;
import androidx.core.content.C0453b;
import androidx.core.graphics.drawable.C0474a;
import androidx.core.widget.C0496i;
import com.google.android.material.internal.C4825a;
import com.google.android.material.internal.C4829c;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.theme.p326a.C5011a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p036j.C1040a;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1117h;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p042i.p043a.AbstractC1153a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2532c;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2596m;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: a */
    private static final int f19316a = C2540k.f11163q;

    /* renamed from: A */
    private CharSequence f19317A;

    /* renamed from: A0 */
    private int f19318A0;

    /* renamed from: B */
    private boolean f19319B;

    /* renamed from: B0 */
    private int f19320B0;

    /* renamed from: C */
    private C2588h f19321C;

    /* renamed from: C0 */
    private int f19322C0;

    /* renamed from: D */
    private C2588h f19323D;

    /* renamed from: D0 */
    private int f19324D0;

    /* renamed from: E0 */
    private int f19325E0;

    /* renamed from: F0 */
    private boolean f19326F0;

    /* renamed from: G */
    private C2596m f19327G;

    /* renamed from: G0 */
    final C4825a f19328G0;

    /* renamed from: H */
    private final int f19329H;

    /* renamed from: H0 */
    private boolean f19330H0;

    /* renamed from: I */
    private int f19331I;

    /* renamed from: I0 */
    private boolean f19332I0;

    /* renamed from: J */
    private int f19333J;

    /* renamed from: J0 */
    private ValueAnimator f19334J0;

    /* renamed from: K */
    private int f19335K;

    /* renamed from: K0 */
    private boolean f19336K0;

    /* renamed from: L */
    private int f19337L;

    /* renamed from: L0 */
    private boolean f19338L0;

    /* renamed from: M */
    private int f19339M;

    /* renamed from: N */
    private int f19340N;

    /* renamed from: O */
    private int f19341O;

    /* renamed from: P */
    private final Rect f19342P;

    /* renamed from: Q */
    private final Rect f19343Q;

    /* renamed from: R */
    private final RectF f19344R;

    /* renamed from: S */
    private Typeface f19345S;

    /* renamed from: T */
    private final CheckableImageButton f19346T;

    /* renamed from: U */
    private ColorStateList f19347U;

    /* renamed from: V */
    private boolean f19348V;

    /* renamed from: W */
    private PorterDuff.Mode f19349W;

    /* renamed from: a0 */
    private boolean f19350a0;

    /* renamed from: b */
    private final FrameLayout f19351b;

    /* renamed from: b0 */
    private Drawable f19352b0;

    /* renamed from: c */
    private final LinearLayout f19353c;

    /* renamed from: c0 */
    private int f19354c0;

    /* renamed from: d */
    private final LinearLayout f19355d;

    /* renamed from: d0 */
    private View.OnLongClickListener f19356d0;

    /* renamed from: e */
    private final FrameLayout f19357e;

    /* renamed from: e0 */
    private final LinkedHashSet<AbstractC4971f> f19358e0;

    /* renamed from: f */
    EditText f19359f;

    /* renamed from: f0 */
    private int f19360f0;

    /* renamed from: g */
    private CharSequence f19361g;

    /* renamed from: g0 */
    private final SparseArray<AbstractC5001e> f19362g0;

    /* renamed from: h */
    private final C5002f f19363h;

    /* renamed from: h0 */
    private final CheckableImageButton f19364h0;

    /* renamed from: i */
    boolean f19365i;

    /* renamed from: i0 */
    private final LinkedHashSet<AbstractC4972g> f19366i0;

    /* renamed from: j */
    private int f19367j;

    /* renamed from: j0 */
    private ColorStateList f19368j0;

    /* renamed from: k */
    private boolean f19369k;

    /* renamed from: k0 */
    private boolean f19370k0;

    /* renamed from: l */
    private TextView f19371l;

    /* renamed from: l0 */
    private PorterDuff.Mode f19372l0;

    /* renamed from: m */
    private int f19373m;

    /* renamed from: m0 */
    private boolean f19374m0;

    /* renamed from: n */
    private int f19375n;

    /* renamed from: n0 */
    private Drawable f19376n0;

    /* renamed from: o */
    private CharSequence f19377o;

    /* renamed from: o0 */
    private int f19378o0;

    /* renamed from: p */
    private boolean f19379p;

    /* renamed from: p0 */
    private Drawable f19380p0;

    /* renamed from: q */
    private TextView f19381q;

    /* renamed from: q0 */
    private View.OnLongClickListener f19382q0;

    /* renamed from: r */
    private ColorStateList f19383r;

    /* renamed from: r0 */
    private View.OnLongClickListener f19384r0;

    /* renamed from: s */
    private int f19385s;

    /* renamed from: s0 */
    private final CheckableImageButton f19386s0;

    /* renamed from: t */
    private ColorStateList f19387t;

    /* renamed from: t0 */
    private ColorStateList f19388t0;

    /* renamed from: u */
    private ColorStateList f19389u;

    /* renamed from: u0 */
    private ColorStateList f19390u0;

    /* renamed from: v */
    private CharSequence f19391v;

    /* renamed from: v0 */
    private ColorStateList f19392v0;

    /* renamed from: w */
    private final TextView f19393w;

    /* renamed from: w0 */
    private int f19394w0;

    /* renamed from: x */
    private CharSequence f19395x;

    /* renamed from: x0 */
    private int f19396x0;

    /* renamed from: y */
    private final TextView f19397y;

    /* renamed from: y0 */
    private int f19398y0;

    /* renamed from: z */
    private boolean f19399z;

    /* renamed from: z0 */
    private ColorStateList f19400z0;

    /* renamed from: com.google.android.material.textfield.TextInputLayout$a */
    /* loaded from: classes.dex */
    public class C4966a implements TextWatcher {
        C4966a() {
            TextInputLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.mo18228u0(!textInputLayout.f19338L0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f19365i) {
                textInputLayout2.mo18141n0(editable.length());
            }
            if (TextInputLayout.this.f19379p) {
                TextInputLayout.this.m22310y0(editable.length());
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
    class RunnableC4967b implements Runnable {
        RunnableC4967b() {
            TextInputLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f19364h0.performClick();
            TextInputLayout.this.f19364h0.jumpDrawablesToCurrentState();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$c */
    /* loaded from: classes.dex */
    class RunnableC4968c implements Runnable {
        RunnableC4968c() {
            TextInputLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f19359f.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$d */
    /* loaded from: classes.dex */
    public class C4969d implements ValueAnimator.AnimatorUpdateListener {
        C4969d() {
            TextInputLayout.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f19328G0.mo17495d0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$e */
    /* loaded from: classes.dex */
    public static class C4970e extends C1065a {

        /* renamed from: d */
        private final TextInputLayout f19405d;

        public C4970e(TextInputLayout textInputLayout) {
            this.f19405d = textInputLayout;
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x0083, code lost:
            if (r3 != null) goto L46;
         */
        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            EditText editText = this.f19405d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f19405d.getHint();
            CharSequence error = this.f19405d.getError();
            CharSequence placeholderText = this.f19405d.getPlaceholderText();
            int counterMaxLength = this.f19405d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f19405d.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !this.f19405d.mo18079N();
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String charSequence = z2 ? hint.toString() : "";
            if (z) {
                c1098c.mo5992D0(text);
            } else if (!TextUtils.isEmpty(charSequence)) {
                c1098c.mo5992D0(charSequence);
                if (z3 && placeholderText != null) {
                    placeholderText = charSequence + ", " + ((Object) placeholderText);
                    c1098c.mo5992D0(placeholderText);
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    c1098c.mo6037n0(charSequence);
                } else {
                    if (z) {
                        charSequence = ((Object) text) + ", " + charSequence;
                    }
                    c1098c.mo5992D0(charSequence);
                }
                c1098c.mo5986A0(!z);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c1098c.mo6041p0(counterMaxLength);
            if (z5) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                c1098c.mo6030j0(error);
            }
            if (Build.VERSION.SDK_INT < 17 || editText == null) {
                return;
            }
            editText.setLabelFor(C2535f.f11043d0);
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$f */
    /* loaded from: classes.dex */
    public interface AbstractC4971f {
        /* renamed from: a */
        void mo18235a(TextInputLayout textInputLayout);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$g */
    /* loaded from: classes.dex */
    public interface AbstractC4972g {
        /* renamed from: a */
        void mo18236a(TextInputLayout textInputLayout, int i);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$h */
    /* loaded from: classes.dex */
    public static class C4973h extends AbstractC1153a {
        public static final Parcelable.Creator<C4973h> CREATOR = new C4974a();

        /* renamed from: c */
        CharSequence f19406c;

        /* renamed from: d */
        boolean f19407d;

        /* renamed from: e */
        CharSequence f19408e;

        /* renamed from: f */
        CharSequence f19409f;

        /* renamed from: g */
        CharSequence f19410g;

        /* renamed from: com.google.android.material.textfield.TextInputLayout$h$a */
        /* loaded from: classes.dex */
        static class C4974a implements Parcelable.ClassLoaderCreator<C4973h> {
            C4974a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4973h createFromParcel(Parcel parcel) {
                return new C4973h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4973h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4973h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4973h[] newArray(int i) {
                return new C4973h[i];
            }
        }

        C4973h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f19406c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f19407d = parcel.readInt() != 1 ? false : true;
            this.f19408e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f19409f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f19410g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        C4973h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f19406c) + " hint=" + ((Object) this.f19408e) + " helperText=" + ((Object) this.f19409f) + " placeholderText=" + ((Object) this.f19410g) + "}";
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.f19406c, parcel, i);
            parcel.writeInt(this.f19407d ? 1 : 0);
            TextUtils.writeToParcel(this.f19408e, parcel, i);
            TextUtils.writeToParcel(this.f19409f, parcel, i);
            TextUtils.writeToParcel(this.f19410g, parcel, i);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10885X);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r9), attributeSet, i);
        int i2;
        int i3;
        int colorForState;
        int i4 = f19316a;
        this.f19363h = new C5002f(this);
        this.f19342P = new Rect();
        this.f19343Q = new Rect();
        this.f19344R = new RectF();
        this.f19358e0 = new LinkedHashSet<>();
        this.f19360f0 = 0;
        this.f19362g0 = new SparseArray<>();
        this.f19366i0 = new LinkedHashSet<>();
        C4825a c4825a = new C4825a(this);
        this.f19328G0 = c4825a;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f19351b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f19353c = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f19355d = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f19357e = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = C2542a.f11724a;
        c4825a.mo17501j0(timeInterpolator);
        c4825a.mo17497g0(timeInterpolator);
        c4825a.mo17485R(8388659);
        int[] iArr = C2541l.f11458b8;
        int i5 = C2541l.f11667u8;
        int i6 = C2541l.f11645s8;
        int i7 = C2541l.f11257H8;
        int i8 = C2541l.f11307M8;
        int i9 = C2541l.f11347Q8;
        C0231g0 m21718i = C4859n.m21718i(context2, attributeSet, iArr, i, i4, i5, i6, i7, i8, i9);
        this.f19399z = m21718i.mo1700a(C2541l.f11337P8, true);
        setHint(m21718i.mo1715p(C2541l.f11491e8));
        this.f19332I0 = m21718i.mo1700a(C2541l.f11327O8, true);
        this.f19330H0 = m21718i.mo1700a(C2541l.f11277J8, true);
        this.f19327G = C2596m.m12908e(context2, attributeSet, i, i4).mo9370m();
        this.f19329H = context2.getResources().getDimensionPixelOffset(C2533d.f10986o0);
        this.f19333J = m21718i.mo1704e(C2541l.f11524h8, 0);
        this.f19337L = m21718i.mo1705f(C2541l.f11601o8, context2.getResources().getDimensionPixelSize(C2533d.f10988p0));
        this.f19339M = m21718i.mo1705f(C2541l.f11612p8, context2.getResources().getDimensionPixelSize(C2533d.f10990q0));
        this.f19335K = this.f19337L;
        float mo1703d = m21718i.mo1703d(C2541l.f11568l8, -1.0f);
        float mo1703d2 = m21718i.mo1703d(C2541l.f11557k8, -1.0f);
        float mo1703d3 = m21718i.mo1703d(C2541l.f11535i8, -1.0f);
        float mo1703d4 = m21718i.mo1703d(C2541l.f11546j8, -1.0f);
        C2596m.C2598b mo9356v = this.f19327G.mo9356v();
        if (mo1703d >= 0.0f) {
            mo9356v.mo9364E(mo1703d);
        }
        if (mo1703d2 >= 0.0f) {
            mo9356v.mo9368I(mo1703d2);
        }
        if (mo1703d3 >= 0.0f) {
            mo9356v.mo9382z(mo1703d3);
        }
        if (mo1703d4 >= 0.0f) {
            mo9356v.mo9378v(mo1703d4);
        }
        this.f19327G = mo9356v.mo9370m();
        ColorStateList m12774b = C2569c.m12774b(context2, m21718i, C2541l.f11502f8);
        if (m12774b != null) {
            int defaultColor = m12774b.getDefaultColor();
            this.f19318A0 = defaultColor;
            this.f19341O = defaultColor;
            if (m12774b.isStateful()) {
                this.f19320B0 = m12774b.getColorForState(new int[]{-16842910}, -1);
                i2 = 2;
                this.f19322C0 = m12774b.getColorForState(new int[]{16842908, 16842910}, -1);
                colorForState = m12774b.getColorForState(new int[]{16843623, 16842910}, -1);
            } else {
                i2 = 2;
                this.f19322C0 = this.f19318A0;
                ColorStateList m4859c = C0855a.m4859c(context2, C2532c.f10927m);
                this.f19320B0 = m4859c.getColorForState(new int[]{-16842910}, -1);
                colorForState = m4859c.getColorForState(new int[]{16843623}, -1);
            }
            this.f19324D0 = colorForState;
        } else {
            i2 = 2;
            this.f19341O = 0;
            this.f19318A0 = 0;
            this.f19320B0 = 0;
            this.f19322C0 = 0;
            this.f19324D0 = 0;
        }
        int i10 = C2541l.f11480d8;
        if (m21718i.mo1718s(i10)) {
            ColorStateList mo1702c = m21718i.mo1702c(i10);
            this.f19392v0 = mo1702c;
            this.f19390u0 = mo1702c;
        }
        int i11 = C2541l.f11579m8;
        ColorStateList m12774b2 = C2569c.m12774b(context2, m21718i, i11);
        this.f19398y0 = m21718i.mo1701b(i11, 0);
        this.f19394w0 = C0453b.m2466b(context2, C2532c.f10928n);
        this.f19325E0 = C0453b.m2466b(context2, C2532c.f10929o);
        this.f19396x0 = C0453b.m2466b(context2, C2532c.f10930p);
        if (m12774b2 != null) {
            setBoxStrokeColorStateList(m12774b2);
        }
        int i12 = C2541l.f11590n8;
        if (m21718i.mo1718s(i12)) {
            setBoxStrokeErrorColor(C2569c.m12774b(context2, m21718i, i12));
        }
        if (m21718i.mo1713n(i9, -1) != -1) {
            setHintTextAppearance(m21718i.mo1713n(i9, 0));
        }
        int mo1713n = m21718i.mo1713n(i7, 0);
        CharSequence mo1715p = m21718i.mo1715p(C2541l.f11204C8);
        boolean mo1700a = m21718i.mo1700a(C2541l.f11215D8, false);
        LayoutInflater from = LayoutInflater.from(getContext());
        int i13 = C2537h.f11090m;
        CheckableImageButton checkableImageButton = (CheckableImageButton) from.inflate(i13, (ViewGroup) linearLayout2, false);
        this.f19386s0 = checkableImageButton;
        checkableImageButton.setId(C2535f.f11037a0);
        checkableImageButton.setVisibility(8);
        if (C2569c.m12779g(context2)) {
            C1117h.m6198d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        int i14 = C2541l.f11226E8;
        if (m21718i.mo1718s(i14)) {
            setErrorIconDrawable(m21718i.mo1706g(i14));
        }
        int i15 = C2541l.f11237F8;
        if (m21718i.mo1718s(i15)) {
            setErrorIconTintList(C2569c.m12774b(context2, m21718i, i15));
        }
        int i16 = C2541l.f11247G8;
        if (m21718i.mo1718s(i16)) {
            setErrorIconTintMode(C4865s.m21739i(m21718i.mo1710k(i16, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(C2539j.f11114f));
        C1132w.m6341y0(checkableImageButton, i2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int mo1713n2 = m21718i.mo1713n(i8, 0);
        boolean mo1700a2 = m21718i.mo1700a(C2541l.f11297L8, false);
        CharSequence mo1715p2 = m21718i.mo1715p(C2541l.f11287K8);
        int mo1713n3 = m21718i.mo1713n(C2541l.f11427Y8, 0);
        CharSequence mo1715p3 = m21718i.mo1715p(C2541l.f11417X8);
        int mo1713n4 = m21718i.mo1713n(C2541l.f11459b9, 0);
        CharSequence mo1715p4 = m21718i.mo1715p(C2541l.f11448a9);
        int mo1713n5 = m21718i.mo1713n(C2541l.f11547j9, 0);
        CharSequence mo1715p5 = m21718i.mo1715p(C2541l.f11536i9);
        boolean mo1700a3 = m21718i.mo1700a(C2541l.f11623q8, false);
        setCounterMaxLength(m21718i.mo1710k(C2541l.f11634r8, -1));
        this.f19375n = m21718i.mo1713n(i5, 0);
        this.f19373m = m21718i.mo1713n(i6, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C2537h.f11091n, (ViewGroup) this.f19353c, false);
        this.f19346T = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (C2569c.m12779g(context2)) {
            C1117h.m6197c((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        m32931x84472a8(null);
        int i17 = C2541l.f11503f9;
        if (m21718i.mo1718s(i17)) {
            setStartIconDrawable(m21718i.mo1706g(i17));
            int i18 = C2541l.f11492e9;
            if (m21718i.mo1718s(i18)) {
                setStartIconContentDescription(m21718i.mo1715p(i18));
            }
            setStartIconCheckable(m21718i.mo1700a(C2541l.f11481d9, true));
        }
        int i19 = C2541l.f11514g9;
        if (m21718i.mo1718s(i19)) {
            setStartIconTintList(C2569c.m12774b(context2, m21718i, i19));
        }
        int i20 = C2541l.f11525h9;
        if (m21718i.mo1718s(i20)) {
            setStartIconTintMode(C4865s.m21739i(m21718i.mo1710k(i20, -1), null));
        }
        setBoxBackgroundMode(m21718i.mo1710k(C2541l.f11513g8, 0));
        this.f19364h0 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(i13, (ViewGroup) this.f19357e, false);
        this.f19357e.addView(this.f19364h0);
        this.f19364h0.setVisibility(8);
        if (C2569c.m12779g(context2)) {
            i3 = 0;
            C1117h.m6198d((ViewGroup.MarginLayoutParams) this.f19364h0.getLayoutParams(), 0);
        } else {
            i3 = 0;
        }
        this.f19362g0.append(-1, new C4986b(this));
        this.f19362g0.append(i3, new C5004g(this));
        this.f19362g0.append(1, new C5005h(this));
        this.f19362g0.append(2, new C4975a(this));
        this.f19362g0.append(3, new C4988d(this));
        int i21 = C2541l.f11722z8;
        if (m21718i.mo1718s(i21)) {
            setEndIconMode(m21718i.mo1710k(i21, 0));
            int i22 = C2541l.f11711y8;
            if (m21718i.mo1718s(i22)) {
                setEndIconDrawable(m21718i.mo1706g(i22));
            }
            int i23 = C2541l.f11700x8;
            if (m21718i.mo1718s(i23)) {
                setEndIconContentDescription(m21718i.mo1715p(i23));
            }
            setEndIconCheckable(m21718i.mo1700a(C2541l.f11689w8, true));
        } else {
            int i24 = C2541l.f11387U8;
            if (m21718i.mo1718s(i24)) {
                setEndIconMode(m21718i.mo1700a(i24, false) ? 1 : 0);
                setEndIconDrawable(m21718i.mo1706g(C2541l.f11377T8));
                setEndIconContentDescription(m21718i.mo1715p(C2541l.f11367S8));
                int i25 = C2541l.f11397V8;
                if (m21718i.mo1718s(i25)) {
                    setEndIconTintList(C2569c.m12774b(context2, m21718i, i25));
                }
                int i26 = C2541l.f11407W8;
                if (m21718i.mo1718s(i26)) {
                    setEndIconTintMode(C4865s.m21739i(m21718i.mo1710k(i26, -1), null));
                }
            }
        }
        if (!m21718i.mo1718s(C2541l.f11387U8)) {
            int i27 = C2541l.f11182A8;
            if (m21718i.mo1718s(i27)) {
                setEndIconTintList(C2569c.m12774b(context2, m21718i, i27));
            }
            int i28 = C2541l.f11193B8;
            if (m21718i.mo1718s(i28)) {
                setEndIconTintMode(C4865s.m21739i(m21718i.mo1710k(i28, -1), null));
            }
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.f19393w = appCompatTextView;
        appCompatTextView.setId(C2535f.f11047f0);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        C1132w.m6323p0(appCompatTextView, 1);
        this.f19353c.addView(this.f19346T);
        this.f19353c.addView(appCompatTextView);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context2);
        this.f19397y = appCompatTextView2;
        appCompatTextView2.setId(C2535f.f11049g0);
        appCompatTextView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        C1132w.m6323p0(appCompatTextView2, 1);
        this.f19355d.addView(appCompatTextView2);
        this.f19355d.addView(this.f19386s0);
        this.f19355d.addView(this.f19357e);
        setHelperTextEnabled(mo1700a2);
        setHelperText(mo1715p2);
        setHelperTextTextAppearance(mo1713n2);
        setErrorEnabled(mo1700a);
        setErrorTextAppearance(mo1713n);
        setErrorContentDescription(mo1715p);
        setCounterTextAppearance(this.f19375n);
        m32940xb31f61ed(this.f19373m);
        setPlaceholderText(mo1715p3);
        setPlaceholderTextAppearance(mo1713n3);
        setPrefixText(mo1715p4);
        setPrefixTextAppearance(mo1713n4);
        setSuffixText(mo1715p5);
        setSuffixTextAppearance(mo1713n5);
        int i29 = C2541l.f11267I8;
        if (m21718i.mo1718s(i29)) {
            setErrorTextColor(m21718i.mo1702c(i29));
        }
        int i30 = C2541l.f11317N8;
        if (m21718i.mo1718s(i30)) {
            setHelperTextColor(m21718i.mo1702c(i30));
        }
        int i31 = C2541l.f11357R8;
        if (m21718i.mo1718s(i31)) {
            setHintTextColor(m21718i.mo1702c(i31));
        }
        int i32 = C2541l.f11678v8;
        if (m21718i.mo1718s(i32)) {
            setCounterTextColor(m21718i.mo1702c(i32));
        }
        int i33 = C2541l.f11656t8;
        if (m21718i.mo1718s(i33)) {
            setCounterOverflowTextColor(m21718i.mo1702c(i33));
        }
        int i34 = C2541l.f11437Z8;
        if (m21718i.mo1718s(i34)) {
            setPlaceholderTextColor(m21718i.mo1702c(i34));
        }
        int i35 = C2541l.f11470c9;
        if (m21718i.mo1718s(i35)) {
            setPrefixTextColor(m21718i.mo1702c(i35));
        }
        int i36 = C2541l.f11558k9;
        if (m21718i.mo1718s(i36)) {
            setSuffixTextColor(m21718i.mo1702c(i36));
        }
        setCounterEnabled(mo1700a3);
        setEnabled(m21718i.mo1700a(C2541l.f11469c8, true));
        m21718i.mo1719w();
        C1132w.m6341y0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            C1132w.m6343z0(this, 1);
        }
    }

    /* renamed from: A */
    private boolean m22246A() {
        return this.f19399z && !TextUtils.isEmpty(this.f19317A) && (this.f19321C instanceof C4987c);
    }

    /* renamed from: A0 */
    private void m22247A0() {
        this.f19393w.setVisibility((this.f19391v == null || mo18079N()) ? 8 : 0);
        m22296q0();
    }

    /* renamed from: B */
    private void m22248B() {
        Iterator<AbstractC4971f> it = this.f19358e0.iterator();
        while (it.hasNext()) {
            it.next().mo18235a(this);
        }
    }

    /* renamed from: B0 */
    private void m22249B0(boolean z, boolean z2) {
        int defaultColor = this.f19400z0.getDefaultColor();
        int colorForState = this.f19400z0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.f19400z0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z) {
            this.f19340N = colorForState2;
        } else if (z2) {
            this.f19340N = colorForState;
        } else {
            this.f19340N = defaultColor;
        }
    }

    /* renamed from: C */
    private void m22250C(int i) {
        Iterator<AbstractC4972g> it = this.f19366i0.iterator();
        while (it.hasNext()) {
            it.next().mo18236a(this, i);
        }
    }

    /* renamed from: C0 */
    private void m22251C0() {
        if (this.f19359f == null) {
            return;
        }
        C1132w.m6252C0(this.f19397y, getContext().getResources().getDimensionPixelSize(C2533d.f10936F), this.f19359f.getPaddingTop(), (mo18077K() || m22260L()) ? 0 : C1132w.m6257F(this.f19359f), this.f19359f.getPaddingBottom());
    }

    /* renamed from: D */
    private void m22252D(Canvas canvas) {
        C2588h c2588h = this.f19323D;
        if (c2588h != null) {
            Rect bounds = c2588h.getBounds();
            bounds.top = bounds.bottom - this.f19335K;
            this.f19323D.draw(canvas);
        }
    }

    /* renamed from: D0 */
    private void m22253D0() {
        int visibility = this.f19397y.getVisibility();
        int i = 0;
        boolean z = this.f19395x != null && !mo18079N();
        TextView textView = this.f19397y;
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
        if (visibility != this.f19397y.getVisibility()) {
            getEndIconDelegate().mo18245c(z);
        }
        m22296q0();
    }

    /* renamed from: E */
    private void m22254E(Canvas canvas) {
        if (this.f19399z) {
            this.f19328G0.mo17500j(canvas);
        }
    }

    /* renamed from: F */
    private void m22255F(boolean z) {
        ValueAnimator valueAnimator = this.f19334J0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f19334J0.cancel();
        }
        if (!z || !this.f19332I0) {
            this.f19328G0.mo17495d0(0.0f);
        } else {
            mo18140i(0.0f);
        }
        if (m22246A() && ((C4987c) this.f19321C).mo18256q0()) {
            m22309y();
        }
        this.f19326F0 = true;
        m22259J();
        m22247A0();
        m22253D0();
    }

    /* renamed from: G */
    private int m22256G(int i, boolean z) {
        int compoundPaddingLeft = i + this.f19359f.getCompoundPaddingLeft();
        return (this.f19391v == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.f19393w.getMeasuredWidth()) + this.f19393w.getPaddingLeft();
    }

    /* renamed from: H */
    private int m22257H(int i, boolean z) {
        int compoundPaddingRight = i - this.f19359f.getCompoundPaddingRight();
        return (this.f19391v == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.f19393w.getMeasuredWidth() - this.f19393w.getPaddingRight());
    }

    /* renamed from: I */
    private boolean m22258I() {
        return this.f19360f0 != 0;
    }

    /* renamed from: J */
    private void m22259J() {
        TextView textView = this.f19381q;
        if (textView == null || !this.f19379p) {
            return;
        }
        textView.setText((CharSequence) null);
        this.f19381q.setVisibility(4);
    }

    /* renamed from: L */
    private boolean m22260L() {
        return this.f19386s0.getVisibility() == 0;
    }

    /* renamed from: P */
    private boolean m22261P() {
        return this.f19331I == 1 && (Build.VERSION.SDK_INT < 16 || this.f19359f.getMinLines() <= 1);
    }

    /* renamed from: R */
    private int[] m22262R(CheckableImageButton checkableImageButton) {
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        return copyOf;
    }

    /* renamed from: S */
    private void m22263S() {
        m22293p();
        m22269a0();
        mo18076E0();
        m22285k0();
        m22279h();
        if (this.f19331I != 0) {
            m22301t0();
        }
    }

    /* renamed from: T */
    private void m22264T() {
        if (!m22246A()) {
            return;
        }
        RectF rectF = this.f19344R;
        this.f19328G0.mo17503m(rectF, this.f19359f.getWidth(), this.f19359f.getGravity());
        m22286l(rectF);
        rectF.offset(-getPaddingLeft(), -getPaddingTop());
        ((C4987c) this.f19321C).mo18259w0(rectF);
    }

    /* renamed from: U */
    private static void m22265U(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m22265U((ViewGroup) childAt, z);
            }
        }
    }

    /* renamed from: X */
    private void m22266X(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(m22262R(checkableImageButton), colorStateList.getDefaultColor());
        Drawable mutate = C0474a.m2578r(drawable).mutate();
        C0474a.m2575o(mutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    /* renamed from: Z */
    private void m22267Z() {
        TextView textView = this.f19381q;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: a0 */
    private void m22269a0() {
        if (m22280h0()) {
            C1132w.m6327r0(this.f19359f, this.f19321C);
        }
    }

    /* renamed from: b0 */
    private static void m22271b0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean m6273N = C1132w.m6273N(checkableImageButton);
        boolean z = false;
        int i = 1;
        boolean z2 = onLongClickListener != null;
        if (m6273N || z2) {
            z = true;
        }
        checkableImageButton.setFocusable(z);
        checkableImageButton.setClickable(m6273N);
        checkableImageButton.setPressable(m6273N);
        checkableImageButton.setLongClickable(z2);
        if (!z) {
            i = 2;
        }
        C1132w.m6341y0(checkableImageButton, i);
    }

    /* renamed from: c0 */
    private static void m22273c0(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        m22271b0(checkableImageButton, onLongClickListener);
    }

    /* renamed from: d0 */
    private static void m22275d0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m22271b0(checkableImageButton, onLongClickListener);
    }

    /* renamed from: f0 */
    private boolean m22276f0() {
        return (this.f19386s0.getVisibility() == 0 || ((m22258I() && mo18077K()) || this.f19395x != null)) && this.f19355d.getMeasuredWidth() > 0;
    }

    /* renamed from: g */
    private void m22277g() {
        TextView textView = this.f19381q;
        if (textView != null) {
            this.f19351b.addView(textView);
            this.f19381q.setVisibility(0);
        }
    }

    /* renamed from: g0 */
    private boolean m22278g0() {
        return !(getStartIconDrawable() == null && this.f19391v == null) && this.f19353c.getMeasuredWidth() > 0;
    }

    private AbstractC5001e getEndIconDelegate() {
        AbstractC5001e abstractC5001e = this.f19362g0.get(this.f19360f0);
        return abstractC5001e != null ? abstractC5001e : this.f19362g0.get(0);
    }

    /* renamed from: getEndIconToUpdateDummyDrawable */
    private CheckableImageButton m32945x9f45a384() {
        if (this.f19386s0.getVisibility() == 0) {
            return this.f19386s0;
        }
        if (m22258I() && mo18077K()) {
            return this.f19364h0;
        }
        return null;
    }

    /* renamed from: h */
    private void m22279h() {
        EditText editText;
        int m6259G;
        int dimensionPixelSize;
        int m6257F;
        Resources resources;
        int i;
        if (this.f19359f == null || this.f19331I != 1) {
            return;
        }
        if (C2569c.m12780h(getContext())) {
            editText = this.f19359f;
            m6259G = C1132w.m6259G(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(C2533d.f11001z);
            m6257F = C1132w.m6257F(this.f19359f);
            resources = getResources();
            i = C2533d.f11000y;
        } else if (!C2569c.m12779g(getContext())) {
            return;
        } else {
            editText = this.f19359f;
            m6259G = C1132w.m6259G(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(C2533d.f10999x);
            m6257F = C1132w.m6257F(this.f19359f);
            resources = getResources();
            i = C2533d.f10998w;
        }
        C1132w.m6252C0(editText, m6259G, dimensionPixelSize, m6257F, resources.getDimensionPixelSize(i));
    }

    /* renamed from: h0 */
    private boolean m22280h0() {
        EditText editText = this.f19359f;
        return (editText == null || this.f19321C == null || editText.getBackground() != null || this.f19331I == 0) ? false : true;
    }

    /* renamed from: i0 */
    private void m22281i0() {
        TextView textView = this.f19381q;
        if (textView == null || !this.f19379p) {
            return;
        }
        textView.setText(this.f19377o);
        this.f19381q.setVisibility(0);
        this.f19381q.bringToFront();
    }

    /* renamed from: j */
    private void m22282j() {
        C2588h c2588h = this.f19321C;
        if (c2588h == null) {
            return;
        }
        c2588h.setShapeAppearanceModel(this.f19327G);
        if (m22305w()) {
            this.f19321C.mo9320j0(this.f19335K, this.f19340N);
        }
        int m22295q = m22295q();
        this.f19341O = m22295q;
        this.f19321C.mo9303a0(ColorStateList.valueOf(m22295q));
        if (this.f19360f0 == 3) {
            this.f19359f.getBackground().invalidateSelf();
        }
        m22284k();
        invalidate();
    }

    /* renamed from: j0 */
    private void m22283j0(boolean z) {
        if (!z || getEndIconDrawable() == null) {
            m22288m();
            return;
        }
        Drawable mutate = C0474a.m2578r(getEndIconDrawable()).mutate();
        C0474a.m2574n(mutate, this.f19363h.mo18286o());
        this.f19364h0.setImageDrawable(mutate);
    }

    /* renamed from: k */
    private void m22284k() {
        if (this.f19323D == null) {
            return;
        }
        if (m22307x()) {
            this.f19323D.mo9303a0(ColorStateList.valueOf(this.f19340N));
        }
        invalidate();
    }

    /* renamed from: k0 */
    private void m22285k0() {
        Resources resources;
        int i;
        if (this.f19331I == 1) {
            if (C2569c.m12780h(getContext())) {
                resources = getResources();
                i = C2533d.f10932B;
            } else if (!C2569c.m12779g(getContext())) {
                return;
            } else {
                resources = getResources();
                i = C2533d.f10931A;
            }
            this.f19333J = resources.getDimensionPixelSize(i);
        }
    }

    /* renamed from: l */
    private void m22286l(RectF rectF) {
        float f = rectF.left;
        int i = this.f19329H;
        rectF.left = f - i;
        rectF.top -= i;
        rectF.right += i;
        rectF.bottom += i;
    }

    /* renamed from: l0 */
    private void m22287l0(Rect rect) {
        C2588h c2588h = this.f19323D;
        if (c2588h != null) {
            int i = rect.bottom;
            c2588h.setBounds(rect.left, i - this.f19339M, rect.right, i);
        }
    }

    /* renamed from: m */
    private void m22288m() {
        m22290n(this.f19364h0, this.f19370k0, this.f19368j0, this.f19374m0, this.f19372l0);
    }

    /* renamed from: m0 */
    private void m22289m0() {
        if (this.f19371l != null) {
            EditText editText = this.f19359f;
            mo18141n0(editText == null ? 0 : editText.getText().length());
        }
    }

    /* renamed from: n */
    private void m22290n(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = C0474a.m2578r(drawable).mutate();
            if (z) {
                C0474a.m2575o(drawable, colorStateList);
            }
            if (z2) {
                C0474a.m2576p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* renamed from: o */
    private void m22291o() {
        m22290n(this.f19346T, this.f19348V, this.f19347U, this.f19350a0, this.f19349W);
    }

    /* renamed from: o0 */
    private static void m22292o0(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? C2539j.f11111c : C2539j.f11110b, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    /* renamed from: p */
    private void m22293p() {
        int i = this.f19331I;
        if (i == 0) {
            this.f19321C = null;
        } else if (i == 1) {
            this.f19321C = new C2588h(this.f19327G);
            this.f19323D = new C2588h();
            return;
        } else if (i != 2) {
            throw new IllegalArgumentException(this.f19331I + " is illegal; only @BoxBackgroundMode constants are supported.");
        } else {
            this.f19321C = (!this.f19399z || (this.f19321C instanceof C4987c)) ? new C2588h(this.f19327G) : new C4987c(this.f19327G);
        }
        this.f19323D = null;
    }

    /* renamed from: p0 */
    private void m22294p0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f19371l;
        if (textView != null) {
            mo18091e0(textView, this.f19369k ? this.f19373m : this.f19375n);
            if (!this.f19369k && (colorStateList2 = this.f19387t) != null) {
                this.f19371l.setTextColor(colorStateList2);
            }
            if (!this.f19369k || (colorStateList = this.f19389u) == null) {
                return;
            }
            this.f19371l.setTextColor(colorStateList);
        }
    }

    /* renamed from: q */
    private int m22295q() {
        return this.f19331I == 1 ? C2559a.m12743f(C2559a.m12742e(this, C2531b.f10907s, 0), this.f19341O) : this.f19341O;
    }

    /* renamed from: q0 */
    private boolean m22296q0() {
        boolean z;
        if (this.f19359f == null) {
            return false;
        }
        boolean z2 = true;
        if (m22278g0()) {
            int measuredWidth = this.f19353c.getMeasuredWidth() - this.f19359f.getPaddingLeft();
            if (this.f19352b0 == null || this.f19354c0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f19352b0 = colorDrawable;
                this.f19354c0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] m2692a = C0496i.m2692a(this.f19359f);
            Drawable drawable = m2692a[0];
            Drawable drawable2 = this.f19352b0;
            if (drawable != drawable2) {
                C0496i.m2703l(this.f19359f, drawable2, m2692a[1], m2692a[2], m2692a[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.f19352b0 != null) {
                Drawable[] m2692a2 = C0496i.m2692a(this.f19359f);
                C0496i.m2703l(this.f19359f, null, m2692a2[1], m2692a2[2], m2692a2[3]);
                this.f19352b0 = null;
                z = true;
            }
            z = false;
        }
        if (m22276f0()) {
            int measuredWidth2 = this.f19397y.getMeasuredWidth() - this.f19359f.getPaddingRight();
            CheckableImageButton m32945x9f45a384 = m32945x9f45a384();
            if (m32945x9f45a384 != null) {
                measuredWidth2 = measuredWidth2 + m32945x9f45a384.getMeasuredWidth() + C1117h.m6196b((ViewGroup.MarginLayoutParams) m32945x9f45a384.getLayoutParams());
            }
            Drawable[] m2692a3 = C0496i.m2692a(this.f19359f);
            Drawable drawable3 = this.f19376n0;
            if (drawable3 == null || this.f19378o0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f19376n0 = colorDrawable2;
                    this.f19378o0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = m2692a3[2];
                Drawable drawable5 = this.f19376n0;
                if (drawable4 != drawable5) {
                    this.f19380p0 = m2692a3[2];
                    C0496i.m2703l(this.f19359f, m2692a3[0], m2692a3[1], drawable5, m2692a3[3]);
                } else {
                    z2 = z;
                }
            } else {
                this.f19378o0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                C0496i.m2703l(this.f19359f, m2692a3[0], m2692a3[1], this.f19376n0, m2692a3[3]);
            }
        } else if (this.f19376n0 == null) {
            return z;
        } else {
            Drawable[] m2692a4 = C0496i.m2692a(this.f19359f);
            if (m2692a4[2] == this.f19376n0) {
                C0496i.m2703l(this.f19359f, m2692a4[0], m2692a4[1], this.f19380p0, m2692a4[3]);
            } else {
                z2 = z;
            }
            this.f19376n0 = null;
        }
        return z2;
    }

    /* renamed from: r */
    private Rect m22297r(Rect rect) {
        int i;
        int i2;
        if (this.f19359f != null) {
            Rect rect2 = this.f19343Q;
            boolean z = C1132w.m6249B(this) == 1;
            rect2.bottom = rect.bottom;
            int i3 = this.f19331I;
            if (i3 == 1) {
                rect2.left = m22256G(rect.left, z);
                i = rect.top + this.f19333J;
            } else if (i3 == 2) {
                rect2.left = rect.left + this.f19359f.getPaddingLeft();
                rect2.top = rect.top - m22303v();
                i2 = rect.right - this.f19359f.getPaddingRight();
                rect2.right = i2;
                return rect2;
            } else {
                rect2.left = m22256G(rect.left, z);
                i = getPaddingTop();
            }
            rect2.top = i;
            i2 = m22257H(rect.right, z);
            rect2.right = i2;
            return rect2;
        }
        throw new IllegalStateException();
    }

    /* renamed from: s */
    private int m22298s(Rect rect, Rect rect2, float f) {
        return m22261P() ? (int) (rect2.top + f) : rect.bottom - this.f19359f.getCompoundPaddingBottom();
    }

    /* renamed from: s0 */
    private boolean m22299s0() {
        int max;
        if (this.f19359f != null && this.f19359f.getMeasuredHeight() < (max = Math.max(this.f19355d.getMeasuredHeight(), this.f19353c.getMeasuredHeight()))) {
            this.f19359f.setMinimumHeight(max);
            return true;
        }
        return false;
    }

    private void setEditText(EditText editText) {
        if (this.f19359f == null) {
            if (this.f19360f0 != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f19359f = editText;
            m22263S();
            m32930x6c63f358(new C4970e(this));
            this.f19328G0.mo17502k0(this.f19359f.getTypeface());
            this.f19328G0.mo17492a0(this.f19359f.getTextSize());
            int gravity = this.f19359f.getGravity();
            this.f19328G0.mo17485R((gravity & (-113)) | 48);
            this.f19328G0.mo17491Z(gravity);
            this.f19359f.addTextChangedListener(new C4966a());
            if (this.f19390u0 == null) {
                this.f19390u0 = this.f19359f.getHintTextColors();
            }
            if (this.f19399z) {
                if (TextUtils.isEmpty(this.f19317A)) {
                    CharSequence hint = this.f19359f.getHint();
                    this.f19361g = hint;
                    setHint(hint);
                    this.f19359f.setHint((CharSequence) null);
                }
                this.f19319B = true;
            }
            if (this.f19371l != null) {
                mo18141n0(this.f19359f.getText().length());
            }
            mo18146r0();
            this.f19363h.mo18281e();
            this.f19353c.bringToFront();
            this.f19355d.bringToFront();
            this.f19357e.bringToFront();
            this.f19386s0.bringToFront();
            m22248B();
            m22312z0();
            m22251C0();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            m22304v0(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setErrorIconVisible(boolean z) {
        int i = 0;
        this.f19386s0.setVisibility(z ? 0 : 8);
        FrameLayout frameLayout = this.f19357e;
        if (z) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        m22251C0();
        if (!m22258I()) {
            m22296q0();
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f19317A)) {
            this.f19317A = charSequence;
            this.f19328G0.mo17499i0(charSequence);
            if (this.f19326F0) {
                return;
            }
            m22264T();
        }
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.f19379p == z) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f19381q = appCompatTextView;
            appCompatTextView.setId(C2535f.f11045e0);
            C1132w.m6323p0(this.f19381q, 1);
            setPlaceholderTextAppearance(this.f19385s);
            setPlaceholderTextColor(this.f19383r);
            m22277g();
        } else {
            m22267Z();
            this.f19381q = null;
        }
        this.f19379p = z;
    }

    /* renamed from: t */
    private int m22300t(Rect rect, float f) {
        return m22261P() ? (int) (rect.centerY() - (f / 2.0f)) : rect.top + this.f19359f.getCompoundPaddingTop();
    }

    /* renamed from: t0 */
    private void m22301t0() {
        if (this.f19331I != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f19351b.getLayoutParams();
            int m22303v = m22303v();
            if (m22303v == layoutParams.topMargin) {
                return;
            }
            layoutParams.topMargin = m22303v;
            this.f19351b.requestLayout();
        }
    }

    /* renamed from: u */
    private Rect m22302u(Rect rect) {
        if (this.f19359f != null) {
            Rect rect2 = this.f19343Q;
            float mo17510x = this.f19328G0.mo17510x();
            rect2.left = rect.left + this.f19359f.getCompoundPaddingLeft();
            rect2.top = m22300t(rect, mo17510x);
            rect2.right = rect.right - this.f19359f.getCompoundPaddingRight();
            rect2.bottom = m22298s(rect, rect2, mo17510x);
            return rect2;
        }
        throw new IllegalStateException();
    }

    /* renamed from: v */
    private int m22303v() {
        float mo17506p;
        if (!this.f19399z) {
            return 0;
        }
        int i = this.f19331I;
        if (i == 0 || i == 1) {
            mo17506p = this.f19328G0.mo17506p();
        } else if (i != 2) {
            return 0;
        } else {
            mo17506p = this.f19328G0.mo17506p() / 2.0f;
        }
        return (int) mo17506p;
    }

    /* renamed from: v0 */
    private void m22304v0(boolean z, boolean z2) {
        ColorStateList colorStateList;
        C4825a c4825a;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f19359f;
        boolean z3 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.f19359f;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean mo18283k = this.f19363h.mo18283k();
        ColorStateList colorStateList2 = this.f19390u0;
        if (colorStateList2 != null) {
            this.f19328G0.mo17484Q(colorStateList2);
            this.f19328G0.mo17490Y(this.f19390u0);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f19390u0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f19325E0) : this.f19325E0;
            this.f19328G0.mo17484Q(ColorStateList.valueOf(colorForState));
            this.f19328G0.mo17490Y(ColorStateList.valueOf(colorForState));
        } else if (mo18283k) {
            this.f19328G0.mo17484Q(this.f19363h.mo18287p());
        } else {
            if (this.f19369k && (textView = this.f19371l) != null) {
                c4825a = this.f19328G0;
                colorStateList = textView.getTextColors();
            } else if (z4 && (colorStateList = this.f19392v0) != null) {
                c4825a = this.f19328G0;
            }
            c4825a.mo17484Q(colorStateList);
        }
        if (z3 || !this.f19330H0 || (isEnabled() && z4)) {
            if (!z2 && !this.f19326F0) {
                return;
            }
            m22311z(z);
        } else if (!z2 && this.f19326F0) {
        } else {
            m22255F(z);
        }
    }

    /* renamed from: w */
    private boolean m22305w() {
        return this.f19331I == 2 && m22307x();
    }

    /* renamed from: w0 */
    private void m22306w0() {
        EditText editText;
        if (this.f19381q == null || (editText = this.f19359f) == null) {
            return;
        }
        this.f19381q.setGravity(editText.getGravity());
        this.f19381q.setPadding(this.f19359f.getCompoundPaddingLeft(), this.f19359f.getCompoundPaddingTop(), this.f19359f.getCompoundPaddingRight(), this.f19359f.getCompoundPaddingBottom());
    }

    /* renamed from: x */
    private boolean m22307x() {
        return this.f19335K > -1 && this.f19340N != 0;
    }

    /* renamed from: x0 */
    private void m22308x0() {
        EditText editText = this.f19359f;
        m22310y0(editText == null ? 0 : editText.getText().length());
    }

    /* renamed from: y */
    private void m22309y() {
        if (m22246A()) {
            ((C4987c) this.f19321C).mo18257t0();
        }
    }

    /* renamed from: y0 */
    public void m22310y0(int i) {
        if (i != 0 || this.f19326F0) {
            m22259J();
        } else {
            m22281i0();
        }
    }

    /* renamed from: z */
    private void m22311z(boolean z) {
        ValueAnimator valueAnimator = this.f19334J0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f19334J0.cancel();
        }
        if (!z || !this.f19332I0) {
            this.f19328G0.mo17495d0(1.0f);
        } else {
            mo18140i(1.0f);
        }
        this.f19326F0 = false;
        if (m22246A()) {
            m22264T();
        }
        m22308x0();
        m22247A0();
        m22253D0();
    }

    /* renamed from: z0 */
    private void m22312z0() {
        if (this.f19359f == null) {
            return;
        }
        C1132w.m6252C0(this.f19393w, mo18081Q() ? 0 : C1132w.m6259G(this.f19359f), this.f19359f.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(C2533d.f10936F), this.f19359f.getCompoundPaddingBottom());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo18076E0() {
        int i;
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f19321C == null || this.f19331I == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.f19359f) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.f19359f) != null && editText.isHovered());
        if (isEnabled()) {
            if (this.f19363h.mo18283k()) {
                if (this.f19400z0 == null) {
                    i = this.f19363h.mo18286o();
                }
                m22249B0(z2, z3);
            } else if (!this.f19369k || (textView = this.f19371l) == null) {
                i = z2 ? this.f19398y0 : z3 ? this.f19396x0 : this.f19394w0;
            } else {
                if (this.f19400z0 == null) {
                    i = textView.getCurrentTextColor();
                }
                m22249B0(z2, z3);
            }
            if (getErrorIconDrawable() != null && this.f19363h.mo18293x() && this.f19363h.mo18283k()) {
                z = true;
            }
            setErrorIconVisible(z);
            mo18083W();
            mo18084Y();
            mo18082V();
            if (getEndIconDelegate().mo18261d()) {
                m22283j0(this.f19363h.mo18283k());
            }
            this.f19335K = (z2 || !isEnabled()) ? this.f19337L : this.f19339M;
            if (this.f19331I == 1) {
                this.f19341O = !isEnabled() ? this.f19320B0 : (!z3 || z2) ? z2 ? this.f19322C0 : this.f19318A0 : this.f19324D0;
            }
            m22282j();
        }
        i = this.f19325E0;
        this.f19340N = i;
        if (getErrorIconDrawable() != null) {
            z = true;
        }
        setErrorIconVisible(z);
        mo18083W();
        mo18084Y();
        mo18082V();
        if (getEndIconDelegate().mo18261d()) {
        }
        this.f19335K = (z2 || !isEnabled()) ? this.f19337L : this.f19339M;
        if (this.f19331I == 1) {
        }
        m22282j();
    }

    /* renamed from: K */
    public boolean mo18077K() {
        return this.f19357e.getVisibility() == 0 && this.f19364h0.getVisibility() == 0;
    }

    /* renamed from: M */
    public boolean mo18078M() {
        return this.f19363h.mo18294y();
    }

    /* renamed from: N */
    final boolean mo18079N() {
        return this.f19326F0;
    }

    /* renamed from: O */
    public boolean mo18080O() {
        return this.f19319B;
    }

    /* renamed from: Q */
    public boolean mo18081Q() {
        return this.f19346T.getVisibility() == 0;
    }

    /* renamed from: V */
    public void mo18082V() {
        m22266X(this.f19364h0, this.f19368j0);
    }

    /* renamed from: W */
    public void mo18083W() {
        m22266X(this.f19386s0, this.f19388t0);
    }

    /* renamed from: Y */
    public void mo18084Y() {
        m22266X(this.f19346T, this.f19347U);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f19351b.addView(view, layoutParams2);
        this.f19351b.setLayoutParams(layoutParams);
        m22301t0();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f19359f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f19361g != null) {
            boolean z = this.f19319B;
            this.f19319B = false;
            CharSequence hint = editText.getHint();
            this.f19359f.setHint(this.f19361g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.f19359f.setHint(hint);
                this.f19319B = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.f19351b.getChildCount());
        for (int i2 = 0; i2 < this.f19351b.getChildCount(); i2++) {
            View childAt = this.f19351b.getChildAt(i2);
            ViewStructure newChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(newChild, i);
            if (childAt == this.f19359f) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f19338L0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f19338L0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m22254E(canvas);
        m22252D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f19336K0) {
            return;
        }
        boolean z = true;
        this.f19336K0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C4825a c4825a = this.f19328G0;
        boolean mo17498h0 = c4825a != null ? c4825a.mo17498h0(drawableState) | false : false;
        if (this.f19359f != null) {
            if (!C1132w.m6283S(this) || !isEnabled()) {
                z = false;
            }
            mo18228u0(z);
        }
        mo18146r0();
        mo18076E0();
        if (mo17498h0) {
            invalidate();
        }
        this.f19336K0 = false;
    }

    /* renamed from: e */
    public void mo18090e(AbstractC4971f abstractC4971f) {
        this.f19358e0.add(abstractC4971f);
        if (this.f19359f != null) {
            abstractC4971f.mo18235a(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L8;
     */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo18091e0(TextView textView, int i) {
        boolean z = true;
        try {
            C0496i.m2708q(textView, i);
            if (Build.VERSION.SDK_INT >= 23) {
            }
            z = false;
        } catch (Exception unused) {
        }
        if (z) {
            C0496i.m2708q(textView, C2540k.f11148b);
            textView.setTextColor(C0453b.m2466b(getContext(), C2532c.f10916b));
        }
    }

    /* renamed from: f */
    public void mo18092f(AbstractC4972g abstractC4972g) {
        this.f19366i0.add(abstractC4972g);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f19359f;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m22303v() : super.getBaseline();
    }

    public C2588h getBoxBackground() {
        int i = this.f19331I;
        if (i == 1 || i == 2) {
            return this.f19321C;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f19341O;
    }

    public int getBoxBackgroundMode() {
        return this.f19331I;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.f19321C.mo9327s();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.f19321C.mo9330t();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.f19321C.mo9293J();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.f19321C.mo9292I();
    }

    public int getBoxStrokeColor() {
        return this.f19398y0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f19400z0;
    }

    public int getBoxStrokeWidth() {
        return this.f19337L;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f19339M;
    }

    public int getCounterMaxLength() {
        return this.f19367j;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.f19365i || !this.f19369k || (textView = this.f19371l) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f19387t;
    }

    public ColorStateList getCounterTextColor() {
        return this.f19387t;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f19390u0;
    }

    public EditText getEditText() {
        return this.f19359f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f19364h0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f19364h0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f19360f0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f19364h0;
    }

    public CharSequence getError() {
        if (this.f19363h.mo18293x()) {
            return this.f19363h.mo18285n();
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f19363h.mo18284m();
    }

    public int getErrorCurrentTextColors() {
        return this.f19363h.mo18286o();
    }

    public Drawable getErrorIconDrawable() {
        return this.f19386s0.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.f19363h.mo18286o();
    }

    public CharSequence getHelperText() {
        if (this.f19363h.mo18294y()) {
            return this.f19363h.mo18288q();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f19363h.mo18289r();
    }

    public CharSequence getHint() {
        if (this.f19399z) {
            return this.f19317A;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f19328G0.mo17506p();
    }

    /* renamed from: getHintCurrentCollapsedTextColor */
    final int m32944xe1281a7b() {
        return this.f19328G0.mo17508t();
    }

    public ColorStateList getHintTextColor() {
        return this.f19392v0;
    }

    @Deprecated
    /* renamed from: getPasswordVisibilityToggleContentDescription */
    public CharSequence m32943x4c6b8d5a() {
        return this.f19364h0.getContentDescription();
    }

    @Deprecated
    /* renamed from: getPasswordVisibilityToggleDrawable */
    public Drawable m32942x6e5facf5() {
        return this.f19364h0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f19379p) {
            return this.f19377o;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f19385s;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f19383r;
    }

    public CharSequence getPrefixText() {
        return this.f19391v;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f19393w.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f19393w;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f19346T.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f19346T.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f19395x;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f19397y.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f19397y;
    }

    public Typeface getTypeface() {
        return this.f19345S;
    }

    /* renamed from: i */
    void mo18140i(float f) {
        if (this.f19328G0.mo17512z() == f) {
            return;
        }
        if (this.f19334J0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f19334J0 = valueAnimator;
            valueAnimator.setInterpolator(C2542a.f11725b);
            this.f19334J0.setDuration(167L);
            this.f19334J0.addUpdateListener(new C4969d());
        }
        this.f19334J0.setFloatValues(this.f19328G0.mo17512z(), f);
        this.f19334J0.start();
    }

    /* renamed from: n0 */
    void mo18141n0(int i) {
        boolean z = this.f19369k;
        int i2 = this.f19367j;
        if (i2 == -1) {
            this.f19371l.setText(String.valueOf(i));
            this.f19371l.setContentDescription(null);
            this.f19369k = false;
        } else {
            this.f19369k = i > i2;
            m22292o0(getContext(), this.f19371l, i, this.f19367j, this.f19369k);
            if (z != this.f19369k) {
                m22294p0();
            }
            this.f19371l.setText(C1040a.m5904c().mo5873j(getContext().getString(C2539j.f11112d, Integer.valueOf(i), Integer.valueOf(this.f19367j))));
        }
        if (this.f19359f == null || z == this.f19369k) {
            return;
        }
        mo18228u0(false);
        mo18076E0();
        mo18146r0();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f19359f;
        if (editText != null) {
            Rect rect = this.f19342P;
            C4829c.m21619a(this, editText, rect);
            m22287l0(rect);
            if (!this.f19399z) {
                return;
            }
            this.f19328G0.mo17492a0(this.f19359f.getTextSize());
            int gravity = this.f19359f.getGravity();
            this.f19328G0.mo17485R((gravity & (-113)) | 48);
            this.f19328G0.mo17491Z(gravity);
            this.f19328G0.mo17482N(m22297r(rect));
            this.f19328G0.mo17488V(m22302u(rect));
            this.f19328G0.mo17480K();
            if (!m22246A() || this.f19326F0) {
                return;
            }
            m22264T();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean m22299s0 = m22299s0();
        boolean m22296q0 = m22296q0();
        if (m22299s0 || m22296q0) {
            this.f19359f.post(new RunnableC4968c());
        }
        m22306w0();
        m22312z0();
        m22251C0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4973h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4973h c4973h = (C4973h) parcelable;
        super.onRestoreInstanceState(c4973h.mo6138l());
        setError(c4973h.f19406c);
        if (c4973h.f19407d) {
            this.f19364h0.post(new RunnableC4967b());
        }
        setHint(c4973h.f19408e);
        setHelperText(c4973h.f19409f);
        setPlaceholderText(c4973h.f19410g);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C4973h c4973h = new C4973h(super.onSaveInstanceState());
        if (this.f19363h.mo18283k()) {
            c4973h.f19406c = getError();
        }
        c4973h.f19407d = m22258I() && this.f19364h0.isChecked();
        c4973h.f19408e = getHint();
        c4973h.f19409f = getHelperText();
        c4973h.f19410g = getPlaceholderText();
        return c4973h;
    }

    /* renamed from: r0 */
    public void mo18146r0() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f19359f;
        if (editText == null || this.f19331I != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (C0257r.m1400a(background)) {
            background = background.mutate();
        }
        if (this.f19363h.mo18283k()) {
            currentTextColor = this.f19363h.mo18286o();
        } else if (!this.f19369k || (textView = this.f19371l) == null) {
            C0474a.m2563c(background);
            this.f19359f.refreshDrawableState();
            return;
        } else {
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(C0229g.m1172e(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f19341O != i) {
            this.f19341O = i;
            this.f19318A0 = i;
            this.f19322C0 = i;
            this.f19324D0 = i;
            m22282j();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(C0453b.m2466b(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f19318A0 = defaultColor;
        this.f19341O = defaultColor;
        this.f19320B0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f19322C0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f19324D0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        m22282j();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.f19331I) {
            return;
        }
        this.f19331I = i;
        if (this.f19359f == null) {
            return;
        }
        m22263S();
    }

    public void setBoxStrokeColor(int i) {
        if (this.f19398y0 != i) {
            this.f19398y0 = i;
            mo18076E0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.f19398y0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            mo18076E0();
        }
        this.f19394w0 = colorStateList.getDefaultColor();
        this.f19325E0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f19396x0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        defaultColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f19398y0 = defaultColor;
        mo18076E0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f19400z0 != colorStateList) {
            this.f19400z0 = colorStateList;
            mo18076E0();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f19337L = i;
        mo18076E0();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f19339M = i;
        mo18076E0();
    }

    /* renamed from: setBoxStrokeWidthFocusedResource */
    public void m32941x2cdc3940(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.f19365i != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f19371l = appCompatTextView;
                appCompatTextView.setId(C2535f.f11039b0);
                Typeface typeface = this.f19345S;
                if (typeface != null) {
                    this.f19371l.setTypeface(typeface);
                }
                this.f19371l.setMaxLines(1);
                this.f19363h.mo18280d(this.f19371l, 2);
                C1117h.m6198d((ViewGroup.MarginLayoutParams) this.f19371l.getLayoutParams(), getResources().getDimensionPixelOffset(C2533d.f10992r0));
                m22294p0();
                m22289m0();
            } else {
                this.f19363h.mo18295z(this.f19371l, 2);
                this.f19371l = null;
            }
            this.f19365i = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f19367j != i) {
            if (i <= 0) {
                i = -1;
            }
            this.f19367j = i;
            if (!this.f19365i) {
                return;
            }
            m22289m0();
        }
    }

    /* renamed from: setCounterOverflowTextAppearance */
    public void m32940xb31f61ed(int i) {
        if (this.f19373m != i) {
            this.f19373m = i;
            m22294p0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f19389u != colorStateList) {
            this.f19389u = colorStateList;
            m22294p0();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f19375n != i) {
            this.f19375n = i;
            m22294p0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f19387t != colorStateList) {
            this.f19387t = colorStateList;
            m22294p0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f19390u0 = colorStateList;
        this.f19392v0 = colorStateList;
        if (this.f19359f != null) {
            mo18228u0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m22265U(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f19364h0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f19364h0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f19364h0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? C0855a.m4860d(getContext(), i) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f19364h0.setImageDrawable(drawable);
        mo18082V();
    }

    public void setEndIconMode(int i) {
        int i2 = this.f19360f0;
        this.f19360f0 = i;
        m22250C(i2);
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().mo18260b(this.f19331I)) {
            getEndIconDelegate().mo18244a();
            m22288m();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.f19331I + " is not supported by the end icon mode " + i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        m22273c0(this.f19364h0, onClickListener, this.f19382q0);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f19382q0 = onLongClickListener;
        m22275d0(this.f19364h0, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f19368j0 != colorStateList) {
            this.f19368j0 = colorStateList;
            this.f19370k0 = true;
            m22288m();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f19372l0 != mode) {
            this.f19372l0 = mode;
            this.f19374m0 = true;
            m22288m();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (mo18077K() != z) {
            this.f19364h0.setVisibility(z ? 0 : 8);
            m22251C0();
            m22296q0();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f19363h.mo18293x()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            setErrorEnabled(true);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.f19363h.mo18278M(charSequence);
        } else {
            this.f19363h.mo18290t();
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f19363h.mo18270B(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.f19363h.mo18271C(z);
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? C0855a.m4860d(getContext(), i) : null);
        mo18083W();
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f19386s0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f19363h.mo18293x());
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        m22273c0(this.f19386s0, onClickListener, this.f19384r0);
    }

    /* renamed from: setErrorIconOnLongClickListener */
    public void m32939x50e6a42(View.OnLongClickListener onLongClickListener) {
        this.f19384r0 = onLongClickListener;
        m22275d0(this.f19386s0, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f19388t0 = colorStateList;
        Drawable drawable = this.f19386s0.getDrawable();
        if (drawable != null) {
            drawable = C0474a.m2578r(drawable).mutate();
            C0474a.m2575o(drawable, colorStateList);
        }
        if (this.f19386s0.getDrawable() != drawable) {
            this.f19386s0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f19386s0.getDrawable();
        if (drawable != null) {
            drawable = C0474a.m2578r(drawable).mutate();
            C0474a.m2576p(drawable, mode);
        }
        if (this.f19386s0.getDrawable() != drawable) {
            this.f19386s0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i) {
        this.f19363h.mo18272D(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f19363h.mo18273E(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.f19330H0 != z) {
            this.f19330H0 = z;
            mo18228u0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (!mo18078M()) {
                return;
            }
            setHelperTextEnabled(false);
            return;
        }
        if (!mo18078M()) {
            setHelperTextEnabled(true);
        }
        this.f19363h.mo18279N(charSequence);
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f19363h.mo18276H(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.f19363h.mo18275G(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.f19363h.mo18274F(i);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f19399z) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f19332I0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f19399z) {
            this.f19399z = z;
            if (!z) {
                this.f19319B = false;
                if (!TextUtils.isEmpty(this.f19317A) && TextUtils.isEmpty(this.f19359f.getHint())) {
                    this.f19359f.setHint(this.f19317A);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f19359f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f19317A)) {
                        setHint(hint);
                    }
                    this.f19359f.setHint((CharSequence) null);
                }
                this.f19319B = true;
            }
            if (this.f19359f == null) {
                return;
            }
            m22301t0();
        }
    }

    public void setHintTextAppearance(int i) {
        this.f19328G0.mo17483O(i);
        this.f19392v0 = this.f19328G0.mo17504n();
        if (this.f19359f != null) {
            mo18228u0(false);
            m22301t0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f19392v0 != colorStateList) {
            if (this.f19390u0 == null) {
                this.f19328G0.mo17484Q(colorStateList);
            }
            this.f19392v0 = colorStateList;
            if (this.f19359f == null) {
                return;
            }
            mo18228u0(false);
        }
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleContentDescription */
    public void m32938x8bf4ab66(int i) {
        m32937x8bf4ab66(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleContentDescription */
    public void m32937x8bf4ab66(CharSequence charSequence) {
        this.f19364h0.setContentDescription(charSequence);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleDrawable */
    public void m32936x4088aa01(int i) {
        m32935x4088aa01(i != 0 ? C0855a.m4860d(getContext(), i) : null);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleDrawable */
    public void m32935x4088aa01(Drawable drawable) {
        this.f19364h0.setImageDrawable(drawable);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleEnabled */
    public void m32934x9337297e(boolean z) {
        if (z && this.f19360f0 != 1) {
            setEndIconMode(1);
        } else if (z) {
        } else {
            setEndIconMode(0);
        }
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleTintList */
    public void m32933xf87eab9c(ColorStateList colorStateList) {
        this.f19368j0 = colorStateList;
        this.f19370k0 = true;
        m22288m();
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleTintMode */
    public void m32932xf87f34a1(PorterDuff.Mode mode) {
        this.f19372l0 = mode;
        this.f19374m0 = true;
        m22288m();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (!this.f19379p || !TextUtils.isEmpty(charSequence)) {
            if (!this.f19379p) {
                setPlaceholderTextEnabled(true);
            }
            this.f19377o = charSequence;
        } else {
            setPlaceholderTextEnabled(false);
        }
        m22308x0();
    }

    public void setPlaceholderTextAppearance(int i) {
        this.f19385s = i;
        TextView textView = this.f19381q;
        if (textView != null) {
            C0496i.m2708q(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f19383r != colorStateList) {
            this.f19383r = colorStateList;
            TextView textView = this.f19381q;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f19391v = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f19393w.setText(charSequence);
        m22247A0();
    }

    public void setPrefixTextAppearance(int i) {
        C0496i.m2708q(this.f19393w, i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f19393w.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.f19346T.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.f19346T.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? C0855a.m4860d(getContext(), i) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f19346T.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            mo18084Y();
            return;
        }
        setStartIconVisible(false);
        setStartIconOnClickListener(null);
        m32931x84472a8(null);
        setStartIconContentDescription((CharSequence) null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        m22273c0(this.f19346T, onClickListener, this.f19356d0);
    }

    /* renamed from: setStartIconOnLongClickListener */
    public void m32931x84472a8(View.OnLongClickListener onLongClickListener) {
        this.f19356d0 = onLongClickListener;
        m22275d0(this.f19346T, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.f19347U != colorStateList) {
            this.f19347U = colorStateList;
            this.f19348V = true;
            m22291o();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f19349W != mode) {
            this.f19349W = mode;
            this.f19350a0 = true;
            m22291o();
        }
    }

    public void setStartIconVisible(boolean z) {
        if (mo18081Q() != z) {
            this.f19346T.setVisibility(z ? 0 : 8);
            m22312z0();
            m22296q0();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f19395x = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f19397y.setText(charSequence);
        m22253D0();
    }

    public void setSuffixTextAppearance(int i) {
        C0496i.m2708q(this.f19397y, i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f19397y.setTextColor(colorStateList);
    }

    /* renamed from: setTextInputAccessibilityDelegate */
    public void m32930x6c63f358(C4970e c4970e) {
        EditText editText = this.f19359f;
        if (editText != null) {
            C1132w.m6319n0(editText, c4970e);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f19345S) {
            this.f19345S = typeface;
            this.f19328G0.mo17502k0(typeface);
            this.f19363h.mo18277J(typeface);
            TextView textView = this.f19371l;
            if (textView == null) {
                return;
            }
            textView.setTypeface(typeface);
        }
    }

    /* renamed from: u0 */
    public void mo18228u0(boolean z) {
        m22304v0(z, false);
    }
}
