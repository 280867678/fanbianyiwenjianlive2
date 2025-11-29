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
import androidx.core.graphics.drawable.C0474a;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.material.internal.AbstractC4864r;
import com.google.android.material.internal.C4829c;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.slider.AbstractC4909a;
import com.google.android.material.slider.AbstractC4910b;
import com.google.android.material.slider.AbstractC4911c;
import com.google.android.material.theme.p326a.C5011a;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p032f.C1018a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p042i.p044b.AbstractC1156a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2532c;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p167a0.C2529a;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p173r.C2561a;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* renamed from: com.google.android.material.slider.c */
/* loaded from: classes.dex */
public abstract class AbstractC4911c<S extends AbstractC4911c<S, L, T>, L extends AbstractC4909a<S>, T extends AbstractC4910b<S>> extends View {

    /* renamed from: a */
    private static final String f19073a = AbstractC4911c.class.getSimpleName();

    /* renamed from: b */
    static final int f19074b = C2540k.f11142H;

    /* renamed from: A */
    private int f19075A;

    /* renamed from: B */
    private int f19076B;

    /* renamed from: C */
    private int f19077C;

    /* renamed from: D */
    private float f19078D;

    /* renamed from: G */
    private MotionEvent f19079G;

    /* renamed from: H */
    private AbstractC4920d f19080H;

    /* renamed from: I */
    private boolean f19081I;

    /* renamed from: J */
    private float f19082J;

    /* renamed from: K */
    private float f19083K;

    /* renamed from: L */
    private ArrayList<Float> f19084L;

    /* renamed from: M */
    private int f19085M;

    /* renamed from: N */
    private int f19086N;

    /* renamed from: O */
    private float f19087O;

    /* renamed from: P */
    private float[] f19088P;

    /* renamed from: Q */
    private boolean f19089Q;

    /* renamed from: R */
    private int f19090R;

    /* renamed from: S */
    private boolean f19091S;

    /* renamed from: T */
    private boolean f19092T;

    /* renamed from: U */
    private boolean f19093U;

    /* renamed from: V */
    private ColorStateList f19094V;

    /* renamed from: W */
    private ColorStateList f19095W;

    /* renamed from: a0 */
    private ColorStateList f19096a0;

    /* renamed from: b0 */
    private ColorStateList f19097b0;

    /* renamed from: c */
    private final Paint f19098c;

    /* renamed from: c0 */
    private ColorStateList f19099c0;

    /* renamed from: d */
    private final Paint f19100d;

    /* renamed from: d0 */
    private final C2588h f19101d0;

    /* renamed from: e */
    private final Paint f19102e;

    /* renamed from: e0 */
    private float f19103e0;

    /* renamed from: f */
    private final Paint f19104f;

    /* renamed from: f0 */
    private int f19105f0;

    /* renamed from: g */
    private final Paint f19106g;

    /* renamed from: h */
    private final Paint f19107h;

    /* renamed from: i */
    private final C4916e f19108i;

    /* renamed from: j */
    private final AccessibilityManager f19109j;

    /* renamed from: k */
    private AbstractC4911c<S, L, T>.RunnableC4915d f19110k;

    /* renamed from: l */
    private final AbstractC4919g f19111l;

    /* renamed from: m */
    private final List<C2529a> f19112m;

    /* renamed from: n */
    private final List<L> f19113n;

    /* renamed from: o */
    private final List<T> f19114o;

    /* renamed from: p */
    private boolean f19115p;

    /* renamed from: q */
    private ValueAnimator f19116q;

    /* renamed from: r */
    private ValueAnimator f19117r;

    /* renamed from: s */
    private final int f19118s;

    /* renamed from: t */
    private int f19119t;

    /* renamed from: u */
    private int f19120u;

    /* renamed from: v */
    private int f19121v;

    /* renamed from: w */
    private int f19122w;

    /* renamed from: x */
    private int f19123x;

    /* renamed from: y */
    private int f19124y;

    /* renamed from: z */
    private int f19125z;

    /* renamed from: com.google.android.material.slider.c$a */
    /* loaded from: classes.dex */
    public class C4912a implements AbstractC4919g {

        /* renamed from: a */
        final /* synthetic */ AttributeSet f19126a;

        /* renamed from: b */
        final /* synthetic */ int f19127b;

        C4912a(AttributeSet attributeSet, int i) {
            AbstractC4911c.this = r1;
            this.f19126a = attributeSet;
            this.f19127b = i;
        }

        @Override // com.google.android.material.slider.AbstractC4911c.AbstractC4919g
        /* renamed from: a */
        public C2529a mo17857a() {
            TypedArray m21717h = C4859n.m21717h(AbstractC4911c.this.getContext(), this.f19126a, C2541l.f11643s6, this.f19127b, AbstractC4911c.f19074b, new int[0]);
            C2529a m21968R = AbstractC4911c.m21968R(AbstractC4911c.this.getContext(), m21717h);
            m21717h.recycle();
            return m21968R;
        }
    }

    /* renamed from: com.google.android.material.slider.c$b */
    /* loaded from: classes.dex */
    public class C4913b implements ValueAnimator.AnimatorUpdateListener {
        C4913b() {
            AbstractC4911c.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (C2529a c2529a : AbstractC4911c.this.f19112m) {
                c2529a.mo9155B0(floatValue);
            }
            C1132w.m6299d0(AbstractC4911c.this);
        }
    }

    /* renamed from: com.google.android.material.slider.c$c */
    /* loaded from: classes.dex */
    public class C4914c extends AnimatorListenerAdapter {
        C4914c() {
            AbstractC4911c.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            for (C2529a c2529a : AbstractC4911c.this.f19112m) {
                C4865s.m21735e(AbstractC4911c.this).mo17583b(c2529a);
            }
        }
    }

    /* renamed from: com.google.android.material.slider.c$d */
    /* loaded from: classes.dex */
    public class RunnableC4915d implements Runnable {

        /* renamed from: a */
        int f19131a;

