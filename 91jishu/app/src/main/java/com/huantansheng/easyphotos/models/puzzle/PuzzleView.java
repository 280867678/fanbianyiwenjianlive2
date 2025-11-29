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
import com.huantansheng.easyphotos.models.puzzle.AbstractC5113b;
import java.util.ArrayList;
import java.util.List;
import p063c.p219j.p220a.C3105c;
import p063c.p219j.p220a.C3113k;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class PuzzleView extends View {

    /* renamed from: A */
    private boolean f19808A;

    /* renamed from: B */
    private AbstractC5111e f19809B;

    /* renamed from: C */
    private Runnable f19810C;

    /* renamed from: a */
    private EnumC5110d f19811a;

    /* renamed from: b */
    private List<C5118e> f19812b;

    /* renamed from: c */
    private List<C5118e> f19813c;

    /* renamed from: d */
    private AbstractC5116d f19814d;

    /* renamed from: e */
    private RectF f19815e;

    /* renamed from: f */
    private int f19816f;

    /* renamed from: g */
    private int f19817g;

    /* renamed from: h */
    private AbstractC5113b f19818h;

    /* renamed from: i */
    private C5118e f19819i;

    /* renamed from: j */
    private C5118e f19820j;

    /* renamed from: k */
    private C5118e f19821k;

    /* renamed from: l */
    private Paint f19822l;

    /* renamed from: m */
    private Paint f19823m;

    /* renamed from: n */
    private Paint f19824n;

    /* renamed from: o */
    private float f19825o;

    /* renamed from: p */
    private float f19826p;

    /* renamed from: q */
    private float f19827q;

    /* renamed from: r */
    private PointF f19828r;

    /* renamed from: s */
    private boolean f19829s;

    /* renamed from: t */
    private boolean f19830t;

    /* renamed from: u */
    private boolean f19831u;

    /* renamed from: v */
    private int f19832v;

    /* renamed from: w */
    private int f19833w;

    /* renamed from: x */
    private int f19834x;

    /* renamed from: y */
    private float f19835y;

    /* renamed from: z */
    private float f19836z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$a */
    /* loaded from: classes.dex */
    public class RunnableC5107a implements Runnable {
        RunnableC5107a() {
            PuzzleView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            PuzzleView.this.f19811a = EnumC5110d.SWAP;
            PuzzleView.this.invalidate();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$b */
    /* loaded from: classes.dex */
    public class RunnableC5108b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Drawable f19838a;

        RunnableC5108b(Drawable drawable) {
            PuzzleView.this = r1;
            this.f19838a = drawable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PuzzleView.this.f19819i == null) {
                return;
            }
            PuzzleView.this.f19819i.m8273E(this.f19838a);
            PuzzleView.this.f19819i.m8276B(C5115c.m8285d(PuzzleView.this.f19819i, 0.0f));
            PuzzleView.this.postInvalidate();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$c */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C5109c {

        /* renamed from: a */
        static final /* synthetic */ int[] f19840a;

        static {
            int[] iArr = new int[EnumC5110d.values().length];
            f19840a = iArr;
            try {
                iArr[EnumC5110d.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19840a[EnumC5110d.DRAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19840a[EnumC5110d.ZOOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19840a[EnumC5110d.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19840a[EnumC5110d.SWAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$d */
    /* loaded from: classes.dex */
    public enum EnumC5110d {
        NONE,
        DRAG,
        ZOOM,
        MOVE,
        SWAP
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$e */
    /* loaded from: classes.dex */
    public interface AbstractC5111e {
        /* renamed from: a */
        void mo7983a(C5118e c5118e, int i);
    }

    public PuzzleView(Context context) {
        this(context, null);
    }

    public PuzzleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PuzzleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19811a = EnumC5110d.NONE;
        this.f19812b = new ArrayList();
        this.f19813c = new ArrayList();
        this.f19831u = true;
        this.f19808A = true;
        this.f19810C = new RunnableC5107a();
        m8294u(context, attributeSet);
    }

    /* renamed from: A */
    private void m8318A() {
        this.f19815e.left = getPaddingLeft();
        this.f19815e.top = getPaddingTop();
        this.f19815e.right = getWidth() - getPaddingRight();
        this.f19815e.bottom = getHeight() - getPaddingBottom();
        AbstractC5116d abstractC5116d = this.f19814d;
        if (abstractC5116d != null) {
            abstractC5116d.reset();
            this.f19814d.mo8164d(this.f19815e);
            this.f19814d.mo8135f();
            this.f19814d.mo8166b(this.f19835y);
            this.f19814d.mo8167a(this.f19836z);
        }
    }

    /* renamed from: C */
    private void m8316C(AbstractC5113b abstractC5113b, MotionEvent motionEvent) {
        for (int i = 0; i < this.f19813c.size(); i++) {
            this.f19813c.get(i).m8269I(motionEvent, abstractC5113b);
        }
    }

    /* renamed from: D */
    private void m8315D(C5118e c5118e, MotionEvent motionEvent) {
        if (c5118e == null || motionEvent == null || motionEvent.getPointerCount() < 2) {
            return;
        }
        float m8309f = m8309f(motionEvent) / this.f19827q;
        c5118e.m8267K(m8309f, m8309f, this.f19828r, motionEvent.getX() - this.f19825o, motionEvent.getY() - this.f19826p);
    }

    /* renamed from: f */
    private float m8309f(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    /* renamed from: g */
    private void m8308g(MotionEvent motionEvent, PointF pointF) {
        pointF.x = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
        pointF.y = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
    }

    /* renamed from: j */
    private void m8305j(MotionEvent motionEvent) {
        C5118e c5118e;
        EnumC5110d enumC5110d;
        for (C5118e c5118e2 : this.f19812b) {
            if (c5118e2.m8248s()) {
                this.f19811a = EnumC5110d.NONE;
                return;
            }
        }
        if (motionEvent.getPointerCount() == 1) {
            AbstractC5113b m8301n = m8301n();
            this.f19818h = m8301n;
            if (m8301n == null) {
                C5118e m8300o = m8300o();
                this.f19819i = m8300o;
                if (m8300o == null) {
                    return;
                }
                this.f19811a = EnumC5110d.DRAG;
                postDelayed(this.f19810C, 500L);
                return;
            }
            enumC5110d = EnumC5110d.MOVE;
        } else if (motionEvent.getPointerCount() <= 1 || (c5118e = this.f19819i) == null || !c5118e.m8263d(motionEvent.getX(1), motionEvent.getY(1)) || this.f19811a != EnumC5110d.DRAG) {
            return;
        } else {
            enumC5110d = EnumC5110d.ZOOM;
        }
        this.f19811a = enumC5110d;
    }

    /* renamed from: k */
    private void m8304k(C5118e c5118e, MotionEvent motionEvent) {
        if (c5118e == null || motionEvent == null) {
            return;
        }
        c5118e.m8270H(motionEvent.getX() - this.f19825o, motionEvent.getY() - this.f19826p);
    }

    /* renamed from: l */
    private void m8303l(Canvas canvas, AbstractC5113b abstractC5113b) {
        canvas.drawLine(abstractC5113b.mo8179i().x, abstractC5113b.mo8179i().y, abstractC5113b.mo8176l().x, abstractC5113b.mo8176l().y, this.f19822l);
    }

    /* renamed from: m */
    private void m8302m(Canvas canvas, C5118e c5118e) {
        AbstractC5112a m8257j = c5118e.m8257j();
        canvas.drawPath(m8257j.mo8202e(), this.f19823m);
        for (AbstractC5113b abstractC5113b : m8257j.mo8204c()) {
            if (this.f19814d.mo8165c().contains(abstractC5113b)) {
                PointF[] mo8199h = m8257j.mo8199h(abstractC5113b);
                canvas.drawLine(mo8199h[0].x, mo8199h[0].y, mo8199h[1].x, mo8199h[1].y, this.f19824n);
                canvas.drawCircle(mo8199h[0].x, mo8199h[0].y, (this.f19816f * 3) / 2, this.f19824n);
                canvas.drawCircle(mo8199h[1].x, mo8199h[1].y, (this.f19816f * 3) / 2, this.f19824n);
            }
        }
    }

    /* renamed from: n */
    private AbstractC5113b m8301n() {
        for (AbstractC5113b abstractC5113b : this.f19814d.mo8165c()) {
            if (abstractC5113b.mo8173o(this.f19825o, this.f19826p, 40.0f)) {
                return abstractC5113b;
            }
        }
        return null;
    }

    /* renamed from: o */
    private C5118e m8300o() {
        for (C5118e c5118e : this.f19812b) {
            if (c5118e.m8263d(this.f19825o, this.f19826p)) {
                return c5118e;
            }
        }
        return null;
    }

    /* renamed from: p */
    private List<C5118e> m8299p() {
        if (this.f19818h == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (C5118e c5118e : this.f19812b) {
            if (c5118e.m8262e(this.f19818h)) {
                arrayList.add(c5118e);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    private C5118e m8298q(MotionEvent motionEvent) {
        for (C5118e c5118e : this.f19812b) {
            if (c5118e.m8263d(motionEvent.getX(), motionEvent.getY())) {
                return c5118e;
            }
        }
        return null;
    }

    /* renamed from: r */
    private void m8297r(MotionEvent motionEvent) {
        C5118e c5118e;
        int i = C5109c.f19840a[this.f19811a.ordinal()];
        if (i == 2) {
            C5118e c5118e2 = this.f19819i;
            if (c5118e2 != null && !c5118e2.m8247t()) {
                this.f19819i.m8246u(this);
            }
            if (this.f19821k == this.f19819i && Math.abs(this.f19825o - motionEvent.getX()) < 3.0f && Math.abs(this.f19826p - motionEvent.getY()) < 3.0f) {
                this.f19819i = null;
            }
            AbstractC5111e abstractC5111e = this.f19809B;
            if (abstractC5111e != null) {
                C5118e c5118e3 = this.f19819i;
                abstractC5111e.mo7983a(c5118e3, this.f19812b.indexOf(c5118e3));
            }
        } else if (i != 3) {
            if (i == 5 && (c5118e = this.f19819i) != null && this.f19820j != null) {
                Drawable m8253n = c5118e.m8253n();
                this.f19819i.m8273E(this.f19820j.m8253n());
                this.f19820j.m8273E(m8253n);
                this.f19819i.m8258i(this, true);
                this.f19820j.m8258i(this, true);
                this.f19819i = null;
                this.f19820j = null;
                this.f19821k = null;
                AbstractC5111e abstractC5111e2 = this.f19809B;
                if (abstractC5111e2 != null) {
                    abstractC5111e2.mo7983a(null, 0);
                }
            }
            this.f19818h = null;
            this.f19813c.clear();
        } else {
            C5118e c5118e4 = this.f19819i;
            if (c5118e4 != null && !c5118e4.m8247t()) {
                if (this.f19819i.m8264c()) {
                    this.f19819i.m8246u(this);
                } else {
                    this.f19819i.m8258i(this, false);
                }
            }
        }
        this.f19821k = this.f19819i;
        this.f19818h = null;
        this.f19813c.clear();
    }

    /* renamed from: u */
    private void m8294u(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113k.f13034d0);
        this.f19816f = obtainStyledAttributes.getInt(C3113k.f13042h0, 4);
        this.f19832v = obtainStyledAttributes.getColor(C3113k.f13040g0, C0464b.m24647b(getContext(), C3105c.f12859c));
        int i = C3113k.f13052m0;
        Context context2 = getContext();
        int i2 = C3105c.f12858b;
        this.f19833w = obtainStyledAttributes.getColor(i, C0464b.m24647b(context2, i2));
        this.f19834x = obtainStyledAttributes.getColor(C3113k.f13038f0, C0464b.m24647b(getContext(), i2));
        this.f19835y = obtainStyledAttributes.getDimensionPixelSize(C3113k.f13048k0, 0);
        this.f19829s = obtainStyledAttributes.getBoolean(C3113k.f13044i0, false);
        this.f19830t = obtainStyledAttributes.getBoolean(C3113k.f13046j0, false);
        this.f19817g = obtainStyledAttributes.getInt(C3113k.f13036e0, IjkMediaCodecInfo.RANK_SECURE);
        this.f19836z = obtainStyledAttributes.getFloat(C3113k.f13050l0, 0.0f);
        obtainStyledAttributes.recycle();
        this.f19815e = new RectF();
        Paint paint = new Paint();
        this.f19822l = paint;
        paint.setAntiAlias(true);
        this.f19822l.setColor(this.f19832v);
        this.f19822l.setStrokeWidth(this.f19816f);
        this.f19822l.setStyle(Paint.Style.STROKE);
        this.f19822l.setStrokeJoin(Paint.Join.ROUND);
        this.f19822l.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint2 = new Paint();
        this.f19823m = paint2;
        paint2.setAntiAlias(true);
        this.f19823m.setStyle(Paint.Style.STROKE);
        this.f19823m.setStrokeJoin(Paint.Join.ROUND);
        this.f19823m.setStrokeCap(Paint.Cap.ROUND);
        this.f19823m.setColor(this.f19833w);
        this.f19823m.setStrokeWidth(this.f19816f);
        Paint paint3 = new Paint();
        this.f19824n = paint3;
        paint3.setAntiAlias(true);
        this.f19824n.setStyle(Paint.Style.FILL);
        this.f19824n.setColor(this.f19834x);
        this.f19824n.setStrokeWidth(this.f19816f * 3);
        this.f19828r = new PointF();
    }

    /* renamed from: v */
    private void m8293v(AbstractC5113b abstractC5113b, MotionEvent motionEvent) {
        float x;
        float f;
        if (abstractC5113b == null || motionEvent == null) {
            return;
        }
        if (abstractC5113b.mo8177k() == AbstractC5113b.EnumC5114a.HORIZONTAL) {
            x = motionEvent.getY();
            f = this.f19826p;
        } else {
            x = motionEvent.getX();
            f = this.f19825o;
        }
        if (!abstractC5113b.mo8186b(x - f, 80.0f)) {
            return;
        }
        this.f19814d.mo8159j();
        m8316C(abstractC5113b, motionEvent);
    }

    /* renamed from: w */
    private void m8292w(MotionEvent motionEvent) {
        int i = C5109c.f19840a[this.f19811a.ordinal()];
        if (i == 2) {
            m8304k(this.f19819i, motionEvent);
        } else if (i == 3) {
            m8315D(this.f19819i, motionEvent);
        } else if (i == 4) {
            m8293v(this.f19818h, motionEvent);
        } else if (i != 5) {
        } else {
            m8304k(this.f19819i, motionEvent);
            this.f19820j = m8298q(motionEvent);
        }
    }

    /* renamed from: x */
    private void m8291x(MotionEvent motionEvent) {
        int i = C5109c.f19840a[this.f19811a.ordinal()];
        if (i == 2 || i == 3) {
            this.f19819i.m8277A();
        } else if (i == 4) {
            this.f19818h.mo8182f();
            this.f19813c.clear();
            this.f19813c.addAll(m8299p());
            for (C5118e c5118e : this.f19813c) {
                c5118e.m8277A();
                c5118e.m8272F(this.f19825o);
                c5118e.m8271G(this.f19826p);
            }
        }
    }

    /* renamed from: B */
    public void m8317B(float f) {
        C5118e c5118e = this.f19819i;
        if (c5118e == null) {
            return;
        }
        c5118e.m8243x(f);
        this.f19819i.m8277A();
        invalidate();
    }

    /* renamed from: c */
    public void m8312c(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmap);
        bitmapDrawable.setAntiAlias(true);
        bitmapDrawable.setFilterBitmap(true);
        m8311d(bitmapDrawable);
    }

    /* renamed from: d */
    public void m8311d(Drawable drawable) {
        int size = this.f19812b.size();
        if (size >= this.f19814d.mo8160i()) {
            Log.e("SlantPuzzleView", "addPiece: can not add more. the current puzzle layout can contains " + this.f19814d.mo8160i() + " puzzle piece.");
            return;
        }
        AbstractC5112a mo8161h = this.f19814d.mo8161h(size);
        mo8161h.mo8205b(this.f19835y);
        C5118e c5118e = new C5118e(drawable, mo8161h, new Matrix());
        c5118e.m8276B(C5115c.m8286c(mo8161h, drawable, 0.0f));
        c5118e.m8275C(this.f19817g);
        this.f19812b.add(c5118e);
        setPiecePadding(this.f19835y);
        setPieceRadian(this.f19836z);
        invalidate();
    }

    /* renamed from: e */
    public void m8310e(List<Bitmap> list) {
        for (Bitmap bitmap : list) {
            m8312c(bitmap);
        }
        postInvalidate();
    }

    public int getHandleBarColor() {
        return this.f19834x;
    }

    public int getLineColor() {
        return this.f19832v;
    }

    public int getLineSize() {
        return this.f19816f;
    }

    public float getPiecePadding() {
        return this.f19835y;
    }

    public float getPieceRadian() {
        return this.f19836z;
    }

    public AbstractC5116d getPuzzleLayout() {
        return this.f19814d;
    }

    public int getSelectedLineColor() {
        return this.f19833w;
    }

    /* renamed from: h */
    public void m8307h() {
        this.f19819i = null;
        this.f19818h = null;
        this.f19820j = null;
        this.f19821k = null;
        this.f19813c.clear();
    }

    /* renamed from: i */
    public void m8306i() {
        this.f19818h = null;
        this.f19819i = null;
        this.f19820j = null;
        this.f19813c.clear();
        this.f19812b.clear();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f19814d == null) {
            return;
        }
        this.f19822l.setStrokeWidth(this.f19816f);
        this.f19823m.setStrokeWidth(this.f19816f);
        this.f19824n.setStrokeWidth(this.f19816f * 3);
        for (int i = 0; i < this.f19814d.mo8160i() && i < this.f19812b.size(); i++) {
            C5118e c5118e = this.f19812b.get(i);
            if ((c5118e != this.f19819i || this.f19811a != EnumC5110d.SWAP) && this.f19812b.size() > i) {
                c5118e.m8261f(canvas);
            }
        }
        if (this.f19830t) {
            for (AbstractC5113b abstractC5113b : this.f19814d.mo8163e()) {
                m8303l(canvas, abstractC5113b);
            }
        }
        if (this.f19829s) {
            for (AbstractC5113b abstractC5113b2 : this.f19814d.mo8165c()) {
                m8303l(canvas, abstractC5113b2);
            }
        }
        C5118e c5118e2 = this.f19819i;
        if (c5118e2 != null && this.f19811a != EnumC5110d.SWAP) {
            m8302m(canvas, c5118e2);
        }
        C5118e c5118e3 = this.f19819i;
        if (c5118e3 == null || this.f19811a != EnumC5110d.SWAP) {
            return;
        }
        c5118e3.m8260g(canvas, 128);
        C5118e c5118e4 = this.f19820j;
        if (c5118e4 == null) {
            return;
        }
        m8302m(canvas, c5118e4);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m8318A();
        if (this.f19812b.size() != 0) {
            for (int i5 = 0; i5 < this.f19812b.size(); i5++) {
                C5118e c5118e = this.f19812b.get(i5);
                c5118e.m8274D(this.f19814d.mo8161h(i5));
                if (this.f19808A) {
                    c5118e.m8276B(C5115c.m8285d(c5118e, 0.0f));
                } else {
                    c5118e.m8258i(this, true);
                }
            }
        }
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
        if (java.lang.Math.abs(r4.getY() - r3.f19826p) <= 10.0f) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
        if (r3.f19811a == com.huantansheng.easyphotos.models.puzzle.PuzzleView.EnumC5110d.SWAP) goto L16;
     */
    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f19831u) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m8292w(motionEvent);
                    if (Math.abs(motionEvent.getX() - this.f19825o) <= 10.0f) {
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        this.f19827q = m8309f(motionEvent);
                        m8308g(motionEvent, this.f19828r);
                        m8305j(motionEvent);
                    }
                }
            }
            m8297r(motionEvent);
            this.f19811a = EnumC5110d.NONE;
            removeCallbacks(this.f19810C);
        } else {
            this.f19825o = motionEvent.getX();
            this.f19826p = motionEvent.getY();
            m8305j(motionEvent);
            m8291x(motionEvent);
        }
        invalidate();
        return true;
    }

    /* renamed from: s */
    public void m8296s() {
        C5118e c5118e = this.f19819i;
        if (c5118e == null) {
            return;
        }
        c5118e.m8245v();
        this.f19819i.m8277A();
        invalidate();
    }

    public void setAnimateDuration(int i) {
        this.f19817g = i;
        for (C5118e c5118e : this.f19812b) {
            c5118e.m8275C(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        AbstractC5116d abstractC5116d = this.f19814d;
        if (abstractC5116d != null) {
            abstractC5116d.mo8162g(i);
        }
    }

    public void setHandleBarColor(int i) {
        this.f19834x = i;
        this.f19824n.setColor(i);
        invalidate();
    }

    public void setLineColor(int i) {
        this.f19832v = i;
        this.f19822l.setColor(i);
        invalidate();
    }

    public void setLineSize(int i) {
        this.f19816f = i;
        invalidate();
    }

    public void setNeedDrawLine(boolean z) {
        this.f19829s = z;
        this.f19819i = null;
        this.f19821k = null;
        invalidate();
    }

    public void setNeedDrawOuterLine(boolean z) {
        this.f19830t = z;
        invalidate();
    }

    public void setNeedResetPieceMatrix(boolean z) {
        this.f19808A = z;
    }

    public void setOnPieceSelectedListener(AbstractC5111e abstractC5111e) {
        this.f19809B = abstractC5111e;
    }

    public void setPiecePadding(float f) {
        this.f19835y = f;
        AbstractC5116d abstractC5116d = this.f19814d;
        if (abstractC5116d != null) {
            abstractC5116d.mo8166b(f);
        }
        invalidate();
    }

    public void setPieceRadian(float f) {
        this.f19836z = f;
        AbstractC5116d abstractC5116d = this.f19814d;
        if (abstractC5116d != null) {
            abstractC5116d.mo8167a(f);
        }
        invalidate();
    }

    public void setPuzzleLayout(AbstractC5116d abstractC5116d) {
        m8306i();
        this.f19814d = abstractC5116d;
        abstractC5116d.mo8164d(this.f19815e);
        this.f19814d.mo8135f();
        invalidate();
    }

    public void setSelectedLineColor(int i) {
        this.f19833w = i;
        this.f19823m.setColor(i);
        invalidate();
    }

    public void setTouchEnable(boolean z) {
        this.f19831u = z;
    }

    /* renamed from: t */
    public void m8295t() {
        C5118e c5118e = this.f19819i;
        if (c5118e == null) {
            return;
        }
        c5118e.m8244w();
        this.f19819i.m8277A();
        invalidate();
    }

    /* renamed from: y */
    public void m8290y(Bitmap bitmap) {
        m8289z(new BitmapDrawable(getResources(), bitmap));
    }

    /* renamed from: z */
    public void m8289z(Drawable drawable) {
        post(new RunnableC5108b(drawable));
    }
}
