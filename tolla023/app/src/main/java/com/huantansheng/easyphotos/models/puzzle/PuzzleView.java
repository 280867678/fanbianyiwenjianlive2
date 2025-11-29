package com.huantansheng.easyphotos.models.puzzle;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.C0464b;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5186b;
import java.util.ArrayList;
import java.util.List;
import p063c.p221k.p222a.C3129c;
import p063c.p221k.p222a.C3137k;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class PuzzleView extends View {

    /* renamed from: A */
    private boolean f19981A;

    /* renamed from: B */
    private AbstractC5184e f19982B;

    /* renamed from: C */
    private Runnable f19983C;

    /* renamed from: a */
    private EnumC5183d f19984a;

    /* renamed from: b */
    private List<C5191e> f19985b;

    /* renamed from: c */
    private List<C5191e> f19986c;

    /* renamed from: d */
    private AbstractC5189d f19987d;

    /* renamed from: e */
    private RectF f19988e;

    /* renamed from: f */
    private int f19989f;

    /* renamed from: g */
    private int f19990g;

    /* renamed from: h */
    private AbstractC5186b f19991h;

    /* renamed from: i */
    private C5191e f19992i;

    /* renamed from: j */
    private C5191e f19993j;

    /* renamed from: k */
    private C5191e f19994k;

    /* renamed from: l */
    private Paint f19995l;

    /* renamed from: m */
    private Paint f19996m;

    /* renamed from: n */
    private Paint f19997n;

    /* renamed from: o */
    private float f19998o;

    /* renamed from: p */
    private float f19999p;

    /* renamed from: q */
    private float f20000q;

    /* renamed from: r */
    private PointF f20001r;

    /* renamed from: s */
    private boolean f20002s;

    /* renamed from: t */
    private boolean f20003t;

    /* renamed from: u */
    private boolean f20004u;

    /* renamed from: v */
    private int f20005v;

    /* renamed from: w */
    private int f20006w;

    /* renamed from: x */
    private int f20007x;

    /* renamed from: y */
    private float f20008y;

    /* renamed from: z */
    private float f20009z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$a */
    /* loaded from: classes.dex */
    public class RunnableC5180a implements Runnable {
        RunnableC5180a() {
            PuzzleView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            PuzzleView.this.f19984a = EnumC5183d.SWAP;
            PuzzleView.this.invalidate();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$b */
    /* loaded from: classes.dex */
    public class RunnableC5181b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Drawable f20011a;

        RunnableC5181b(Drawable drawable) {
            PuzzleView.this = r1;
            this.f20011a = drawable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PuzzleView.this.f19992i == null) {
                return;
            }
            PuzzleView.this.f19992i.m9183E(this.f20011a);
            PuzzleView.this.f19992i.m9186B(C5188c.m9195d(PuzzleView.this.f19992i, 0.0f));
            PuzzleView.this.postInvalidate();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$c */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C5182c {

        /* renamed from: a */
        static final /* synthetic */ int[] f20013a;

        static {
            int[] iArr = new int[EnumC5183d.values().length];
            f20013a = iArr;
            try {
                iArr[EnumC5183d.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20013a[EnumC5183d.DRAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20013a[EnumC5183d.ZOOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20013a[EnumC5183d.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20013a[EnumC5183d.SWAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$d */
    /* loaded from: classes.dex */
    public enum EnumC5183d {
        NONE,
        DRAG,
        ZOOM,
        MOVE,
        SWAP
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$e */
    /* loaded from: classes.dex */
    public interface AbstractC5184e {
        /* renamed from: a */
        void mo8893a(C5191e c5191e, int i);
    }

    public PuzzleView(Context context) {
        this(context, null);
    }

    public PuzzleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PuzzleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19984a = EnumC5183d.NONE;
        this.f19985b = new ArrayList();
        this.f19986c = new ArrayList();
        this.f20004u = true;
        this.f19981A = true;
        this.f19983C = new RunnableC5180a();
        m9204u(context, attributeSet);
    }

    /* renamed from: A */
    private void m9228A() {
        this.f19988e.left = getPaddingLeft();
        this.f19988e.top = getPaddingTop();
        this.f19988e.right = getWidth() - getPaddingRight();
        this.f19988e.bottom = getHeight() - getPaddingBottom();
        AbstractC5189d abstractC5189d = this.f19987d;
        if (abstractC5189d != null) {
            abstractC5189d.reset();
            this.f19987d.mo9074d(this.f19988e);
            this.f19987d.mo9045f();
            this.f19987d.mo9076b(this.f20008y);
            this.f19987d.mo9077a(this.f20009z);
        }
    }

    /* renamed from: C */
    private void m9226C(AbstractC5186b abstractC5186b, MotionEvent motionEvent) {
        for (int i = 0; i < this.f19986c.size(); i++) {
            this.f19986c.get(i).m9179I(motionEvent, abstractC5186b);
        }
    }

    /* renamed from: D */
    private void m9225D(C5191e c5191e, MotionEvent motionEvent) {
        if (c5191e == null || motionEvent == null || motionEvent.getPointerCount() < 2) {
            return;
        }
        float m9219f = m9219f(motionEvent) / this.f20000q;
        c5191e.m9177K(m9219f, m9219f, this.f20001r, motionEvent.getX() - this.f19998o, motionEvent.getY() - this.f19999p);
    }

    /* renamed from: f */
    private float m9219f(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    /* renamed from: g */
    private void m9218g(MotionEvent motionEvent, PointF pointF) {
        pointF.x = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
        pointF.y = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
    }

    /* renamed from: j */
    private void m9215j(MotionEvent motionEvent) {
        C5191e c5191e;
        EnumC5183d enumC5183d;
        for (C5191e c5191e2 : this.f19985b) {
            if (c5191e2.m9158s()) {
                this.f19984a = EnumC5183d.NONE;
                return;
            }
        }
        if (motionEvent.getPointerCount() == 1) {
            AbstractC5186b m9211n = m9211n();
            this.f19991h = m9211n;
            if (m9211n == null) {
                C5191e m9210o = m9210o();
                this.f19992i = m9210o;
                if (m9210o == null) {
                    return;
                }
                this.f19984a = EnumC5183d.DRAG;
                postDelayed(this.f19983C, 500L);
                return;
            }
            enumC5183d = EnumC5183d.MOVE;
        } else if (motionEvent.getPointerCount() <= 1 || (c5191e = this.f19992i) == null || !c5191e.m9173d(motionEvent.getX(1), motionEvent.getY(1)) || this.f19984a != EnumC5183d.DRAG) {
            return;
        } else {
            enumC5183d = EnumC5183d.ZOOM;
        }
        this.f19984a = enumC5183d;
    }

    /* renamed from: k */
    private void m9214k(C5191e c5191e, MotionEvent motionEvent) {
        if (c5191e == null || motionEvent == null) {
            return;
        }
        c5191e.m9180H(motionEvent.getX() - this.f19998o, motionEvent.getY() - this.f19999p);
    }

    /* renamed from: l */
    private void m9213l(Canvas canvas, AbstractC5186b abstractC5186b) {
        canvas.drawLine(abstractC5186b.mo9089i().x, abstractC5186b.mo9089i().y, abstractC5186b.mo9086l().x, abstractC5186b.mo9086l().y, this.f19995l);
    }

    /* renamed from: m */
    private void m9212m(Canvas canvas, C5191e c5191e) {
        AbstractC5185a m9167j = c5191e.m9167j();
        canvas.drawPath(m9167j.mo9112e(), this.f19996m);
        for (AbstractC5186b abstractC5186b : m9167j.mo9114c()) {
            if (this.f19987d.mo9075c().contains(abstractC5186b)) {
                PointF[] mo9109h = m9167j.mo9109h(abstractC5186b);
                canvas.drawLine(mo9109h[0].x, mo9109h[0].y, mo9109h[1].x, mo9109h[1].y, this.f19997n);
                canvas.drawCircle(mo9109h[0].x, mo9109h[0].y, (this.f19989f * 3) / 2, this.f19997n);
                canvas.drawCircle(mo9109h[1].x, mo9109h[1].y, (this.f19989f * 3) / 2, this.f19997n);
            }
        }
    }

    /* renamed from: n */
    private AbstractC5186b m9211n() {
        for (AbstractC5186b abstractC5186b : this.f19987d.mo9075c()) {
            if (abstractC5186b.mo9083o(this.f19998o, this.f19999p, 40.0f)) {
                return abstractC5186b;
            }
        }
        return null;
    }

    /* renamed from: o */
    private C5191e m9210o() {
        for (C5191e c5191e : this.f19985b) {
            if (c5191e.m9173d(this.f19998o, this.f19999p)) {
                return c5191e;
            }
        }
        return null;
    }

    /* renamed from: p */
    private List<C5191e> m9209p() {
        if (this.f19991h == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (C5191e c5191e : this.f19985b) {
            if (c5191e.m9172e(this.f19991h)) {
                arrayList.add(c5191e);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    private C5191e m9208q(MotionEvent motionEvent) {
        for (C5191e c5191e : this.f19985b) {
            if (c5191e.m9173d(motionEvent.getX(), motionEvent.getY())) {
                return c5191e;
            }
        }
        return null;
    }

    /* renamed from: r */
    private void m9207r(MotionEvent motionEvent) {
        C5191e c5191e;
        int i = C5182c.f20013a[this.f19984a.ordinal()];
        if (i == 2) {
            C5191e c5191e2 = this.f19992i;
            if (c5191e2 != null && !c5191e2.m9157t()) {
                this.f19992i.m9156u(this);
            }
            if (this.f19994k == this.f19992i && Math.abs(this.f19998o - motionEvent.getX()) < 3.0f && Math.abs(this.f19999p - motionEvent.getY()) < 3.0f) {
                this.f19992i = null;
            }
            AbstractC5184e abstractC5184e = this.f19982B;
            if (abstractC5184e != null) {
                C5191e c5191e3 = this.f19992i;
                abstractC5184e.mo8893a(c5191e3, this.f19985b.indexOf(c5191e3));
            }
        } else if (i != 3) {
            if (i == 5 && (c5191e = this.f19992i) != null && this.f19993j != null) {
                Drawable m9163n = c5191e.m9163n();
                this.f19992i.m9183E(this.f19993j.m9163n());
                this.f19993j.m9183E(m9163n);
                this.f19992i.m9168i(this, true);
                this.f19993j.m9168i(this, true);
                this.f19992i = null;
                this.f19993j = null;
                this.f19994k = null;
                AbstractC5184e abstractC5184e2 = this.f19982B;
                if (abstractC5184e2 != null) {
                    abstractC5184e2.mo8893a(null, 0);
                }
            }
            this.f19991h = null;
            this.f19986c.clear();
        } else {
            C5191e c5191e4 = this.f19992i;
            if (c5191e4 != null && !c5191e4.m9157t()) {
                if (this.f19992i.m9174c()) {
                    this.f19992i.m9156u(this);
                } else {
                    this.f19992i.m9168i(this, false);
                }
            }
        }
        this.f19994k = this.f19992i;
        this.f19991h = null;
        this.f19986c.clear();
    }

    /* renamed from: u */
    private void m9204u(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3137k.f13062d0);
        this.f19989f = obtainStyledAttributes.getInt(C3137k.f13070h0, 4);
        this.f20005v = obtainStyledAttributes.getColor(C3137k.f13068g0, C0464b.m25682b(getContext(), C3129c.f12887c));
        int i = C3137k.f13080m0;
        Context context2 = getContext();
        int i2 = C3129c.f12886b;
        this.f20006w = obtainStyledAttributes.getColor(i, C0464b.m25682b(context2, i2));
        this.f20007x = obtainStyledAttributes.getColor(C3137k.f13066f0, C0464b.m25682b(getContext(), i2));
        this.f20008y = obtainStyledAttributes.getDimensionPixelSize(C3137k.f13076k0, 0);
        this.f20002s = obtainStyledAttributes.getBoolean(C3137k.f13072i0, false);
        this.f20003t = obtainStyledAttributes.getBoolean(C3137k.f13074j0, false);
        this.f19990g = obtainStyledAttributes.getInt(C3137k.f13064e0, IjkMediaCodecInfo.RANK_SECURE);
        this.f20009z = obtainStyledAttributes.getFloat(C3137k.f13078l0, 0.0f);
        obtainStyledAttributes.recycle();
        this.f19988e = new RectF();
        Paint paint = new Paint();
        this.f19995l = paint;
        paint.setAntiAlias(true);
        this.f19995l.setColor(this.f20005v);
        this.f19995l.setStrokeWidth(this.f19989f);
        this.f19995l.setStyle(Paint.Style.STROKE);
        this.f19995l.setStrokeJoin(Paint.Join.ROUND);
        this.f19995l.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint2 = new Paint();
        this.f19996m = paint2;
        paint2.setAntiAlias(true);
        this.f19996m.setStyle(Paint.Style.STROKE);
        this.f19996m.setStrokeJoin(Paint.Join.ROUND);
        this.f19996m.setStrokeCap(Paint.Cap.ROUND);
        this.f19996m.setColor(this.f20006w);
        this.f19996m.setStrokeWidth(this.f19989f);
        Paint paint3 = new Paint();
        this.f19997n = paint3;
        paint3.setAntiAlias(true);
        this.f19997n.setStyle(Paint.Style.FILL);
        this.f19997n.setColor(this.f20007x);
        this.f19997n.setStrokeWidth(this.f19989f * 3);
        this.f20001r = new PointF();
    }

    /* renamed from: v */
    private void m9203v(AbstractC5186b abstractC5186b, MotionEvent motionEvent) {
        float x;
        float f;
        if (abstractC5186b == null || motionEvent == null) {
            return;
        }
        if (abstractC5186b.mo9087k() == AbstractC5186b.EnumC5187a.HORIZONTAL) {
            x = motionEvent.getY();
            f = this.f19999p;
        } else {
            x = motionEvent.getX();
            f = this.f19998o;
        }
        if (!abstractC5186b.mo9096b(x - f, 80.0f)) {
            return;
        }
        this.f19987d.mo9069j();
        m9226C(abstractC5186b, motionEvent);
    }

    /* renamed from: w */
    private void m9202w(MotionEvent motionEvent) {
        int i = C5182c.f20013a[this.f19984a.ordinal()];
        if (i == 2) {
            m9214k(this.f19992i, motionEvent);
        } else if (i == 3) {
            m9225D(this.f19992i, motionEvent);
        } else if (i == 4) {
            m9203v(this.f19991h, motionEvent);
        } else if (i != 5) {
        } else {
            m9214k(this.f19992i, motionEvent);
            this.f19993j = m9208q(motionEvent);
        }
    }

    /* renamed from: x */
    private void m9201x(MotionEvent motionEvent) {
        int i = C5182c.f20013a[this.f19984a.ordinal()];
        if (i == 2 || i == 3) {
            this.f19992i.m9187A();
        } else if (i == 4) {
            this.f19991h.mo9092f();
            this.f19986c.clear();
            this.f19986c.addAll(m9209p());
            for (C5191e c5191e : this.f19986c) {
                c5191e.m9187A();
                c5191e.m9182F(this.f19998o);
                c5191e.m9181G(this.f19999p);
            }
        }
    }

    /* renamed from: B */
    public void m9227B(float f) {
        C5191e c5191e = this.f19992i;
        if (c5191e == null) {
            return;
        }
        c5191e.m9153x(f);
        this.f19992i.m9187A();
        invalidate();
    }

    /* renamed from: c */
    public void m9222c(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmap);
        bitmapDrawable.setAntiAlias(true);
        bitmapDrawable.setFilterBitmap(true);
        m9221d(bitmapDrawable);
    }

    /* renamed from: d */
    public void m9221d(Drawable drawable) {
        int size = this.f19985b.size();
        if (size >= this.f19987d.mo9070i()) {
            Log.e("SlantPuzzleView", "addPiece: can not add more. the current puzzle layout can contains " + this.f19987d.mo9070i() + " puzzle piece.");
            return;
        }
        AbstractC5185a mo9071h = this.f19987d.mo9071h(size);
        mo9071h.mo9115b(this.f20008y);
        C5191e c5191e = new C5191e(drawable, mo9071h, new Matrix());
        c5191e.m9186B(C5188c.m9196c(mo9071h, drawable, 0.0f));
        c5191e.m9185C(this.f19990g);
        this.f19985b.add(c5191e);
        setPiecePadding(this.f20008y);
        setPieceRadian(this.f20009z);
        invalidate();
    }

    /* renamed from: e */
    public void m9220e(List<Bitmap> list) {
        for (Bitmap bitmap : list) {
            m9222c(bitmap);
        }
        postInvalidate();
    }

    public int getHandleBarColor() {
        return this.f20007x;
    }

    public int getLineColor() {
        return this.f20005v;
    }

    public int getLineSize() {
        return this.f19989f;
    }

    public float getPiecePadding() {
        return this.f20008y;
    }

    public float getPieceRadian() {
        return this.f20009z;
    }

    public AbstractC5189d getPuzzleLayout() {
        return this.f19987d;
    }

    public int getSelectedLineColor() {
        return this.f20006w;
    }

    /* renamed from: h */
    public void m9217h() {
        this.f19992i = null;
        this.f19991h = null;
        this.f19993j = null;
        this.f19994k = null;
        this.f19986c.clear();
    }

    /* renamed from: i */
    public void m9216i() {
        this.f19991h = null;
        this.f19992i = null;
        this.f19993j = null;
        this.f19986c.clear();
        this.f19985b.clear();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f19987d == null) {
            return;
        }
        this.f19995l.setStrokeWidth(this.f19989f);
        this.f19996m.setStrokeWidth(this.f19989f);
        this.f19997n.setStrokeWidth(this.f19989f * 3);
        for (int i = 0; i < this.f19987d.mo9070i() && i < this.f19985b.size(); i++) {
            C5191e c5191e = this.f19985b.get(i);
            if ((c5191e != this.f19992i || this.f19984a != EnumC5183d.SWAP) && this.f19985b.size() > i) {
                c5191e.m9171f(canvas);
            }
        }
        if (this.f20003t) {
            for (AbstractC5186b abstractC5186b : this.f19987d.mo9073e()) {
                m9213l(canvas, abstractC5186b);
            }
        }
        if (this.f20002s) {
            for (AbstractC5186b abstractC5186b2 : this.f19987d.mo9075c()) {
                m9213l(canvas, abstractC5186b2);
            }
        }
        C5191e c5191e2 = this.f19992i;
        if (c5191e2 != null && this.f19984a != EnumC5183d.SWAP) {
            m9212m(canvas, c5191e2);
        }
        C5191e c5191e3 = this.f19992i;
        if (c5191e3 == null || this.f19984a != EnumC5183d.SWAP) {
            return;
        }
        c5191e3.m9170g(canvas, 128);
        C5191e c5191e4 = this.f19993j;
        if (c5191e4 == null) {
            return;
        }
        m9212m(canvas, c5191e4);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m9228A();
        if (this.f19985b.size() != 0) {
            for (int i5 = 0; i5 < this.f19985b.size(); i5++) {
                C5191e c5191e = this.f19985b.get(i5);
                c5191e.m9184D(this.f19987d.mo9071h(i5));
                if (this.f19981A) {
                    c5191e.m9186B(C5188c.m9195d(c5191e, 0.0f));
                } else {
                    c5191e.m9168i(this, true);
                }
            }
        }
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
        if (java.lang.Math.abs(r4.getY() - r3.f19999p) <= 10.0f) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
        if (r3.f19984a == com.huantansheng.easyphotos.models.puzzle.PuzzleView.EnumC5183d.SWAP) goto L16;
     */
    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f20004u) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m9202w(motionEvent);
                    if (Math.abs(motionEvent.getX() - this.f19998o) <= 10.0f) {
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        this.f20000q = m9219f(motionEvent);
                        m9218g(motionEvent, this.f20001r);
                        m9215j(motionEvent);
                    }
                }
            }
            m9207r(motionEvent);
            this.f19984a = EnumC5183d.NONE;
            removeCallbacks(this.f19983C);
        } else {
            this.f19998o = motionEvent.getX();
            this.f19999p = motionEvent.getY();
            m9215j(motionEvent);
            m9201x(motionEvent);
        }
        invalidate();
        return true;
    }

    /* renamed from: s */
    public void m9206s() {
        C5191e c5191e = this.f19992i;
        if (c5191e == null) {
            return;
        }
        c5191e.m9155v();
        this.f19992i.m9187A();
        invalidate();
    }

    public void setAnimateDuration(int i) {
        this.f19990g = i;
        for (C5191e c5191e : this.f19985b) {
            c5191e.m9185C(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        AbstractC5189d abstractC5189d = this.f19987d;
        if (abstractC5189d != null) {
            abstractC5189d.mo9072g(i);
        }
    }

    public void setHandleBarColor(int i) {
        this.f20007x = i;
        this.f19997n.setColor(i);
        invalidate();
    }

    public void setLineColor(int i) {
        this.f20005v = i;
        this.f19995l.setColor(i);
        invalidate();
    }

    public void setLineSize(int i) {
        this.f19989f = i;
        invalidate();
    }

    public void setNeedDrawLine(boolean z) {
        this.f20002s = z;
        this.f19992i = null;
        this.f19994k = null;
        invalidate();
    }

    public void setNeedDrawOuterLine(boolean z) {
        this.f20003t = z;
        invalidate();
    }

    public void setNeedResetPieceMatrix(boolean z) {
        this.f19981A = z;
    }

    public void setOnPieceSelectedListener(AbstractC5184e abstractC5184e) {
        this.f19982B = abstractC5184e;
    }

    public void setPiecePadding(float f) {
        this.f20008y = f;
        AbstractC5189d abstractC5189d = this.f19987d;
        if (abstractC5189d != null) {
            abstractC5189d.mo9076b(f);
        }
        invalidate();
    }

    public void setPieceRadian(float f) {
        this.f20009z = f;
        AbstractC5189d abstractC5189d = this.f19987d;
        if (abstractC5189d != null) {
            abstractC5189d.mo9077a(f);
        }
        invalidate();
    }

    public void setPuzzleLayout(AbstractC5189d abstractC5189d) {
        m9216i();
        this.f19987d = abstractC5189d;
        abstractC5189d.mo9074d(this.f19988e);
        this.f19987d.mo9045f();
        invalidate();
    }

    public void setSelectedLineColor(int i) {
        this.f20006w = i;
        this.f19996m.setColor(i);
        invalidate();
    }

    public void setTouchEnable(boolean z) {
        this.f20004u = z;
    }

    /* renamed from: t */
    public void m9205t() {
        C5191e c5191e = this.f19992i;
        if (c5191e == null) {
            return;
        }
        c5191e.m9154w();
        this.f19992i.m9187A();
        invalidate();
    }

    /* renamed from: y */
    public void m9200y(Bitmap bitmap) {
        m9199z(new BitmapDrawable(getResources(), bitmap));
    }

    /* renamed from: z */
    public void m9199z(Drawable drawable) {
        post(new RunnableC5181b(drawable));
    }
}