        private RunnableC4915d() {
            AbstractC4911c.this = r1;
            this.f19131a = -1;
        }

        /* synthetic */ RunnableC4915d(AbstractC4911c abstractC4911c, C4912a c4912a) {
            this();
        }

        /* renamed from: a */
        void mo17860a(int i) {
            this.f19131a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4911c.this.f19108i.mo6160W(this.f19131a, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.slider.c$e */
    /* loaded from: classes.dex */
    public static class C4916e extends AbstractC1156a {

        /* renamed from: q */
        private final AbstractC4911c<?, ?, ?> f19133q;

        /* renamed from: r */
        Rect f19134r = new Rect();

        C4916e(AbstractC4911c<?, ?, ?> abstractC4911c) {
            super(abstractC4911c);
            this.f19133q = abstractC4911c;
        }

        /* renamed from: Y */
        private String m22020Y(int i) {
            Context context;
            int i2;
            if (i == this.f19133q.getValues().size() - 1) {
                context = this.f19133q.getContext();
                i2 = C2539j.f11121m;
            } else if (i != 0) {
                return "";
            } else {
                context = this.f19133q.getContext();
                i2 = C2539j.f11122n;
            }
            return context.getString(i2);
        }

        @Override // p006b.p042i.p044b.AbstractC1156a
        /* renamed from: B */
        protected int mo6146B(float f, float f2) {
            for (int i = 0; i < this.f19133q.getValues().size(); i++) {
                this.f19133q.mo17846c0(i, this.f19134r);
                if (this.f19134r.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // p006b.p042i.p044b.AbstractC1156a
        /* renamed from: C */
        protected void mo6147C(List<Integer> list) {
            for (int i = 0; i < this.f19133q.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
            if (r4.f19133q.m21977a0(r5, r7.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) != false) goto L16;
         */
        @Override // p006b.p042i.p044b.AbstractC1156a
        /* renamed from: L */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected boolean mo6152L(int i, int i2, Bundle bundle) {
            if (!this.f19133q.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                }
                return false;
            }
            float m21995k = this.f19133q.m21995k(20);
            if (i2 == 8192) {
                m21995k = -m21995k;
            }
            if (this.f19133q.mo17845F()) {
                m21995k = -m21995k;
            }
            if (!this.f19133q.m21977a0(i, C1018a.m5855a(this.f19133q.getValues().get(i).floatValue() + m21995k, this.f19133q.getValueFrom(), this.f19133q.getValueTo()))) {
                return false;
            }
            this.f19133q.m21982d0();
            this.f19133q.postInvalidate();
            mo6148E(i);
            return true;
        }

        @Override // p006b.p042i.p044b.AbstractC1156a
        /* renamed from: P */
        protected void mo6156P(int i, C1098c c1098c) {
            c1098c.mo6015b(C1098c.C1099a.f5723H);
            List<Float> values = this.f19133q.getValues();
            float floatValue = values.get(i).floatValue();
            float valueFrom = this.f19133q.getValueFrom();
            float valueTo = this.f19133q.getValueTo();
            if (this.f19133q.isEnabled()) {
                if (floatValue > valueFrom) {
                    c1098c.mo6013a(8192);
                }
                if (floatValue < valueTo) {
                    c1098c.mo6013a(4096);
                }
            }
            c1098c.mo6052v0(C1098c.C1102d.m6182a(1, valueFrom, valueTo, floatValue));
            c1098c.mo6018c0(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f19133q.getContentDescription() != null) {
                sb.append(this.f19133q.getContentDescription());
                sb.append(",");
            }
            if (values.size() > 1) {
                sb.append(m22020Y(i));
                sb.append(this.f19133q.m22012y(floatValue));
            }
            c1098c.mo6025g0(sb.toString());
            this.f19133q.mo17846c0(i, this.f19134r);
            c1098c.mo6010X(this.f19134r);
        }
    }

    /* renamed from: com.google.android.material.slider.c$f */
    /* loaded from: classes.dex */
    public static class C4917f extends View.BaseSavedState {
        public static final Parcelable.Creator<C4917f> CREATOR = new C4918a();

        /* renamed from: a */
        float f19135a;

        /* renamed from: b */
        float f19136b;

        /* renamed from: c */
        ArrayList<Float> f19137c;

        /* renamed from: d */
        float f19138d;

        /* renamed from: e */
        boolean f19139e;

        /* renamed from: com.google.android.material.slider.c$f$a */
        /* loaded from: classes.dex */
        static class C4918a implements Parcelable.Creator<C4917f> {
            C4918a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4917f createFromParcel(Parcel parcel) {
                return new C4917f(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4917f[] newArray(int i) {
                return new C4917f[i];
            }
        }

        private C4917f(Parcel parcel) {
            super(parcel);
            this.f19135a = parcel.readFloat();
            this.f19136b = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.f19137c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f19138d = parcel.readFloat();
            this.f19139e = parcel.createBooleanArray()[0];
        }

        /* synthetic */ C4917f(Parcel parcel, C4912a c4912a) {
            this(parcel);
        }

        C4917f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.f19135a);
            parcel.writeFloat(this.f19136b);
            parcel.writeList(this.f19137c);
            parcel.writeFloat(this.f19138d);
            parcel.writeBooleanArray(new boolean[]{this.f19139e});
        }
    }

    /* renamed from: com.google.android.material.slider.c$g */
    /* loaded from: classes.dex */
    public interface AbstractC4919g {
        /* renamed from: a */
        C2529a mo17857a();
    }

    public AbstractC4911c(Context context) {
        this(context, null);
    }

    public AbstractC4911c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10873L);
    }

    public AbstractC4911c(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, f19074b), attributeSet, i);
        this.f19112m = new ArrayList();
        this.f19113n = new ArrayList();
        this.f19114o = new ArrayList();
        this.f19115p = false;
        this.f19081I = false;
        this.f19084L = new ArrayList<>();
        this.f19085M = -1;
        this.f19086N = -1;
        this.f19087O = 0.0f;
        this.f19089Q = true;
        this.f19092T = false;
        C2588h c2588h = new C2588h();
        this.f19101d0 = c2588h;
        this.f19105f0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f19098c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.f19100d = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint(1);
        this.f19102e = paint3;
        paint3.setStyle(Paint.Style.FILL);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f19104f = paint4;
        paint4.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.f19106g = paint5;
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.f19107h = paint6;
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        m21957G(context2.getResources());
        this.f19111l = new C4912a(attributeSet, i);
        m21970U(context2, attributeSet, i);
        setFocusable(true);
        setClickable(true);
        c2588h.mo9317i0(2);
        this.f19118s = ViewConfiguration.get(context2).getScaledTouchSlop();
        C4916e c4916e = new C4916e(this);
        this.f19108i = c4916e;
        C1132w.m6319n0(this, c4916e);
        this.f19109j = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    /* renamed from: A */
    private float m21953A(int i, float f) {
        float f2 = 0.0f;
        if (this.f19087O == 0.0f) {
            f2 = getMinSeparation();
        }
        if (this.f19105f0 == 0) {
            f2 = m22003p(f2);
        }
        if (mo17845F()) {
            f2 = -f2;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        return C1018a.m5855a(f, i3 < 0 ? this.f19082J : this.f19084L.get(i3).floatValue() + f2, i2 >= this.f19084L.size() ? this.f19083K : this.f19084L.get(i2).floatValue() - f2);
    }

    /* renamed from: B */
    private int m21954B(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* renamed from: D */
    private void m21955D() {
        this.f19098c.setStrokeWidth(this.f19123x);
        this.f19100d.setStrokeWidth(this.f19123x);
        this.f19106g.setStrokeWidth(this.f19123x / 2.0f);
        this.f19107h.setStrokeWidth(this.f19123x / 2.0f);
    }

    /* renamed from: E */
    private boolean m21956E() {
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
    private void m21957G(Resources resources) {
        this.f19121v = resources.getDimensionPixelSize(C2533d.f10980l0);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C2533d.f10976j0);
        this.f19119t = dimensionPixelOffset;
        this.f19124y = dimensionPixelOffset;
        this.f19120u = resources.getDimensionPixelSize(C2533d.f10974i0);
        this.f19125z = resources.getDimensionPixelOffset(C2533d.f10978k0);
        this.f19077C = resources.getDimensionPixelSize(C2533d.f10972h0);
    }

    /* renamed from: H */
    private void m21958H() {
        if (this.f19087O <= 0.0f) {
            return;
        }
        m21986f0();
        int min = Math.min((int) (((this.f19083K - this.f19082J) / this.f19087O) + 1.0f), (this.f19090R / (this.f19123x * 2)) + 1);
        float[] fArr = this.f19088P;
        if (fArr == null || fArr.length != min * 2) {
            this.f19088P = new float[min * 2];
        }
        float f = this.f19090R / (min - 1);
        for (int i = 0; i < min * 2; i += 2) {
            float[] fArr2 = this.f19088P;
            fArr2[i] = this.f19124y + ((i / 2) * f);
            fArr2[i + 1] = m21997l();
        }
    }

    /* renamed from: I */
    private void m21959I(Canvas canvas, int i, int i2) {
        if (m21973X()) {
            int m21964N = (int) (this.f19124y + (m21964N(this.f19084L.get(this.f19086N).floatValue()) * i));
            if (Build.VERSION.SDK_INT < 28) {
                int i3 = this.f19076B;
                canvas.clipRect(m21964N - i3, i2 - i3, m21964N + i3, i3 + i2, Region.Op.UNION);
            }
            canvas.drawCircle(m21964N, i2, this.f19076B, this.f19104f);
        }
    }

    /* renamed from: J */
    private void m21960J(Canvas canvas) {
        if (!this.f19089Q || this.f19087O <= 0.0f) {
            return;
        }
        float[] activeRange = getActiveRange();
        int m21969T = m21969T(this.f19088P, activeRange[0]);
        int m21969T2 = m21969T(this.f19088P, activeRange[1]);
        int i = m21969T * 2;
        canvas.drawPoints(this.f19088P, 0, i, this.f19106g);
        int i2 = m21969T2 * 2;
        canvas.drawPoints(this.f19088P, i, i2 - i, this.f19107h);
        float[] fArr = this.f19088P;
        canvas.drawPoints(fArr, i2, fArr.length - i2, this.f19106g);
    }

    /* renamed from: K */
    private void m21961K() {
        this.f19124y = this.f19119t + Math.max(this.f19075A - this.f19120u, 0);
        if (C1132w.m6283S(this)) {
            m21984e0(getWidth());
        }
    }

    /* renamed from: L */
    private boolean m21962L(int i) {
        int i2 = this.f19086N;
        int m5857c = (int) C1018a.m5857c(i2 + i, 0L, this.f19084L.size() - 1);
        this.f19086N = m5857c;
        if (m5857c == i2) {
            return false;
        }
        if (this.f19085M != -1) {
            this.f19085M = m5857c;
        }
        m21982d0();
        postInvalidate();
        return true;
    }

    /* renamed from: M */
    private boolean m21963M(int i) {
        if (mo17845F()) {
            i = i == Integer.MIN_VALUE ? SubsamplingScaleImageView.TILE_SIZE_AUTO : -i;
        }
        return m21962L(i);
    }

    /* renamed from: N */
    private float m21964N(float f) {
        float f2 = this.f19082J;
        float f3 = (f - f2) / (this.f19083K - f2);
        return mo17845F() ? 1.0f - f3 : f3;
    }

    /* renamed from: O */
    private Boolean m21965O(int i, KeyEvent keyEvent) {
        if (i == 61) {
            return keyEvent.hasNoModifiers() ? Boolean.valueOf(m21962L(1)) : keyEvent.isShiftPressed() ? Boolean.valueOf(m21962L(-1)) : Boolean.FALSE;
        }
        if (i != 66) {
            if (i != 81) {
                if (i == 69) {
                    m21962L(-1);
                    return Boolean.TRUE;
                } else if (i != 70) {
                    switch (i) {
                        case 21:
                            m21963M(-1);
                            return Boolean.TRUE;
                        case 22:
                            m21963M(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            m21962L(1);
            return Boolean.TRUE;
        }
        this.f19085M = this.f19086N;
        postInvalidate();
        return Boolean.TRUE;
    }

    /* renamed from: P */
    private void m21966P() {
        for (T t : this.f19114o) {
            t.mo17843a(this);
        }
    }

    /* renamed from: Q */
    private void m21967Q() {
        for (T t : this.f19114o) {
            t.mo17844b(this);
        }
    }

    /* renamed from: R */
    public static C2529a m21968R(Context context, TypedArray typedArray) {
        return C2529a.m12630u0(context, null, 0, typedArray.getResourceId(C2541l.f11180A6, C2540k.f11146L));
    }

    /* renamed from: T */
    private static int m21969T(float[] fArr, float f) {
        return Math.round(f * ((fArr.length / 2) - 1));
    }

    /* renamed from: U */
    private void m21970U(Context context, AttributeSet attributeSet, int i) {
        TypedArray m21717h = C4859n.m21717h(context, attributeSet, C2541l.f11643s6, i, f19074b, new int[0]);
        this.f19082J = m21717h.getFloat(C2541l.f11676v6, 0.0f);
        this.f19083K = m21717h.getFloat(C2541l.f11687w6, 1.0f);
        setValues(Float.valueOf(this.f19082J));
        this.f19087O = m21717h.getFloat(C2541l.f11665u6, 0.0f);
        int i2 = C2541l.f11285K6;
        boolean hasValue = m21717h.hasValue(i2);
        int i3 = hasValue ? i2 : C2541l.f11305M6;
        if (!hasValue) {
            i2 = C2541l.f11295L6;
        }
        ColorStateList m12773a = C2569c.m12773a(context, m21717h, i3);
        if (m12773a == null) {
            m12773a = C0855a.m4859c(context, C2532c.f10925k);
        }
        setTrackInactiveTintList(m12773a);
        ColorStateList m12773a2 = C2569c.m12773a(context, m21717h, i2);
        if (m12773a2 == null) {
            m12773a2 = C0855a.m4859c(context, C2532c.f10922h);
        }
        setTrackActiveTintList(m12773a2);
        this.f19101d0.mo9303a0(C2569c.m12773a(context, m21717h, C2541l.f11191B6));
        int i4 = C2541l.f11224E6;
        if (m21717h.hasValue(i4)) {
            setThumbStrokeColor(C2569c.m12773a(context, m21717h, i4));
        }
        setThumbStrokeWidth(m21717h.getDimension(C2541l.f11235F6, 0.0f));
        ColorStateList m12773a3 = C2569c.m12773a(context, m21717h, C2541l.f11698x6);
        if (m12773a3 == null) {
            m12773a3 = C0855a.m4859c(context, C2532c.f10923i);
        }
        setHaloTintList(m12773a3);
        this.f19089Q = m21717h.getBoolean(C2541l.f11275J6, true);
        int i5 = C2541l.f11245G6;
        boolean hasValue2 = m21717h.hasValue(i5);
        int i6 = hasValue2 ? i5 : C2541l.f11265I6;
        if (!hasValue2) {
            i5 = C2541l.f11255H6;
        }
        ColorStateList m12773a4 = C2569c.m12773a(context, m21717h, i6);
        if (m12773a4 == null) {
            m12773a4 = C0855a.m4859c(context, C2532c.f10924j);
        }
        setTickInactiveTintList(m12773a4);
        ColorStateList m12773a5 = C2569c.m12773a(context, m21717h, i5);
        if (m12773a5 == null) {
            m12773a5 = C0855a.m4859c(context, C2532c.f10921g);
        }
        setTickActiveTintList(m12773a5);
        setThumbRadius(m21717h.getDimensionPixelSize(C2541l.f11213D6, 0));
        setHaloRadius(m21717h.getDimensionPixelSize(C2541l.f11709y6, 0));
        setThumbElevation(m21717h.getDimension(C2541l.f11202C6, 0.0f));
        setTrackHeight(m21717h.getDimensionPixelSize(C2541l.f11315N6, 0));
        this.f19122w = m21717h.getInt(C2541l.f11720z6, 0);
        if (!m21717h.getBoolean(C2541l.f11654t6, true)) {
            setEnabled(false);
        }
        m21717h.recycle();
    }

    /* renamed from: V */
    private void m21971V(int i) {
        AbstractC4911c<S, L, T>.RunnableC4915d runnableC4915d = this.f19110k;
        if (runnableC4915d == null) {
            this.f19110k = new RunnableC4915d(this, null);
        } else {
            removeCallbacks(runnableC4915d);
        }
        this.f19110k.mo17860a(i);
        postDelayed(this.f19110k, 200L);
    }

    /* renamed from: W */
    private void m21972W(C2529a c2529a, float f) {
        c2529a.mo9156C0(m22012y(f));
        int m21964N = (this.f19124y + ((int) (m21964N(f) * this.f19090R))) - (c2529a.getIntrinsicWidth() / 2);
        int m21997l = m21997l() - (this.f19077C + this.f19075A);
        c2529a.setBounds(m21964N, m21997l - c2529a.getIntrinsicHeight(), c2529a.getIntrinsicWidth() + m21964N, m21997l);
        Rect rect = new Rect(c2529a.getBounds());
        C4829c.m21621c(C4865s.m21734d(this), this, rect);
        c2529a.setBounds(rect);
        C4865s.m21735e(this).mo17582a(c2529a);
    }

    /* renamed from: X */
    private boolean m21973X() {
        return this.f19091S || Build.VERSION.SDK_INT < 21 || !(getBackground() instanceof RippleDrawable);
    }

    /* renamed from: Y */
    private boolean m21974Y(float f) {
        return m21977a0(this.f19085M, f);
    }

    /* renamed from: Z */
    private double m21975Z(float f) {
        float f2 = this.f19087O;
        if (f2 > 0.0f) {
            int i = (int) ((this.f19083K - this.f19082J) / f2);
            return Math.round(f * i) / i;
        }
        return f;
    }

    /* renamed from: a0 */
    public boolean m21977a0(int i, float f) {
        if (Math.abs(f - this.f19084L.get(i).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.f19084L.set(i, Float.valueOf(m21953A(i, f)));
        this.f19086N = i;
        m22004q(i);
        return true;
    }

    /* renamed from: b0 */
    private boolean m21979b0() {
        return m21974Y(getValueOfTouchPosition());
    }

    /* renamed from: d0 */
    public void m21982d0() {
        if (m21973X() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (!(background instanceof RippleDrawable)) {
            return;
        }
        int m21964N = (int) ((m21964N(this.f19084L.get(this.f19086N).floatValue()) * this.f19090R) + this.f19124y);
        int m21997l = m21997l();
        int i = this.f19076B;
        C0474a.m2572l(background, m21964N - i, m21997l - i, m21964N + i, m21997l + i);
    }

    /* renamed from: e0 */
    private void m21984e0(int i) {
        this.f19090R = Math.max(i - (this.f19124y * 2), 0);
        m21958H();
    }

    /* renamed from: f0 */
    private void m21986f0() {
        if (this.f19093U) {
            m21990h0();
            m21992i0();
            m21988g0();
            m21994j0();
            m22000m0();
            this.f19093U = false;
        }
    }

    /* renamed from: g0 */
    private void m21988g0() {
        if (this.f19087O <= 0.0f || m21996k0(this.f19083K)) {
            return;
        }
        throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(this.f19087O), Float.toString(this.f19082J), Float.toString(this.f19083K)));
    }

    private float[] getActiveRange() {
        float floatValue = ((Float) Collections.max(getValues())).floatValue();
        float floatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.f19084L.size() == 1) {
            floatValue2 = this.f19082J;
        }
        float m21964N = m21964N(floatValue2);
        float m21964N2 = m21964N(floatValue);
        return mo17845F() ? new float[]{m21964N2, m21964N} : new float[]{m21964N, m21964N2};
    }

    private float getValueOfTouchPosition() {
        double m21975Z = m21975Z(this.f19103e0);
        if (mo17845F()) {
            m21975Z = 1.0d - m21975Z;
        }
        float f = this.f19083K;
        float f2 = this.f19082J;
        return (float) ((m21975Z * (f - f2)) + f2);
    }

    /* renamed from: getValueOfTouchPositionAbsolute */
    private float m32949xd308d34d() {
        float f = this.f19103e0;
        if (mo17845F()) {
            f = 1.0f - f;
        }
        float f2 = this.f19083K;
        float f3 = this.f19082J;
        return (f * (f2 - f3)) + f3;
    }

    /* renamed from: h */
    private void m21989h(C2529a c2529a) {
        c2529a.mo9154A0(C4865s.m21734d(this));
    }

    /* renamed from: h0 */
    private void m21990h0() {
        if (this.f19082J < this.f19083K) {
            return;
        }
        throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.toString(this.f19082J), Float.toString(this.f19083K)));
    }

    /* renamed from: i */
    private Float m21991i(int i) {
        float m21995k = this.f19092T ? m21995k(20) : m21993j();
        if (i == 21) {
            if (!mo17845F()) {
                m21995k = -m21995k;
            }
            return Float.valueOf(m21995k);
        } else if (i == 22) {
            if (mo17845F()) {
                m21995k = -m21995k;
            }
            return Float.valueOf(m21995k);
        } else if (i == 69) {
            return Float.valueOf(-m21995k);
        } else {
            if (i != 70 && i != 81) {
                return null;
            }
            return Float.valueOf(m21995k);
        }
    }

    /* renamed from: i0 */
    private void m21992i0() {
        if (this.f19083K > this.f19082J) {
            return;
        }
        throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.toString(this.f19083K), Float.toString(this.f19082J)));
    }

    /* renamed from: j */
    private float m21993j() {
        float f = this.f19087O;
        if (f == 0.0f) {
            return 1.0f;
        }
        return f;
    }

    /* renamed from: j0 */
    private void m21994j0() {
        Iterator<Float> it = this.f19084L.iterator();
        while (it.hasNext()) {
            Float next = it.next();
            if (next.floatValue() < this.f19082J || next.floatValue() > this.f19083K) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", Float.toString(next.floatValue()), Float.toString(this.f19082J), Float.toString(this.f19083K)));
            }
            if (this.f19087O > 0.0f && !m21996k0(next.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", Float.toString(next.floatValue()), Float.toString(this.f19082J), Float.toString(this.f19087O), Float.toString(this.f19087O)));
            }
        }
    }

    /* renamed from: k */
    public float m21995k(int i) {
        float f;
        float f2;
        float m21993j = m21993j();
        return (this.f19083K - this.f19082J) / m21993j <= i ? m21993j : Math.round(f / f2) * m21993j;
    }

    /* renamed from: k0 */
    private boolean m21996k0(float f) {
        double doubleValue = new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.f19082J))).divide(new BigDecimal(Float.toString(this.f19087O)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(doubleValue)) - doubleValue) < 1.0E-4d;
    }

    /* renamed from: l */
    private int m21997l() {
        int i = this.f19125z;
        int i2 = 0;
        if (this.f19122w == 1) {
            i2 = this.f19112m.get(0).getIntrinsicHeight();
        }
        return i + i2;
    }

    /* renamed from: l0 */
    private float m21998l0(float f) {
        return (m21964N(f) * this.f19090R) + this.f19124y;
    }

    /* renamed from: m */
    private ValueAnimator m21999m(boolean z) {
        float f = 0.0f;
        float m22013z = m22013z(z ? this.f19117r : this.f19116q, z ? 0.0f : 1.0f);
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(m22013z, f);
        ofFloat.setDuration(z ? 83L : 117L);
        ofFloat.setInterpolator(z ? C2542a.f11728e : C2542a.f11726c);
        ofFloat.addUpdateListener(new C4913b());
        return ofFloat;
    }

    /* renamed from: m0 */
    private void m22000m0() {
        float f = this.f19087O;
        if (f == 0.0f) {
            return;
        }
        if (((int) f) != f) {
            Log.w(f19073a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "stepSize", Float.valueOf(f)));
        }
        float f2 = this.f19082J;
        if (((int) f2) != f2) {
            Log.w(f19073a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueFrom", Float.valueOf(f2)));
        }
        float f3 = this.f19083K;
        if (((int) f3) == f3) {
            return;
        }
        Log.w(f19073a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueTo", Float.valueOf(f3)));
    }

    /* renamed from: n */
    private void m22001n() {
        if (this.f19112m.size() > this.f19084L.size()) {
            List<C2529a> subList = this.f19112m.subList(this.f19084L.size(), this.f19112m.size());
            for (C2529a c2529a : subList) {
                if (C1132w.m6281R(this)) {
                    m22002o(c2529a);
                }
            }
            subList.clear();
        }
        while (this.f19112m.size() < this.f19084L.size()) {
            C2529a mo17857a = this.f19111l.mo17857a();
            this.f19112m.add(mo17857a);
            if (C1132w.m6281R(this)) {
                m21989h(mo17857a);
            }
        }
        int i = 1;
        if (this.f19112m.size() == 1) {
            i = 0;
        }
        for (C2529a c2529a2 : this.f19112m) {
            c2529a2.mo9324m0(i);
        }
    }

    /* renamed from: o */
    private void m22002o(C2529a c2529a) {
        AbstractC4864r m21735e = C4865s.m21735e(this);
        if (m21735e != null) {
            m21735e.mo17583b(c2529a);
            c2529a.mo9164w0(C4865s.m21734d(this));
        }
    }

    /* renamed from: p */
    private float m22003p(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        float f2 = (f - this.f19124y) / this.f19090R;
        float f3 = this.f19082J;
        return (f2 * (f3 - this.f19083K)) + f3;
    }

    /* renamed from: q */
    private void m22004q(int i) {
        for (L l : this.f19113n) {
            l.mo17842a(this, this.f19084L.get(i).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f19109j;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        m21971V(i);
    }

    /* renamed from: r */
    private void m22005r() {
        for (L l : this.f19113n) {
            Iterator<Float> it = this.f19084L.iterator();
            while (it.hasNext()) {
                l.mo17842a(this, it.next().floatValue(), false);
            }
        }
    }

    /* renamed from: s */
    private void m22006s(Canvas canvas, int i, int i2) {
        float[] activeRange = getActiveRange();
        int i3 = this.f19124y;
        float f = i;
        float f2 = i2;
        canvas.drawLine(i3 + (activeRange[0] * f), f2, i3 + (activeRange[1] * f), f2, this.f19100d);
    }

    private void setValuesInternal(ArrayList<Float> arrayList) {
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            if (this.f19084L.size() == arrayList.size() && this.f19084L.equals(arrayList)) {
                return;
            }
            this.f19084L = arrayList;
            this.f19093U = true;
            this.f19086N = 0;
            m21982d0();
            m22001n();
            m22005r();
            postInvalidate();
            return;
        }
        throw new IllegalArgumentException("At least one value must be set");
    }

    /* renamed from: t */
    private void m22007t(Canvas canvas, int i, int i2) {
        int i3;
        float[] activeRange = getActiveRange();
        float f = i;
        float f2 = this.f19124y + (activeRange[1] * f);
        if (f2 < i3 + i) {
            float f3 = i2;
            canvas.drawLine(f2, f3, i3 + i, f3, this.f19098c);
        }
        int i4 = this.f19124y;
        float f4 = i4 + (activeRange[0] * f);
        if (f4 > i4) {
            float f5 = i2;
            canvas.drawLine(i4, f5, f4, f5, this.f19098c);
        }
    }

    /* renamed from: u */
    private void m22008u(Canvas canvas, int i, int i2) {
        if (!isEnabled()) {
            Iterator<Float> it = this.f19084L.iterator();
            while (it.hasNext()) {
                canvas.drawCircle(this.f19124y + (m21964N(it.next().floatValue()) * i), i2, this.f19075A, this.f19102e);
            }
        }
        Iterator<Float> it2 = this.f19084L.iterator();
        while (it2.hasNext()) {
            canvas.save();
            int m21964N = this.f19124y + ((int) (m21964N(it2.next().floatValue()) * i));
            int i3 = this.f19075A;
            canvas.translate(m21964N - i3, i2 - i3);
            this.f19101d0.draw(canvas);
            canvas.restore();
        }
    }

    /* renamed from: v */
    private void m22009v() {
        if (this.f19122w == 2) {
            return;
        }
        if (!this.f19115p) {
            this.f19115p = true;
            ValueAnimator m21999m = m21999m(true);
            this.f19116q = m21999m;
            this.f19117r = null;
            m21999m.start();
        }
        Iterator<C2529a> it = this.f19112m.iterator();
        for (int i = 0; i < this.f19084L.size() && it.hasNext(); i++) {
            if (i != this.f19086N) {
                m21972W(it.next(), this.f19084L.get(i).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f19112m.size()), Integer.valueOf(this.f19084L.size())));
        }
        m21972W(it.next(), this.f19084L.get(this.f19086N).floatValue());
    }

    /* renamed from: w */
    private void m22010w() {
        if (this.f19115p) {
            this.f19115p = false;
            ValueAnimator m21999m = m21999m(false);
            this.f19117r = m21999m;
            this.f19116q = null;
            m21999m.addListener(new C4914c());
            this.f19117r.start();
        }
    }

    /* renamed from: x */
    private void m22011x(int i) {
        if (i == 1) {
            m21962L(SubsamplingScaleImageView.TILE_SIZE_AUTO);
        } else if (i == 2) {
            m21962L(Integer.MIN_VALUE);
        } else if (i == 17) {
            m21963M(SubsamplingScaleImageView.TILE_SIZE_AUTO);
        } else if (i != 66) {
        } else {
            m21963M(Integer.MIN_VALUE);
        }
    }

    /* renamed from: y */
    public String m22012y(float f) {
        if (mo17770C()) {
            return this.f19080H.mo17867a(f);
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    /* renamed from: z */
    private static float m22013z(ValueAnimator valueAnimator, float f) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f;
        }
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return floatValue;
    }

    /* renamed from: C */
    public boolean mo17770C() {
        return this.f19080H != null;
    }

    /* renamed from: F */
    final boolean mo17845F() {
        return C1132w.m6249B(this) == 1;
    }

    /* renamed from: S */
    protected boolean mo17839S() {
        if (this.f19085M != -1) {
            return true;
        }
        float m32949xd308d34d = m32949xd308d34d();
        float m21998l0 = m21998l0(m32949xd308d34d);
        this.f19085M = 0;
        float abs = Math.abs(this.f19084L.get(0).floatValue() - m32949xd308d34d);
        for (int i = 1; i < this.f19084L.size(); i++) {
            float abs2 = Math.abs(this.f19084L.get(i).floatValue() - m32949xd308d34d);
            float m21998l02 = m21998l0(this.f19084L.get(i).floatValue());
            if (Float.compare(abs2, abs) > 1) {
                break;
            }
            boolean z = !mo17845F() ? m21998l02 - m21998l0 < 0.0f : m21998l02 - m21998l0 > 0.0f;
            if (Float.compare(abs2, abs) >= 0) {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else if (Math.abs(m21998l02 - m21998l0) < this.f19118s) {
                    this.f19085M = -1;
                    return false;
                } else if (!z) {
                }
            }
            this.f19085M = i;
            abs = abs2;
        }
        return this.f19085M != -1;
    }

    /* renamed from: c0 */
    void mo17846c0(int i, Rect rect) {
        int m21964N = this.f19124y + ((int) (m21964N(getValues().get(i).floatValue()) * this.f19090R));
        int m21997l = m21997l();
        int i2 = this.f19075A;
        rect.set(m21964N - i2, m21997l - i2, m21964N + i2, m21997l + i2);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f19108i.mo6162v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f19098c.setColor(m21954B(this.f19099c0));
        this.f19100d.setColor(m21954B(this.f19097b0));
        this.f19106g.setColor(m21954B(this.f19096a0));
        this.f19107h.setColor(m21954B(this.f19095W));
        for (C2529a c2529a : this.f19112m) {
            if (c2529a.isStateful()) {
                c2529a.setState(getDrawableState());
            }
        }
        if (this.f19101d0.isStateful()) {
            this.f19101d0.setState(getDrawableState());
        }
        this.f19104f.setColor(m21954B(this.f19094V));
        this.f19104f.setAlpha(63);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    /* renamed from: getAccessibilityFocusedVirtualViewId */
    final int m32950x9036b90c() {
        return this.f19108i.mo6164x();
    }

    public int getActiveThumbIndex() {
        return this.f19085M;
    }

    public int getFocusedThumbIndex() {
        return this.f19086N;
    }

    public int getHaloRadius() {
        return this.f19076B;
    }

    public ColorStateList getHaloTintList() {
        return this.f19094V;
    }

    public int getLabelBehavior() {
        return this.f19122w;
    }

    protected float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.f19087O;
    }

    public float getThumbElevation() {
        return this.f19101d0.mo9332w();
    }

    public int getThumbRadius() {
        return this.f19075A;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f19101d0.mo9289E();
    }

    public float getThumbStrokeWidth() {
        return this.f19101d0.mo9290G();
    }

    public ColorStateList getThumbTintList() {
        return this.f19101d0.mo9333x();
    }

    public ColorStateList getTickActiveTintList() {
        return this.f19095W;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f19096a0;
    }

    public ColorStateList getTickTintList() {
        if (this.f19096a0.equals(this.f19095W)) {
            return this.f19095W;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f19097b0;
    }

    public int getTrackHeight() {
        return this.f19123x;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f19099c0;
    }

    public int getTrackSidePadding() {
        return this.f19124y;
    }

    public ColorStateList getTrackTintList() {
        if (this.f19099c0.equals(this.f19097b0)) {
            return this.f19097b0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.f19090R;
    }

    public float getValueFrom() {
        return this.f19082J;
    }

    public float getValueTo() {
        return this.f19083K;
    }

    public List<Float> getValues() {
        return new ArrayList(this.f19084L);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (C2529a c2529a : this.f19112m) {
            m21989h(c2529a);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        AbstractC4911c<S, L, T>.RunnableC4915d runnableC4915d = this.f19110k;
        if (runnableC4915d != null) {
            removeCallbacks(runnableC4915d);
        }
        this.f19115p = false;
        for (C2529a c2529a : this.f19112m) {
            m22002o(c2529a);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f19093U) {
            m21986f0();
            m21958H();
        }
        super.onDraw(canvas);
        int m21997l = m21997l();
        m22007t(canvas, this.f19090R, m21997l);
        if (((Float) Collections.max(getValues())).floatValue() > this.f19082J) {
            m22006s(canvas, this.f19090R, m21997l);
        }
        m21960J(canvas);
        if ((this.f19081I || isFocused()) && isEnabled()) {
            m21959I(canvas, this.f19090R, m21997l);
            if (this.f19085M != -1) {
                m22009v();
            }
        }
        m22008u(canvas, this.f19090R, m21997l);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            m22011x(i);
            this.f19108i.mo6159V(this.f19086N);
            return;
        }
        this.f19085M = -1;
        m22010w();
        this.f19108i.mo6161o(this.f19086N);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.f19084L.size() == 1) {
            this.f19085M = 0;
        }
        if (this.f19085M == -1) {
            Boolean m21965O = m21965O(i, keyEvent);
            return m21965O != null ? m21965O.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        this.f19092T |= keyEvent.isLongPress();
        Float m21991i = m21991i(i);
        if (m21991i != null) {
            if (m21974Y(this.f19084L.get(this.f19085M).floatValue() + m21991i.floatValue())) {
                m21982d0();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m21962L(1);
                }
                if (!keyEvent.isShiftPressed()) {
                    return false;
                }
                return m21962L(-1);
            } else if (i != 66) {
                return super.onKeyDown(i, keyEvent);
            }
        }
        this.f19085M = -1;
        m22010w();
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.f19092T = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.f19121v;
        int i4 = 0;
        if (this.f19122w == 1) {
            i4 = this.f19112m.get(0).getIntrinsicHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + i4, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        C4917f c4917f = (C4917f) parcelable;
        super.onRestoreInstanceState(c4917f.getSuperState());
        this.f19082J = c4917f.f19135a;
        this.f19083K = c4917f.f19136b;
        setValuesInternal(c4917f.f19137c);
        this.f19087O = c4917f.f19138d;
        if (c4917f.f19139e) {
            requestFocus();
        }
        m22005r();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C4917f c4917f = new C4917f(super.onSaveInstanceState());
        c4917f.f19135a = this.f19082J;
        c4917f.f19136b = this.f19083K;
        c4917f.f19137c = new ArrayList<>(this.f19084L);
        c4917f.f19138d = this.f19087O;
        c4917f.f19139e = hasFocus();
        return c4917f;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        m21984e0(i);
        m21982d0();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float f = (x - this.f19124y) / this.f19090R;
        this.f19103e0 = f;
        float max = Math.max(0.0f, f);
        this.f19103e0 = max;
        this.f19103e0 = Math.min(1.0f, max);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f19081I = false;
                MotionEvent motionEvent2 = this.f19079G;
                if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.f19079G.getX() - motionEvent.getX()) <= this.f19118s && Math.abs(this.f19079G.getY() - motionEvent.getY()) <= this.f19118s && mo17839S()) {
                    m21966P();
                }
                if (this.f19085M != -1) {
                    m21979b0();
                    this.f19085M = -1;
                    m21967Q();
                }
                m22010w();
            } else if (actionMasked == 2) {
                if (!this.f19081I) {
                    if (m21956E() && Math.abs(x - this.f19078D) < this.f19118s) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    m21966P();
                }
                if (mo17839S()) {
                    this.f19081I = true;
                    m21979b0();
                    m21982d0();
                }
            }
            invalidate();
        } else {
            this.f19078D = x;
            if (!m21956E()) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (mo17839S()) {
                    requestFocus();
                    this.f19081I = true;
                    m21979b0();
                    m21982d0();
                    invalidate();
                    m21966P();
                }
            }
        }
        setPressed(this.f19081I);
        this.f19079G = MotionEvent.obtain(motionEvent);
        return true;
    }

