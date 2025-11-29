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
import com.google.android.material.internal.C4922a;
import com.google.android.material.internal.C4926c;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.theme.p330a.C5108a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p036j.C1066a;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1143h;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p043a.AbstractC1179a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2574c;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2638m;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: a */
    private static final int f19502a = C2582k.f11197q;

    /* renamed from: A */
    private CharSequence f19503A;

    /* renamed from: A0 */
    private int f19504A0;

    /* renamed from: B */
    private boolean f19505B;

    /* renamed from: B0 */
    private int f19506B0;

    /* renamed from: C */
    private C2630h f19507C;

    /* renamed from: C0 */
    private int f19508C0;

    /* renamed from: D */
    private C2630h f19509D;

    /* renamed from: D0 */
    private int f19510D0;

    /* renamed from: E0 */
    private int f19511E0;

    /* renamed from: F0 */
    private boolean f19512F0;

    /* renamed from: G */
    private C2638m f19513G;

    /* renamed from: G0 */
    final C4922a f19514G0;

    /* renamed from: H */
    private final int f19515H;

    /* renamed from: H0 */
    private boolean f19516H0;

    /* renamed from: I */
    private int f19517I;

    /* renamed from: I0 */
    private boolean f19518I0;

    /* renamed from: J */
    private int f19519J;

    /* renamed from: J0 */
    private ValueAnimator f19520J0;

    /* renamed from: K */
    private int f19521K;

    /* renamed from: K0 */
    private boolean f19522K0;

    /* renamed from: L */
    private int f19523L;

    /* renamed from: L0 */
    private boolean f19524L0;

    /* renamed from: M */
    private int f19525M;

    /* renamed from: N */
    private int f19526N;

    /* renamed from: O */
    private int f19527O;

    /* renamed from: P */
    private final Rect f19528P;

    /* renamed from: Q */
    private final Rect f19529Q;

    /* renamed from: R */
    private final RectF f19530R;

    /* renamed from: S */
    private Typeface f19531S;

    /* renamed from: T */
    private final CheckableImageButton f19532T;

    /* renamed from: U */
    private ColorStateList f19533U;

    /* renamed from: V */
    private boolean f19534V;

    /* renamed from: W */
    private PorterDuff.Mode f19535W;

    /* renamed from: a0 */
    private boolean f19536a0;

    /* renamed from: b */
    private final FrameLayout f19537b;

    /* renamed from: b0 */
    private Drawable f19538b0;

    /* renamed from: c */
    private final LinearLayout f19539c;

    /* renamed from: c0 */
    private int f19540c0;

    /* renamed from: d */
    private final LinearLayout f19541d;

    /* renamed from: d0 */
    private View.OnLongClickListener f19542d0;

    /* renamed from: e */
    private final FrameLayout f19543e;

    /* renamed from: e0 */
    private final LinkedHashSet<AbstractC5068f> f19544e0;

    /* renamed from: f */
    EditText f19545f;

    /* renamed from: f0 */
    private int f19546f0;

    /* renamed from: g */
    private CharSequence f19547g;

    /* renamed from: g0 */
    private final SparseArray<AbstractC5098e> f19548g0;

    /* renamed from: h */
    private final C5099f f19549h;

    /* renamed from: h0 */
    private final CheckableImageButton f19550h0;

    /* renamed from: i */
    boolean f19551i;

    /* renamed from: i0 */
    private final LinkedHashSet<AbstractC5069g> f19552i0;

    /* renamed from: j */
    private int f19553j;

    /* renamed from: j0 */
    private ColorStateList f19554j0;

    /* renamed from: k */
    private boolean f19555k;

    /* renamed from: k0 */
    private boolean f19556k0;

    /* renamed from: l */
    private TextView f19557l;

    /* renamed from: l0 */
    private PorterDuff.Mode f19558l0;

    /* renamed from: m */
    private int f19559m;

    /* renamed from: m0 */
    private boolean f19560m0;

    /* renamed from: n */
    private int f19561n;

    /* renamed from: n0 */
    private Drawable f19562n0;

    /* renamed from: o */
    private CharSequence f19563o;

    /* renamed from: o0 */
    private int f19564o0;

    /* renamed from: p */
    private boolean f19565p;

    /* renamed from: p0 */
    private Drawable f19566p0;

    /* renamed from: q */
    private TextView f19567q;

    /* renamed from: q0 */
    private View.OnLongClickListener f19568q0;

    /* renamed from: r */
    private ColorStateList f19569r;

    /* renamed from: r0 */
    private View.OnLongClickListener f19570r0;

    /* renamed from: s */
    private int f19571s;

    /* renamed from: s0 */
    private final CheckableImageButton f19572s0;

    /* renamed from: t */
    private ColorStateList f19573t;

    /* renamed from: t0 */
    private ColorStateList f19574t0;

    /* renamed from: u */
    private ColorStateList f19575u;

    /* renamed from: u0 */
    private ColorStateList f19576u0;

    /* renamed from: v */
    private CharSequence f19577v;

    /* renamed from: v0 */
    private ColorStateList f19578v0;

    /* renamed from: w */
    private final TextView f19579w;

    /* renamed from: w0 */
    private int f19580w0;

    /* renamed from: x */
    private CharSequence f19581x;

    /* renamed from: x0 */
    private int f19582x0;

    /* renamed from: y */
    private final TextView f19583y;

    /* renamed from: y0 */
    private int f19584y0;

    /* renamed from: z */
    private boolean f19585z;

    /* renamed from: z0 */
    private ColorStateList f19586z0;

    /* renamed from: com.google.android.material.textfield.TextInputLayout$a */
    /* loaded from: classes.dex */
    public class C5063a implements TextWatcher {
        C5063a() {
            TextInputLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.m9662u0(!textInputLayout.f19524L0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f19551i) {
                textInputLayout2.m9688n0(editable.length());
            }
            if (TextInputLayout.this.f19565p) {
                TextInputLayout.this.m9654y0(editable.length());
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
    class RunnableC5064b implements Runnable {
        RunnableC5064b() {
            TextInputLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f19550h0.performClick();
            TextInputLayout.this.f19550h0.jumpDrawablesToCurrentState();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$c */
    /* loaded from: classes.dex */
    class RunnableC5065c implements Runnable {
        RunnableC5065c() {
            TextInputLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f19545f.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$d */
    /* loaded from: classes.dex */
    public class C5066d implements ValueAnimator.AnimatorUpdateListener {
        C5066d() {
            TextInputLayout.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f19514G0.m10344d0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$e */
    /* loaded from: classes.dex */
    public static class C5067e extends C1091a {

        /* renamed from: d */
        private final TextInputLayout f19591d;

        public C5067e(TextInputLayout textInputLayout) {
            this.f19591d = textInputLayout;
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x0083, code lost:
            if (r3 != null) goto L46;
         */
        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            EditText editText = this.f19591d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f19591d.getHint();
            CharSequence error = this.f19591d.getError();
            CharSequence placeholderText = this.f19591d.getPlaceholderText();
            int counterMaxLength = this.f19591d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f19591d.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !this.f19591d.m9732N();
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String charSequence = z2 ? hint.toString() : "";
            if (z) {
                c1124c.m22792D0(text);
            } else if (!TextUtils.isEmpty(charSequence)) {
                c1124c.m22792D0(charSequence);
                if (z3 && placeholderText != null) {
                    placeholderText = charSequence + ", " + ((Object) placeholderText);
                    c1124c.m22792D0(placeholderText);
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    c1124c.m22738n0(charSequence);
                } else {
                    if (z) {
                        charSequence = ((Object) text) + ", " + charSequence;
                    }
                    c1124c.m22792D0(charSequence);
                }
                c1124c.m22798A0(!z);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c1124c.m22734p0(counterMaxLength);
            if (z5) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                c1124c.m22746j0(error);
            }
            if (Build.VERSION.SDK_INT < 17 || editText == null) {
                return;
            }
            editText.setLabelFor(C2577f.f11077d0);
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$f */
    /* loaded from: classes.dex */
    public interface AbstractC5068f {
        /* renamed from: a */
        void mo9550a(TextInputLayout textInputLayout);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$g */
    /* loaded from: classes.dex */
    public interface AbstractC5069g {
        /* renamed from: a */
        void mo9549a(TextInputLayout textInputLayout, int i);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$h */
    /* loaded from: classes.dex */
    public static class C5070h extends AbstractC1179a {
        public static final Parcelable.Creator<C5070h> CREATOR = new C5071a();

        /* renamed from: c */
        CharSequence f19592c;

        /* renamed from: d */
        boolean f19593d;

        /* renamed from: e */
        CharSequence f19594e;

        /* renamed from: f */
        CharSequence f19595f;

        /* renamed from: g */
        CharSequence f19596g;

        /* renamed from: com.google.android.material.textfield.TextInputLayout$h$a */
        /* loaded from: classes.dex */
        static class C5071a implements Parcelable.ClassLoaderCreator<C5070h> {
            C5071a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C5070h createFromParcel(Parcel parcel) {
                return new C5070h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C5070h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5070h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C5070h[] newArray(int i) {
                return new C5070h[i];
            }
        }

        C5070h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f19592c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f19593d = parcel.readInt() != 1 ? false : true;
            this.f19594e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f19595f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f19596g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        C5070h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f19592c) + " hint=" + ((Object) this.f19594e) + " helperText=" + ((Object) this.f19595f) + " placeholderText=" + ((Object) this.f19596g) + "}";
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.f19592c, parcel, i);
            parcel.writeInt(this.f19593d ? 1 : 0);
            TextUtils.writeToParcel(this.f19594e, parcel, i);
            TextUtils.writeToParcel(this.f19595f, parcel, i);
            TextUtils.writeToParcel(this.f19596g, parcel, i);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10919X);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r9), attributeSet, i);
        int i2;
        int i3;
        int colorForState;
        int i4 = f19502a;
        this.f19549h = new C5099f(this);
        this.f19528P = new Rect();
        this.f19529Q = new Rect();
        this.f19530R = new RectF();
        this.f19544e0 = new LinkedHashSet<>();
        this.f19546f0 = 0;
        this.f19548g0 = new SparseArray<>();
        this.f19552i0 = new LinkedHashSet<>();
        C4922a c4922a = new C4922a(this);
        this.f19514G0 = c4922a;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f19537b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f19539c = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f19541d = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f19543e = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = C2584a.f11758a;
        c4922a.m10332j0(timeInterpolator);
        c4922a.m10338g0(timeInterpolator);
        c4922a.m10360R(8388659);
        int[] iArr = C2583l.f11492b8;
        int i5 = C2583l.f11701u8;
        int i6 = C2583l.f11679s8;
        int i7 = C2583l.f11291H8;
        int i8 = C2583l.f11341M8;
        int i9 = C2583l.f11381Q8;
        C0242g0 m10213i = C4956n.m10213i(context2, attributeSet, iArr, i, i4, i5, i6, i7, i8, i9);
        this.f19585z = m10213i.m26756a(C2583l.f11371P8, true);
        setHint(m10213i.m26741p(C2583l.f11525e8));
        this.f19518I0 = m10213i.m26756a(C2583l.f11361O8, true);
        this.f19516H0 = m10213i.m26756a(C2583l.f11311J8, true);
        this.f19513G = C2638m.m17538e(context2, attributeSet, i, i4).m17495m();
        this.f19515H = context2.getResources().getDimensionPixelOffset(C2575d.f11020o0);
        this.f19519J = m10213i.m26752e(C2583l.f11558h8, 0);
        this.f19523L = m10213i.m26751f(C2583l.f11635o8, context2.getResources().getDimensionPixelSize(C2575d.f11022p0));
        this.f19525M = m10213i.m26751f(C2583l.f11646p8, context2.getResources().getDimensionPixelSize(C2575d.f11024q0));
        this.f19521K = this.f19523L;
        float m26753d = m10213i.m26753d(C2583l.f11602l8, -1.0f);
        float m26753d2 = m10213i.m26753d(C2583l.f11591k8, -1.0f);
        float m26753d3 = m10213i.m26753d(C2583l.f11569i8, -1.0f);
        float m26753d4 = m10213i.m26753d(C2583l.f11580j8, -1.0f);
        C2638m.C2640b m17521v = this.f19513G.m17521v();
        if (m26753d >= 0.0f) {
            m17521v.m17513E(m26753d);
        }
        if (m26753d2 >= 0.0f) {
            m17521v.m17509I(m26753d2);
        }
        if (m26753d3 >= 0.0f) {
            m17521v.m17482z(m26753d3);
        }
        if (m26753d4 >= 0.0f) {
            m17521v.m17486v(m26753d4);
        }
        this.f19513G = m17521v.m17495m();
        ColorStateList m17652b = C2611c.m17652b(context2, m10213i, C2583l.f11536f8);
        if (m17652b != null) {
            int defaultColor = m17652b.getDefaultColor();
            this.f19504A0 = defaultColor;
            this.f19527O = defaultColor;
            if (m17652b.isStateful()) {
                this.f19506B0 = m17652b.getColorForState(new int[]{-16842910}, -1);
                i2 = 2;
                this.f19508C0 = m17652b.getColorForState(new int[]{16842908, 16842910}, -1);
                colorForState = m17652b.getColorForState(new int[]{16843623, 16842910}, -1);
            } else {
                i2 = 2;
                this.f19508C0 = this.f19504A0;
                ColorStateList m23786c = C0881a.m23786c(context2, C2574c.f10961m);
                this.f19506B0 = m23786c.getColorForState(new int[]{-16842910}, -1);
                colorForState = m23786c.getColorForState(new int[]{16843623}, -1);
            }
            this.f19510D0 = colorForState;
        } else {
            i2 = 2;
            this.f19527O = 0;
            this.f19504A0 = 0;
            this.f19506B0 = 0;
            this.f19508C0 = 0;
            this.f19510D0 = 0;
        }
        int i10 = C2583l.f11514d8;
        if (m10213i.m26738s(i10)) {
            ColorStateList m26754c = m10213i.m26754c(i10);
            this.f19578v0 = m26754c;
            this.f19576u0 = m26754c;
        }
        int i11 = C2583l.f11613m8;
        ColorStateList m17652b2 = C2611c.m17652b(context2, m10213i, i11);
        this.f19584y0 = m10213i.m26755b(i11, 0);
        this.f19580w0 = C0464b.m25682b(context2, C2574c.f10962n);
        this.f19511E0 = C0464b.m25682b(context2, C2574c.f10963o);
        this.f19582x0 = C0464b.m25682b(context2, C2574c.f10964p);
        if (m17652b2 != null) {
            setBoxStrokeColorStateList(m17652b2);
        }
        int i12 = C2583l.f11624n8;
        if (m10213i.m26738s(i12)) {
            setBoxStrokeErrorColor(C2611c.m17652b(context2, m10213i, i12));
        }
        if (m10213i.m26743n(i9, -1) != -1) {
            setHintTextAppearance(m10213i.m26743n(i9, 0));
        }
        int m26743n = m10213i.m26743n(i7, 0);
        CharSequence m26741p = m10213i.m26741p(C2583l.f11238C8);
        boolean m26756a = m10213i.m26756a(C2583l.f11249D8, false);
        LayoutInflater from = LayoutInflater.from(getContext());
        int i13 = C2579h.f11124m;
        CheckableImageButton checkableImageButton = (CheckableImageButton) from.inflate(i13, (ViewGroup) linearLayout2, false);
        this.f19572s0 = checkableImageButton;
        checkableImageButton.setId(C2577f.f11071a0);
        checkableImageButton.setVisibility(8);
        if (C2611c.m17647g(context2)) {
            C1143h.m22694d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        int i14 = C2583l.f11260E8;
        if (m10213i.m26738s(i14)) {
            setErrorIconDrawable(m10213i.m26750g(i14));
        }
        int i15 = C2583l.f11271F8;
        if (m10213i.m26738s(i15)) {
            setErrorIconTintList(C2611c.m17652b(context2, m10213i, i15));
        }
        int i16 = C2583l.f11281G8;
        if (m10213i.m26738s(i16)) {
            setErrorIconTintMode(C4962s.m10196i(m10213i.m26746k(i16, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(C2581j.f11148f));
        C1158w.m22552y0(checkableImageButton, i2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int m26743n2 = m10213i.m26743n(i8, 0);
        boolean m26756a2 = m10213i.m26756a(C2583l.f11331L8, false);
        CharSequence m26741p2 = m10213i.m26741p(C2583l.f11321K8);
        int m26743n3 = m10213i.m26743n(C2583l.f11461Y8, 0);
        CharSequence m26741p3 = m10213i.m26741p(C2583l.f11451X8);
        int m26743n4 = m10213i.m26743n(C2583l.f11493b9, 0);
        CharSequence m26741p4 = m10213i.m26741p(C2583l.f11482a9);
        int m26743n5 = m10213i.m26743n(C2583l.f11581j9, 0);
        CharSequence m26741p5 = m10213i.m26741p(C2583l.f11570i9);
        boolean m26756a3 = m10213i.m26756a(C2583l.f11657q8, false);
        setCounterMaxLength(m10213i.m26746k(C2583l.f11668r8, -1));
        this.f19561n = m10213i.m26743n(i5, 0);
        this.f19559m = m10213i.m26743n(i6, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C2579h.f11125n, (ViewGroup) this.f19539c, false);
        this.f19532T = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (C2611c.m17647g(context2)) {
            C1143h.m22695c((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        m9667x84472a8(null);
        int i17 = C2583l.f11537f9;
        if (m10213i.m26738s(i17)) {
            setStartIconDrawable(m10213i.m26750g(i17));
            int i18 = C2583l.f11526e9;
            if (m10213i.m26738s(i18)) {
                setStartIconContentDescription(m10213i.m26741p(i18));
            }
            setStartIconCheckable(m10213i.m26756a(C2583l.f11515d9, true));
        }
        int i19 = C2583l.f11548g9;
        if (m10213i.m26738s(i19)) {
            setStartIconTintList(C2611c.m17652b(context2, m10213i, i19));
        }
        int i20 = C2583l.f11559h9;
        if (m10213i.m26738s(i20)) {
            setStartIconTintMode(C4962s.m10196i(m10213i.m26746k(i20, -1), null));
        }
        setBoxBackgroundMode(m10213i.m26746k(C2583l.f11547g8, 0));
        this.f19550h0 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(i13, (ViewGroup) this.f19543e, false);
        this.f19543e.addView(this.f19550h0);
        this.f19550h0.setVisibility(8);
        if (C2611c.m17647g(context2)) {
            i3 = 0;
            C1143h.m22694d((ViewGroup.MarginLayoutParams) this.f19550h0.getLayoutParams(), 0);
        } else {
            i3 = 0;
        }
        this.f19548g0.append(-1, new C5083b(this));
        this.f19548g0.append(i3, new C5101g(this));
        this.f19548g0.append(1, new C5102h(this));
        this.f19548g0.append(2, new C5072a(this));
        this.f19548g0.append(3, new C5085d(this));
        int i21 = C2583l.f11756z8;
        if (m10213i.m26738s(i21)) {
            setEndIconMode(m10213i.m26746k(i21, 0));
            int i22 = C2583l.f11745y8;
            if (m10213i.m26738s(i22)) {
                setEndIconDrawable(m10213i.m26750g(i22));
            }
            int i23 = C2583l.f11734x8;
            if (m10213i.m26738s(i23)) {
                setEndIconContentDescription(m10213i.m26741p(i23));
            }
            setEndIconCheckable(m10213i.m26756a(C2583l.f11723w8, true));
        } else {
            int i24 = C2583l.f11421U8;
            if (m10213i.m26738s(i24)) {
                setEndIconMode(m10213i.m26756a(i24, false) ? 1 : 0);
                setEndIconDrawable(m10213i.m26750g(C2583l.f11411T8));
                setEndIconContentDescription(m10213i.m26741p(C2583l.f11401S8));
                int i25 = C2583l.f11431V8;
                if (m10213i.m26738s(i25)) {
                    setEndIconTintList(C2611c.m17652b(context2, m10213i, i25));
                }
                int i26 = C2583l.f11441W8;
                if (m10213i.m26738s(i26)) {
                    setEndIconTintMode(C4962s.m10196i(m10213i.m26746k(i26, -1), null));
                }
            }
        }
        if (!m10213i.m26738s(C2583l.f11421U8)) {
            int i27 = C2583l.f11216A8;
            if (m10213i.m26738s(i27)) {
                setEndIconTintList(C2611c.m17652b(context2, m10213i, i27));
            }
            int i28 = C2583l.f11227B8;
            if (m10213i.m26738s(i28)) {
                setEndIconTintMode(C4962s.m10196i(m10213i.m26746k(i28, -1), null));
            }
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.f19579w = appCompatTextView;
        appCompatTextView.setId(C2577f.f11081f0);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        C1158w.m22570p0(appCompatTextView, 1);
        this.f19539c.addView(this.f19532T);
        this.f19539c.addView(appCompatTextView);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context2);
        this.f19583y = appCompatTextView2;
        appCompatTextView2.setId(C2577f.f11083g0);
        appCompatTextView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        C1158w.m22570p0(appCompatTextView2, 1);
        this.f19541d.addView(appCompatTextView2);
        this.f19541d.addView(this.f19572s0);
        this.f19541d.addView(this.f19543e);
        setHelperTextEnabled(m26756a2);
        setHelperText(m26741p2);
        setHelperTextTextAppearance(m26743n2);
        setErrorEnabled(m26756a);
        setErrorTextAppearance(m26743n);
        setErrorContentDescription(m26741p);
        setCounterTextAppearance(this.f19561n);
        m9676xb31f61ed(this.f19559m);
        setPlaceholderText(m26741p3);
        setPlaceholderTextAppearance(m26743n3);
        setPrefixText(m26741p4);
        setPrefixTextAppearance(m26743n4);
        setSuffixText(m26741p5);
        setSuffixTextAppearance(m26743n5);
        int i29 = C2583l.f11301I8;
        if (m10213i.m26738s(i29)) {
            setErrorTextColor(m10213i.m26754c(i29));
        }
        int i30 = C2583l.f11351N8;
        if (m10213i.m26738s(i30)) {
            setHelperTextColor(m10213i.m26754c(i30));
        }
        int i31 = C2583l.f11391R8;
        if (m10213i.m26738s(i31)) {
            setHintTextColor(m10213i.m26754c(i31));
        }
        int i32 = C2583l.f11712v8;
        if (m10213i.m26738s(i32)) {
            setCounterTextColor(m10213i.m26754c(i32));
        }
        int i33 = C2583l.f11690t8;
        if (m10213i.m26738s(i33)) {
            setCounterOverflowTextColor(m10213i.m26754c(i33));
        }
        int i34 = C2583l.f11471Z8;
        if (m10213i.m26738s(i34)) {
            setPlaceholderTextColor(m10213i.m26754c(i34));
        }
        int i35 = C2583l.f11504c9;
        if (m10213i.m26738s(i35)) {
            setPrefixTextColor(m10213i.m26754c(i35));
        }
        int i36 = C2583l.f11592k9;
        if (m10213i.m26738s(i36)) {
            setSuffixTextColor(m10213i.m26754c(i36));
        }
        setCounterEnabled(m26756a3);
        setEnabled(m10213i.m26756a(C2583l.f11503c8, true));
        m10213i.m26734w();
        C1158w.m22552y0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            C1158w.m22550z0(this, 1);
        }
    }

    /* renamed from: A */
    private boolean m9750A() {
        return this.f19585z && !TextUtils.isEmpty(this.f19503A) && (this.f19507C instanceof C5084c);
    }

    /* renamed from: A0 */
    private void m9749A0() {
        this.f19579w.setVisibility((this.f19577v == null || m9732N()) ? 8 : 0);
        m9682q0();
    }

    /* renamed from: B */
    private void m9748B() {
        Iterator<AbstractC5068f> it = this.f19544e0.iterator();
        while (it.hasNext()) {
            it.next().mo9550a(this);
        }
    }

    /* renamed from: B0 */
    private void m9747B0(boolean z, boolean z2) {
        int defaultColor = this.f19586z0.getDefaultColor();
        int colorForState = this.f19586z0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.f19586z0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z) {
            this.f19526N = colorForState2;
        } else if (z2) {
            this.f19526N = colorForState;
        } else {
            this.f19526N = defaultColor;
        }
    }

    /* renamed from: C */
    private void m9746C(int i) {
        Iterator<AbstractC5069g> it = this.f19552i0.iterator();
        while (it.hasNext()) {
            it.next().mo9549a(this, i);
        }
    }

    /* renamed from: C0 */
    private void m9745C0() {
        if (this.f19545f == null) {
            return;
        }
        C1158w.m22641C0(this.f19583y, getContext().getResources().getDimensionPixelSize(C2575d.f10970F), this.f19545f.getPaddingTop(), (m9735K() || m9734L()) ? 0 : C1158w.m22636F(this.f19545f), this.f19545f.getPaddingBottom());
    }

    /* renamed from: D */
    private void m9744D(Canvas canvas) {
        C2630h c2630h = this.f19509D;
        if (c2630h != null) {
            Rect bounds = c2630h.getBounds();
            bounds.top = bounds.bottom - this.f19521K;
            this.f19509D.draw(canvas);
        }
    }

    /* renamed from: D0 */
    private void m9743D0() {
        int visibility = this.f19583y.getVisibility();
        int i = 0;
        boolean z = this.f19581x != null && !m9732N();
        TextView textView = this.f19583y;
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
        if (visibility != this.f19583y.getVisibility()) {
            getEndIconDelegate().mo9598c(z);
        }
        m9682q0();
    }

    /* renamed from: E */
    private void m9742E(Canvas canvas) {
        if (this.f19585z) {
            this.f19514G0.m10333j(canvas);
        }
    }

    /* renamed from: F */
    private void m9740F(boolean z) {
        ValueAnimator valueAnimator = this.f19520J0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f19520J0.cancel();
        }
        if (!z || !this.f19518I0) {
            this.f19514G0.m10344d0(0.0f);
        } else {
            m9699i(0.0f);
        }
        if (m9750A() && ((C5084c) this.f19507C).m9639q0()) {
            m9655y();
        }
        this.f19512F0 = true;
        m9736J();
        m9749A0();
        m9743D0();
    }

    /* renamed from: G */
    private int m9739G(int i, boolean z) {
        int compoundPaddingLeft = i + this.f19545f.getCompoundPaddingLeft();
        return (this.f19577v == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.f19579w.getMeasuredWidth()) + this.f19579w.getPaddingLeft();
    }

    /* renamed from: H */
    private int m9738H(int i, boolean z) {
        int compoundPaddingRight = i - this.f19545f.getCompoundPaddingRight();
        return (this.f19577v == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.f19579w.getMeasuredWidth() - this.f19579w.getPaddingRight());
    }

    /* renamed from: I */
    private boolean m9737I() {
        return this.f19546f0 != 0;
    }

    /* renamed from: J */
    private void m9736J() {
        TextView textView = this.f19567q;
        if (textView == null || !this.f19565p) {
            return;
        }
        textView.setText((CharSequence) null);
        this.f19567q.setVisibility(4);
    }

    /* renamed from: L */
    private boolean m9734L() {
        return this.f19572s0.getVisibility() == 0;
    }

    /* renamed from: P */
    private boolean m9730P() {
        return this.f19517I == 1 && (Build.VERSION.SDK_INT < 16 || this.f19545f.getMinLines() <= 1);
    }

    /* renamed from: R */
    private int[] m9728R(CheckableImageButton checkableImageButton) {
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        return copyOf;
    }

    /* renamed from: S */
    private void m9727S() {
        m9685p();
        m9718a0();
        m9741E0();
        m9694k0();
        m9701h();
        if (this.f19517I != 0) {
            m9664t0();
        }
    }

    /* renamed from: T */
    private void m9726T() {
        if (!m9750A()) {
            return;
        }
        RectF rectF = this.f19530R;
        this.f19514G0.m10327m(rectF, this.f19545f.getWidth(), this.f19545f.getGravity());
        m9693l(rectF);
        rectF.offset(-getPaddingLeft(), -getPaddingTop());
        ((C5084c) this.f19507C).m9633w0(rectF);
    }

    /* renamed from: U */
    private static void m9725U(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m9725U((ViewGroup) childAt, z);
            }
        }
    }

    /* renamed from: X */
    private void m9722X(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(m9728R(checkableImageButton), colorStateList.getDefaultColor());
        Drawable mutate = C0485a.m25572r(drawable).mutate();
        C0485a.m25575o(mutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    /* renamed from: Z */
    private void m9720Z() {
        TextView textView = this.f19567q;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: a0 */
    private void m9718a0() {
        if (m9700h0()) {
            C1158w.m22566r0(this.f19545f, this.f19507C);
        }
    }

    /* renamed from: b0 */
    private static void m9716b0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean m22620N = C1158w.m22620N(checkableImageButton);
        boolean z = false;
        int i = 1;
        boolean z2 = onLongClickListener != null;
        if (m22620N || z2) {
            z = true;
        }
        checkableImageButton.setFocusable(z);
        checkableImageButton.setClickable(m22620N);
        checkableImageButton.setPressable(m22620N);
        checkableImageButton.setLongClickable(z2);
        if (!z) {
            i = 2;
        }
        C1158w.m22552y0(checkableImageButton, i);
    }

    /* renamed from: c0 */
    private static void m9714c0(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        m9716b0(checkableImageButton, onLongClickListener);
    }

    /* renamed from: d0 */
    private static void m9712d0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m9716b0(checkableImageButton, onLongClickListener);
    }

    /* renamed from: f0 */
    private boolean m9708f0() {
        return (this.f19572s0.getVisibility() == 0 || ((m9737I() && m9735K()) || this.f19581x != null)) && this.f19541d.getMeasuredWidth() > 0;
    }

    /* renamed from: g */
    private void m9707g() {
        TextView textView = this.f19567q;
        if (textView != null) {
            this.f19537b.addView(textView);
            this.f19567q.setVisibility(0);
        }
    }

    /* renamed from: g0 */
    private boolean m9706g0() {
        return !(getStartIconDrawable() == null && this.f19577v == null) && this.f19539c.getMeasuredWidth() > 0;
    }

    private AbstractC5098e getEndIconDelegate() {
        AbstractC5098e abstractC5098e = this.f19548g0.get(this.f19546f0);
        return abstractC5098e != null ? abstractC5098e : this.f19548g0.get(0);
    }

    /* renamed from: getEndIconToUpdateDummyDrawable */
    private CheckableImageButton m9705x9f45a384() {
        if (this.f19572s0.getVisibility() == 0) {
            return this.f19572s0;
        }
        if (m9737I() && m9735K()) {
            return this.f19550h0;
        }
        return null;
    }

    /* renamed from: h */
    private void m9701h() {
        EditText editText;
        int m22634G;
        int dimensionPixelSize;
        int m22636F;
        Resources resources;
        int i;
        if (this.f19545f == null || this.f19517I != 1) {
            return;
        }
        if (C2611c.m17646h(getContext())) {
            editText = this.f19545f;
            m22634G = C1158w.m22634G(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(C2575d.f11035z);
            m22636F = C1158w.m22636F(this.f19545f);
            resources = getResources();
            i = C2575d.f11034y;
        } else if (!C2611c.m17647g(getContext())) {
            return;
        } else {
            editText = this.f19545f;
            m22634G = C1158w.m22634G(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(C2575d.f11033x);
            m22636F = C1158w.m22636F(this.f19545f);
            resources = getResources();
            i = C2575d.f11032w;
        }
        C1158w.m22641C0(editText, m22634G, dimensionPixelSize, m22636F, resources.getDimensionPixelSize(i));
    }

    /* renamed from: h0 */
    private boolean m9700h0() {
        EditText editText = this.f19545f;
        return (editText == null || this.f19507C == null || editText.getBackground() != null || this.f19517I == 0) ? false : true;
    }

    /* renamed from: i0 */
    private void m9698i0() {
        TextView textView = this.f19567q;
        if (textView == null || !this.f19565p) {
            return;
        }
        textView.setText(this.f19563o);
        this.f19567q.setVisibility(0);
        this.f19567q.bringToFront();
    }

    /* renamed from: j */
    private void m9697j() {
        C2630h c2630h = this.f19507C;
        if (c2630h == null) {
            return;
        }
        c2630h.setShapeAppearanceModel(this.f19513G);
        if (m9659w()) {
            this.f19507C.m17574j0(this.f19521K, this.f19526N);
        }
        int m9683q = m9683q();
        this.f19527O = m9683q;
        this.f19507C.m17592a0(ColorStateList.valueOf(m9683q));
        if (this.f19546f0 == 3) {
            this.f19545f.getBackground().invalidateSelf();
        }
        m9695k();
        invalidate();
    }

    /* renamed from: j0 */
    private void m9696j0(boolean z) {
        if (!z || getEndIconDrawable() == null) {
            m9691m();
            return;
        }
        Drawable mutate = C0485a.m25572r(getEndIconDrawable()).mutate();
        C0485a.m25576n(mutate, this.f19549h.m9567o());
        this.f19550h0.setImageDrawable(mutate);
    }

    /* renamed from: k */
    private void m9695k() {
        if (this.f19509D == null) {
            return;
        }
        if (m9657x()) {
            this.f19509D.m17592a0(ColorStateList.valueOf(this.f19526N));
        }
        invalidate();
    }

    /* renamed from: k0 */
    private void m9694k0() {
        Resources resources;
        int i;
        if (this.f19517I == 1) {
            if (C2611c.m17646h(getContext())) {
                resources = getResources();
                i = C2575d.f10966B;
            } else if (!C2611c.m17647g(getContext())) {
                return;
            } else {
                resources = getResources();
                i = C2575d.f10965A;
            }
            this.f19519J = resources.getDimensionPixelSize(i);
        }
    }

    /* renamed from: l */
    private void m9693l(RectF rectF) {
        float f = rectF.left;
        int i = this.f19515H;
        rectF.left = f - i;
        rectF.top -= i;
        rectF.right += i;
        rectF.bottom += i;
    }

    /* renamed from: l0 */
    private void m9692l0(Rect rect) {
        C2630h c2630h = this.f19509D;
        if (c2630h != null) {
            int i = rect.bottom;
            c2630h.setBounds(rect.left, i - this.f19525M, rect.right, i);
        }
    }

    /* renamed from: m */
    private void m9691m() {
        m9689n(this.f19550h0, this.f19556k0, this.f19554j0, this.f19560m0, this.f19558l0);
    }

    /* renamed from: m0 */
    private void m9690m0() {
        if (this.f19557l != null) {
            EditText editText = this.f19545f;
            m9688n0(editText == null ? 0 : editText.getText().length());
        }
    }

    /* renamed from: n */
    private void m9689n(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = C0485a.m25572r(drawable).mutate();
            if (z) {
                C0485a.m25575o(drawable, colorStateList);
            }
            if (z2) {
                C0485a.m25574p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* renamed from: o */
    private void m9687o() {
        m9689n(this.f19532T, this.f19534V, this.f19533U, this.f19536a0, this.f19535W);
    }

    /* renamed from: o0 */
    private static void m9686o0(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? C2581j.f11145c : C2581j.f11144b, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    /* renamed from: p */
    private void m9685p() {
        int i = this.f19517I;
        if (i == 0) {
            this.f19507C = null;
        } else if (i == 1) {
            this.f19507C = new C2630h(this.f19513G);
            this.f19509D = new C2630h();
            return;
        } else if (i != 2) {
            throw new IllegalArgumentException(this.f19517I + " is illegal; only @BoxBackgroundMode constants are supported.");
        } else {
            this.f19507C = (!this.f19585z || (this.f19507C instanceof C5084c)) ? new C2630h(this.f19513G) : new C5084c(this.f19513G);
        }
        this.f19509D = null;
    }

    /* renamed from: p0 */
    private void m9684p0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f19557l;
        if (textView != null) {
            m9710e0(textView, this.f19555k ? this.f19559m : this.f19561n);
            if (!this.f19555k && (colorStateList2 = this.f19573t) != null) {
                this.f19557l.setTextColor(colorStateList2);
            }
            if (!this.f19555k || (colorStateList = this.f19575u) == null) {
                return;
            }
            this.f19557l.setTextColor(colorStateList);
        }
    }

    /* renamed from: q */
    private int m9683q() {
        return this.f19517I == 1 ? C2601a.m17680f(C2601a.m17681e(this, C2573b.f10941s, 0), this.f19527O) : this.f19527O;
    }

    /* renamed from: q0 */
    private boolean m9682q0() {
        boolean z;
        if (this.f19545f == null) {
            return false;
        }
        boolean z2 = true;
        if (m9706g0()) {
            int measuredWidth = this.f19539c.getMeasuredWidth() - this.f19545f.getPaddingLeft();
            if (this.f19538b0 == null || this.f19540c0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f19538b0 = colorDrawable;
                this.f19540c0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] m25473a = C0507i.m25473a(this.f19545f);
            Drawable drawable = m25473a[0];
            Drawable drawable2 = this.f19538b0;
            if (drawable != drawable2) {
                C0507i.m25462l(this.f19545f, drawable2, m25473a[1], m25473a[2], m25473a[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.f19538b0 != null) {
                Drawable[] m25473a2 = C0507i.m25473a(this.f19545f);
                C0507i.m25462l(this.f19545f, null, m25473a2[1], m25473a2[2], m25473a2[3]);
                this.f19538b0 = null;
                z = true;
            }
            z = false;
        }
        if (m9708f0()) {
            int measuredWidth2 = this.f19583y.getMeasuredWidth() - this.f19545f.getPaddingRight();
            CheckableImageButton m9705x9f45a384 = m9705x9f45a384();
            if (m9705x9f45a384 != null) {
                measuredWidth2 = measuredWidth2 + m9705x9f45a384.getMeasuredWidth() + C1143h.m22696b((ViewGroup.MarginLayoutParams) m9705x9f45a384.getLayoutParams());
            }
            Drawable[] m25473a3 = C0507i.m25473a(this.f19545f);
            Drawable drawable3 = this.f19562n0;
            if (drawable3 == null || this.f19564o0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f19562n0 = colorDrawable2;
                    this.f19564o0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = m25473a3[2];
                Drawable drawable5 = this.f19562n0;
                if (drawable4 != drawable5) {
                    this.f19566p0 = m25473a3[2];
                    C0507i.m25462l(this.f19545f, m25473a3[0], m25473a3[1], drawable5, m25473a3[3]);
                } else {
                    z2 = z;
                }
            } else {
                this.f19564o0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                C0507i.m25462l(this.f19545f, m25473a3[0], m25473a3[1], this.f19562n0, m25473a3[3]);
            }
        } else if (this.f19562n0 == null) {
            return z;
        } else {
            Drawable[] m25473a4 = C0507i.m25473a(this.f19545f);
            if (m25473a4[2] == this.f19562n0) {
                C0507i.m25462l(this.f19545f, m25473a4[0], m25473a4[1], this.f19566p0, m25473a4[3]);
            } else {
                z2 = z;
            }
            this.f19562n0 = null;
        }
        return z2;
    }

    /* renamed from: r */
    private Rect m9681r(Rect rect) {
        int i;
        int i2;
        if (this.f19545f != null) {
            Rect rect2 = this.f19529Q;
            boolean z = C1158w.m22644B(this) == 1;
            rect2.bottom = rect.bottom;
            int i3 = this.f19517I;
            if (i3 == 1) {
                rect2.left = m9739G(rect.left, z);
                i = rect.top + this.f19519J;
            } else if (i3 == 2) {
                rect2.left = rect.left + this.f19545f.getPaddingLeft();
                rect2.top = rect.top - m9661v();
                i2 = rect.right - this.f19545f.getPaddingRight();
                rect2.right = i2;
                return rect2;
            } else {
                rect2.left = m9739G(rect.left, z);
                i = getPaddingTop();
            }
            rect2.top = i;
            i2 = m9738H(rect.right, z);
            rect2.right = i2;
            return rect2;
        }
        throw new IllegalStateException();
    }

    /* renamed from: s */
    private int m9679s(Rect rect, Rect rect2, float f) {
        return m9730P() ? (int) (rect2.top + f) : rect.bottom - this.f19545f.getCompoundPaddingBottom();
    }

    /* renamed from: s0 */
    private boolean m9678s0() {
        int max;
        if (this.f19545f != null && this.f19545f.getMeasuredHeight() < (max = Math.max(this.f19541d.getMeasuredHeight(), this.f19539c.getMeasuredHeight()))) {
            this.f19545f.setMinimumHeight(max);
            return true;
        }
        return false;
    }

    private void setEditText(EditText editText) {
        if (this.f19545f == null) {
            if (this.f19546f0 != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f19545f = editText;
            m9727S();
            m9666x6c63f358(new C5067e(this));
            this.f19514G0.m10330k0(this.f19545f.getTypeface());
            this.f19514G0.m10350a0(this.f19545f.getTextSize());
            int gravity = this.f19545f.getGravity();
            this.f19514G0.m10360R((gravity & (-113)) | 48);
            this.f19514G0.m10352Z(gravity);
            this.f19545f.addTextChangedListener(new C5063a());
            if (this.f19576u0 == null) {
                this.f19576u0 = this.f19545f.getHintTextColors();
            }
            if (this.f19585z) {
                if (TextUtils.isEmpty(this.f19503A)) {
                    CharSequence hint = this.f19545f.getHint();
                    this.f19547g = hint;
                    setHint(hint);
                    this.f19545f.setHint((CharSequence) null);
                }
                this.f19505B = true;
            }
            if (this.f19557l != null) {
                m9688n0(this.f19545f.getText().length());
            }
            m9680r0();
            this.f19549h.m9577e();
            this.f19539c.bringToFront();
            this.f19541d.bringToFront();
            this.f19543e.bringToFront();
            this.f19572s0.bringToFront();
            m9748B();
            m9652z0();
            m9745C0();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            m9660v0(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setErrorIconVisible(boolean z) {
        int i = 0;
        this.f19572s0.setVisibility(z ? 0 : 8);
        FrameLayout frameLayout = this.f19543e;
        if (z) {
            i = 8;
        }
        frameLayout.setVisibility(i);
        m9745C0();
        if (!m9737I()) {
            m9682q0();
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f19503A)) {
            this.f19503A = charSequence;
            this.f19514G0.m10334i0(charSequence);
            if (this.f19512F0) {
                return;
            }
            m9726T();
        }
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.f19565p == z) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f19567q = appCompatTextView;
            appCompatTextView.setId(C2577f.f11079e0);
            C1158w.m22570p0(this.f19567q, 1);
            setPlaceholderTextAppearance(this.f19571s);
            setPlaceholderTextColor(this.f19569r);
            m9707g();
        } else {
            m9720Z();
            this.f19567q = null;
        }
        this.f19565p = z;
    }

    /* renamed from: t */
    private int m9665t(Rect rect, float f) {
        return m9730P() ? (int) (rect.centerY() - (f / 2.0f)) : rect.top + this.f19545f.getCompoundPaddingTop();
    }

    /* renamed from: t0 */
    private void m9664t0() {
        if (this.f19517I != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f19537b.getLayoutParams();
            int m9661v = m9661v();
            if (m9661v == layoutParams.topMargin) {
                return;
            }
            layoutParams.topMargin = m9661v;
            this.f19537b.requestLayout();
        }
    }

    /* renamed from: u */
    private Rect m9663u(Rect rect) {
        if (this.f19545f != null) {
            Rect rect2 = this.f19529Q;
            float m10316x = this.f19514G0.m10316x();
            rect2.left = rect.left + this.f19545f.getCompoundPaddingLeft();
            rect2.top = m9665t(rect, m10316x);
            rect2.right = rect.right - this.f19545f.getCompoundPaddingRight();
            rect2.bottom = m9679s(rect, rect2, m10316x);
            return rect2;
        }
        throw new IllegalStateException();
    }

    /* renamed from: v */
    private int m9661v() {
        float m10324p;
        if (!this.f19585z) {
            return 0;
        }
        int i = this.f19517I;
        if (i == 0 || i == 1) {
            m10324p = this.f19514G0.m10324p();
        } else if (i != 2) {
            return 0;
        } else {
            m10324p = this.f19514G0.m10324p() / 2.0f;
        }
        return (int) m10324p;
    }

    /* renamed from: v0 */
    private void m9660v0(boolean z, boolean z2) {
        ColorStateList colorStateList;
        C4922a c4922a;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f19545f;
        boolean z3 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.f19545f;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean m9571k = this.f19549h.m9571k();
        ColorStateList colorStateList2 = this.f19576u0;
        if (colorStateList2 != null) {
            this.f19514G0.m10361Q(colorStateList2);
            this.f19514G0.m10353Y(this.f19576u0);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f19576u0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f19511E0) : this.f19511E0;
            this.f19514G0.m10361Q(ColorStateList.valueOf(colorForState));
            this.f19514G0.m10353Y(ColorStateList.valueOf(colorForState));
        } else if (m9571k) {
            this.f19514G0.m10361Q(this.f19549h.m9566p());
        } else {
            if (this.f19555k && (textView = this.f19557l) != null) {
                c4922a = this.f19514G0;
                colorStateList = textView.getTextColors();
            } else if (z4 && (colorStateList = this.f19578v0) != null) {
                c4922a = this.f19514G0;
            }
            c4922a.m10361Q(colorStateList);
        }
        if (z3 || !this.f19516H0 || (isEnabled() && z4)) {
            if (!z2 && !this.f19512F0) {
                return;
            }
            m9653z(z);
        } else if (!z2 && this.f19512F0) {
        } else {
            m9740F(z);
        }
    }

    /* renamed from: w */
    private boolean m9659w() {
        return this.f19517I == 2 && m9657x();
    }

    /* renamed from: w0 */
    private void m9658w0() {
        EditText editText;
        if (this.f19567q == null || (editText = this.f19545f) == null) {
            return;
        }
        this.f19567q.setGravity(editText.getGravity());
        this.f19567q.setPadding(this.f19545f.getCompoundPaddingLeft(), this.f19545f.getCompoundPaddingTop(), this.f19545f.getCompoundPaddingRight(), this.f19545f.getCompoundPaddingBottom());
    }

    /* renamed from: x */
    private boolean m9657x() {
        return this.f19521K > -1 && this.f19526N != 0;
    }

    /* renamed from: x0 */
    private void m9656x0() {
        EditText editText = this.f19545f;
        m9654y0(editText == null ? 0 : editText.getText().length());
    }

    /* renamed from: y */
    private void m9655y() {
        if (m9750A()) {
            ((C5084c) this.f19507C).m9636t0();
        }
    }

    /* renamed from: y0 */
    public void m9654y0(int i) {
        if (i != 0 || this.f19512F0) {
            m9736J();
        } else {
            m9698i0();
        }
    }

    /* renamed from: z */
    private void m9653z(boolean z) {
        ValueAnimator valueAnimator = this.f19520J0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f19520J0.cancel();
        }
        if (!z || !this.f19518I0) {
            this.f19514G0.m10344d0(1.0f);
        } else {
            m9699i(1.0f);
        }
        this.f19512F0 = false;
        if (m9750A()) {
            m9726T();
        }
        m9656x0();
        m9749A0();
        m9743D0();
    }

    /* renamed from: z0 */
    private void m9652z0() {
        if (this.f19545f == null) {
            return;
        }
        C1158w.m22641C0(this.f19579w, m9729Q() ? 0 : C1158w.m22634G(this.f19545f), this.f19545f.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(C2575d.f10970F), this.f19545f.getCompoundPaddingBottom());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m9741E0() {
        int i;
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f19507C == null || this.f19517I == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.f19545f) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.f19545f) != null && editText.isHovered());
        if (isEnabled()) {
            if (this.f19549h.m9571k()) {
                if (this.f19586z0 == null) {
                    i = this.f19549h.m9567o();
                }
                m9747B0(z2, z3);
            } else if (!this.f19555k || (textView = this.f19557l) == null) {
                i = z2 ? this.f19584y0 : z3 ? this.f19582x0 : this.f19580w0;
            } else {
                if (this.f19586z0 == null) {
                    i = textView.getCurrentTextColor();
                }
                m9747B0(z2, z3);
            }
            if (getErrorIconDrawable() != null && this.f19549h.m9558x() && this.f19549h.m9571k()) {
                z = true;
            }
            setErrorIconVisible(z);
            m9723W();
            m9721Y();
            m9724V();
            if (getEndIconDelegate().mo9597d()) {
                m9696j0(this.f19549h.m9571k());
            }
            this.f19521K = (z2 || !isEnabled()) ? this.f19523L : this.f19525M;
            if (this.f19517I == 1) {
                this.f19527O = !isEnabled() ? this.f19506B0 : (!z3 || z2) ? z2 ? this.f19508C0 : this.f19504A0 : this.f19510D0;
            }
            m9697j();
        }
        i = this.f19511E0;
        this.f19526N = i;
        if (getErrorIconDrawable() != null) {
            z = true;
        }
        setErrorIconVisible(z);
        m9723W();
        m9721Y();
        m9724V();
        if (getEndIconDelegate().mo9597d()) {
        }
        this.f19521K = (z2 || !isEnabled()) ? this.f19523L : this.f19525M;
        if (this.f19517I == 1) {
        }
        m9697j();
    }

    /* renamed from: K */
    public boolean m9735K() {
        return this.f19543e.getVisibility() == 0 && this.f19550h0.getVisibility() == 0;
    }

    /* renamed from: M */
    public boolean m9733M() {
        return this.f19549h.m9557y();
    }

    /* renamed from: N */
    final boolean m9732N() {
        return this.f19512F0;
    }

    /* renamed from: O */
    public boolean m9731O() {
        return this.f19505B;
    }

    /* renamed from: Q */
    public boolean m9729Q() {
        return this.f19532T.getVisibility() == 0;
    }

    /* renamed from: V */
    public void m9724V() {
        m9722X(this.f19550h0, this.f19554j0);
    }

    /* renamed from: W */
    public void m9723W() {
        m9722X(this.f19572s0, this.f19574t0);
    }

    /* renamed from: Y */
    public void m9721Y() {
        m9722X(this.f19532T, this.f19533U);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f19537b.addView(view, layoutParams2);
        this.f19537b.setLayoutParams(layoutParams);
        m9664t0();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f19545f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f19547g != null) {
            boolean z = this.f19505B;
            this.f19505B = false;
            CharSequence hint = editText.getHint();
            this.f19545f.setHint(this.f19547g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.f19545f.setHint(hint);
                this.f19505B = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.f19537b.getChildCount());
        for (int i2 = 0; i2 < this.f19537b.getChildCount(); i2++) {
            View childAt = this.f19537b.getChildAt(i2);
            ViewStructure newChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(newChild, i);
            if (childAt == this.f19545f) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f19524L0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f19524L0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m9742E(canvas);
        m9744D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f19522K0) {
            return;
        }
        boolean z = true;
        this.f19522K0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C4922a c4922a = this.f19514G0;
        boolean m10336h0 = c4922a != null ? c4922a.m10336h0(drawableState) | false : false;
        if (this.f19545f != null) {
            if (!C1158w.m22610S(this) || !isEnabled()) {
                z = false;
            }
            m9662u0(z);
        }
        m9680r0();
        m9741E0();
        if (m10336h0) {
            invalidate();
        }
        this.f19522K0 = false;
    }

    /* renamed from: e */
    public void m9711e(AbstractC5068f abstractC5068f) {
        this.f19544e0.add(abstractC5068f);
        if (this.f19545f != null) {
            abstractC5068f.mo9550a(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r3.getTextColors().getDefaultColor() == (-65281)) goto L8;
     */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m9710e0(TextView textView, int i) {
        boolean z = true;
        try {
            C0507i.m25457q(textView, i);
            if (Build.VERSION.SDK_INT >= 23) {
            }
            z = false;
        } catch (Exception unused) {
        }
        if (z) {
            C0507i.m25457q(textView, C2582k.f11182b);
            textView.setTextColor(C0464b.m25682b(getContext(), C2574c.f10950b));
        }
    }

    /* renamed from: f */
    public void m9709f(AbstractC5069g abstractC5069g) {
        this.f19552i0.add(abstractC5069g);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f19545f;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m9661v() : super.getBaseline();
    }

    public C2630h getBoxBackground() {
        int i = this.f19517I;
        if (i == 1 || i == 2) {
            return this.f19507C;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f19527O;
    }

    public int getBoxBackgroundMode() {
        return this.f19517I;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.f19507C.m17559s();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.f19507C.m17558t();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.f19507C.m17609J();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.f19507C.m17610I();
    }

    public int getBoxStrokeColor() {
        return this.f19584y0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f19586z0;
    }

    public int getBoxStrokeWidth() {
        return this.f19523L;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f19525M;
    }

    public int getCounterMaxLength() {
        return this.f19553j;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.f19551i || !this.f19555k || (textView = this.f19557l) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f19573t;
    }

    public ColorStateList getCounterTextColor() {
        return this.f19573t;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f19576u0;
    }

    public EditText getEditText() {
        return this.f19545f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f19550h0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f19550h0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f19546f0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f19550h0;
    }

    public CharSequence getError() {
        if (this.f19549h.m9558x()) {
            return this.f19549h.m9568n();
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f19549h.m9569m();
    }

    public int getErrorCurrentTextColors() {
        return this.f19549h.m9567o();
    }

    public Drawable getErrorIconDrawable() {
        return this.f19572s0.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.f19549h.m9567o();
    }

    public CharSequence getHelperText() {
        if (this.f19549h.m9557y()) {
            return this.f19549h.m9565q();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f19549h.m9564r();
    }

    public CharSequence getHint() {
        if (this.f19585z) {
            return this.f19503A;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f19514G0.m10324p();
    }

    /* renamed from: getHintCurrentCollapsedTextColor */
    final int m9704xe1281a7b() {
        return this.f19514G0.m10320t();
    }

    public ColorStateList getHintTextColor() {
        return this.f19578v0;
    }

    @Deprecated
    /* renamed from: getPasswordVisibilityToggleContentDescription */
    public CharSequence m9703x4c6b8d5a() {
        return this.f19550h0.getContentDescription();
    }

    @Deprecated
    /* renamed from: getPasswordVisibilityToggleDrawable */
    public Drawable m9702x6e5facf5() {
        return this.f19550h0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f19565p) {
            return this.f19563o;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f19571s;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f19569r;
    }

    public CharSequence getPrefixText() {
        return this.f19577v;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f19579w.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f19579w;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f19532T.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f19532T.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f19581x;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f19583y.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f19583y;
    }

    public Typeface getTypeface() {
        return this.f19531S;
    }

    /* renamed from: i */
    void m9699i(float f) {
        if (this.f19514G0.m10314z() == f) {
            return;
        }
        if (this.f19520J0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f19520J0 = valueAnimator;
            valueAnimator.setInterpolator(C2584a.f11759b);
            this.f19520J0.setDuration(167L);
            this.f19520J0.addUpdateListener(new C5066d());
        }
        this.f19520J0.setFloatValues(this.f19514G0.m10314z(), f);
        this.f19520J0.start();
    }

    /* renamed from: n0 */
    void m9688n0(int i) {
        boolean z = this.f19555k;
        int i2 = this.f19553j;
        if (i2 == -1) {
            this.f19557l.setText(String.valueOf(i));
            this.f19557l.setContentDescription(null);
            this.f19555k = false;
        } else {
            this.f19555k = i > i2;
            m9686o0(getContext(), this.f19557l, i, this.f19553j, this.f19555k);
            if (z != this.f19555k) {
                m9684p0();
            }
            this.f19557l.setText(C1066a.m22946c().m22939j(getContext().getString(C2581j.f11146d, Integer.valueOf(i), Integer.valueOf(this.f19553j))));
        }
        if (this.f19545f == null || z == this.f19555k) {
            return;
        }
        m9662u0(false);
        m9741E0();
        m9680r0();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f19545f;
        if (editText != null) {
            Rect rect = this.f19528P;
            C4926c.m10311a(this, editText, rect);
            m9692l0(rect);
            if (!this.f19585z) {
                return;
            }
            this.f19514G0.m10350a0(this.f19545f.getTextSize());
            int gravity = this.f19545f.getGravity();
            this.f19514G0.m10360R((gravity & (-113)) | 48);
            this.f19514G0.m10352Z(gravity);
            this.f19514G0.m10364N(m9681r(rect));
            this.f19514G0.m10356V(m9663u(rect));
            this.f19514G0.m10367K();
            if (!m9750A() || this.f19512F0) {
                return;
            }
            m9726T();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean m9678s0 = m9678s0();
        boolean m9682q0 = m9682q0();
        if (m9678s0 || m9682q0) {
            this.f19545f.post(new RunnableC5065c());
        }
        m9658w0();
        m9652z0();
        m9745C0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C5070h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C5070h c5070h = (C5070h) parcelable;
        super.onRestoreInstanceState(c5070h.m22495n());
        setError(c5070h.f19592c);
        if (c5070h.f19593d) {
            this.f19550h0.post(new RunnableC5064b());
        }
        setHint(c5070h.f19594e);
        setHelperText(c5070h.f19595f);
        setPlaceholderText(c5070h.f19596g);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C5070h c5070h = new C5070h(super.onSaveInstanceState());
        if (this.f19549h.m9571k()) {
            c5070h.f19592c = getError();
        }
        c5070h.f19593d = m9737I() && this.f19550h0.isChecked();
        c5070h.f19594e = getHint();
        c5070h.f19595f = getHelperText();
        c5070h.f19596g = getPlaceholderText();
        return c5070h;
    }

    /* renamed from: r0 */
    public void m9680r0() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f19545f;
        if (editText == null || this.f19517I != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (C0268r.m26580a(background)) {
            background = background.mutate();
        }
        if (this.f19549h.m9571k()) {
            currentTextColor = this.f19549h.m9567o();
        } else if (!this.f19555k || (textView = this.f19557l) == null) {
            C0485a.m25587c(background);
            this.f19545f.refreshDrawableState();
            return;
        } else {
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(C0240g.m26768e(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f19527O != i) {
            this.f19527O = i;
            this.f19504A0 = i;
            this.f19508C0 = i;
            this.f19510D0 = i;
            m9697j();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(C0464b.m25682b(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f19504A0 = defaultColor;
        this.f19527O = defaultColor;
        this.f19506B0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f19508C0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f19510D0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        m9697j();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.f19517I) {
            return;
        }
        this.f19517I = i;
        if (this.f19545f == null) {
            return;
        }
        m9727S();
    }

    public void setBoxStrokeColor(int i) {
        if (this.f19584y0 != i) {
            this.f19584y0 = i;
            m9741E0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.f19584y0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            m9741E0();
        }
        this.f19580w0 = colorStateList.getDefaultColor();
        this.f19511E0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f19582x0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        defaultColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f19584y0 = defaultColor;
        m9741E0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f19586z0 != colorStateList) {
            this.f19586z0 = colorStateList;
            m9741E0();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.f19523L = i;
        m9741E0();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.f19525M = i;
        m9741E0();
    }

    /* renamed from: setBoxStrokeWidthFocusedResource */
    public void m9677x2cdc3940(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.f19551i != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f19557l = appCompatTextView;
                appCompatTextView.setId(C2577f.f11073b0);
                Typeface typeface = this.f19531S;
                if (typeface != null) {
                    this.f19557l.setTypeface(typeface);
                }
                this.f19557l.setMaxLines(1);
                this.f19549h.m9578d(this.f19557l, 2);
                C1143h.m22694d((ViewGroup.MarginLayoutParams) this.f19557l.getLayoutParams(), getResources().getDimensionPixelOffset(C2575d.f11026r0));
                m9684p0();
                m9690m0();
            } else {
                this.f19549h.m9556z(this.f19557l, 2);
                this.f19557l = null;
            }
            this.f19551i = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f19553j != i) {
            if (i <= 0) {
                i = -1;
            }
            this.f19553j = i;
            if (!this.f19551i) {
                return;
            }
            m9690m0();
        }
    }

    /* renamed from: setCounterOverflowTextAppearance */
    public void m9676xb31f61ed(int i) {
        if (this.f19559m != i) {
            this.f19559m = i;
            m9684p0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f19575u != colorStateList) {
            this.f19575u = colorStateList;
            m9684p0();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f19561n != i) {
            this.f19561n = i;
            m9684p0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f19573t != colorStateList) {
            this.f19573t = colorStateList;
            m9684p0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f19576u0 = colorStateList;
        this.f19578v0 = colorStateList;
        if (this.f19545f != null) {
            m9662u0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m9725U(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f19550h0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f19550h0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f19550h0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? C0881a.m23785d(getContext(), i) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f19550h0.setImageDrawable(drawable);
        m9724V();
    }

    public void setEndIconMode(int i) {
        int i2 = this.f19546f0;
        this.f19546f0 = i;
        m9746C(i2);
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().mo9599b(this.f19517I)) {
            getEndIconDelegate().mo9555a();
            m9691m();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.f19517I + " is not supported by the end icon mode " + i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        m9714c0(this.f19550h0, onClickListener, this.f19568q0);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f19568q0 = onLongClickListener;
        m9712d0(this.f19550h0, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f19554j0 != colorStateList) {
            this.f19554j0 = colorStateList;
            this.f19556k0 = true;
            m9691m();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f19558l0 != mode) {
            this.f19558l0 = mode;
            this.f19560m0 = true;
            m9691m();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (m9735K() != z) {
            this.f19550h0.setVisibility(z ? 0 : 8);
            m9745C0();
            m9682q0();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f19549h.m9558x()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            setErrorEnabled(true);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.f19549h.m9584M(charSequence);
        } else {
            this.f19549h.m9562t();
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f19549h.m9595B(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.f19549h.m9594C(z);
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? C0881a.m23785d(getContext(), i) : null);
        m9723W();
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f19572s0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f19549h.m9558x());
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        m9714c0(this.f19572s0, onClickListener, this.f19570r0);
    }

    /* renamed from: setErrorIconOnLongClickListener */
    public void m9675x50e6a42(View.OnLongClickListener onLongClickListener) {
        this.f19570r0 = onLongClickListener;
        m9712d0(this.f19572s0, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f19574t0 = colorStateList;
        Drawable drawable = this.f19572s0.getDrawable();
        if (drawable != null) {
            drawable = C0485a.m25572r(drawable).mutate();
            C0485a.m25575o(drawable, colorStateList);
        }
        if (this.f19572s0.getDrawable() != drawable) {
            this.f19572s0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f19572s0.getDrawable();
        if (drawable != null) {
            drawable = C0485a.m25572r(drawable).mutate();
            C0485a.m25574p(drawable, mode);
        }
        if (this.f19572s0.getDrawable() != drawable) {
            this.f19572s0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i) {
        this.f19549h.m9593D(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f19549h.m9592E(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.f19516H0 != z) {
            this.f19516H0 = z;
            m9662u0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (!m9733M()) {
                return;
            }
            setHelperTextEnabled(false);
            return;
        }
        if (!m9733M()) {
            setHelperTextEnabled(true);
        }
        this.f19549h.m9583N(charSequence);
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f19549h.m9589H(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.f19549h.m9590G(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.f19549h.m9591F(i);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f19585z) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.f19518I0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.f19585z) {
            this.f19585z = z;
            if (!z) {
                this.f19505B = false;
                if (!TextUtils.isEmpty(this.f19503A) && TextUtils.isEmpty(this.f19545f.getHint())) {
                    this.f19545f.setHint(this.f19503A);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f19545f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f19503A)) {
                        setHint(hint);
                    }
                    this.f19545f.setHint((CharSequence) null);
                }
                this.f19505B = true;
            }
            if (this.f19545f == null) {
                return;
            }
            m9664t0();
        }
    }

    public void setHintTextAppearance(int i) {
        this.f19514G0.m10363O(i);
        this.f19578v0 = this.f19514G0.m10326n();
        if (this.f19545f != null) {
            m9662u0(false);
            m9664t0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f19578v0 != colorStateList) {
            if (this.f19576u0 == null) {
                this.f19514G0.m10361Q(colorStateList);
            }
            this.f19578v0 = colorStateList;
            if (this.f19545f == null) {
                return;
            }
            m9662u0(false);
        }
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleContentDescription */
    public void m9674x8bf4ab66(int i) {
        m9673x8bf4ab66(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleContentDescription */
    public void m9673x8bf4ab66(CharSequence charSequence) {
        this.f19550h0.setContentDescription(charSequence);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleDrawable */
    public void m9672x4088aa01(int i) {
        m9671x4088aa01(i != 0 ? C0881a.m23785d(getContext(), i) : null);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleDrawable */
    public void m9671x4088aa01(Drawable drawable) {
        this.f19550h0.setImageDrawable(drawable);
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleEnabled */
    public void m9670x9337297e(boolean z) {
        if (z && this.f19546f0 != 1) {
            setEndIconMode(1);
        } else if (z) {
        } else {
            setEndIconMode(0);
        }
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleTintList */
    public void m9669xf87eab9c(ColorStateList colorStateList) {
        this.f19554j0 = colorStateList;
        this.f19556k0 = true;
        m9691m();
    }

    @Deprecated
    /* renamed from: setPasswordVisibilityToggleTintMode */
    public void m9668xf87f34a1(PorterDuff.Mode mode) {
        this.f19558l0 = mode;
        this.f19560m0 = true;
        m9691m();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (!this.f19565p || !TextUtils.isEmpty(charSequence)) {
            if (!this.f19565p) {
                setPlaceholderTextEnabled(true);
            }
            this.f19563o = charSequence;
        } else {
            setPlaceholderTextEnabled(false);
        }
        m9656x0();
    }

    public void setPlaceholderTextAppearance(int i) {
        this.f19571s = i;
        TextView textView = this.f19567q;
        if (textView != null) {
            C0507i.m25457q(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f19569r != colorStateList) {
            this.f19569r = colorStateList;
            TextView textView = this.f19567q;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f19577v = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f19579w.setText(charSequence);
        m9749A0();
    }

    public void setPrefixTextAppearance(int i) {
        C0507i.m25457q(this.f19579w, i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f19579w.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.f19532T.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.f19532T.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? C0881a.m23785d(getContext(), i) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f19532T.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            m9721Y();
            return;
        }
        setStartIconVisible(false);
        setStartIconOnClickListener(null);
        m9667x84472a8(null);
        setStartIconContentDescription((CharSequence) null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        m9714c0(this.f19532T, onClickListener, this.f19542d0);
    }

    /* renamed from: setStartIconOnLongClickListener */
    public void m9667x84472a8(View.OnLongClickListener onLongClickListener) {
        this.f19542d0 = onLongClickListener;
        m9712d0(this.f19532T, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.f19533U != colorStateList) {
            this.f19533U = colorStateList;
            this.f19534V = true;
            m9687o();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f19535W != mode) {
            this.f19535W = mode;
            this.f19536a0 = true;
            m9687o();
        }
    }

    public void setStartIconVisible(boolean z) {
        if (m9729Q() != z) {
            this.f19532T.setVisibility(z ? 0 : 8);
            m9652z0();
            m9682q0();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f19581x = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f19583y.setText(charSequence);
        m9743D0();
    }

    public void setSuffixTextAppearance(int i) {
        C0507i.m25457q(this.f19583y, i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f19583y.setTextColor(colorStateList);
    }

    /* renamed from: setTextInputAccessibilityDelegate */
    public void m9666x6c63f358(C5067e c5067e) {
        EditText editText = this.f19545f;
        if (editText != null) {
            C1158w.m22574n0(editText, c5067e);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f19531S) {
            this.f19531S = typeface;
            this.f19514G0.m10330k0(typeface);
            this.f19549h.m9587J(typeface);
            TextView textView = this.f19557l;
            if (textView == null) {
                return;
            }
            textView.setTypeface(typeface);
        }
    }

    /* renamed from: u0 */
    public void m9662u0(boolean z) {
        m9660v0(z, false);
    }
}
