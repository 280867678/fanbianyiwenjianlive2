package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.internal.C4889s;
import com.p380uc.crashsdk.export.LogType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p006b.p028g.p032f.C1036a;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.AbstractC1125f;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p042i.p043a.AbstractC1171a;
import p006b.p042i.p044b.C1182c;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2614m;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC0422c<V> {

    /* renamed from: a */
    private static final int f18202a = C2558k.f11162j;

    /* renamed from: A */
    int f18203A;

    /* renamed from: B */
    C1182c f18204B;

    /* renamed from: C */
    private boolean f18205C;

    /* renamed from: D */
    private int f18206D;

    /* renamed from: E */
    private boolean f18207E;

    /* renamed from: F */
    private int f18208F;

    /* renamed from: G */
    int f18209G;

    /* renamed from: H */
    int f18210H;

    /* renamed from: I */
    WeakReference<V> f18211I;

    /* renamed from: J */
    WeakReference<View> f18212J;

    /* renamed from: K */
    private final ArrayList<AbstractC4713f> f18213K;

    /* renamed from: L */
    private VelocityTracker f18214L;

    /* renamed from: M */
    int f18215M;

    /* renamed from: N */
    private int f18216N;

    /* renamed from: O */
    boolean f18217O;

    /* renamed from: P */
    private Map<View, Integer> f18218P;

    /* renamed from: Q */
    private int f18219Q;

    /* renamed from: R */
    private final C1182c.AbstractC1185c f18220R;

    /* renamed from: b */
    private int f18221b;

    /* renamed from: c */
    private boolean f18222c;

    /* renamed from: d */
    private boolean f18223d;

    /* renamed from: e */
    private float f18224e;

    /* renamed from: f */
    private int f18225f;

    /* renamed from: g */
    private boolean f18226g;

    /* renamed from: h */
    private int f18227h;

    /* renamed from: i */
    private int f18228i;

    /* renamed from: j */
    private boolean f18229j;

    /* renamed from: k */
    private C2606h f18230k;

    /* renamed from: l */
    private int f18231l;

    /* renamed from: m */
    private boolean f18232m;

    /* renamed from: n */
    private C2614m f18233n;

    /* renamed from: o */
    private boolean f18234o;

    /* renamed from: p */
    private BottomSheetBehavior<V>.RunnableC4716h f18235p;

    /* renamed from: q */
    private ValueAnimator f18236q;

    /* renamed from: r */
    int f18237r;

    /* renamed from: s */
    int f18238s;

    /* renamed from: t */
    int f18239t;

    /* renamed from: u */
    float f18240u;

    /* renamed from: v */
    int f18241v;

    /* renamed from: w */
    float f18242w;

    /* renamed from: x */
    boolean f18243x;

    /* renamed from: y */
    private boolean f18244y;

    /* renamed from: z */
    private boolean f18245z;

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    /* loaded from: classes.dex */
    public class RunnableC4708a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f18246a;

        /* renamed from: b */
        final /* synthetic */ int f18247b;

        RunnableC4708a(View view, int i) {
            BottomSheetBehavior.this = r1;
            this.f18246a = view;
            this.f18247b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m10217t0(this.f18246a, this.f18247b);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    /* loaded from: classes.dex */
    public class C4709b implements ValueAnimator.AnimatorUpdateListener {
        C4709b() {
            BottomSheetBehavior.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f18230k != null) {
                BottomSheetBehavior.this.f18230k.m16583b0(floatValue);
            }
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    /* loaded from: classes.dex */
    public class C4710c implements C4889s.AbstractC4893d {
        C4710c() {
            BottomSheetBehavior.this = r1;
        }

        @Override // com.google.android.material.internal.C4889s.AbstractC4893d
        /* renamed from: a */
        public C1102e0 mo9284a(View view, C1102e0 c1102e0, C4889s.C4894e c4894e) {
            BottomSheetBehavior.this.f18231l = c1102e0.m21793d().f5510e;
            BottomSheetBehavior.this.m10264A0(false);
            return c1102e0;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    /* loaded from: classes.dex */
    class C4711d extends C1182c.AbstractC1185c {
        C4711d() {
            BottomSheetBehavior.this = r1;
        }

        /* renamed from: n */
        private boolean m10201n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f18210H + bottomSheetBehavior.m10243X()) / 2;
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: a */
        public int mo10208a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: b */
        public int mo10207b(View view, int i, int i2) {
            int m10243X = BottomSheetBehavior.this.m10243X();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return C1036a.m21947b(i, m10243X, bottomSheetBehavior.f18243x ? bottomSheetBehavior.f18210H : bottomSheetBehavior.f18241v);
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: e */
        public int mo10206e(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.f18243x ? bottomSheetBehavior.f18210H : bottomSheetBehavior.f18241v;
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: j */
        public void mo10205j(int i) {
            if (i != 1 || !BottomSheetBehavior.this.f18245z) {
                return;
            }
            BottomSheetBehavior.this.m10220r0(1);
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: k */
        public void mo10204k(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.m10246U(i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
            if (java.lang.Math.abs(r7.getTop() - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18237r) < java.lang.Math.abs(r7.getTop() - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18239t)) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
            r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18237r;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b1, code lost:
            if (java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18239t) < java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18241v)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d8, code lost:
            if (java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18238s) < java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18241v)) goto L5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00ea, code lost:
            if (r8 < java.lang.Math.abs(r8 - r9.f18241v)) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00fc, code lost:
            if (java.lang.Math.abs(r8 - r0) < java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18241v)) goto L31;
         */
        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo10203l(View view, float f, float f2) {
            int i;
            int i2 = 4;
            if (f2 < 0.0f) {
                if (!BottomSheetBehavior.this.f18222c) {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    int i3 = bottomSheetBehavior.f18239t;
                    if (top > i3) {
                        i = i3;
                        i2 = 6;
                    } else {
                        i = bottomSheetBehavior.f18237r;
                        i2 = 3;
                    }
                }
                i = BottomSheetBehavior.this.f18238s;
                i2 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                if (!bottomSheetBehavior2.f18243x || !bottomSheetBehavior2.m10215v0(view, f2)) {
                    if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                        int top2 = view.getTop();
                        if (!BottomSheetBehavior.this.f18222c) {
                            BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                            int i4 = bottomSheetBehavior3.f18239t;
                            if (top2 < i4) {
                            }
                            i = BottomSheetBehavior.this.f18239t;
                            i2 = 6;
                        }
                        i = BottomSheetBehavior.this.f18241v;
                    } else {
                        if (!BottomSheetBehavior.this.f18222c) {
                            int top3 = view.getTop();
                        }
                        i = BottomSheetBehavior.this.f18241v;
                    }
                } else if ((Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) && !m10201n(view)) {
                    if (!BottomSheetBehavior.this.f18222c) {
                    }
                    i = BottomSheetBehavior.this.f18238s;
                    i2 = 3;
                } else {
                    i = BottomSheetBehavior.this.f18210H;
                    i2 = 5;
                }
            }
            BottomSheetBehavior.this.m10214w0(view, i2, i, true);
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: m */
        public boolean mo10202m(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.f18203A;
            if (i2 != 1 && !bottomSheetBehavior.f18217O) {
                if (i2 == 3 && bottomSheetBehavior.f18215M == i) {
                    WeakReference<View> weakReference = bottomSheetBehavior.f18212J;
                    View view2 = weakReference != null ? weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                WeakReference<V> weakReference2 = BottomSheetBehavior.this.f18211I;
                return weakReference2 != null && weakReference2.get() == view;
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    /* loaded from: classes.dex */
    public class C4712e implements AbstractC1125f {

        /* renamed from: a */
        final /* synthetic */ int f18252a;

        C4712e(int i) {
            BottomSheetBehavior.this = r1;
            this.f18252a = i;
        }

        @Override // p006b.p028g.p038l.p039f0.AbstractC1125f
        /* renamed from: a */
        public boolean mo10200a(View view, AbstractC1125f.AbstractC1126a abstractC1126a) {
            BottomSheetBehavior.this.m10221q0(this.f18252a);
            return true;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4713f {
        /* renamed from: a */
        public abstract void mo10183a(View view, float f);

        /* renamed from: b */
        public abstract void mo10182b(View view, int i);
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g */
    /* loaded from: classes.dex */
    public static class C4714g extends AbstractC1171a {
        public static final Parcelable.Creator<C4714g> CREATOR = new C4715a();

        /* renamed from: c */
        final int f18254c;

        /* renamed from: d */
        int f18255d;

        /* renamed from: e */
        boolean f18256e;

        /* renamed from: f */
        boolean f18257f;

        /* renamed from: g */
        boolean f18258g;

        /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g$a */
        /* loaded from: classes.dex */
        static class C4715a implements Parcelable.ClassLoaderCreator<C4714g> {
            C4715a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4714g createFromParcel(Parcel parcel) {
                return new C4714g(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4714g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4714g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4714g[] newArray(int i) {
                return new C4714g[i];
            }
        }

        public C4714g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18254c = parcel.readInt();
            this.f18255d = parcel.readInt();
            boolean z = false;
            this.f18256e = parcel.readInt() == 1;
            this.f18257f = parcel.readInt() == 1;
            this.f18258g = parcel.readInt() == 1 ? true : z;
        }

        public C4714g(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f18254c = bottomSheetBehavior.f18203A;
            this.f18255d = ((BottomSheetBehavior) bottomSheetBehavior).f18225f;
            this.f18256e = ((BottomSheetBehavior) bottomSheetBehavior).f18222c;
            this.f18257f = bottomSheetBehavior.f18243x;
            this.f18258g = ((BottomSheetBehavior) bottomSheetBehavior).f18244y;
        }

        @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18254c);
            parcel.writeInt(this.f18255d);
            parcel.writeInt(this.f18256e ? 1 : 0);
            parcel.writeInt(this.f18257f ? 1 : 0);
            parcel.writeInt(this.f18258g ? 1 : 0);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$h */
    /* loaded from: classes.dex */
    public class RunnableC4716h implements Runnable {

        /* renamed from: a */
        private final View f18259a;

        /* renamed from: b */
        private boolean f18260b;

        /* renamed from: c */
        int f18261c;

        RunnableC4716h(View view, int i) {
            BottomSheetBehavior.this = r1;
            this.f18259a = view;
            this.f18261c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1182c c1182c = BottomSheetBehavior.this.f18204B;
            if (c1182c == null || !c1182c.m21360n(true)) {
                BottomSheetBehavior.this.m10220r0(this.f18261c);
            } else {
                C1150w.m21545f0(this.f18259a, this);
            }
            this.f18260b = false;
        }
    }

    public BottomSheetBehavior() {
        this.f18221b = 0;
        this.f18222c = true;
        this.f18223d = false;
        this.f18235p = null;
        this.f18240u = 0.5f;
        this.f18242w = -1.0f;
        this.f18245z = true;
        this.f18203A = 4;
        this.f18213K = new ArrayList<>();
        this.f18219Q = -1;
        this.f18220R = new C4711d();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i;
        this.f18221b = 0;
        this.f18222c = true;
        this.f18223d = false;
        this.f18235p = null;
        this.f18240u = 0.5f;
        this.f18242w = -1.0f;
        this.f18245z = true;
        this.f18203A = 4;
        this.f18213K = new ArrayList<>();
        this.f18219Q = -1;
        this.f18220R = new C4711d();
        this.f18228i = context.getResources().getDimensionPixelSize(C2551d.f10968c0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11643s0);
        this.f18229j = obtainStyledAttributes.hasValue(C2559l.f11224E0);
        int i2 = C2559l.f11665u0;
        boolean hasValue = obtainStyledAttributes.hasValue(i2);
        if (hasValue) {
            m10248S(context, attributeSet, hasValue, C2587c.m16646a(context, obtainStyledAttributes, i2));
        } else {
            m10249R(context, attributeSet, hasValue);
        }
        m10247T();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f18242w = obtainStyledAttributes.getDimension(C2559l.f11654t0, -1.0f);
        }
        int i3 = C2559l.f11180A0;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i3);
        if (peekValue == null || (i = peekValue.data) != -1) {
            m10227m0(obtainStyledAttributes.getDimensionPixelSize(i3, -1));
        } else {
            m10227m0(i);
        }
        m10228l0(obtainStyledAttributes.getBoolean(C2559l.f11720z0, false));
        m10230j0(obtainStyledAttributes.getBoolean(C2559l.f11213D0, false));
        m10232i0(obtainStyledAttributes.getBoolean(C2559l.f11698x0, true));
        m10223p0(obtainStyledAttributes.getBoolean(C2559l.f11202C0, false));
        m10234g0(obtainStyledAttributes.getBoolean(C2559l.f11676v0, true));
        m10224o0(obtainStyledAttributes.getInt(C2559l.f11191B0, 0));
        m10229k0(obtainStyledAttributes.getFloat(C2559l.f11709y0, 0.5f));
        int i4 = C2559l.f11687w0;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i4);
        m10233h0((peekValue2 == null || peekValue2.type != 16) ? obtainStyledAttributes.getDimensionPixelOffset(i4, 0) : peekValue2.data);
        obtainStyledAttributes.recycle();
        this.f18224e = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* renamed from: A0 */
    public void m10264A0(boolean z) {
        V v;
        if (this.f18211I != null) {
            m10253N();
            if (this.f18203A != 4 || (v = this.f18211I.get()) == null) {
                return;
            }
            if (z) {
                m10216u0(this.f18203A);
            } else {
                v.requestLayout();
            }
        }
    }

    /* renamed from: L */
    private int m10255L(V v, int i, int i2) {
        return C1150w.m21554b(v, v.getResources().getString(i), m10250Q(i2));
    }

    /* renamed from: N */
    private void m10253N() {
        int m10251P = m10251P();
        if (this.f18222c) {
            this.f18241v = Math.max(this.f18210H - m10251P, this.f18238s);
        } else {
            this.f18241v = this.f18210H - m10251P;
        }
    }

    /* renamed from: O */
    private void m10252O() {
        this.f18239t = (int) (this.f18210H * (1.0f - this.f18240u));
    }

    /* renamed from: P */
    private int m10251P() {
        int i;
        return this.f18226g ? Math.min(Math.max(this.f18227h, this.f18210H - ((this.f18209G * 9) / 16)), this.f18208F) : (this.f18232m || (i = this.f18231l) <= 0) ? this.f18225f : Math.max(this.f18225f, i + this.f18228i);
    }

    /* renamed from: Q */
    private AbstractC1125f m10250Q(int i) {
        return new C4712e(i);
    }

    /* renamed from: R */
    private void m10249R(Context context, AttributeSet attributeSet, boolean z) {
        m10248S(context, attributeSet, z, null);
    }

    /* renamed from: S */
    private void m10248S(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.f18229j) {
            this.f18233n = C2614m.m16531e(context, attributeSet, C2549b.f10901g, f18202a).m16488m();
            C2606h c2606h = new C2606h(this.f18233n);
            this.f18230k = c2606h;
            c2606h.m16596P(context);
            if (z && colorStateList != null) {
                this.f18230k.m16585a0(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(16842801, typedValue, true);
            this.f18230k.setTint(typedValue.data);
        }
    }

    /* renamed from: T */
    private void m10247T() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f18236q = ofFloat;
        ofFloat.setDuration(500L);
        this.f18236q.addUpdateListener(new C4709b());
    }

    /* renamed from: W */
    public static <V extends View> BottomSheetBehavior<V> m10244W(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0425f) {
            CoordinatorLayout.AbstractC0422c m24767f = ((CoordinatorLayout.C0425f) layoutParams).m24767f();
            if (!(m24767f instanceof BottomSheetBehavior)) {
                throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
            }
            return (BottomSheetBehavior) m24767f;
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    /* renamed from: Z */
    private float m10241Z() {
        VelocityTracker velocityTracker = this.f18214L;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f18224e);
        return this.f18214L.getYVelocity(this.f18215M);
    }

    /* renamed from: d0 */
    private void m10237d0(V v, C1116c.C1117a c1117a, int i) {
        C1150w.m21537j0(v, c1117a, null, m10250Q(i));
    }

    /* renamed from: e0 */
    private void m10236e0() {
        this.f18215M = -1;
        VelocityTracker velocityTracker = this.f18214L;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f18214L = null;
        }
    }

    /* renamed from: f0 */
    private void m10235f0(C4714g c4714g) {
        int i = this.f18221b;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.f18225f = c4714g.f18255d;
        }
        if (i == -1 || (i & 2) == 2) {
            this.f18222c = c4714g.f18256e;
        }
        if (i == -1 || (i & 4) == 4) {
            this.f18243x = c4714g.f18257f;
        }
        if (i != -1 && (i & 8) != 8) {
            return;
        }
        this.f18244y = c4714g.f18258g;
    }

    /* renamed from: s0 */
    private void m10219s0(View view) {
        if (Build.VERSION.SDK_INT < 29 || m10240a0() || this.f18226g) {
            return;
        }
        C4889s.m9293b(view, new C4710c());
    }

    /* renamed from: u0 */
    private void m10216u0(int i) {
        V v = this.f18211I.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent == null || !parent.isLayoutRequested() || !C1150w.m21567R(v)) {
            m10217t0(v, i);
        } else {
            v.post(new RunnableC4708a(v, i));
        }
    }

    /* renamed from: x0 */
    private void m10212x0() {
        V v;
        C1116c.C1117a c1117a;
        WeakReference<V> weakReference = this.f18211I;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        C1150w.m21541h0(v, 524288);
        C1150w.m21541h0(v, 262144);
        C1150w.m21541h0(v, LogType.ANR);
        int i = this.f18219Q;
        if (i != -1) {
            C1150w.m21541h0(v, i);
        }
        int i2 = 6;
        if (this.f18203A != 6) {
            this.f18219Q = m10255L(v, C2557j.f11115a, 6);
        }
        if (this.f18243x && this.f18203A != 5) {
            m10237d0(v, C1116c.C1117a.f5753u, 5);
        }
        int i3 = this.f18203A;
        if (i3 == 3) {
            if (this.f18222c) {
                i2 = 4;
            }
            c1117a = C1116c.C1117a.f5752t;
        } else if (i3 != 4) {
            if (i3 != 6) {
                return;
            }
            m10237d0(v, C1116c.C1117a.f5752t, 4);
            m10237d0(v, C1116c.C1117a.f5751s, 3);
            return;
        } else {
            if (this.f18222c) {
                i2 = 3;
            }
            c1117a = C1116c.C1117a.f5751s;
        }
        m10237d0(v, c1117a, i2);
    }

    /* renamed from: y0 */
    private void m10210y0(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.f18234o == z) {
            return;
        }
        this.f18234o = z;
        if (this.f18230k == null || (valueAnimator = this.f18236q) == null) {
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f18236q.reverse();
            return;
        }
        float f = z ? 0.0f : 1.0f;
        this.f18236q.setFloatValues(1.0f - f, f);
        this.f18236q.start();
    }

    /* renamed from: z0 */
    private void m10209z0(boolean z) {
        Map<View, Integer> map;
        int intValue;
        WeakReference<V> weakReference = this.f18211I;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
        int childCount = coordinatorLayout.getChildCount();
        if (Build.VERSION.SDK_INT >= 16 && z) {
            if (this.f18218P != null) {
                return;
            }
            this.f18218P = new HashMap(childCount);
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if (childAt != this.f18211I.get()) {
                if (z) {
                    if (Build.VERSION.SDK_INT >= 16) {
                        this.f18218P.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                    if (this.f18223d) {
                        intValue = 4;
                        C1150w.m21507y0(childAt, intValue);
                    }
                } else if (this.f18223d && (map = this.f18218P) != null && map.containsKey(childAt)) {
                    intValue = this.f18218P.get(childAt).intValue();
                    C1150w.m21507y0(childAt, intValue);
                }
            }
        }
        if (!z) {
            this.f18218P = null;
        } else if (this.f18223d) {
            this.f18211I.get().sendAccessibilityEvent(8);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: A */
    public boolean mo10265A(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.f18206D = 0;
        this.f18207E = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
        if (java.lang.Math.abs(r3 - r2.f18238s) < java.lang.Math.abs(r3 - r2.f18241v)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
        if (r3 < java.lang.Math.abs(r3 - r2.f18241v)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0088, code lost:
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.f18241v)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
        if (java.lang.Math.abs(r3 - r2.f18239t) < java.lang.Math.abs(r3 - r2.f18241v)) goto L40;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo10263C(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int i2;
        int i3 = 3;
        if (v.getTop() == m10243X()) {
            m10220r0(3);
            return;
        }
        WeakReference<View> weakReference = this.f18212J;
        if (weakReference == null || view != weakReference.get() || !this.f18207E) {
            return;
        }
        if (this.f18206D > 0) {
            if (!this.f18222c) {
                int top = v.getTop();
                int i4 = this.f18239t;
                if (top > i4) {
                    i2 = i4;
                    i3 = 6;
                }
                i2 = this.f18237r;
            }
            i2 = this.f18238s;
        } else if (this.f18243x && m10215v0(v, m10241Z())) {
            i2 = this.f18210H;
            i3 = 5;
        } else if (this.f18206D == 0) {
            int top2 = v.getTop();
            if (!this.f18222c) {
                int i5 = this.f18239t;
                if (top2 < i5) {
                }
                i2 = this.f18239t;
                i3 = 6;
            }
            i2 = this.f18241v;
            i3 = 4;
        } else {
            if (!this.f18222c) {
                int top3 = v.getTop();
            }
            i2 = this.f18241v;
            i3 = 4;
        }
        m10214w0(v, i3, i2, false);
        this.f18207E = false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: D */
    public boolean mo8490D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f18203A == 1 && actionMasked == 0) {
            return true;
        }
        C1182c c1182c = this.f18204B;
        if (c1182c != null) {
            c1182c.m21385F(motionEvent);
        }
        if (actionMasked == 0) {
            m10236e0();
        }
        if (this.f18214L == null) {
            this.f18214L = VelocityTracker.obtain();
        }
        this.f18214L.addMovement(motionEvent);
        if (this.f18204B != null && actionMasked == 2 && !this.f18205C && Math.abs(this.f18216N - motionEvent.getY()) > this.f18204B.m21348z()) {
            this.f18204B.m21371c(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f18205C;
    }

    /* renamed from: M */
    public void m10254M(AbstractC4713f abstractC4713f) {
        if (!this.f18213K.contains(abstractC4713f)) {
            this.f18213K.add(abstractC4713f);
        }
    }

    /* renamed from: U */
    void m10246U(int i) {
        float f;
        float f2;
        V v = this.f18211I.get();
        if (v == null || this.f18213K.isEmpty()) {
            return;
        }
        int i2 = this.f18241v;
        if (i > i2 || i2 == m10243X()) {
            int i3 = this.f18241v;
            f = i3 - i;
            f2 = this.f18210H - i3;
        } else {
            int i4 = this.f18241v;
            f = i4 - i;
            f2 = i4 - m10243X();
        }
        float f3 = f / f2;
        for (int i5 = 0; i5 < this.f18213K.size(); i5++) {
            this.f18213K.get(i5).mo10183a(v, f3);
        }
    }

    /* renamed from: V */
    View m10245V(View view) {
        if (C1150w.m21563T(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View m10245V = m10245V(viewGroup.getChildAt(i));
            if (m10245V != null) {
                return m10245V;
            }
        }
        return null;
    }

    /* renamed from: X */
    public int m10243X() {
        return this.f18222c ? this.f18238s : this.f18237r;
    }

    /* renamed from: Y */
    public int m10242Y() {
        return this.f18203A;
    }

    /* renamed from: a0 */
    public boolean m10240a0() {
        return this.f18232m;
    }

    /* renamed from: b0 */
    public boolean m10239b0() {
        return this.f18243x;
    }

    /* renamed from: c0 */
    public void m10238c0(AbstractC4713f abstractC4713f) {
        this.f18213K.remove(abstractC4713f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: g */
    public void mo8491g(CoordinatorLayout.C0425f c0425f) {
        super.mo8491g(c0425f);
        this.f18211I = null;
        this.f18204B = null;
    }

    /* renamed from: g0 */
    public void m10234g0(boolean z) {
        this.f18245z = z;
    }

    /* renamed from: h0 */
    public void m10233h0(int i) {
        if (i >= 0) {
            this.f18237r = i;
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    /* renamed from: i0 */
    public void m10232i0(boolean z) {
        if (this.f18222c == z) {
            return;
        }
        this.f18222c = z;
        if (this.f18211I != null) {
            m10253N();
        }
        m10220r0((!this.f18222c || this.f18203A != 6) ? this.f18203A : 3);
        m10212x0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: j */
    public void mo10231j() {
        super.mo10231j();
        this.f18211I = null;
        this.f18204B = null;
    }

    /* renamed from: j0 */
    public void m10230j0(boolean z) {
        this.f18232m = z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: k */
    public boolean mo8995k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C1182c c1182c;
        if (!v.isShown() || !this.f18245z) {
            this.f18205C = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m10236e0();
        }
        if (this.f18214L == null) {
            this.f18214L = VelocityTracker.obtain();
        }
        this.f18214L.addMovement(motionEvent);
        View view = null;
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.f18216N = (int) motionEvent.getY();
            if (this.f18203A != 2) {
                WeakReference<View> weakReference = this.f18212J;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && coordinatorLayout.m24823F(view2, x, this.f18216N)) {
                    this.f18215M = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f18217O = true;
                }
            }
            this.f18205C = this.f18215M == -1 && !coordinatorLayout.m24823F(v, x, this.f18216N);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f18217O = false;
            this.f18215M = -1;
            if (this.f18205C) {
                this.f18205C = false;
                return false;
            }
        }
        if (!this.f18205C && (c1182c = this.f18204B) != null && c1182c.m21376O(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f18212J;
        if (weakReference2 != null) {
            view = weakReference2.get();
        }
        return actionMasked == 2 && view != null && !this.f18205C && this.f18203A != 1 && !coordinatorLayout.m24823F(view, (int) motionEvent.getX(), (int) motionEvent.getY()) && this.f18204B != null && Math.abs(((float) this.f18216N) - motionEvent.getY()) > ((float) this.f18204B.m21348z());
    }

    /* renamed from: k0 */
    public void m10229k0(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f18240u = f;
        if (this.f18211I == null) {
            return;
        }
        m10252O();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: l */
    public boolean mo8514l(CoordinatorLayout coordinatorLayout, V v, int i) {
        int i2;
        C2606h c2606h;
        if (C1150w.m21508y(coordinatorLayout) && !C1150w.m21508y(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.f18211I == null) {
            this.f18227h = coordinatorLayout.getResources().getDimensionPixelSize(C2551d.f10981j);
            m10219s0(v);
            this.f18211I = new WeakReference<>(v);
            if (this.f18229j && (c2606h = this.f18230k) != null) {
                C1150w.m21521r0(v, c2606h);
            }
            C2606h c2606h2 = this.f18230k;
            if (c2606h2 != null) {
                float f = this.f18242w;
                if (f == -1.0f) {
                    f = C1150w.m21512w(v);
                }
                c2606h2.m16586Z(f);
                boolean z = this.f18203A == 3;
                this.f18234o = z;
                this.f18230k.m16583b0(z ? 0.0f : 1.0f);
            }
            m10212x0();
            if (C1150w.m21506z(v) == 0) {
                C1150w.m21507y0(v, 1);
            }
        }
        if (this.f18204B == null) {
            this.f18204B = C1182c.m21358p(coordinatorLayout, this.f18220R);
        }
        int top = v.getTop();
        coordinatorLayout.m24816M(v, i);
        this.f18209G = coordinatorLayout.getWidth();
        this.f18210H = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.f18208F = height;
        this.f18238s = Math.max(0, this.f18210H - height);
        m10252O();
        m10253N();
        int i3 = this.f18203A;
        if (i3 == 3) {
            i2 = m10243X();
        } else if (i3 == 6) {
            i2 = this.f18239t;
        } else if (this.f18243x && i3 == 5) {
            i2 = this.f18210H;
        } else if (i3 != 4) {
            if (i3 == 1 || i3 == 2) {
                C1150w.m21558Y(v, top - v.getTop());
            }
            this.f18212J = new WeakReference<>(m10245V(v));
            return true;
        } else {
            i2 = this.f18241v;
        }
        C1150w.m21558Y(v, i2);
        this.f18212J = new WeakReference<>(m10245V(v));
        return true;
    }

    /* renamed from: l0 */
    public void m10228l0(boolean z) {
        if (this.f18243x != z) {
            this.f18243x = z;
            if (!z && this.f18203A == 5) {
                m10221q0(4);
            }
            m10212x0();
        }
    }

    /* renamed from: m0 */
    public void m10227m0(int i) {
        m10226n0(i, false);
    }

    /* renamed from: n0 */
    public final void m10226n0(int i, boolean z) {
        boolean z2 = true;
        if (i == -1) {
            if (!this.f18226g) {
                this.f18226g = true;
            }
            z2 = false;
        } else {
            if (this.f18226g || this.f18225f != i) {
                this.f18226g = false;
                this.f18225f = Math.max(0, i);
            }
            z2 = false;
        }
        if (z2) {
            m10264A0(z);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: o */
    public boolean mo10225o(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.f18212J;
        if (weakReference == null || view != weakReference.get()) {
            return false;
        }
        return this.f18203A != 3 || super.mo10225o(coordinatorLayout, v, view, f, f2);
    }

    /* renamed from: o0 */
    public void m10224o0(int i) {
        this.f18221b = i;
    }

    /* renamed from: p0 */
    public void m10223p0(boolean z) {
        this.f18244y = z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: q */
    public void mo10222q(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        int i4;
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f18212J;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i5 = top - i2;
        if (i2 > 0) {
            if (i5 < m10243X()) {
                iArr[1] = top - m10243X();
                C1150w.m21558Y(v, -iArr[1]);
                i4 = 3;
                m10220r0(i4);
            } else if (!this.f18245z) {
                return;
            } else {
                iArr[1] = i2;
                C1150w.m21558Y(v, -i2);
                m10220r0(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i6 = this.f18241v;
            if (i5 > i6 && !this.f18243x) {
                iArr[1] = top - i6;
                C1150w.m21558Y(v, -iArr[1]);
                i4 = 4;
                m10220r0(i4);
            } else if (!this.f18245z) {
                return;
            } else {
                iArr[1] = i2;
                C1150w.m21558Y(v, -i2);
                m10220r0(1);
            }
        }
        m10246U(v.getTop());
        this.f18206D = i2;
        this.f18207E = true;
    }

    /* renamed from: q0 */
    public void m10221q0(int i) {
        if (i == this.f18203A) {
            return;
        }
        if (this.f18211I != null) {
            m10216u0(i);
        } else if (i != 4 && i != 3 && i != 6 && (!this.f18243x || i != 5)) {
        } else {
            this.f18203A = i;
        }
    }

    /* renamed from: r0 */
    void m10220r0(int i) {
        V v;
        if (this.f18203A == i) {
            return;
        }
        this.f18203A = i;
        WeakReference<V> weakReference = this.f18211I;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            m10209z0(true);
        } else if (i == 6 || i == 5 || i == 4) {
            m10209z0(false);
        }
        m10210y0(i);
        for (int i2 = 0; i2 < this.f18213K.size(); i2++) {
            this.f18213K.get(i2).mo10182b(v, i);
        }
        m10212x0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: t */
    public void mo10218t(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    /* renamed from: t0 */
    void m10217t0(View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.f18241v;
        } else if (i == 6) {
            int i4 = this.f18239t;
            if (!this.f18222c || i4 > (i3 = this.f18238s)) {
                i2 = i4;
            } else {
                i2 = i3;
                i = 3;
            }
        } else if (i == 3) {
            i2 = m10243X();
        } else if (!this.f18243x || i != 5) {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        } else {
            i2 = this.f18210H;
        }
        m10214w0(view, i, i2, false);
    }

    /* renamed from: v0 */
    boolean m10215v0(View view, float f) {
        if (this.f18244y) {
            return true;
        }
        if (view.getTop() < this.f18241v) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.f18241v)) / ((float) m10251P()) > 0.5f;
    }

    /* renamed from: w0 */
    void m10214w0(View view, int i, int i2, boolean z) {
        C1182c c1182c = this.f18204B;
        if (!(c1182c != null && (!z ? c1182c.m21375P(view, view.getLeft(), i2) : c1182c.m21377N(view.getLeft(), i2)))) {
            m10220r0(i);
            return;
        }
        m10220r0(2);
        m10210y0(i);
        if (this.f18235p == null) {
            this.f18235p = new RunnableC4716h(view, i);
        }
        if (((RunnableC4716h) this.f18235p).f18260b) {
            this.f18235p.f18261c = i;
            return;
        }
        BottomSheetBehavior<V>.RunnableC4716h runnableC4716h = this.f18235p;
        runnableC4716h.f18261c = i;
        C1150w.m21545f0(view, runnableC4716h);
        ((RunnableC4716h) this.f18235p).f18260b = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: x */
    public void mo10213x(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        C4714g c4714g = (C4714g) parcelable;
        super.mo10213x(coordinatorLayout, v, c4714g.m21450l());
        m10235f0(c4714g);
        int i = c4714g.f18254c;
        if (i == 1 || i == 2) {
            i = 4;
        }
        this.f18203A = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: y */
    public Parcelable mo10211y(CoordinatorLayout coordinatorLayout, V v) {
        return new C4714g(super.mo10211y(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }
}