    public void setActiveThumbIndex(int i) {
        this.f19085M = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.f19084L.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f19086N = i;
        this.f19108i.mo6159V(i);
        postInvalidate();
    }

    public void setHaloRadius(int i) {
        if (i == this.f19076B) {
            return;
        }
        this.f19076B = i;
        Drawable background = getBackground();
        if (m21973X() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            C2561a.m12746a((RippleDrawable) background, this.f19076B);
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19094V)) {
            return;
        }
        this.f19094V = colorStateList;
        Drawable background = getBackground();
        if (!m21973X() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.f19104f.setColor(m21954B(colorStateList));
        this.f19104f.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.f19122w != i) {
            this.f19122w = i;
            requestLayout();
        }
    }

    public void setLabelFormatter(AbstractC4920d abstractC4920d) {
        this.f19080H = abstractC4920d;
    }

    public void setSeparationUnit(int i) {
        this.f19105f0 = i;
    }

    public void setStepSize(float f) {
        if (f >= 0.0f) {
            if (this.f19087O == f) {
                return;
            }
            this.f19087O = f;
            this.f19093U = true;
            postInvalidate();
            return;
        }
        throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(f), Float.toString(this.f19082J), Float.toString(this.f19083K)));
    }

    public void setThumbElevation(float f) {
        this.f19101d0.mo9302Z(f);
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbRadius(int i) {
        if (i == this.f19075A) {
            return;
        }
        this.f19075A = i;
        m21961K();
        this.f19101d0.setShapeAppearanceModel(C2596m.m12904a().mo9373q(0, this.f19075A).mo9370m());
        C2588h c2588h = this.f19101d0;
        int i2 = this.f19075A;
        c2588h.setBounds(0, 0, i2 * 2, i2 * 2);
        postInvalidate();
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f19101d0.mo9323l0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            setThumbStrokeColor(C0855a.m4859c(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.f19101d0.mo9324m0(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19101d0.mo9333x())) {
            return;
        }
        this.f19101d0.mo9303a0(colorStateList);
        invalidate();
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19095W)) {
            return;
        }
        this.f19095W = colorStateList;
        this.f19107h.setColor(m21954B(colorStateList));
        invalidate();
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19096a0)) {
            return;
        }
        this.f19096a0 = colorStateList;
        this.f19106g.setColor(m21954B(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.f19089Q != z) {
            this.f19089Q = z;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19097b0)) {
            return;
        }
        this.f19097b0 = colorStateList;
        this.f19100d.setColor(m21954B(colorStateList));
        invalidate();
    }

    public void setTrackHeight(int i) {
        if (this.f19123x != i) {
            this.f19123x = i;
            m21955D();
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19099c0)) {
            return;
        }
        this.f19099c0 = colorStateList;
        this.f19098c.setColor(m21954B(colorStateList));
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.f19082J = f;
        this.f19093U = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.f19083K = f;
        this.f19093U = true;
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
