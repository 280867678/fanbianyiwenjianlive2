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
import com.google.android.material.internal.AbstractC4888r;
import com.google.android.material.internal.C4853c;
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.slider.AbstractC4933a;
import com.google.android.material.slider.AbstractC4934b;
import com.google.android.material.slider.AbstractC4935c;
import com.google.android.material.theme.p325a.C5035a;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p032f.C1036a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p042i.p044b.AbstractC1174a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2550c;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2557j;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p167a0.C2547a;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p173r.C2579a;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* renamed from: com.google.android.material.slider.c */
/* loaded from: classes.dex */
public abstract class AbstractC4935c<S extends AbstractC4935c<S, L, T>, L extends AbstractC4933a<S>, T extends AbstractC4934b<S>> extends View {

    /* renamed from: a */
    private static final String f19086a = AbstractC4935c.class.getSimpleName();

    /* renamed from: b */
    static final int f19087b = C2558k.f11148H;

    /* renamed from: A */
    private int f19088A;

    /* renamed from: B */
    private int f19089B;

    /* renamed from: C */
    private int f19090C;

    /* renamed from: D */
    private float f19091D;

    /* renamed from: G */
    private MotionEvent f19092G;

    /* renamed from: H */
    private AbstractC4944d f19093H;

    /* renamed from: I */
    private boolean f19094I;

    /* renamed from: J */
    private float f19095J;

    /* renamed from: K */
    private float f19096K;

    /* renamed from: L */
    private ArrayList<Float> f19097L;

    /* renamed from: M */
    private int f19098M;

    /* renamed from: N */
    private int f19099N;

    /* renamed from: O */
    private float f19100O;

    /* renamed from: P */
    private float[] f19101P;

    /* renamed from: Q */
    private boolean f19102Q;

    /* renamed from: R */
    private int f19103R;

    /* renamed from: S */
    private boolean f19104S;

    /* renamed from: T */
    private boolean f19105T;

    /* renamed from: U */
    private boolean f19106U;

    /* renamed from: V */
    private ColorStateList f19107V;

    /* renamed from: W */
    private ColorStateList f19108W;

    /* renamed from: a0 */
    private ColorStateList f19109a0;

    /* renamed from: b0 */
    private ColorStateList f19110b0;

    /* renamed from: c */
    private final Paint f19111c;

    /* renamed from: c0 */
    private ColorStateList f19112c0;

    /* renamed from: d */
    private final Paint f19113d;

    /* renamed from: d0 */
    private final C2606h f19114d0;

    /* renamed from: e */
    private final Paint f19115e;

    /* renamed from: e0 */
    private float f19116e0;

    /* renamed from: f */
    private final Paint f19117f;

    /* renamed from: f0 */
    private int f19118f0;

    /* renamed from: g */
    private final Paint f19119g;

    /* renamed from: h */
    private final Paint f19120h;

    /* renamed from: i */
    private final C4940e f19121i;

    /* renamed from: j */
    private final AccessibilityManager f19122j;

    /* renamed from: k */
    private AbstractC4935c<S, L, T>.RunnableC4939d f19123k;

    /* renamed from: l */
    private final AbstractC4943g f19124l;

    /* renamed from: m */
    private final List<C2547a> f19125m;

    /* renamed from: n */
    private final List<L> f19126n;

    /* renamed from: o */
    private final List<T> f19127o;

    /* renamed from: p */
    private boolean f19128p;

    /* renamed from: q */
    private ValueAnimator f19129q;

    /* renamed from: r */
    private ValueAnimator f19130r;

    /* renamed from: s */
    private final int f19131s;

    /* renamed from: t */
    private int f19132t;

    /* renamed from: u */
    private int f19133u;

    /* renamed from: v */
    private int f19134v;

    /* renamed from: w */
    private int f19135w;

    /* renamed from: x */
    private int f19136x;

    /* renamed from: y */
    private int f19137y;

    /* renamed from: z */
    private int f19138z;

    /* renamed from: com.google.android.material.slider.c$a */
    /* loaded from: classes.dex */
    public class C4936a implements AbstractC4943g {

        /* renamed from: a */
        final /* synthetic */ AttributeSet f19139a;

        /* renamed from: b */
        final /* synthetic */ int f19140b;

        C4936a(AttributeSet attributeSet, int i) {
            AbstractC4935c.this = r1;
            this.f19139a = attributeSet;
            this.f19140b = i;
        }

        @Override // com.google.android.material.slider.AbstractC4935c.AbstractC4943g
        /* renamed from: a */
        public C2547a mo9047a() {
            TypedArray m9304h = C4883n.m9304h(AbstractC4935c.this.getContext(), this.f19139a, C2559l.f11649s6, this.f19140b, AbstractC4935c.f19087b, new int[0]);
            C2547a m9105R = AbstractC4935c.m9105R(AbstractC4935c.this.getContext(), m9304h);
            m9304h.recycle();
            return m9105R;
        }
    }

    /* renamed from: com.google.android.material.slider.c$b */
    /* loaded from: classes.dex */
    public class C4937b implements ValueAnimator.AnimatorUpdateListener {
        C4937b() {
            AbstractC4935c.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (C2547a c2547a : AbstractC4935c.this.f19125m) {
                c2547a.m16785B0(floatValue);
            }
            C1150w.m21549d0(AbstractC4935c.this);
        }
    }

    /* renamed from: com.google.android.material.slider.c$c */
    /* loaded from: classes.dex */
    public class C4938c extends AnimatorListenerAdapter {
        C4938c() {
            AbstractC4935c.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            for (C2547a c2547a : AbstractC4935c.this.f19125m) {
                C4889s.m9290e(AbstractC4935c.this).mo9295b(c2547a);
            }
        }
    }

    /* renamed from: com.google.android.material.slider.c$d */
    /* loaded from: classes.dex */
    public class RunnableC4939d implements Runnable {

        /* renamed from: a */
        int f19144a;

