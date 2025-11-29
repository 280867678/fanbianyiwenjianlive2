package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.core.graphics.drawable.C0485a;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.material.internal.AbstractC4961r;
import com.google.android.material.internal.C4926c;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.slider.AbstractC5006a;
import com.google.android.material.slider.AbstractC5007b;
import com.google.android.material.slider.AbstractC5008c;
import com.google.android.material.theme.p330a.C5108a;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p032f.C1044a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p044b.AbstractC1182a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2574c;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p169a0.C2571a;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p175r.C2603a;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* renamed from: com.google.android.material.slider.c */
/* loaded from: classes.dex */
public abstract class AbstractC5008c<S extends AbstractC5008c<S, L, T>, L extends AbstractC5006a<S>, T extends AbstractC5007b<S>> extends View {

    /* renamed from: a */
    private static final String f19259a = AbstractC5008c.class.getSimpleName();

    /* renamed from: b */
    static final int f19260b = C2582k.f11176H;

    /* renamed from: A */
    private int f19261A;

    /* renamed from: B */
    private int f19262B;

    /* renamed from: C */
    private int f19263C;

    /* renamed from: D */
    private float f19264D;

    /* renamed from: G */
    private MotionEvent f19265G;

    /* renamed from: H */
    private AbstractC5017d f19266H;

    /* renamed from: I */
    private boolean f19267I;

    /* renamed from: J */
    private float f19268J;

    /* renamed from: K */
    private float f19269K;

    /* renamed from: L */
    private ArrayList<Float> f19270L;

    /* renamed from: M */
    private int f19271M;

    /* renamed from: N */
    private int f19272N;

    /* renamed from: O */
    private float f19273O;

    /* renamed from: P */
    private float[] f19274P;

    /* renamed from: Q */
    private boolean f19275Q;

    /* renamed from: R */
    private int f19276R;

    /* renamed from: S */
    private boolean f19277S;

    /* renamed from: T */
    private boolean f19278T;

    /* renamed from: U */
    private boolean f19279U;

    /* renamed from: V */
    private ColorStateList f19280V;

    /* renamed from: W */
    private ColorStateList f19281W;

    /* renamed from: a0 */
    private ColorStateList f19282a0;

    /* renamed from: b0 */
    private ColorStateList f19283b0;

    /* renamed from: c */
    private final Paint f19284c;

    /* renamed from: c0 */
    private ColorStateList f19285c0;

    /* renamed from: d */
    private final Paint f19286d;

    /* renamed from: d0 */
    private final C2630h f19287d0;

    /* renamed from: e */
    private final Paint f19288e;

    /* renamed from: e0 */
    private float f19289e0;

    /* renamed from: f */
    private final Paint f19290f;

    /* renamed from: f0 */
    private int f19291f0;

    /* renamed from: g */
    private final Paint f19292g;

    /* renamed from: h */
    private final Paint f19293h;

    /* renamed from: i */
    private final C5013e f19294i;

    /* renamed from: j */
    private final AccessibilityManager f19295j;

    /* renamed from: k */
    private AbstractC5008c<S, L, T>.RunnableC5012d f19296k;

    /* renamed from: l */
    private final AbstractC5016g f19297l;

    /* renamed from: m */
    private final List<C2571a> f19298m;

    /* renamed from: n */
    private final List<L> f19299n;

    /* renamed from: o */
    private final List<T> f19300o;

    /* renamed from: p */
    private boolean f19301p;

    /* renamed from: q */
    private ValueAnimator f19302q;

    /* renamed from: r */
    private ValueAnimator f19303r;

    /* renamed from: s */
    private final int f19304s;

    /* renamed from: t */
    private int f19305t;

    /* renamed from: u */
    private int f19306u;

    /* renamed from: v */
    private int f19307v;

    /* renamed from: w */
    private int f19308w;

    /* renamed from: x */
    private int f19309x;

    /* renamed from: y */
    private int f19310y;

    /* renamed from: z */
    private int f19311z;

    /* renamed from: com.google.android.material.slider.c$a */
    /* loaded from: classes.dex */
    public class C5009a implements AbstractC5016g {

        /* renamed from: a */
        final /* synthetic */ AttributeSet f19312a;

        /* renamed from: b */
        final /* synthetic */ int f19313b;

        C5009a(AttributeSet attributeSet, int i) {
            AbstractC5008c.this = r1;
            this.f19312a = attributeSet;
            this.f19313b = i;
        }

        @Override // com.google.android.material.slider.AbstractC5008c.AbstractC5016g
        /* renamed from: a */
        public C2571a mo9957a() {
            TypedArray m10214h = C4956n.m10214h(AbstractC5008c.this.getContext(), this.f19312a, C2583l.f11677s6, this.f19313b, AbstractC5008c.f19260b, new int[0]);
            C2571a m10015R = AbstractC5008c.m10015R(AbstractC5008c.this.getContext(), m10214h);
            m10214h.recycle();
            return m10015R;
        }
    }

    /* renamed from: com.google.android.material.slider.c$b */
    /* loaded from: classes.dex */
    public class C5010b implements ValueAnimator.AnimatorUpdateListener {
        C5010b() {
            AbstractC5008c.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (C2571a c2571a : AbstractC5008c.this.f19298m) {
                c2571a.m17792B0(floatValue);
            }
            C1158w.m22594d0(AbstractC5008c.this);
        }
    }

    /* renamed from: com.google.android.material.slider.c$c */
    /* loaded from: classes.dex */
    public class C5011c extends AnimatorListenerAdapter {
        C5011c() {
            AbstractC5008c.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            for (C2571a c2571a : AbstractC5008c.this.f19298m) {
                C4962s.m10200e(AbstractC5008c.this).mo10205b(c2571a);
            }
        }
    }

    /* renamed from: com.google.android.material.slider.c$d */
    /* loaded from: classes.dex */
    public class RunnableC5012d implements Runnable {

        /* renamed from: a */
        int f19317a;

