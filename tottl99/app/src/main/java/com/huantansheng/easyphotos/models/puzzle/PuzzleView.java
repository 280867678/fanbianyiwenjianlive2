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
import androidx.core.content.C0453b;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5088b;
import java.util.ArrayList;
import java.util.List;
import p063c.p219j.p220a.C3087c;
import p063c.p219j.p220a.C3095k;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class PuzzleView extends View {

    /* renamed from: A */
    private boolean f19795A;

    /* renamed from: B */
    private AbstractC5086e f19796B;

    /* renamed from: C */
    private Runnable f19797C;

    /* renamed from: a */
    private EnumC5085d f19798a;

    /* renamed from: b */
    private List<C5093e> f19799b;

    /* renamed from: c */
    private List<C5093e> f19800c;

    /* renamed from: d */
    private AbstractC5091d f19801d;

    /* renamed from: e */
    private RectF f19802e;

    /* renamed from: f */
    private int f19803f;

    /* renamed from: g */
    private int f19804g;

    /* renamed from: h */
    private AbstractC5088b f19805h;

    /* renamed from: i */
    private C5093e f19806i;

    /* renamed from: j */
    private C5093e f19807j;

    /* renamed from: k */
    private C5093e f19808k;

    /* renamed from: l */
    private Paint f19809l;

    /* renamed from: m */
    private Paint f19810m;

    /* renamed from: n */
    private Paint f19811n;

    /* renamed from: o */
    private float f19812o;

    /* renamed from: p */
    private float f19813p;

    /* renamed from: q */
    private float f19814q;

    /* renamed from: r */
    private PointF f19815r;

    /* renamed from: s */
    private boolean f19816s;

    /* renamed from: t */
    private boolean f19817t;

    /* renamed from: u */
    private boolean f19818u;

    /* renamed from: v */
    private int f19819v;

    /* renamed from: w */
    private int f19820w;

    /* renamed from: x */
    private int f19821x;

    /* renamed from: y */
    private float f19822y;

    /* renamed from: z */
    private float f19823z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$a */
    /* loaded from: classes.dex */
    public class RunnableC5082a implements Runnable {
        RunnableC5082a() {
            PuzzleView.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            PuzzleView.this.f19798a = EnumC5085d.SWAP;
            PuzzleView.this.invalidate();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$b */
    /* loaded from: classes.dex */
    public class RunnableC5083b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Drawable f19825a;

        RunnableC5083b(Drawable drawable) {
            PuzzleView.this = r1;
            this.f19825a = drawable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PuzzleView.this.f19806i == null) {
                return;
            }
            PuzzleView.this.f19806i.mo18587E(this.f19825a);
            PuzzleView.this.f19806i.mo18584B(C5090c.m22857d(PuzzleView.this.f19806i, 0.0f));
            PuzzleView.this.postInvalidate();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$c */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C5084c {

        /* renamed from: a */
        static final /* synthetic */ int[] f19827a;

        static {
            int[] iArr = new int[EnumC5085d.values().length];
            f19827a = iArr;
            try {
                iArr[EnumC5085d.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19827a[EnumC5085d.DRAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19827a[EnumC5085d.ZOOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19827a[EnumC5085d.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19827a[EnumC5085d.SWAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$d */
    /* loaded from: classes.dex */
    public enum EnumC5085d {
        NONE,
        DRAG,
        ZOOM,
        MOVE,
        SWAP
    }

    /* renamed from: com.huantansheng.easyphotos.models.puzzle.PuzzleView$e */
    /* loaded from: classes.dex */
    public interface AbstractC5086e {
        /* renamed from: a */
        void mo18538a(C5093e c5093e, int i);
    }

    public PuzzleView(Context context) {
        this(context, null);
    }

    public PuzzleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PuzzleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19798a = EnumC5085d.NONE;
        this.f19799b = new ArrayList();
        this.f19800c = new ArrayList();
        this.f19818u = true;
        this.f19795A = true;
        this.f19797C = new RunnableC5082a();
        m22807u(context, attributeSet);
    }

    /* renamed from: A */
    private void m22791A() {
        this.f19802e.left = getPaddingLeft();
        this.f19802e.top = getPaddingTop();
        this.f19802e.right = getWidth() - getPaddingRight();
        this.f19802e.bottom = getHeight() - getPaddingBottom();
        AbstractC5091d abstractC5091d = this.f19801d;
        if (abstractC5091d != null) {
            abstractC5091d.reset();
            this.f19801d.mo18575d(this.f19802e);
            this.f19801d.mo18577f();
            this.f19801d.mo18573b(this.f19822y);
            this.f19801d.mo18572a(this.f19823z);
        }
    }

    /* renamed from: C */
    private void m22792C(AbstractC5088b abstractC5088b, MotionEvent motionEvent) {
        for (int i = 0; i < this.f19800c.size(); i++) {
            this.f19800c.get(i).mo18591I(motionEvent, abstractC5088b);
        }
    }

    /* renamed from: D */
    private void m22793D(C5093e c5093e, MotionEvent motionEvent) {
        if (c5093e == null || motionEvent == null || motionEvent.getPointerCount() < 2) {
            return;
        }
        float m22796f = m22796f(motionEvent) / this.f19814q;
        c5093e.mo18592K(m22796f, m22796f, this.f19815r, motionEvent.getX() - this.f19812o, motionEvent.getY() - this.f19813p);
    }

    /* renamed from: f */
    private float m22796f(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    /* renamed from: g */
    private void m22797g(MotionEvent motionEvent, PointF pointF) {
        pointF.x = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
        pointF.y = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
    }

    /* renamed from: j */
    private void m22798j(MotionEvent motionEvent) {
        C5093e c5093e;
        EnumC5085d enumC5085d;
        for (C5093e c5093e2 : this.f19799b) {
            if (c5093e2.mo18605s()) {
                this.f19798a = EnumC5085d.NONE;
                return;
            }
        }
        if (motionEvent.getPointerCount() == 1) {
            AbstractC5088b m22802n = m22802n();
            this.f19805h = m22802n;
            if (m22802n == null) {
                C5093e m22803o = m22803o();
                this.f19806i = m22803o;
                if (m22803o == null) {
                    return;
                }
                this.f19798a = EnumC5085d.DRAG;
                postDelayed(this.f19797C, 500L);
                return;
            }
            enumC5085d = EnumC5085d.MOVE;
        } else if (motionEvent.getPointerCount() <= 1 || (c5093e = this.f19806i) == null || !c5093e.mo18594d(motionEvent.getX(1), motionEvent.getY(1)) || this.f19798a != EnumC5085d.DRAG) {
            return;
        } else {
            enumC5085d = EnumC5085d.ZOOM;
        }
        this.f19798a = enumC5085d;
    }

    /* renamed from: k */
    private void m22799k(C5093e c5093e, MotionEvent motionEvent) {
        if (c5093e == null || motionEvent == null) {
            return;
        }
        c5093e.mo18590H(motionEvent.getX() - this.f19812o, motionEvent.getY() - this.f19813p);
    }

    /* renamed from: l */
    private void m22800l(Canvas canvas, AbstractC5088b abstractC5088b) {
        canvas.drawLine(abstractC5088b.mo18563i().x, abstractC5088b.mo18563i().y, abstractC5088b.mo18566l().x, abstractC5088b.mo18566l().y, this.f19809l);
    }

    /* renamed from: m */
    private void m22801m(Canvas canvas, C5093e c5093e) {
        AbstractC5087a mo18599j = c5093e.mo18599j();
        canvas.drawPath(mo18599j.mo18544e(), this.f19810m);
        for (AbstractC5088b abstractC5088b : mo18599j.mo18542c()) {
            if (this.f19801d.mo18574c().contains(abstractC5088b)) {
                PointF[] mo18547h = mo18599j.mo18547h(abstractC5088b);
                canvas.drawLine(mo18547h[0].x, mo18547h[0].y, mo18547h[1].x, mo18547h[1].y, this.f19811n);
                canvas.drawCircle(mo18547h[0].x, mo18547h[0].y, (this.f19803f * 3) / 2, this.f19811n);
                canvas.drawCircle(mo18547h[1].x, mo18547h[1].y, (this.f19803f * 3) / 2, this.f19811n);
            }
        }
    }

    /* renamed from: n */
    private AbstractC5088b m22802n() {
        for (AbstractC5088b abstractC5088b : this.f19801d.mo18574c()) {
            if (abstractC5088b.mo18569o(this.f19812o, this.f19813p, 40.0f)) {
                return abstractC5088b;
            }
        }
        return null;
    }

    /* renamed from: o */
    private C5093e m22803o() {
        for (C5093e c5093e : this.f19799b) {
            if (c5093e.mo18594d(this.f19812o, this.f19813p)) {
                return c5093e;
            }
        }
        return null;
    }

    /* renamed from: p */
    private List<C5093e> m22804p() {
        if (this.f19805h == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (C5093e c5093e : this.f19799b) {
            if (c5093e.mo18595e(this.f19805h)) {
                arrayList.add(c5093e);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    private C5093e m22805q(MotionEvent motionEvent) {
        for (C5093e c5093e : this.f19799b) {
            if (c5093e.mo18594d(motionEvent.getX(), motionEvent.getY())) {
                return c5093e;
            }
        }
        return null;
    }

    /* renamed from: r */
    private void m22806r(MotionEvent motionEvent) {
        C5093e c5093e;
        int i = C5084c.f19827a[this.f19798a.ordinal()];
        if (i == 2) {
            C5093e c5093e2 = this.f19806i;
            if (c5093e2 != null && !c5093e2.mo18606t()) {
                this.f19806i.mo18607u(this);
            }
            if (this.f19808k == this.f19806i && Math.abs(this.f19812o - motionEvent.getX()) < 3.0f && Math.abs(this.f19813p - motionEvent.getY()) < 3.0f) {
                this.f19806i = null;
            }
            AbstractC5086e abstractC5086e = this.f19796B;
            if (abstractC5086e != null) {
                C5093e c5093e3 = this.f19806i;
                abstractC5086e.mo18538a(c5093e3, this.f19799b.indexOf(c5093e3));
            }
        } else if (i != 3) {
            if (i == 5 && (c5093e = this.f19806i) != null && this.f19807j != null) {
                Drawable mo18601n = c5093e.mo18601n();
                this.f19806i.mo18587E(this.f19807j.mo18601n());
                this.f19807j.mo18587E(mo18601n);
                this.f19806i.mo18598i(this, true);
                this.f19807j.mo18598i(this, true);
                this.f19806i = null;
                this.f19807j = null;
                this.f19808k = null;
                AbstractC5086e abstractC5086e2 = this.f19796B;
                if (abstractC5086e2 != null) {
                    abstractC5086e2.mo18538a(null, 0);
                }
            }
            this.f19805h = null;
            this.f19800c.clear();
        } else {
            C5093e c5093e4 = this.f19806i;
            if (c5093e4 != null && !c5093e4.mo18606t()) {
                if (this.f19806i.mo18593c()) {
                    this.f19806i.mo18607u(this);
                } else {
                    this.f19806i.mo18598i(this, false);
                }
            }
        }
        this.f19808k = this.f19806i;
        this.f19805h = null;
        this.f19800c.clear();
    }

    /* renamed from: u */
    private void m22807u(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3095k.f13028d0);
        this.f19803f = obtainStyledAttributes.getInt(C3095k.f13036h0, 4);
        this.f19819v = obtainStyledAttributes.getColor(C3095k.f13034g0, C0453b.m2466b(getContext(), C3087c.f12853c));
        int i = C3095k.f13046m0;
        Context context2 = getContext();
        int i2 = C3087c.f12852b;
        this.f19820w = obtainStyledAttributes.getColor(i, C0453b.m2466b(context2, i2));
        this.f19821x = obtainStyledAttributes.getColor(C3095k.f13032f0, C0453b.m2466b(getContext(), i2));
        this.f19822y = obtainStyledAttributes.getDimensionPixelSize(C3095k.f13042k0, 0);
        this.f19816s = obtainStyledAttributes.getBoolean(C3095k.f13038i0, false);
        this.f19817t = obtainStyledAttributes.getBoolean(C3095k.f13040j0, false);
        this.f19804g = obtainStyledAttributes.getInt(C3095k.f13030e0, IjkMediaCodecInfo.RANK_SECURE);
        this.f19823z = obtainStyledAttributes.getFloat(C3095k.f13044l0, 0.0f);
        obtainStyledAttributes.recycle();
        this.f19802e = new RectF();
        Paint paint = new Paint();
        this.f19809l = paint;
        paint.setAntiAlias(true);
        this.f19809l.setColor(this.f19819v);
        this.f19809l.setStrokeWidth(this.f19803f);
        this.f19809l.setStyle(Paint.Style.STROKE);
        this.f19809l.setStrokeJoin(Paint.Join.ROUND);
        this.f19809l.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint2 = new Paint();
        this.f19810m = paint2;
        paint2.setAntiAlias(true);
        this.f19810m.setStyle(Paint.Style.STROKE);
        this.f19810m.setStrokeJoin(Paint.Join.ROUND);
        this.f19810m.setStrokeCap(Paint.Cap.ROUND);
        this.f19810m.setColor(this.f19820w);
        this.f19810m.setStrokeWidth(this.f19803f);
        Paint paint3 = new Paint();
        this.f19811n = paint3;
        paint3.setAntiAlias(true);
        this.f19811n.setStyle(Paint.Style.FILL);
        this.f19811n.setColor(this.f19821x);
        this.f19811n.setStrokeWidth(this.f19803f * 3);
        this.f19815r = new PointF();
    }

    /* renamed from: v */
    private void m22808v(AbstractC5088b abstractC5088b, MotionEvent motionEvent) {
        float x;
        float f;
        if (abstractC5088b == null || motionEvent == null) {
            return;
        }
        if (abstractC5088b.mo18565k() == AbstractC5088b.EnumC5089a.HORIZONTAL) {
            x = motionEvent.getY();
            f = this.f19813p;
        } else {
            x = motionEvent.getX();
            f = this.f19812o;
        }
        if (!abstractC5088b.mo18556b(x - f, 80.0f)) {
            return;
        }
        this.f19801d.mo18581j();
        m22792C(abstractC5088b, motionEvent);
    }

    /* renamed from: w */
    private void m22809w(MotionEvent motionEvent) {
        int i = C5084c.f19827a[this.f19798a.ordinal()];
        if (i == 2) {
            m22799k(this.f19806i, motionEvent);
        } else if (i == 3) {
            m22793D(this.f19806i, motionEvent);
        } else if (i == 4) {
            m22808v(this.f19805h, motionEvent);
        } else if (i != 5) {
        } else {
            m22799k(this.f19806i, motionEvent);
            this.f19807j = m22805q(motionEvent);
        }
    }

    /* renamed from: x */
    private void m22810x(MotionEvent motionEvent) {
        int i = C5084c.f19827a[this.f19798a.ordinal()];
        if (i == 2 || i == 3) {
            this.f19806i.mo18583A();
        } else if (i == 4) {
            this.f19805h.mo18560f();
            this.f19800c.clear();
            this.f19800c.addAll(m22804p());
            for (C5093e c5093e : this.f19800c) {
                c5093e.mo18583A();
                c5093e.mo18588F(this.f19812o);
                c5093e.mo18589G(this.f19813p);
            }
        }
    }

    /* renamed from: B */
    public void mo18502B(float f) {
        C5093e c5093e = this.f19806i;
        if (c5093e == null) {
            return;
        }
        c5093e.mo18610x(f);
        this.f19806i.mo18583A();
        invalidate();
    }

    /* renamed from: c */
    public void mo18503c(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmap);
        bitmapDrawable.setAntiAlias(true);
        bitmapDrawable.setFilterBitmap(true);
        mo18504d(bitmapDrawable);
    }

    /* renamed from: d */
    public void mo18504d(Drawable drawable) {
        int size = this.f19799b.size();
        if (size >= this.f19801d.mo18580i()) {
            Log.e("SlantPuzzleView", "addPiece: can not add more. the current puzzle layout can contains " + this.f19801d.mo18580i() + " puzzle piece.");
            return;
        }
        AbstractC5087a mo18579h = this.f19801d.mo18579h(size);
        mo18579h.mo18541b(this.f19822y);
        C5093e c5093e = new C5093e(drawable, mo18579h, new Matrix());
        c5093e.mo18584B(C5090c.m22856c(mo18579h, drawable, 0.0f));
        c5093e.mo18585C(this.f19804g);
        this.f19799b.add(c5093e);
        setPiecePadding(this.f19822y);
        setPieceRadian(this.f19823z);
        invalidate();
    }

    /* renamed from: e */
    public void mo18505e(List<Bitmap> list) {
        for (Bitmap bitmap : list) {
            mo18503c(bitmap);
        }
        postInvalidate();
    }

    public int getHandleBarColor() {
        return this.f19821x;
    }

    public int getLineColor() {
        return this.f19819v;
    }

    public int getLineSize() {
        return this.f19803f;
    }

    public float getPiecePadding() {
        return this.f19822y;
    }

    public float getPieceRadian() {
        return this.f19823z;
    }

    public AbstractC5091d getPuzzleLayout() {
        return this.f19801d;
    }

    public int getSelectedLineColor() {
        return this.f19820w;
    }

    /* renamed from: h */
    public void mo18513h() {
        this.f19806i = null;
        this.f19805h = null;
        this.f19807j = null;
        this.f19808k = null;
        this.f19800c.clear();
    }

    /* renamed from: i */
    public void mo18514i() {
        this.f19805h = null;
        this.f19806i = null;
        this.f19807j = null;
        this.f19800c.clear();
        this.f19799b.clear();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f19801d == null) {
            return;
        }
        this.f19809l.setStrokeWidth(this.f19803f);
        this.f19810m.setStrokeWidth(this.f19803f);
        this.f19811n.setStrokeWidth(this.f19803f * 3);
        for (int i = 0; i < this.f19801d.mo18580i() && i < this.f19799b.size(); i++) {
            C5093e c5093e = this.f19799b.get(i);
            if ((c5093e != this.f19806i || this.f19798a != EnumC5085d.SWAP) && this.f19799b.size() > i) {
                c5093e.mo18596f(canvas);
            }
        }
        if (this.f19817t) {
            for (AbstractC5088b abstractC5088b : this.f19801d.mo18576e()) {
                m22800l(canvas, abstractC5088b);
            }
        }
        if (this.f19816s) {
            for (AbstractC5088b abstractC5088b2 : this.f19801d.mo18574c()) {
                m22800l(canvas, abstractC5088b2);
            }
        }
        C5093e c5093e2 = this.f19806i;
        if (c5093e2 != null && this.f19798a != EnumC5085d.SWAP) {
            m22801m(canvas, c5093e2);
        }
        C5093e c5093e3 = this.f19806i;
        if (c5093e3 == null || this.f19798a != EnumC5085d.SWAP) {
            return;
        }
        c5093e3.mo18597g(canvas, 128);
        C5093e c5093e4 = this.f19807j;
        if (c5093e4 == null) {
            return;
        }
        m22801m(canvas, c5093e4);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m22791A();
        if (this.f19799b.size() != 0) {
            for (int i5 = 0; i5 < this.f19799b.size(); i5++) {
                C5093e c5093e = this.f19799b.get(i5);
                c5093e.mo18586D(this.f19801d.mo18579h(i5));
                if (this.f19795A) {
                    c5093e.mo18584B(C5090c.m22857d(c5093e, 0.0f));
                } else {
                    c5093e.mo18598i(this, true);
                }
            }
        }
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
        if (java.lang.Math.abs(r4.getY() - r3.f19813p) <= 10.0f) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
        if (r3.f19798a == com.huantansheng.easyphotos.models.puzzle.PuzzleView.EnumC5085d.SWAP) goto L16;
     */
    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f19818u) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m22809w(motionEvent);
                    if (Math.abs(motionEvent.getX() - this.f19812o) <= 10.0f) {
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        this.f19814q = m22796f(motionEvent);
                        m22797g(motionEvent, this.f19815r);
                        m22798j(motionEvent);
                    }
                }
            }
            m22806r(motionEvent);
            this.f19798a = EnumC5085d.NONE;
            removeCallbacks(this.f19797C);
        } else {
            this.f19812o = motionEvent.getX();
            this.f19813p = motionEvent.getY();
            m22798j(motionEvent);
            m22810x(motionEvent);
        }
        invalidate();
        return true;
    }

    /* renamed from: s */
    public void mo18518s() {
        C5093e c5093e = this.f19806i;
        if (c5093e == null) {
            return;
        }
        c5093e.mo18608v();
        this.f19806i.mo18583A();
        invalidate();
    }

    public void setAnimateDuration(int i) {
        this.f19804g = i;
        for (C5093e c5093e : this.f19799b) {
            c5093e.mo18585C(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        AbstractC5091d abstractC5091d = this.f19801d;
        if (abstractC5091d != null) {
            abstractC5091d.mo18578g(i);
        }
    }

    public void setHandleBarColor(int i) {
        this.f19821x = i;
        this.f19811n.setColor(i);
        invalidate();
    }

    public void setLineColor(int i) {
        this.f19819v = i;
        this.f19809l.setColor(i);
        invalidate();
    }

    public void setLineSize(int i) {
        this.f19803f = i;
        invalidate();
    }

    public void setNeedDrawLine(boolean z) {
        this.f19816s = z;
        this.f19806i = null;
        this.f19808k = null;
        invalidate();
    }

    public void setNeedDrawOuterLine(boolean z) {
        this.f19817t = z;
        invalidate();
    }

    public void setNeedResetPieceMatrix(boolean z) {
        this.f19795A = z;
    }

    public void setOnPieceSelectedListener(AbstractC5086e abstractC5086e) {
        this.f19796B = abstractC5086e;
    }

    public void setPiecePadding(float f) {
        this.f19822y = f;
        AbstractC5091d abstractC5091d = this.f19801d;
        if (abstractC5091d != null) {
            abstractC5091d.mo18573b(f);
        }
        invalidate();
    }

    public void setPieceRadian(float f) {
        this.f19823z = f;
        AbstractC5091d abstractC5091d = this.f19801d;
        if (abstractC5091d != null) {
            abstractC5091d.mo18572a(f);
        }
        invalidate();
    }

    public void setPuzzleLayout(AbstractC5091d abstractC5091d) {
        mo18514i();
        this.f19801d = abstractC5091d;
        abstractC5091d.mo18575d(this.f19802e);
        this.f19801d.mo18577f();
        invalidate();
    }

    public void setSelectedLineColor(int i) {
        this.f19820w = i;
        this.f19810m.setColor(i);
        invalidate();
    }

    public void setTouchEnable(boolean z) {
        this.f19818u = z;
    }

    /* renamed from: t */
    public void mo18533t() {
        C5093e c5093e = this.f19806i;
        if (c5093e == null) {
            return;
        }
        c5093e.mo18609w();
        this.f19806i.mo18583A();
        invalidate();
    }

    /* renamed from: y */
    public void mo18534y(Bitmap bitmap) {
        mo18535z(new BitmapDrawable(getResources(), bitmap));
    }

    /* renamed from: z */
    public void mo18535z(Drawable drawable) {
        post(new RunnableC5083b(drawable));
    }
}