        private RunnableC4939d() {
            AbstractC4935c.this = r1;
            this.f19144a = -1;
        }

        /* synthetic */ RunnableC4939d(AbstractC4935c abstractC4935c, C4936a c4936a) {
            this();
        }

        /* renamed from: a */
        void m9055a(int i) {
            this.f19144a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4935c.this.f19121i.m21430W(this.f19144a, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.slider.c$e */
    /* loaded from: classes.dex */
    public static class C4940e extends AbstractC1174a {

        /* renamed from: q */
        private final AbstractC4935c<?, ?, ?> f19146q;

        /* renamed from: r */
        Rect f19147r = new Rect();

        C4940e(AbstractC4935c<?, ?, ?> abstractC4935c) {
            super(abstractC4935c);
            this.f19146q = abstractC4935c;
        }

        /* renamed from: Y */
        private String m9050Y(int i) {
            Context context;
            int i2;
            if (i == this.f19146q.getValues().size() - 1) {
                context = this.f19146q.getContext();
                i2 = C2557j.f11127m;
            } else if (i != 0) {
                return "";
            } else {
                context = this.f19146q.getContext();
                i2 = C2557j.f11128n;
            }
            return context.getString(i2);
        }

        @Override // p006b.p042i.p044b.AbstractC1174a
        /* renamed from: B */
        protected int mo9054B(float f, float f2) {
            for (int i = 0; i < this.f19146q.getValues().size(); i++) {
                this.f19146q.m9091c0(i, this.f19147r);
                if (this.f19147r.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // p006b.p042i.p044b.AbstractC1174a
        /* renamed from: C */
        protected void mo9053C(List<Integer> list) {
            for (int i = 0; i < this.f19146q.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
            if (r4.f19146q.m9095a0(r5, r7.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) != false) goto L16;
         */
        @Override // p006b.p042i.p044b.AbstractC1174a
        /* renamed from: L */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected boolean mo9052L(int i, int i2, Bundle bundle) {
            if (!this.f19146q.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                }
                return false;
            }
            float m9074k = this.f19146q.m9074k(20);
            if (i2 == 8192) {
                m9074k = -m9074k;
            }
            if (this.f19146q.m9117F()) {
                m9074k = -m9074k;
            }
            if (!this.f19146q.m9095a0(i, C1036a.m21948a(this.f19146q.getValues().get(i).floatValue() + m9074k, this.f19146q.getValueFrom(), this.f19146q.getValueTo()))) {
                return false;
            }
            this.f19146q.m9089d0();
            this.f19146q.postInvalidate();
            m21444E(i);
            return true;
        }

        @Override // p006b.p042i.p044b.AbstractC1174a
        /* renamed from: P */
        protected void mo9051P(int i, C1116c c1116c) {
            c1116c.m21718b(C1116c.C1117a.f5729H);
            List<Float> values = this.f19146q.getValues();
            float floatValue = values.get(i).floatValue();
            float valueFrom = this.f19146q.getValueFrom();
            float valueTo = this.f19146q.getValueTo();
            if (this.f19146q.isEnabled()) {
                if (floatValue > valueFrom) {
                    c1116c.m21720a(8192);
                }
                if (floatValue < valueTo) {
                    c1116c.m21720a(4096);
                }
            }
            c1116c.m21677v0(C1116c.C1120d.m21661a(1, valueFrom, valueTo, floatValue));
            c1116c.m21715c0(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f19146q.getContentDescription() != null) {
                sb.append(this.f19146q.getContentDescription());
                sb.append(",");
            }
            if (values.size() > 1) {
                sb.append(m9050Y(i));
                sb.append(this.f19146q.m9057y(floatValue));
            }
            c1116c.m21707g0(sb.toString());
            this.f19146q.m9091c0(i, this.f19147r);
            c1116c.m21723X(this.f19147r);
        }
    }

    /* renamed from: com.google.android.material.slider.c$f */
    /* loaded from: classes.dex */
    public static class C4941f extends View.BaseSavedState {
        public static final Parcelable.Creator<C4941f> CREATOR = new C4942a();

        /* renamed from: a */
        float f19148a;

        /* renamed from: b */
        float f19149b;

        /* renamed from: c */
        ArrayList<Float> f19150c;

        /* renamed from: d */
        float f19151d;

        /* renamed from: e */
        boolean f19152e;

        /* renamed from: com.google.android.material.slider.c$f$a */
        /* loaded from: classes.dex */
        static class C4942a implements Parcelable.Creator<C4941f> {
            C4942a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4941f createFromParcel(Parcel parcel) {
                return new C4941f(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C4941f[] newArray(int i) {
                return new C4941f[i];
            }
        }

        private C4941f(Parcel parcel) {
            super(parcel);
            this.f19148a = parcel.readFloat();
            this.f19149b = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.f19150c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f19151d = parcel.readFloat();
            this.f19152e = parcel.createBooleanArray()[0];
        }

        /* synthetic */ C4941f(Parcel parcel, C4936a c4936a) {
            this(parcel);
        }

        C4941f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.f19148a);
            parcel.writeFloat(this.f19149b);
            parcel.writeList(this.f19150c);
            parcel.writeFloat(this.f19151d);
            parcel.writeBooleanArray(new boolean[]{this.f19152e});
        }
    }

    /* renamed from: com.google.android.material.slider.c$g */
    /* loaded from: classes.dex */
    public interface AbstractC4943g {
        /* renamed from: a */
        C2547a mo9047a();
    }

    public AbstractC4935c(Context context) {
        this(context, null);
    }

    public AbstractC4935c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10879L);
    }

    public AbstractC4935c(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, f19087b), attributeSet, i);
        this.f19125m = new ArrayList();
        this.f19126n = new ArrayList();
        this.f19127o = new ArrayList();
        this.f19128p = false;
        this.f19094I = false;
        this.f19097L = new ArrayList<>();
        this.f19098M = -1;
        this.f19099N = -1;
        this.f19100O = 0.0f;
        this.f19102Q = true;
        this.f19105T = false;
        C2606h c2606h = new C2606h();
        this.f19114d0 = c2606h;
        this.f19118f0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f19111c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.f19113d = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint(1);
        this.f19115e = paint3;
        paint3.setStyle(Paint.Style.FILL);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f19117f = paint4;
        paint4.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.f19119g = paint5;
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.f19120h = paint6;
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        m9116G(context2.getResources());
        this.f19124l = new C4936a(attributeSet, i);
        m9102U(context2, attributeSet, i);
        setFocusable(true);
        setClickable(true);
        c2606h.m16569i0(2);
        this.f19131s = ViewConfiguration.get(context2).getScaledTouchSlop();
        C4940e c4940e = new C4940e(this);
        this.f19121i = c4940e;
        C1150w.m21529n0(this, c4940e);
        this.f19122j = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    /* renamed from: A */
    private float m9122A(int i, float f) {
        float f2 = 0.0f;
        if (this.f19100O == 0.0f) {
            f2 = getMinSeparation();
        }
        if (this.f19118f0 == 0) {
            f2 = m9066p(f2);
        }
        if (m9117F()) {
            f2 = -f2;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        return C1036a.m21948a(f, i3 < 0 ? this.f19095J : this.f19097L.get(i3).floatValue() + f2, i2 >= this.f19097L.size() ? this.f19096K : this.f19097L.get(i2).floatValue() - f2);
    }

    /* renamed from: B */
    private int m9121B(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* renamed from: D */
    private void m9119D() {
        this.f19111c.setStrokeWidth(this.f19136x);
        this.f19113d.setStrokeWidth(this.f19136x);
        this.f19119g.setStrokeWidth(this.f19136x / 2.0f);
        this.f19120h.setStrokeWidth(this.f19136x / 2.0f);
    }

    /* renamed from: E */
    private boolean m9118E() {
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
    private void m9116G(Resources resources) {
        this.f19134v = resources.getDimensionPixelSize(C2551d.f10986l0);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C2551d.f10982j0);
        this.f19132t = dimensionPixelOffset;
        this.f19137y = dimensionPixelOffset;
        this.f19133u = resources.getDimensionPixelSize(C2551d.f10980i0);
        this.f19138z = resources.getDimensionPixelOffset(C2551d.f10984k0);
        this.f19090C = resources.getDimensionPixelSize(C2551d.f10978h0);
    }

    /* renamed from: H */
    private void m9115H() {
        if (this.f19100O <= 0.0f) {
            return;
        }
        m9085f0();
        int min = Math.min((int) (((this.f19096K - this.f19095J) / this.f19100O) + 1.0f), (this.f19103R / (this.f19136x * 2)) + 1);
        float[] fArr = this.f19101P;
        if (fArr == null || fArr.length != min * 2) {
            this.f19101P = new float[min * 2];
        }
        float f = this.f19103R / (min - 1);
        for (int i = 0; i < min * 2; i += 2) {
            float[] fArr2 = this.f19101P;
            fArr2[i] = this.f19137y + ((i / 2) * f);
            fArr2[i + 1] = m9072l();
        }
    }

    /* renamed from: I */
    private void m9114I(Canvas canvas, int i, int i2) {
        if (m9099X()) {
            int m9109N = (int) (this.f19137y + (m9109N(this.f19097L.get(this.f19099N).floatValue()) * i));
            if (Build.VERSION.SDK_INT < 28) {
                int i3 = this.f19089B;
                canvas.clipRect(m9109N - i3, i2 - i3, m9109N + i3, i3 + i2, Region.Op.UNION);
            }
            canvas.drawCircle(m9109N, i2, this.f19089B, this.f19117f);
        }
    }

    /* renamed from: J */
    private void m9113J(Canvas canvas) {
        if (!this.f19102Q || this.f19100O <= 0.0f) {
            return;
        }
        float[] activeRange = getActiveRange();
        int m9103T = m9103T(this.f19101P, activeRange[0]);
        int m9103T2 = m9103T(this.f19101P, activeRange[1]);
        int i = m9103T * 2;
        canvas.drawPoints(this.f19101P, 0, i, this.f19119g);
        int i2 = m9103T2 * 2;
        canvas.drawPoints(this.f19101P, i, i2 - i, this.f19120h);
        float[] fArr = this.f19101P;
        canvas.drawPoints(fArr, i2, fArr.length - i2, this.f19119g);
    }

    /* renamed from: K */
    private void m9112K() {
        this.f19137y = this.f19132t + Math.max(this.f19088A - this.f19133u, 0);
        if (C1150w.m21565S(this)) {
            m9087e0(getWidth());
        }
    }

    /* renamed from: L */
    private boolean m9111L(int i) {
        int i2 = this.f19099N;
        int m21946c = (int) C1036a.m21946c(i2 + i, 0L, this.f19097L.size() - 1);
        this.f19099N = m21946c;
        if (m21946c == i2) {
            return false;
        }
        if (this.f19098M != -1) {
            this.f19098M = m21946c;
        }
        m9089d0();
        postInvalidate();
        return true;
    }

    /* renamed from: M */
    private boolean m9110M(int i) {
        if (m9117F()) {
            i = i == Integer.MIN_VALUE ? SubsamplingScaleImageView.TILE_SIZE_AUTO : -i;
        }
        return m9111L(i);
    }

    /* renamed from: N */
    private float m9109N(float f) {
        float f2 = this.f19095J;
        float f3 = (f - f2) / (this.f19096K - f2);
        return m9117F() ? 1.0f - f3 : f3;
    }

    /* renamed from: O */
    private Boolean m9108O(int i, KeyEvent keyEvent) {
        if (i == 61) {
            return keyEvent.hasNoModifiers() ? Boolean.valueOf(m9111L(1)) : keyEvent.isShiftPressed() ? Boolean.valueOf(m9111L(-1)) : Boolean.FALSE;
        }
        if (i != 66) {
            if (i != 81) {
                if (i == 69) {
                    m9111L(-1);
                    return Boolean.TRUE;
                } else if (i != 70) {
                    switch (i) {
                        case 21:
                            m9110M(-1);
                            return Boolean.TRUE;
                        case 22:
                            m9110M(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            m9111L(1);
            return Boolean.TRUE;
        }
        this.f19098M = this.f19099N;
        postInvalidate();
        return Boolean.TRUE;
    }

    /* renamed from: P */
    private void m9107P() {
        for (T t : this.f19127o) {
            t.m9124a(this);
        }
    }

    /* renamed from: Q */
    private void m9106Q() {
        for (T t : this.f19127o) {
            t.m9123b(this);
        }
    }

    /* renamed from: R */
    public static C2547a m9105R(Context context, TypedArray typedArray) {
        return C2547a.m16777u0(context, null, 0, typedArray.getResourceId(C2559l.f11186A6, C2558k.f11152L));
    }

    /* renamed from: T */
    private static int m9103T(float[] fArr, float f) {
        return Math.round(f * ((fArr.length / 2) - 1));
    }

    /* renamed from: U */
    private void m9102U(Context context, AttributeSet attributeSet, int i) {
        TypedArray m9304h = C4883n.m9304h(context, attributeSet, C2559l.f11649s6, i, f19087b, new int[0]);
        this.f19095J = m9304h.getFloat(C2559l.f11682v6, 0.0f);
        this.f19096K = m9304h.getFloat(C2559l.f11693w6, 1.0f);
        setValues(Float.valueOf(this.f19095J));
        this.f19100O = m9304h.getFloat(C2559l.f11671u6, 0.0f);
        int i2 = C2559l.f11291K6;
        boolean hasValue = m9304h.hasValue(i2);
        int i3 = hasValue ? i2 : C2559l.f11311M6;
        if (!hasValue) {
            i2 = C2559l.f11301L6;
        }
        ColorStateList m16646a = C2587c.m16646a(context, m9304h, i3);
        if (m16646a == null) {
            m16646a = C0873a.m22741c(context, C2550c.f10931k);
        }
        setTrackInactiveTintList(m16646a);
        ColorStateList m16646a2 = C2587c.m16646a(context, m9304h, i2);
        if (m16646a2 == null) {
            m16646a2 = C0873a.m22741c(context, C2550c.f10928h);
        }
        setTrackActiveTintList(m16646a2);
        this.f19114d0.m16585a0(C2587c.m16646a(context, m9304h, C2559l.f11197B6));
        int i4 = C2559l.f11230E6;
        if (m9304h.hasValue(i4)) {
            setThumbStrokeColor(C2587c.m16646a(context, m9304h, i4));
        }
        setThumbStrokeWidth(m9304h.getDimension(C2559l.f11241F6, 0.0f));
        ColorStateList m16646a3 = C2587c.m16646a(context, m9304h, C2559l.f11704x6);
        if (m16646a3 == null) {
            m16646a3 = C0873a.m22741c(context, C2550c.f10929i);
        }
        setHaloTintList(m16646a3);
        this.f19102Q = m9304h.getBoolean(C2559l.f11281J6, true);
        int i5 = C2559l.f11251G6;
        boolean hasValue2 = m9304h.hasValue(i5);
        int i6 = hasValue2 ? i5 : C2559l.f11271I6;
        if (!hasValue2) {
            i5 = C2559l.f11261H6;
        }
        ColorStateList m16646a4 = C2587c.m16646a(context, m9304h, i6);
        if (m16646a4 == null) {
            m16646a4 = C0873a.m22741c(context, C2550c.f10930j);
        }
        setTickInactiveTintList(m16646a4);
        ColorStateList m16646a5 = C2587c.m16646a(context, m9304h, i5);
        if (m16646a5 == null) {
            m16646a5 = C0873a.m22741c(context, C2550c.f10927g);
        }
        setTickActiveTintList(m16646a5);
        setThumbRadius(m9304h.getDimensionPixelSize(C2559l.f11219D6, 0));
        setHaloRadius(m9304h.getDimensionPixelSize(C2559l.f11715y6, 0));
        setThumbElevation(m9304h.getDimension(C2559l.f11208C6, 0.0f));
        setTrackHeight(m9304h.getDimensionPixelSize(C2559l.f11321N6, 0));
        this.f19135w = m9304h.getInt(C2559l.f11726z6, 0);
        if (!m9304h.getBoolean(C2559l.f11660t6, true)) {
            setEnabled(false);
        }
        m9304h.recycle();
    }

    /* renamed from: V */
    private void m9101V(int i) {
        AbstractC4935c<S, L, T>.RunnableC4939d runnableC4939d = this.f19123k;
        if (runnableC4939d == null) {
            this.f19123k = new RunnableC4939d(this, null);
        } else {
            removeCallbacks(runnableC4939d);
        }
        this.f19123k.m9055a(i);
        postDelayed(this.f19123k, 200L);
    }

    /* renamed from: W */
    private void m9100W(C2547a c2547a, float f) {
        c2547a.m16784C0(m9057y(f));
        int m9109N = (this.f19137y + ((int) (m9109N(f) * this.f19103R))) - (c2547a.getIntrinsicWidth() / 2);
        int m9072l = m9072l() - (this.f19090C + this.f19088A);
        c2547a.setBounds(m9109N, m9072l - c2547a.getIntrinsicHeight(), c2547a.getIntrinsicWidth() + m9109N, m9072l);
        Rect rect = new Rect(c2547a.getBounds());
        C4853c.m9399c(C4889s.m9291d(this), this, rect);
        c2547a.setBounds(rect);
        C4889s.m9290e(this).mo9296a(c2547a);
    }

    /* renamed from: X */
    private boolean m9099X() {
        return this.f19104S || Build.VERSION.SDK_INT < 21 || !(getBackground() instanceof RippleDrawable);
    }

    /* renamed from: Y */
    private boolean m9098Y(float f) {
        return m9095a0(this.f19098M, f);
    }

    /* renamed from: Z */
    private double m9097Z(float f) {
        float f2 = this.f19100O;
        if (f2 > 0.0f) {
            int i = (int) ((this.f19096K - this.f19095J) / f2);
            return Math.round(f * i) / i;
        }
        return f;
    }

    /* renamed from: a0 */
    public boolean m9095a0(int i, float f) {
        if (Math.abs(f - this.f19097L.get(i).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.f19097L.set(i, Float.valueOf(m9122A(i, f)));
        this.f19099N = i;
        m9065q(i);
        return true;
    }

    /* renamed from: b0 */
    private boolean m9093b0() {
        return m9098Y(getValueOfTouchPosition());
    }

    /* renamed from: d0 */
    public void m9089d0() {
        if (m9099X() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (!(background instanceof RippleDrawable)) {
            return;
        }
        int m9109N = (int) ((m9109N(this.f19097L.get(this.f19099N).floatValue()) * this.f19103R) + this.f19137y);
        int m9072l = m9072l();
        int i = this.f19089B;
        C0485a.m24543l(background, m9109N - i, m9072l - i, m9109N + i, m9072l + i);
    }

    /* renamed from: e0 */
    private void m9087e0(int i) {
        this.f19103R = Math.max(i - (this.f19137y * 2), 0);
        m9115H();
    }

    /* renamed from: f0 */
    private void m9085f0() {
        if (this.f19106U) {
            m9079h0();
            m9077i0();
            m9083g0();
            m9075j0();
            m9069m0();
            this.f19106U = false;
        }
    }

    /* renamed from: g0 */
    private void m9083g0() {
        if (this.f19100O <= 0.0f || m9073k0(this.f19096K)) {
            return;
        }
        throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(this.f19100O), Float.toString(this.f19095J), Float.toString(this.f19096K)));
    }

    private float[] getActiveRange() {
        float floatValue = ((Float) Collections.max(getValues())).floatValue();
        float floatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.f19097L.size() == 1) {
            floatValue2 = this.f19095J;
        }
        float m9109N = m9109N(floatValue2);
        float m9109N2 = m9109N(floatValue);
        return m9117F() ? new float[]{m9109N2, m9109N} : new float[]{m9109N, m9109N2};
    }

    private float getValueOfTouchPosition() {
        double m9097Z = m9097Z(this.f19116e0);
        if (m9117F()) {
            m9097Z = 1.0d - m9097Z;
        }
        float f = this.f19096K;
        float f2 = this.f19095J;
        return (float) ((m9097Z * (f - f2)) + f2);
    }

    /* renamed from: getValueOfTouchPositionAbsolute */
    private float m9081xd308d34d() {
        float f = this.f19116e0;
        if (m9117F()) {
            f = 1.0f - f;
        }
        float f2 = this.f19096K;
        float f3 = this.f19095J;
        return (f * (f2 - f3)) + f3;
    }

    /* renamed from: h */
    private void m9080h(C2547a c2547a) {
        c2547a.m16786A0(C4889s.m9291d(this));
    }

    /* renamed from: h0 */
    private void m9079h0() {
        if (this.f19095J < this.f19096K) {
            return;
        }
        throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.toString(this.f19095J), Float.toString(this.f19096K)));
    }

    /* renamed from: i */
    private Float m9078i(int i) {
        float m9074k = this.f19105T ? m9074k(20) : m9076j();
        if (i == 21) {
            if (!m9117F()) {
                m9074k = -m9074k;
            }
            return Float.valueOf(m9074k);
        } else if (i == 22) {
            if (m9117F()) {
                m9074k = -m9074k;
            }
            return Float.valueOf(m9074k);
        } else if (i == 69) {
            return Float.valueOf(-m9074k);
        } else {
            if (i != 70 && i != 81) {
                return null;
            }
            return Float.valueOf(m9074k);
        }
    }

    /* renamed from: i0 */
    private void m9077i0() {
        if (this.f19096K > this.f19095J) {
            return;
        }
        throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.toString(this.f19096K), Float.toString(this.f19095J)));
    }

    /* renamed from: j */
    private float m9076j() {
        float f = this.f19100O;
        if (f == 0.0f) {
            return 1.0f;
        }
        return f;
    }

    /* renamed from: j0 */
    private void m9075j0() {
        Iterator<Float> it = this.f19097L.iterator();
        while (it.hasNext()) {
            Float next = it.next();
            if (next.floatValue() < this.f19095J || next.floatValue() > this.f19096K) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", Float.toString(next.floatValue()), Float.toString(this.f19095J), Float.toString(this.f19096K)));
            }
            if (this.f19100O > 0.0f && !m9073k0(next.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", Float.toString(next.floatValue()), Float.toString(this.f19095J), Float.toString(this.f19100O), Float.toString(this.f19100O)));
            }
        }
    }

    /* renamed from: k */
    public float m9074k(int i) {
        float f;
        float f2;
        float m9076j = m9076j();
        return (this.f19096K - this.f19095J) / m9076j <= i ? m9076j : Math.round(f / f2) * m9076j;
    }

    /* renamed from: k0 */
    private boolean m9073k0(float f) {
        double doubleValue = new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.f19095J))).divide(new BigDecimal(Float.toString(this.f19100O)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(doubleValue)) - doubleValue) < 1.0E-4d;
    }

    /* renamed from: l */
    private int m9072l() {
        int i = this.f19138z;
        int i2 = 0;
        if (this.f19135w == 1) {
            i2 = this.f19125m.get(0).getIntrinsicHeight();
        }
        return i + i2;
    }

    /* renamed from: l0 */
    private float m9071l0(float f) {
        return (m9109N(f) * this.f19103R) + this.f19137y;
    }

    /* renamed from: m */
    private ValueAnimator m9070m(boolean z) {
        float f = 0.0f;
        float m9056z = m9056z(z ? this.f19130r : this.f19129q, z ? 0.0f : 1.0f);
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(m9056z, f);
        ofFloat.setDuration(z ? 83L : 117L);
        ofFloat.setInterpolator(z ? C2560a.f11734e : C2560a.f11732c);
        ofFloat.addUpdateListener(new C4937b());
        return ofFloat;
    }

    /* renamed from: m0 */
    private void m9069m0() {
        float f = this.f19100O;
        if (f == 0.0f) {
            return;
        }
        if (((int) f) != f) {
            Log.w(f19086a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "stepSize", Float.valueOf(f)));
        }
        float f2 = this.f19095J;
        if (((int) f2) != f2) {
            Log.w(f19086a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueFrom", Float.valueOf(f2)));
        }
        float f3 = this.f19096K;
        if (((int) f3) == f3) {
            return;
        }
        Log.w(f19086a, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the  value correctly.", "valueTo", Float.valueOf(f3)));
    }

    /* renamed from: n */
    private void m9068n() {
        if (this.f19125m.size() > this.f19097L.size()) {
            List<C2547a> subList = this.f19125m.subList(this.f19097L.size(), this.f19125m.size());
            for (C2547a c2547a : subList) {
                if (C1150w.m21567R(this)) {
                    m9067o(c2547a);
                }
            }
            subList.clear();
        }
        while (this.f19125m.size() < this.f19097L.size()) {
            C2547a mo9047a = this.f19124l.mo9047a();
            this.f19125m.add(mo9047a);
            if (C1150w.m21567R(this)) {
                m9080h(mo9047a);
            }
        }
        int i = 1;
        if (this.f19125m.size() == 1) {
            i = 0;
        }
        for (C2547a c2547a2 : this.f19125m) {
            c2547a2.m16561m0(i);
        }
    }

    /* renamed from: o */
    private void m9067o(C2547a c2547a) {
        AbstractC4888r m9290e = C4889s.m9290e(this);
        if (m9290e != null) {
            m9290e.mo9295b(c2547a);
            c2547a.m16775w0(C4889s.m9291d(this));
        }
    }

    /* renamed from: p */
    private float m9066p(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        float f2 = (f - this.f19137y) / this.f19103R;
        float f3 = this.f19095J;
        return (f2 * (f3 - this.f19096K)) + f3;
    }

    /* renamed from: q */
    private void m9065q(int i) {
        for (L l : this.f19126n) {
            l.m9125a(this, this.f19097L.get(i).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f19122j;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        m9101V(i);
    }

    /* renamed from: r */
    private void m9064r() {
        for (L l : this.f19126n) {
            Iterator<Float> it = this.f19097L.iterator();
            while (it.hasNext()) {
                l.m9125a(this, it.next().floatValue(), false);
            }
        }
    }

    /* renamed from: s */
    private void m9063s(Canvas canvas, int i, int i2) {
        float[] activeRange = getActiveRange();
        int i3 = this.f19137y;
        float f = i;
        float f2 = i2;
        canvas.drawLine(i3 + (activeRange[0] * f), f2, i3 + (activeRange[1] * f), f2, this.f19113d);
    }

    private void setValuesInternal(ArrayList<Float> arrayList) {
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            if (this.f19097L.size() == arrayList.size() && this.f19097L.equals(arrayList)) {
                return;
            }
            this.f19097L = arrayList;
            this.f19106U = true;
            this.f19099N = 0;
            m9089d0();
            m9068n();
            m9064r();
            postInvalidate();
            return;
        }
        throw new IllegalArgumentException("At least one value must be set");
    }

    /* renamed from: t */
    private void m9062t(Canvas canvas, int i, int i2) {
        int i3;
        float[] activeRange = getActiveRange();
        float f = i;
        float f2 = this.f19137y + (activeRange[1] * f);
        if (f2 < i3 + i) {
            float f3 = i2;
            canvas.drawLine(f2, f3, i3 + i, f3, this.f19111c);
        }
        int i4 = this.f19137y;
        float f4 = i4 + (activeRange[0] * f);
        if (f4 > i4) {
            float f5 = i2;
            canvas.drawLine(i4, f5, f4, f5, this.f19111c);
        }
    }

    /* renamed from: u */
    private void m9061u(Canvas canvas, int i, int i2) {
        if (!isEnabled()) {
            Iterator<Float> it = this.f19097L.iterator();
            while (it.hasNext()) {
                canvas.drawCircle(this.f19137y + (m9109N(it.next().floatValue()) * i), i2, this.f19088A, this.f19115e);
            }
        }
        Iterator<Float> it2 = this.f19097L.iterator();
        while (it2.hasNext()) {
            canvas.save();
            int m9109N = this.f19137y + ((int) (m9109N(it2.next().floatValue()) * i));
            int i3 = this.f19088A;
            canvas.translate(m9109N - i3, i2 - i3);
            this.f19114d0.draw(canvas);
            canvas.restore();
        }
    }

    /* renamed from: v */
    private void m9060v() {
        if (this.f19135w == 2) {
            return;
        }
        if (!this.f19128p) {
            this.f19128p = true;
            ValueAnimator m9070m = m9070m(true);
            this.f19129q = m9070m;
            this.f19130r = null;
            m9070m.start();
        }
        Iterator<C2547a> it = this.f19125m.iterator();
        for (int i = 0; i < this.f19097L.size() && it.hasNext(); i++) {
            if (i != this.f19099N) {
                m9100W(it.next(), this.f19097L.get(i).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f19125m.size()), Integer.valueOf(this.f19097L.size())));
        }
        m9100W(it.next(), this.f19097L.get(this.f19099N).floatValue());
    }

    /* renamed from: w */
    private void m9059w() {
        if (this.f19128p) {
            this.f19128p = false;
            ValueAnimator m9070m = m9070m(false);
            this.f19130r = m9070m;
            this.f19129q = null;
            m9070m.addListener(new C4938c());
            this.f19130r.start();
        }
    }

    /* renamed from: x */
    private void m9058x(int i) {
        if (i == 1) {
            m9111L(SubsamplingScaleImageView.TILE_SIZE_AUTO);
        } else if (i == 2) {
            m9111L(Integer.MIN_VALUE);
        } else if (i == 17) {
            m9110M(SubsamplingScaleImageView.TILE_SIZE_AUTO);
        } else if (i != 66) {
        } else {
            m9110M(Integer.MIN_VALUE);
        }
    }

    /* renamed from: y */
    public String m9057y(float f) {
        if (mo9120C()) {
            return this.f19093H.m9046a(f);
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    /* renamed from: z */
    private static float m9056z(ValueAnimator valueAnimator, float f) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f;
        }
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return floatValue;
    }

    /* renamed from: C */
    public boolean mo9120C() {
        return this.f19093H != null;
    }

    /* renamed from: F */
    final boolean m9117F() {
        return C1150w.m21599B(this) == 1;
    }

    /* renamed from: S */
    protected boolean mo9104S() {
        if (this.f19098M != -1) {
            return true;
        }
        float m9081xd308d34d = m9081xd308d34d();
        float m9071l0 = m9071l0(m9081xd308d34d);
        this.f19098M = 0;
        float abs = Math.abs(this.f19097L.get(0).floatValue() - m9081xd308d34d);
        for (int i = 1; i < this.f19097L.size(); i++) {
            float abs2 = Math.abs(this.f19097L.get(i).floatValue() - m9081xd308d34d);
            float m9071l02 = m9071l0(this.f19097L.get(i).floatValue());
            if (Float.compare(abs2, abs) > 1) {
                break;
            }
            boolean z = !m9117F() ? m9071l02 - m9071l0 < 0.0f : m9071l02 - m9071l0 > 0.0f;
            if (Float.compare(abs2, abs) >= 0) {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else if (Math.abs(m9071l02 - m9071l0) < this.f19131s) {
                    this.f19098M = -1;
                    return false;
                } else if (!z) {
                }
            }
            this.f19098M = i;
            abs = abs2;
        }
        return this.f19098M != -1;
    }

    /* renamed from: c0 */
    void m9091c0(int i, Rect rect) {
        int m9109N = this.f19137y + ((int) (m9109N(getValues().get(i).floatValue()) * this.f19103R));
        int m9072l = m9072l();
        int i2 = this.f19088A;
        rect.set(m9109N - i2, m9072l - i2, m9109N + i2, m9072l + i2);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f19121i.m21419v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f19111c.setColor(m9121B(this.f19112c0));
        this.f19113d.setColor(m9121B(this.f19110b0));
        this.f19119g.setColor(m9121B(this.f19109a0));
        this.f19120h.setColor(m9121B(this.f19108W));
        for (C2547a c2547a : this.f19125m) {
            if (c2547a.isStateful()) {
                c2547a.setState(getDrawableState());
            }
        }
        if (this.f19114d0.isStateful()) {
            this.f19114d0.setState(getDrawableState());
        }
        this.f19117f.setColor(m9121B(this.f19107V));
        this.f19117f.setAlpha(63);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    /* renamed from: getAccessibilityFocusedVirtualViewId */
    final int m9082x9036b90c() {
        return this.f19121i.m21417x();
    }

    public int getActiveThumbIndex() {
        return this.f19098M;
    }

    public int getFocusedThumbIndex() {
        return this.f19099N;
    }

    public int getHaloRadius() {
        return this.f19089B;
    }

    public ColorStateList getHaloTintList() {
        return this.f19107V;
    }

    public int getLabelBehavior() {
        return this.f19135w;
    }

    protected float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.f19100O;
    }

    public float getThumbElevation() {
        return this.f19114d0.m16548w();
    }

    public int getThumbRadius() {
        return this.f19088A;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f19114d0.m16607E();
    }

    public float getThumbStrokeWidth() {
        return this.f19114d0.m16605G();
    }

    public ColorStateList getThumbTintList() {
        return this.f19114d0.m16547x();
    }

    public ColorStateList getTickActiveTintList() {
        return this.f19108W;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f19109a0;
    }

    public ColorStateList getTickTintList() {
        if (this.f19109a0.equals(this.f19108W)) {
            return this.f19108W;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f19110b0;
    }

    public int getTrackHeight() {
        return this.f19136x;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f19112c0;
    }

    public int getTrackSidePadding() {
        return this.f19137y;
    }

    public ColorStateList getTrackTintList() {
        if (this.f19112c0.equals(this.f19110b0)) {
            return this.f19110b0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.f19103R;
    }

    public float getValueFrom() {
        return this.f19095J;
    }

    public float getValueTo() {
        return this.f19096K;
    }

    public List<Float> getValues() {
        return new ArrayList(this.f19097L);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (C2547a c2547a : this.f19125m) {
            m9080h(c2547a);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        AbstractC4935c<S, L, T>.RunnableC4939d runnableC4939d = this.f19123k;
        if (runnableC4939d != null) {
            removeCallbacks(runnableC4939d);
        }
        this.f19128p = false;
        for (C2547a c2547a : this.f19125m) {
            m9067o(c2547a);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f19106U) {
            m9085f0();
            m9115H();
        }
        super.onDraw(canvas);
        int m9072l = m9072l();
        m9062t(canvas, this.f19103R, m9072l);
        if (((Float) Collections.max(getValues())).floatValue() > this.f19095J) {
            m9063s(canvas, this.f19103R, m9072l);
        }
        m9113J(canvas);
        if ((this.f19094I || isFocused()) && isEnabled()) {
            m9114I(canvas, this.f19103R, m9072l);
            if (this.f19098M != -1) {
                m9060v();
            }
        }
        m9061u(canvas, this.f19103R, m9072l);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            m9058x(i);
            this.f19121i.m21431V(this.f19099N);
            return;
        }
        this.f19098M = -1;
        m9059w();
        this.f19121i.m21426o(this.f19099N);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.f19097L.size() == 1) {
            this.f19098M = 0;
        }
        if (this.f19098M == -1) {
            Boolean m9108O = m9108O(i, keyEvent);
            return m9108O != null ? m9108O.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        this.f19105T |= keyEvent.isLongPress();
        Float m9078i = m9078i(i);
        if (m9078i != null) {
            if (m9098Y(this.f19097L.get(this.f19098M).floatValue() + m9078i.floatValue())) {
                m9089d0();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m9111L(1);
                }
                if (!keyEvent.isShiftPressed()) {
                    return false;
                }
                return m9111L(-1);
            } else if (i != 66) {
                return super.onKeyDown(i, keyEvent);
            }
        }
        this.f19098M = -1;
        m9059w();
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.f19105T = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.f19134v;
        int i4 = 0;
        if (this.f19135w == 1) {
            i4 = this.f19125m.get(0).getIntrinsicHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + i4, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        C4941f c4941f = (C4941f) parcelable;
        super.onRestoreInstanceState(c4941f.getSuperState());
        this.f19095J = c4941f.f19148a;
        this.f19096K = c4941f.f19149b;
        setValuesInternal(c4941f.f19150c);
        this.f19100O = c4941f.f19151d;
        if (c4941f.f19152e) {
            requestFocus();
        }
        m9064r();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C4941f c4941f = new C4941f(super.onSaveInstanceState());
        c4941f.f19148a = this.f19095J;
        c4941f.f19149b = this.f19096K;
        c4941f.f19150c = new ArrayList<>(this.f19097L);
        c4941f.f19151d = this.f19100O;
        c4941f.f19152e = hasFocus();
        return c4941f;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        m9087e0(i);
        m9089d0();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float f = (x - this.f19137y) / this.f19103R;
        this.f19116e0 = f;
        float max = Math.max(0.0f, f);
        this.f19116e0 = max;
        this.f19116e0 = Math.min(1.0f, max);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f19094I = false;
                MotionEvent motionEvent2 = this.f19092G;
                if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.f19092G.getX() - motionEvent.getX()) <= this.f19131s && Math.abs(this.f19092G.getY() - motionEvent.getY()) <= this.f19131s && mo9104S()) {
                    m9107P();
                }
                if (this.f19098M != -1) {
                    m9093b0();
                    this.f19098M = -1;
                    m9106Q();
                }
                m9059w();
            } else if (actionMasked == 2) {
                if (!this.f19094I) {
                    if (m9118E() && Math.abs(x - this.f19091D) < this.f19131s) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    m9107P();
                }
                if (mo9104S()) {
                    this.f19094I = true;
                    m9093b0();
                    m9089d0();
                }
            }
            invalidate();
        } else {
            this.f19091D = x;
            if (!m9118E()) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (mo9104S()) {
                    requestFocus();
                    this.f19094I = true;
                    m9093b0();
                    m9089d0();
                    invalidate();
                    m9107P();
                }
            }
        }
        setPressed(this.f19094I);
        this.f19092G = MotionEvent.obtain(motionEvent);
        return true;
    }