        private RunnableC5012d() {
            AbstractC5008c.this = r1;
            this.f19317a = -1;
        }

        /* synthetic */ RunnableC5012d(AbstractC5008c abstractC5008c, C5009a c5009a) {
            this();
        }

        /* renamed from: a */
        void m9965a(int i) {
            this.f19317a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC5008c.this.f19294i.m22475W(this.f19317a, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.slider.c$e */
    /* loaded from: classes.dex */
    public static class C5013e extends AbstractC1182a {

        /* renamed from: q */
        private final AbstractC5008c<?, ?, ?> f19319q;

        /* renamed from: r */
        Rect f19320r = new Rect();

        C5013e(AbstractC5008c<?, ?, ?> abstractC5008c) {
            super(abstractC5008c);
            this.f19319q = abstractC5008c;
        }

        /* renamed from: Y */
        private String m9960Y(int i) {
            Context context;
            int i2;
            if (i == this.f19319q.getValues().size() - 1) {
                context = this.f19319q.getContext();
                i2 = C2581j.f11155m;
            } else if (i != 0) {
                return "";
            } else {
                context = this.f19319q.getContext();
                i2 = C2581j.f11156n;
            }
            return context.getString(i2);
        }

        @Override // p006b.p042i.p044b.AbstractC1182a
        /* renamed from: B */
        protected int mo9964B(float f, float f2) {
            for (int i = 0; i < this.f19319q.getValues().size(); i++) {
                this.f19319q.m10001c0(i, this.f19320r);
                if (this.f19320r.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // p006b.p042i.p044b.AbstractC1182a
        /* renamed from: C */
        protected void mo9963C(List<Integer> list) {
            for (int i = 0; i < this.f19319q.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
            if (r4.f19319q.m10005a0(r5, r7.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) != false) goto L16;
         */
        @Override // p006b.p042i.p044b.AbstractC1182a
        /* renamed from: L */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected boolean mo9962L(int i, int i2, Bundle bundle) {
            if (!this.f19319q.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                }
                return false;
            }
            float m9984k = this.f19319q.m9984k(20);
            if (i2 == 8192) {
                m9984k = -m9984k;
            }
            if (this.f19319q.m10027F()) {
                m9984k = -m9984k;
            }
            if (!this.f19319q.m10005a0(i, C1044a.m22993a(this.f19319q.getValues().get(i).floatValue() + m9984k, this.f19319q.getValueFrom(), this.f19319q.getValueTo()))) {
                return false;
            }
            this.f19319q.m9999d0();
            this.f19319q.postInvalidate();
            m22489E(i);
            return true;
        }

        @Override // p006b.p042i.p044b.AbstractC1182a
        /* renamed from: P */
        protected void mo9961P(int i, C1124c c1124c) {
            c1124c.m22763b(C1124c.C1125a.f5714H);
            List<Float> values = this.f19319q.getValues();
            float floatValue = values.get(i).floatValue();
            float valueFrom = this.f19319q.getValueFrom();
            float valueTo = this.f19319q.getValueTo();
            if (this.f19319q.isEnabled()) {
                if (floatValue > valueFrom) {
                    c1124c.m22765a(8192);
                }
                if (floatValue < valueTo) {
                    c1124c.m22765a(4096);
                }
            }
            c1124c.m22722v0(C1124c.C1128d.m22706a(1, valueFrom, valueTo, floatValue));
            c1124c.m22760c0(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f19319q.getContentDescription() != null) {
                sb.append(this.f19319q.getContentDescription());
                sb.append(",");
            }
            if (values.size() > 1) {
                sb.append(m9960Y(i));
                sb.append(this.f19319q.m9967y(floatValue));
            }
            c1124c.m22752g0(sb.toString());
            this.f19319q.m10001c0(i, this.f19320r);
            c1124c.m22768X(this.f19320r);
        }
    }

    /* renamed from: com.google.android.material.slider.c$f */
    /* loaded from: classes.dex */
    public static class C5014f extends View.BaseSavedState {
        public static final Parcelable.Creator<C5014f> CREATOR = new C5015a();

        /* renamed from: a */
        float f19321a;

        /* renamed from: b */
        float f19322b;

        /* renamed from: c */
        ArrayList<Float> f19323c;

        /* renamed from: d */
        float f19324d;

        /* renamed from: e */
        boolean f19325e;

        /* renamed from: com.google.android.material.slider.c$f$a */
        /* loaded from: classes.dex */
        static class C5015a implements Parcelable.Creator<C5014f> {
            C5015a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C5014f createFromParcel(Parcel parcel) {
                return new C5014f(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C5014f[] newArray(int i) {
                return new C5014f[i];
            }
        }

        private C5014f(Parcel parcel) {
            super(parcel);
            this.f19321a = parcel.readFloat();
            this.f19322b = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.f19323c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f19324d = parcel.readFloat();
            this.f19325e = parcel.createBooleanArray()[0];
        }

        /* synthetic */ C5014f(Parcel parcel, C5009a c5009a) {
            this(parcel);
        }

        C5014f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.f19321a);
            parcel.writeFloat(this.f19322b);
            parcel.writeList(this.f19323c);
            parcel.writeFloat(this.f19324d);
            parcel.writeBooleanArray(new boolean[]{this.f19325e});
        }
    }

    /* renamed from: com.google.android.material.slider.c$g */
    /* loaded from: classes.dex */
    public interface AbstractC5016g {
        /* renamed from: a */
        C2571a mo9957a();
    }

    public AbstractC5008c(Context context) {
        this(context, null);
    }

    public AbstractC5008c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10907L);
    }

    public AbstractC5008c(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, f19260b), attributeSet, i);
        this.f19298m = new ArrayList();
        this.f19299n = new ArrayList();
        this.f19300o = new ArrayList();
        this.f19301p = false;
        this.f19267I = false;
        this.f19270L = new ArrayList<>();
        this.f19271M = -1;
        this.f19272N = -1;
        this.f19273O = 0.0f;
        this.f19275Q = true;
        this.f19278T = false;
        C2630h c2630h = new C2630h();
        this.f19287d0 = c2630h;
        this.f19291f0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f19284c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.f19286d = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint(1);
        this.f19288e = paint3;
        paint3.setStyle(Paint.Style.FILL);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f19290f = paint4;
        paint4.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.f19292g = paint5;
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.f19293h = paint6;
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        m10026G(context2.getResources());
        this.f19297l = new C5009a(attributeSet, i);
        m10012U(context2, attributeSet, i);
        setFocusable(true);
        setClickable(true);
        c2630h.m17576i0(2);
        this.f19304s = ViewConfiguration.get(context2).getScaledTouchSlop();
        C5013e c5013e = new C5013e(this);
        this.f19294i = c5013e;
        C1158w.m22574n0(this, c5013e);
        this.f19295j = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    /* renamed from: A */
    private float m10032A(int i, float f) {
        float f2 = 0.0f;
        if (this.f19273O == 0.0f) {
            f2 = getMinSeparation();
        }
        if (this.f19291f0 == 0) {
            f2 = m9976p(f2);
        }
        if (m10027F()) {
            f2 = -f2;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        return C1044a.m22993a(f, i3 < 0 ? this.f19268J : this.f19270L.get(i3).floatValue() + f2, i2 >= this.f19270L.size() ? this.f19269K : this.f19270L.get(i2).floatValue() - f2);
    }

    /* renamed from: B */
    private int m10031B(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* renamed from: D */
    private void m10029D() {
        this.f19284c.setStrokeWidth(this.f19309x);
        this.f19286d.setStrokeWidth(this.f19309x);
        this.f19292g.setStrokeWidth(this.f19309x / 2.0f);
        this.f19293h.setStrokeWidth(this.f19309x / 2.0f);
    }

    /* renamed from: E */
    private boolean m10028E() {
        ViewParent parent = getParent();
        while (true) {
            boolean z = false;
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) {
                    z = true;
                }
                if (z && viewGroup.shouldDelayChildPressedState()) {
                    return true;
                }
                parent = parent.getParent();
            } else {
                return false;
            }
        }
    }

    /* renamed from: G */
    private void m10026G(Resources resources) {
        this.f19307v = resources.getDimensionPixelSize(C2575d.f11014l0);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C2575d.f11010j0);
        this.f19305t = dimensionPixelOffset;
        this.f19310y = dimensionPixelOffset;
        this.f19306u = resources.getDimensionPixelSize(C2575d.f11008i0);
        this.f19311z = resources.getDimensionPixelOffset(C2575d.f11012k0);
        this.f19263C = resources.getDimensionPixelSize(C2575d.f11006h0);
    }

    /* renamed from: H */
    private void m10025H() {
        if (this.f19273O <= 0.0f) {
            return;
        }
        m9995f0();
        int min = Math.min((int) (((this.f19269K - this.f19268J) / this.f19273O) + 1.0f), (this.f19276R / (this.f19309x * 2)) + 1);
        float[] fArr = this.f19274P;
        if (fArr == null || fArr.length != min * 2) {
            this.f19274P = new float[min * 2];
        }
        float f = this.f19276R / (min - 1);
        for (int i = 0; i < min * 2; i += 2) {
            float[] fArr2 = this.f19274P;
            fArr2[i] = this.f19310y + ((i / 2) * f);
            fArr2[i + 1] = m9982l();
        }
    }

    /* renamed from: I */
    private void m10024I(Canvas canvas, int i, int i2) {
        if (m10009X()) {
            int m10019N = (int) (this.f19310y + (m10019N(this.f19270L.get(this.f19272N).floatValue()) * i));
            if (Build.VERSION.SDK_INT < 28) {
                int i3 = this.f19262B;
                canvas.clipRect(m10019N - i3, i2 - i3, m10019N + i3, i3 + i2, Region.Op.UNION);
            }
            canvas.drawCircle(m10019N, i2, this.f19262B, this.f19290f);
        }
    }

    /* renamed from: J */
    private void m10023J(Canvas canvas) {
        if (!this.f19275Q || this.f19273O <= 0.0f) {
            return;
        }
        float[] activeRange = getActiveRange();
        int m10013T = m10013T(this.f19274P, activeRange[0]);
        int m10013T2 = m10013T(this.f19274P, activeRange[1]);
        int i = m10013T * 2;
        canvas.drawPoints(this.f19274P, 0, i, this.f19292g);
        int i2 = m10013T2 * 2;
        canvas.drawPoints(this.f19274P, i, i2 - i, this.f19293h);
        float[] fArr = this.f19274P;
        canvas.drawPoints(fArr, i2, fArr.length - i2, this.f19292g);
    }

    /* renamed from: K */
    private void m10022K() {
        this.f19310y = this.f19305t + Math.max(this.f19261A - this.f19306u, 0);
        if (C1158w.m22610S(this)) {
            m9997e0(getWidth());
        }
    }

    /* renamed from: L */
    private boolean m10021L(int i) {
        int i2 = this.f19272N;
        int m22991c = (int) C1044a.m22991c(i2 + i, 0L, this.f19270L.size() - 1);
        this.f19272N = m22991c;
        if (m22991c == i2) {
            return false;
        }
        if (this.f19271M != -1) {
            this.f19271M = m22991c;
        }
        m9999d0();
        postInvalidate();
        return true;
    }

    /* renamed from: M */
    private boolean m10020M(int i) {
        if (m10027F()) {
            i = i == Integer.MIN_VALUE ? SubsamplingScaleImageView.TILE_SIZE_AUTO : -i;
        }
        return m10021L(i);
    }

    /* renamed from: N */
    private float m10019N(float f) {
        float f2 = this.f19268J;
        float f3 = (f - f2) / (this.f19269K - f2);
        return m10027F() ? 1.0f - f3 : f3;
    }

    /* renamed from: O */
    private Boolean m10018O(int i, KeyEvent keyEvent) {
        if (i == 61) {
            return keyEvent.hasNoModifiers() ? Boolean.valueOf(m10021L(1)) : keyEvent.isShiftPressed() ? Boolean.valueOf(m10021L(-1)) : Boolean.FALSE;
        }
        if (i != 66) {
            if (i != 81) {
                if (i == 69) {
                    m10021L(-1);
                    return Boolean.TRUE;
                } else if (i != 70) {
                    switch (i) {
                        case 21:
                            m10020M(-1);
                            return Boolean.TRUE;
                        case 22:
                            m10020M(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            m10021L(1);
            return Boolean.TRUE;
        }
        this.f19271M = this.f19272N;
        postInvalidate();
        return Boolean.TRUE;
    }

    /* renamed from: P */
    private void m10017P() {
        for (T t : this.f19300o) {
            t.m10034a(this);
        }
    }

    /* renamed from: Q */
    private void m10016Q() {
        for (T t : this.f19300o) {
            t.m10033b(this);
        }
    }

    /* renamed from: R */
    public static C2571a m10015R(Context context, TypedArray typedArray) {
        return C2571a.m17784u0(context, null, 0, typedArray.getResourceId(C2583l.f11214A6, C2582k.f11180L));
    }

    /* renamed from: T */
    private static int m10013T(float[] fArr, float f) {
        return Math.round(f * ((fArr.length / 2) - 1));
    }

    /* renamed from: U */
    private void m10012U(Context context, AttributeSet attributeSet, int i) {
        TypedArray m10214h = C4956n.m10214h(context, attributeSet, C2583l.f11677s6, i, f19260b, new int[0]);
        this.f19268J = m10214h.getFloat(C2583l.f11710v6, 0.0f);
        this.f19269K = m10214h.getFloat(C2583l.f11721w6, 1.0f);
        setValues(Float.valueOf(this.f19268J));
        this.f19273O = m10214h.getFloat(C2583l.f11699u6, 0.0f);
        int i2 = C2583l.f11319K6;
        boolean hasValue = m10214h.hasValue(i2);
        int i3 = hasValue ? i2 : C2583l.f11339M6;
        if (!hasValue) {
            i2 = C2583l.f11329L6;
        }
        ColorStateList m17653a = C2611c.m17653a(context, m10214h, i3);
        if (m17653a == null) {
            m17653a = C0881a.m23786c(context, C2574c.f10959k);
        }
        setTrackInactiveTintList(m17653a);
        ColorStateList m17653a2 = C2611c.m17653a(context, m10214h, i2);
        if (m17653a2 == null) {
            m17653a2 = C0881a.m23786c(context, C2574c.f10956h);
        }
        setTrackActiveTintList(m17653a2);
        this.f19287d0.m17592a0(C2611c.m17653a(context, m10214h, C2583l.f11225B6));
        int i4 = C2583l.f11258E6;
        if (m10214h.hasValue(i4)) {
            setThumbStrokeColor(C2611c.m17653a(context, m10214h, i4));
        }
        setThumbStrokeWidth(m10214h.getDimension(C2583l.f11269F6, 0.0f));
        ColorStateList m17653a3 = C2611c.m17653a(context, m10214h, C2583l.f11732x6);
        if (m17653a3 == null) {
            m17653a3 = C0881a.m23786c(context, C2574c.f10957i);
        }
        setHaloTintList(m17653a3);
        this.f19275Q = m10214h.getBoolean(C2583l.f11309J6, true);
        int i5 = C2583l.f11279G6;
        boolean hasValue2 = m10214h.hasValue(i5);
        int i6 = hasValue2 ? i5 : C2583l.f11299I6;
        if (!hasValue2) {
            i5 = C2583l.f11289H6;
        }
        ColorStateList m17653a4 = C2611c.m17653a(context, m10214h, i6);
        if (m17653a4 == null) {
            m17653a4 = C0881a.m23786c(context, C2574c.f10958j);
        }
        setTickInactiveTintList(m17653a4);
        ColorStateList m17653a5 = C2611c.m17653a(context, m10214h, i5);
        if (m17653a5 == null) {
            m17653a5 = C0881a.m23786c(context, C2574c.f10955g);
        }
        setTickActiveTintList(m17653a5);
        setThumbRadius(m10214h.getDimensionPixelSize(C2583l.f11247D6, 0));
        setHaloRadius(m10214h.getDimensionPixelSize(C2583l.f11743y6, 0));
        setThumbElevation(m10214h.getDimension(C2583l.f11236C6, 0.0f));
        setTrackHeight(m10214h.getDimensionPixelSize(C2583l.f11349N6, 0));
        this.f19308w = m10214h.getInt(C2583l.f11754z6, 0);
        if (!m10214h.getBoolean(C2583l.f11688t6, true)) {
            setEnabled(false);
        }
        m10214h.recycle();
    }

    /* renamed from: V */
    private void m10011V(int i) {
        AbstractC5008c<S, L, T>.RunnableC5012d runnableC5012d = this.f19296k;
        if (runnableC5012d == null) {
            this.f19296k = new RunnableC5012d(this, null);
        } else {
            removeCallbacks(runnableC5012d);
        }
        this.f19296k.m9965a(i);
        postDelayed(this.f19296k, 200L);
    }

    /* renamed from: W */
    private void m10010W(C2571a c2571a, float f) {
        c2571a.m17791C0(m9967y(f));
        int m10019N = (this.f19310y + ((int) (m10019N(f) * this.f19276R))) - (c2571a.getIntrinsicWidth() / 2);
        int m9982l = m9982l() - (this.f19263C + this.f19261A);
        c2571a.setBounds(m10019N, m9982l - c2571a.getIntrinsicHeight(), c2571a.getIntrinsicWidth() + m10019N, m9982l);
        Rect rect = new Rect(c2571a.getBounds());
        C4926c.m10309c(C4962s.m10201d(this), this, rect);
        c2571a.setBounds(rect);
        C4962s.m10200e(this).mo10206a(c2571a);
    }

    /* renamed from: X */
    private boolean m10009X() {
        return this.f19277S || Build.VERSION.SDK_INT < 21 || !(getBackground() instanceof RippleDrawable);
    }

    /* renamed from: Y */
    private boolean m10008Y(float f) {
        return m10005a0(this.f19271M, f);
    }

    /* renamed from: Z */
    private double m10007Z(float f) {
        float f2 = this.f19273O;
        if (f2 > 0.0f) {
            int i = (int) ((this.f19269K - this.f19268J) / f2);
            return Math.round(f * i) / i;
        }
        return f;
    }

    /* renamed from: a0 */
    public boolean m10005a0(int i, float f) {
        if (Math.abs(f - this.f19270L.get(i).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.f19270L.set(i, Float.valueOf(m10032A(i, f)));
        this.f19272N = i;
        m9975q(i);
        return true;
    }

    /* renamed from: b0 */
    private boolean m10003b0() {
        return m10008Y(getValueOfTouchPosition());
    }

    /* renamed from: d0 */
    public void m9999d0() {
        if (m10009X() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (!(background instanceof RippleDrawable)) {
            return;
        }
        int m10019N = (int) ((m10019N(this.f19270L.get(this.f19272N).floatValue()) * this.f19276R) + this.f19310y);
        int m9982l = m9982l();
        int i = this.f19262B;
        C0485a.m25578l(background, m10019N - i, m9982l - i, m10019N + i, m9982l + i);
    }

    /* renamed from: e0 */
    private void m9997e0(int i) {
        this.f19276R = Math.max(i - (this.f19310y * 2), 0);
        m10025H();
    }

    /* renamed from: f0 */
    private void m9995f0() {
        if (this.f19279U) {
            m9989h0();
            m9987i0();
            m9993g0();
            m9985j0();
            m9979m0();
            this.f19279U = false;
        }
    }

    /* renamed from: g0 */
    private void m9993g0() {
        if (this.f19273O <= 0.0f || m9983k0(this.f19269K)) {
            return;
        }
        throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(this.f19273O), Float.toString(this.f19268J), Float.toString(this.f19269K)));
    }

    private float[] getActiveRange() {
        float floatValue = ((Float) Collections.max(getValues())).floatValue();
        float floatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.f19270L.size() == 1) {
            floatValue2 = this.f19268J;
        }
        float m10019N = m10019N(floatValue2);
        float m10019N2 = m10019N(floatValue);
        return m10027F() ? new float[]{m10019N2, m10019N} : new float[]{m10019N, m10019N2};
    }

    private float getValueOfTouchPosition() {
        double m10007Z = m10007Z(this.f19289e0);
        if (m10027F()) {
            m10007Z = 1.0d - m10007Z;
        }
        float f = this.f19269K;
        float f2 = this.f19268J;
        return (float) ((m10007Z * (f - f2)) + f2);
    }

    /* renamed from: getValueOfTouchPositionAbsolute */
    private float m9991xd308d34d() {
        float f = this.f19289e0;
        if (m10027F()) {
            f = 1.0f - f;
        }
        float f2 = this.f19269K;
        float f3 = this.f19268J;
        return (f * (f2 - f3)) + f3;
    }

    /* renamed from: h */
    private void m9990h(C2571a c2571a) {
        c2571a.m17793A0(C4962s.m10201d(this));
    }

    /* renamed from: h0 */
    private void m9989h0() {
        if (this.f19268J < this.f19269K) {
            return;
        }
        throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.toString(this.f19268J), Float.toString(this.f19269K)));
    }

    /* renamed from: i */
    private Float m9988i(int i) {
        float m9984k = this.f19278T ? m9984k(20) : m9986j();
        if (i == 21) {
            if (!m10027F()) {
                m9984k = -m9984k;
            }
            return Float.valueOf(m9984k);
        } else if (i == 22) {
            if (m10027F()) {
                m9984k = -m9984k;
            }
            return Float.valueOf(m9984k);
        } else if (i == 69) {
            return Float.valueOf(-m9984k);
        } else {
            if (i != 70 && i != 81) {
                return null;
            }
            return Float.valueOf(m9984k);
        }
    }

    /* renamed from: i0 */
    private void m9987i0() {
        if (this.f19269K > this.f19268J) {
            return;
        }
        throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.toString(this.f19269K), Float.toString(this.f19268J)));
    }

    /* renamed from: j */
    private float m9986j() {
        float f = this.f19273O;
        if (f == 0.0f) {
            return 1.0f;
        }
        return f;
    }

    /* renamed from: j0 */
    private void m9985j0() {
        Iterator<Float> it = this.f19270L.iterator();
        while (it.hasNext()) {
            Float next = it.next();
            if (next.floatValue() < this.f19268J || next.floatValue() > this.f19269K) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", Float.toString(next.floatValue()), Float.toString(this.f19268J), Float.toString(this.f19269K)));
            }
            if (this.f19273O > 0.0f && !m9983k0(next.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", Float.toString(next.floatValue()), Float.toString(this.f19268J), Float.toString(this.f19273O), Float.toString(this.f19273O)));
            }
        }
    }

    /* renamed from: k */
    public float m9984k(int i) {
        float f;
        float f2;
        float m9986j = m9986j();
        return (this.f19269K - this.f19268J) / m9986j <= i ? m9986j : Math.round(f / f2) * m9986j;
    }

    /* renamed from: k0 */
    private boolean m9983k0(float f) {
        double doubleValue = new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.f19268J))).divide(new BigDecimal(Float.toString(this.f19273O)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(doubleValue)) - doubleValue) < 1.0E-4d;
    }