    public void setActiveThumbIndex(int i) {
        this.f19098M = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.f19097L.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f19099N = i;
        this.f19121i.m21431V(i);
        postInvalidate();
    }

    public void setHaloRadius(int i) {
        if (i == this.f19089B) {
            return;
        }
        this.f19089B = i;
        Drawable background = getBackground();
        if (m9099X() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            C2579a.m16670a((RippleDrawable) background, this.f19089B);
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19107V)) {
            return;
        }
        this.f19107V = colorStateList;
        Drawable background = getBackground();
        if (!m9099X() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.f19117f.setColor(m9121B(colorStateList));
        this.f19117f.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.f19135w != i) {
            this.f19135w = i;
            requestLayout();
        }
    }

    public void setLabelFormatter(AbstractC4944d abstractC4944d) {
        this.f19093H = abstractC4944d;
    }

    public void setSeparationUnit(int i) {
        this.f19118f0 = i;
    }

    public void setStepSize(float f) {
        if (f >= 0.0f) {
            if (this.f19100O == f) {
                return;
            }
            this.f19100O = f;
            this.f19106U = true;
            postInvalidate();
            return;
        }
        throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.toString(f), Float.toString(this.f19095J), Float.toString(this.f19096K)));
    }

    public void setThumbElevation(float f) {
        this.f19114d0.m16586Z(f);
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbRadius(int i) {
        if (i == this.f19088A) {
            return;
        }
        this.f19088A = i;
        m9112K();
        this.f19114d0.setShapeAppearanceModel(C2614m.m16535a().m16484q(0, this.f19088A).m16488m());
        C2606h c2606h = this.f19114d0;
        int i2 = this.f19088A;
        c2606h.setBounds(0, 0, i2 * 2, i2 * 2);
        postInvalidate();
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f19114d0.m16563l0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            setThumbStrokeColor(C0873a.m22741c(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.f19114d0.m16561m0(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19114d0.m16547x())) {
            return;
        }
        this.f19114d0.m16585a0(colorStateList);
        invalidate();
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19108W)) {
            return;
        }
        this.f19108W = colorStateList;
        this.f19120h.setColor(m9121B(colorStateList));
        invalidate();
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19109a0)) {
            return;
        }
        this.f19109a0 = colorStateList;
        this.f19119g.setColor(m9121B(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.f19102Q != z) {
            this.f19102Q = z;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19110b0)) {
            return;
        }
        this.f19110b0 = colorStateList;
        this.f19113d.setColor(m9121B(colorStateList));
        invalidate();
    }

    public void setTrackHeight(int i) {
        if (this.f19136x != i) {
            this.f19136x = i;
            m9119D();
            postInvalidate();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f19112c0)) {
            return;
        }
        this.f19112c0 = colorStateList;
        this.f19111c.setColor(m9121B(colorStateList));
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.f19095J = f;
        this.f19106U = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.f19096K = f;
        this.f19106U = true;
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