    /* renamed from: l */
    private int m9982l() {
        int i = this.f19311z;
        int i2 = 0;
        if (this.f19308w == 1) {
            i2 = this.f19298m.get(0).getIntrinsicHeight();
        }
        return i + i2;
    }

    /* renamed from: l0 */
    private float m9981l0(float f) {
        return (m10019N(f) * this.f19276R) + this.f19310y;
    }

    /* renamed from: m */
    private ValueAnimator m9980m(boolean z) {
        float f = 0.0f;
        float m9966z = m9966z(z ? this.f19303r : this.f19302q, z ? 0.0f : 1.0f);
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(m9966z, f);
        ofFloat.setDuration(z ? 83L : 117L);
        ofFloat.setInterpolator(z ? C2584a.f11762e : C2584a.f11760c);
        ofFloat.addUpdateListener(new C5010b());
        return ofFloat;
    }

    /* renamed from: m0 */
    private void m9979m0() {
        float f = this.f19273O;
        if (f == 0.0f) {
            return;
        }
        if (((int) f) != f) {
            Log.w(f19259a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "stepSize", Float.valueOf(f)));
        }
        float f2 = this.f19268J;
        if (((int) f2) != f2) {
            Log.w(f19259a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueFrom", Float.valueOf(f2)));
        }
        float f3 = this.f19269K;
        if (((int) f3) == f3) {
            return;
        }
        Log.w(f19259a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueTo", Float.valueOf(f3)));
    }

    /* renamed from: n */
    private void m9978n() {
        if (this.f19298m.size() > this.f19270L.size()) {
            List<C2571a> subList = this.f19298m.subList(this.f19270L.size(), this.f19298m.size());
            for (C2571a c2571a : subList) {
                if (C1158w.m22612R(this)) {
                    m9977o(c2571a);
                }
            }
            subList.clear();
        }
        while (this.f19298m.size() < this.f19270L.size()) {
            C2571a mo9957a = this.f19297l.mo9957a();
            this.f19298m.add(mo9957a);
            if (C1158w.m22612R(this)) {
                m9990h(mo9957a);
            }
        }
        int i = 1;
        if (this.f19298m.size() == 1) {
            i = 0;
        }
        for (C2571a c2571a2 : this.f19298m) {
            c2571a2.m17568m0(i);
        }
    }

    /* renamed from: o */
    private void m9977o(C2571a c2571a) {
        AbstractC4961r m10200e = C4962s.m10200e(this);
        if (m10200e != null) {
            m10200e.mo10205b(c2571a);
            c2571a.m17782w0(C4962s.m10201d(this));
        }
    }

    /* renamed from: p */
    private float m9976p(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        float f2 = (f - this.f19310y) / this.f19276R;
        float f3 = this.f19268J;
        return (f2 * (f3 - this.f19269K)) + f3;
    }

    /* renamed from: q */
    private void m9975q(int i) {
        for (L l : this.f19299n) {
            l.m10035a(this, this.f19270L.get(i).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f19295j;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        m10011V(i);
    }

    /* renamed from: r */
    private void m9974r() {
        for (L l : this.f19299n) {
            Iterator<Float> it = this.f19270L.iterator();
            while (it.hasNext()) {
                l.m10035a(this, it.next().floatValue(), false);
            }
        }
    }

    /* renamed from: s */
    private void m9973s(Canvas canvas, int i, int i2) {
        float[] activeRange = getActiveRange();
        int i3 = this.f19310y;
        float f = i;
        float f2 = i2;
        canvas.drawLine(i3 + (activeRange[0] * f), f2, i3 + (activeRange[1] * f), f2, this.f19286d);
    }

    private void setValuesInternal(ArrayList<Float> arrayList) {
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            if (this.f19270L.size() == arrayList.size() && this.f19270L.equals(arrayList)) {
                return;
            }
            this.f19270L = arrayList;
            this.f19279U = true;
            this.f19272N = 0;
            m9999d0();
            m9978n();
            m9974r();
            postInvalidate();
            return;
        }
        throw new IllegalArgumentException("At least one value must be set");
    }

    /* renamed from: t */
    private void m9972t(Canvas canvas, int i, int i2) {
        int i3;
        float[] activeRange = getActiveRange();
        float f = i;
        float f2 = this.f19310y + (activeRange[1] * f);
        if (f2 < i3 + i) {
            float f3 = i2;
            canvas.drawLine(f2, f3, i3 + i, f3, this.f19284c);
        }
        int i4 = this.f19310y;
        float f4 = i4 + (activeRange[0] * f);
        if (f4 > i4) {
            float f5 = i2;
            canvas.drawLine(i4, f5, f4, f5, this.f19284c);
        }
    }

    /* renamed from: u */
    private void m9971u(Canvas canvas, int i, int i2) {
        if (!isEnabled()) {
            Iterator<Float> it = this.f19270L.iterator();
            while (it.hasNext()) {
                canvas.drawCircle(this.f19310y + (m10019N(it.next().floatValue()) * i), i2, this.f19261A, this.f19288e);
            }
        }
        Iterator<Float> it2 = this.f19270L.iterator();
        while (it2.hasNext()) {
            canvas.save();
            int m10019N = this.f19310y + ((int) (m10019N(it2.next().floatValue()) * i));
            int i3 = this.f19261A;
            canvas.translate(m10019N - i3, i2 - i3);
            this.f19287d0.draw(canvas);
            canvas.restore();
        }
    }

    /* renamed from: v */
    private void m9970v() {
        if (this.f19308w == 2) {
            return;
        }
        if (!this.f19301p) {
            this.f19301p = true;
            ValueAnimator m9980m = m9980m(true);
            this.f19302q = m9980m;
            this.f19303r = null;
            m9980m.start();
        }
        Iterator<C2571a> it = this.f19298m.iterator();
        for (int i = 0; i < this.f19270L.size() && it.hasNext(); i++) {
            if (i != this.f19272N) {
                m10010W(it.next(), this.f19270L.get(i).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f19298m.size()), Integer.valueOf(this.f19270L.size())));
        }
        m10010W(it.next(), this.f19270L.get(this.f19272N).floatValue());
    }

    /* renamed from: w */
    private void m9969w() {
        if (this.f19301p) {
            this.f19301p = false;
            ValueAnimator m9980m = m9980m(false);
            this.f19303r = m9980m;
            this.f19302q = null;
            m9980m.addListener(new C5011c());
            this.f19303r.start();
        }
    }

    /* renamed from: x */
    private void m9968x(int i) {
        if (i == 1) {
            m10021L(SubsamplingScaleImageView.TILE_SIZE_AUTO);
        } else if (i == 2) {
            m10021L(Integer.MIN_VALUE);
        } else if (i == 17) {
            m10020M(SubsamplingScaleImageView.TILE_SIZE_AUTO);
        } else if (i != 66) {
        } else {
            m10020M(Integer.MIN_VALUE);
        }
    }

    /* renamed from: y */
    public String m9967y(float f) {
        if (mo10030C()) {
            return this.f19266H.m9956a(f);
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    /* renamed from: z */
    private static float m9966z(ValueAnimator valueAnimator, float f) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f;
        }
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return floatValue;
    }

    /* renamed from: C */
    public boolean mo10030C() {
        return this.f19266H != null;
    }

    /* renamed from: F */
    final boolean m10027F() {
        return C1158w.m22644B(this) == 1;
    }

    /* renamed from: S */
    protected boolean mo10014S() {
        if (this.f19271M != -1) {
            return true;
        }
        float m9991xd308d34d = m9991xd308d34d();
        float m9981l0 = m9981l0(m9991xd308d34d);
        this.f19271M = 0;
        float abs = Math.abs(this.f19270L.get(0).floatValue() - m9991xd308d34d);
        for (int i = 1; i < this.f19270L.size(); i++) {
            float abs2 = Math.abs(this.f19270L.get(i).floatValue() - m9991xd308d34d);
            float m9981l02 = m9981l0(this.f19270L.get(i).floatValue());
            if (Float.compare(abs2, abs) > 1) {
                break;
            }
            boolean z = !m10027F() ? m9981l02 - m9981l0 < 0.0f : m9981l02 - m9981l0 > 0.0f;
            if (Float.compare(abs2, abs) >= 0) {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else if (Math.abs(m9981l02 - m9981l0) < this.f19304s) {
                    this.f19271M = -1;
                    return false;
                } else if (!z) {
                }
            }
            this.f19271M = i;
            abs = abs2;
        }
        return this.f19271M != -1;
    }

    /* renamed from: c0 */
    void m10001c0(int i, Rect rect) {
        int m10019N = this.f19310y + ((int) (m10019N(getValues().get(i).floatValue()) * this.f19276R));
        int m9982l = m9982l();
        int i2 = this.f19261A;
        rect.set(m10019N - i2, m9982l - i2, m10019N + i2, m9982l + i2);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f19294i.m22464v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f19284c.setColor(m10031B(this.f19285c0));
        this.f19286d.setColor(m10031B(this.f19283b0));
        this.f19292g.setColor(m10031B(this.f19282a0));
        this.f19293h.setColor(m10031B(this.f19281W));
        for (C2571a c2571a : this.f19298m) {
            if (c2571a.isStateful()) {
                c2571a.setState(getDrawableState());
            }
        }
        if (this.f19287d0.isStateful()) {
            this.f19287d0.setState(getDrawableState());
        }
        this.f19290f.setColor(m10031B(this.f19280V));
        this.f19290f.setAlpha(63);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    /* renamed from: getAccessibilityFocusedVirtualViewId */
    final int m9992x9036b90c() {
        return this.f19294i.m22462x();
    }

    public int getActiveThumbIndex() {
        return this.f19271M;
    }

    public int getFocusedThumbIndex() {
        return this.f19272N;
    }

    public int getHaloRadius() {
        return this.f19262B;
    }

    public ColorStateList getHaloTintList() {
        return this.f19280V;
    }

    public int getLabelBehavior() {
        return this.f19308w;
    }

    protected float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.f19273O;
    }

    public float getThumbElevation() {
        return this.f19287d0.m17555w();
    }

    public int getThumbRadius() {
        return this.f19261A;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f19287d0.m17614E();
    }

    public float getThumbStrokeWidth() {
        return this.f19287d0.m17612G();
    }

    public ColorStateList getThumbTintList() {
        return this.f19287d0.m17554x();
    }

    public ColorStateList getTickActiveTintList() {
        return this.f19281W;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f19282a0;
    }

    public ColorStateList getTickTintList() {
        if (this.f19282a0.equals(this.f19281W)) {
            return this.f19281W;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f19283b0;
    }

    public int getTrackHeight() {
        return this.f19309x;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f19285c0;
    }

    public int getTrackSidePadding() {
        return this.f19310y;
    }

    public ColorStateList getTrackTintList() {
        if (this.f19285c0.equals(this.f19283b0)) {
            return this.f19283b0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.f19276R;
    }

    public float getValueFrom() {
        return this.f19268J;
    }

    public float getValueTo() {
        return this.f19269K;
    }

    public List<Float> getValues() {
        return new ArrayList(this.f19270L);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (C2571a c2571a : this.f19298m) {
            m9990h(c2571a);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        AbstractC5008c<S, L, T>.RunnableC5012d runnableC5012d = this.f19296k;
        if (runnableC5012d != null) {
            removeCallbacks(runnableC5012d);
        }
        this.f19301p = false;
        for (C2571a c2571a : this.f19298m) {
            m9977o(c2571a);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f19279U) {
            m9995f0();
            m10025H();
        }
        super.onDraw(canvas);
        int m9982l = m9982l();
        m9972t(canvas, this.f19276R, m9982l);
        if (((Float) Collections.max(getValues())).floatValue() > this.f19268J) {
            m9973s(canvas, this.f19276R, m9982l);
        }
        m10023J(canvas);
        if ((this.f19267I || isFocused()) && isEnabled()) {
            m10024I(canvas, this.f19276R, m9982l);
            if (this.f19271M != -1) {
                m9970v();
            }
        }
        m9971u(canvas, this.f19276R, m9982l);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            m9968x(i);
            this.f19294i.m22476V(this.f19272N);
            return;
        }
        this.f19271M = -1;
        m9969w();
        this.f19294i.m22471o(this.f19272N);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.f19270L.size() == 1) {
            this.f19271M = 0;
        }
        if (this.f19271M == -1) {
            Boolean m10018O = m10018O(i, keyEvent);
            return m10018O != null ? m10018O.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        this.f19278T |= keyEvent.isLongPress();
        Float m9988i = m9988i(i);
        if (m9988i != null) {
            if (m10008Y(this.f19270L.get(this.f19271M).floatValue() + m9988i.floatValue())) {
                m9999d0();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m10021L(1);
                }
                if (!keyEvent.isShiftPressed()) {
                    return false;
                }
                return m10021L(-1);
            } else if (i != 66) {
                return super.onKeyDown(i, keyEvent);
            }
        }
        this.f19271M = -1;
        m9969w();
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.f19278T = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.f19307v;
        int i4 = 0;
        if (this.f19308w == 1) {
            i4 = this.f19298m.get(0).getIntrinsicHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + i4, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        C5014f c5014f = (C5014f) parcelable;
        super.onRestoreInstanceState(c5014f.getSuperState());
        this.f19268J = c5014f.f19321a;
        this.f19269K = c5014f.f19322b;
        setValuesInternal(c5014f.f19323c);
        this.f19273O = c5014f.f19324d;
        if (c5014f.f19325e) {
            requestFocus();
        }
        m9974r();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C5014f c5014f = new C5014f(super.onSaveInstanceState());
        c5014f.f19321a = this.f19268J;
        c5014f.f19322b = this.f19269K;
        c5014f.f19323c = new ArrayList<>(this.f19270L);
        c5014f.f19324d = this.f19273O;
        c5014f.f19325e = hasFocus();
        return c5014f;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        m9997e0(i);
        m9999d0();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float f = (x - this.f19310y) / this.f19276R;
        this.f19289e0 = f;
        float max = Math.max(0.0f, f);
        this.f19289e0 = max;
        this.f19289e0 = Math.min(1.0f, max);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f19267I = false;
                MotionEvent motionEvent2 = this.f19265G;
                if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.f19265G.getX() - motionEvent.getX()) <= this.f19304s && Math.abs(this.f19265G.getY() - motionEvent.getY()) <= this.f19304s && mo10014S()) {
                    m10017P();
                }
                if (this.f19271M != -1) {
                    m10003b0();
                    this.f19271M = -1;
                    m10016Q();
                }
                m9969w();
            } else if (actionMasked == 2) {
                if (!this.f19267I) {
                    if (m10028E() && Math.abs(x - this.f19264D) < this.f19304s) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    m10017P();
                }
                if (mo10014S()) {
                    this.f19267I = true;
                    m10003b0();
                    m9999d0();
                }
            }
            invalidate();
        } else {
            this.f19264D = x;
            if (!m10028E()) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (mo10014S()) {
                    requestFocus();
                    this.f19267I = true;
                    m10003b0();
                    m9999d0();
                    invalidate();
                    m10017P();
                }
            }
        }
        setPressed(this.f19267I);
        this.f19265G = MotionEvent.obtain(motionEvent);
        return true;
    }

    public void setActiveThumbIndex(int i) {
        this.f19271M = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.f19270L.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f19272N = i;
        this.f19294i.m22476V(i);
        postInvalidate();
    }

    public void setHaloRadius(int i) {
        if (i == this.f19262B) {
            return;
        }
        this.f19262B = i;
        Drawable background = getBackground();
        if (m10009X() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            C2603a.m17677a((RippleDrawable) background, this.f19262B);
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19280V)) {
            return;
        }
        this.f19280V = colorStateList;
        Drawable background = getBackground();
        if (!m10009X() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.f19290f.setColor(m10031B(colorStateList));
        this.f19290f.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.f19308w != i) {
            this.f19308w = i;
            requestLayout();
        }
    }

    public void setLabelFormatter(AbstractC5017d abstractC5017d) {
        this.f19266H = abstractC5017d;
    }

    public void setSeparationUnit(int i) {
        this.f19291f0 = i;
    }

    public void setStepSize(float f) {
        if (f >= 0.0f) {
            if (this.f19273O == f) {
                return;
            }
            this.f19273O = f;
            this.f19279U = true;
            postInvalidate();
            return;
        }
        throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(f), Float.toString(this.f19268J), Float.toString(this.f19269K)));
    }

    public void setThumbElevation(float f) {
        this.f19287d0.m17593Z(f);
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbRadius(int i) {
        if (i == this.f19261A) {
            return;
        }
        this.f19261A = i;
        m10022K();
        this.f19287d0.setShapeAppearanceModel(C2638m.m17542a().m17491q(0, this.f19261A).m17495m());
        C2630h c2630h = this.f19287d0;
        int i2 = this.f19261A;
        c2630h.setBounds(0, 0, i2 * 2, i2 * 2);
        postInvalidate();
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f19287d0.m17570l0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            setThumbStrokeColor(C0881a.m23786c(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.f19287d0.m17568m0(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19287d0.m17554x())) {
            return;
        }
        this.f19287d0.m17592a0(colorStateList);
        invalidate();
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19281W)) {
            return;
        }
        this.f19281W = colorStateList;
        this.f19293h.setColor(m10031B(colorStateList));
        invalidate();
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19282a0)) {
            return;
        }
        this.f19282a0 = colorStateList;
        this.f19292g.setColor(m10031B(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.f19275Q != z) {
            this.f19275Q = z;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19283b0)) {
            return;
        }
        this.f19283b0 = colorStateList;
        this.f19286d.setColor(m10031B(colorStateList));
        invalidate();
    }

    public void setTrackHeight(int i) {
        if (this.f19309x != i) {
            this.f19309x = i;
            m10029D();
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19285c0)) {
            return;
        }
        this.f19285c0 = colorStateList;
        this.f19284c.setColor(m10031B(colorStateList));
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.f19268J = f;
        this.f19279U = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.f19269K = f;
        this.f19279U = true;
        postInvalidate();
    }

    public void setValues(List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }

    public void setValues(Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }
}
