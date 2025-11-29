package q.rorbin.badgeview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.List;
import q.rorbin.badgeview.a;

/* loaded from: classes2.dex */
public class QBadgeView extends View implements q.rorbin.badgeview.a {
    protected PointF A;
    protected PointF B;
    protected PointF C;
    protected PointF D;
    protected List<PointF> E;
    protected View F;
    protected int G;
    protected int H;
    protected TextPaint I;
    protected Paint J;
    protected Paint K;
    protected b L;
    protected a.AbstractC0195a M;
    protected ViewGroup N;
    protected int a;
    protected int b;
    protected int c;
    protected Drawable d;
    protected Bitmap e;
    protected boolean f;
    protected float g;
    protected float h;
    protected float i;
    protected int j;
    protected String k;
    protected boolean l;
    protected boolean m;
    protected boolean n;
    protected boolean o;
    protected int p;

    /* renamed from: q  reason: collision with root package name */
    protected float f296q;
    protected float r;
    protected float s;
    protected float t;
    protected int u;
    protected boolean v;
    protected RectF w;
    protected RectF x;
    protected Path y;
    protected Paint.FontMetrics z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class a extends ViewGroup {
        public a(QBadgeView qBadgeView, Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
            if (!(getParent() instanceof RelativeLayout)) {
                super.dispatchRestoreInstanceState(sparseArray);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            }
        }

        @Override // android.view.View
        protected void onMeasure(int i, int i2) {
            View view = null;
            View view2 = null;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (!(childAt instanceof QBadgeView)) {
                    view = childAt;
                } else {
                    view2 = childAt;
                }
            }
            if (view == null) {
                super.onMeasure(i, i2);
                return;
            }
            view.measure(i, i2);
            if (view2 != null) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
            }
            setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public QBadgeView(Context context) {
        this(context, null);
    }

    private void b(View view) {
        if (view.getParent() != null && (view.getParent() instanceof View)) {
            b((View) view.getParent());
        } else if (view instanceof ViewGroup) {
            this.N = (ViewGroup) view;
        }
    }

    private void c(View view) {
        this.N = (ViewGroup) view.getRootView();
        if (this.N == null) {
            b(view);
        }
    }

    private void d() {
        float height = this.w.height() > this.w.width() ? this.w.height() : this.w.width();
        switch (this.p) {
            case 17:
                PointF pointF = this.A;
                pointF.x = this.G / 2.0f;
                pointF.y = this.H / 2.0f;
                break;
            case 49:
                PointF pointF2 = this.A;
                pointF2.x = this.G / 2.0f;
                pointF2.y = this.r + this.i + (this.w.height() / 2.0f);
                break;
            case 81:
                PointF pointF3 = this.A;
                pointF3.x = this.G / 2.0f;
                pointF3.y = this.H - ((this.r + this.i) + (this.w.height() / 2.0f));
                break;
            case 8388627:
                PointF pointF4 = this.A;
                pointF4.x = this.f296q + this.i + (height / 2.0f);
                pointF4.y = this.H / 2.0f;
                break;
            case 8388629:
                PointF pointF5 = this.A;
                pointF5.x = this.G - ((this.f296q + this.i) + (height / 2.0f));
                pointF5.y = this.H / 2.0f;
                break;
            case 8388659:
                PointF pointF6 = this.A;
                float f = this.f296q;
                float f2 = this.i;
                pointF6.x = f + f2 + (height / 2.0f);
                pointF6.y = this.r + f2 + (this.w.height() / 2.0f);
                break;
            case 8388661:
                PointF pointF7 = this.A;
                float f3 = this.f296q;
                float f4 = this.i;
                pointF7.x = this.G - ((f3 + f4) + (height / 2.0f));
                pointF7.y = this.r + f4 + (this.w.height() / 2.0f);
                break;
            case 8388691:
                PointF pointF8 = this.A;
                float f5 = this.f296q;
                float f6 = this.i;
                pointF8.x = f5 + f6 + (height / 2.0f);
                pointF8.y = this.H - ((this.r + f6) + (this.w.height() / 2.0f));
                break;
            case 8388693:
                PointF pointF9 = this.A;
                float f7 = this.f296q;
                float f8 = this.i;
                pointF9.x = this.G - ((f7 + f8) + (height / 2.0f));
                pointF9.y = this.H - ((this.r + f8) + (this.w.height() / 2.0f));
                break;
        }
        g();
    }

    private void e() {
        setLayerType(1, null);
        this.w = new RectF();
        this.x = new RectF();
        this.y = new Path();
        this.A = new PointF();
        this.B = new PointF();
        this.C = new PointF();
        this.D = new PointF();
        this.E = new ArrayList();
        this.I = new TextPaint();
        this.I.setAntiAlias(true);
        this.I.setSubpixelText(true);
        this.I.setFakeBoldText(true);
        this.I.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.J = new Paint();
        this.J.setAntiAlias(true);
        this.J.setStyle(Paint.Style.FILL);
        this.K = new Paint();
        this.K.setAntiAlias(true);
        this.K.setStyle(Paint.Style.STROKE);
        this.a = -1552832;
        this.c = -1;
        this.h = c.a(getContext(), 11.0f);
        this.i = c.a(getContext(), 5.0f);
        this.j = 0;
        this.p = 8388661;
        this.f296q = c.a(getContext(), 1.0f);
        this.r = c.a(getContext(), 1.0f);
        this.t = c.a(getContext(), 90.0f);
        this.o = true;
        this.f = false;
        if (Build.VERSION.SDK_INT >= 21) {
            setTranslationZ(1000.0f);
        }
    }

    private void f() {
        b(this.o);
        this.J.setColor(this.a);
        this.K.setColor(this.b);
        this.K.setStrokeWidth(this.g);
        this.I.setColor(this.c);
        this.I.setTextAlign(Paint.Align.CENTER);
    }

    private void g() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        PointF pointF = this.C;
        PointF pointF2 = this.A;
        pointF.x = pointF2.x + iArr[0];
        pointF.y = pointF2.y + iArr[1];
    }

    private float getBadgeCircleRadius() {
        float f;
        float f2;
        if (this.k.isEmpty()) {
            return this.i;
        }
        if (this.k.length() != 1) {
            return this.x.height() / 2.0f;
        }
        if (this.w.height() > this.w.width()) {
            f2 = this.w.height() / 2.0f;
            f = this.i;
        } else {
            f2 = this.w.width() / 2.0f;
            f = this.i;
        }
        return f2 + (f * 0.5f);
    }

    private void h() {
        RectF rectF = this.w;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        if (TextUtils.isEmpty(this.k)) {
            RectF rectF2 = this.w;
            rectF2.right = 0.0f;
            rectF2.bottom = 0.0f;
        } else {
            this.I.setTextSize(this.h);
            this.w.right = this.I.measureText(this.k);
            this.z = this.I.getFontMetrics();
            RectF rectF3 = this.w;
            Paint.FontMetrics fontMetrics = this.z;
            rectF3.bottom = fontMetrics.descent - fontMetrics.ascent;
        }
        c();
    }

    private void i() {
        if (this.v) {
            a(this.B);
            e(5);
            return;
        }
        b();
        e(4);
    }

    public q.rorbin.badgeview.a a(View view) {
        if (view != null) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            ViewParent parent = view.getParent();
            if (parent == null || !(parent instanceof ViewGroup)) {
                throw new IllegalStateException("targetView must have a parent");
            }
            this.F = view;
            if (parent instanceof a) {
                ((a) parent).addView(this);
            } else {
                ViewGroup viewGroup = (ViewGroup) parent;
                int indexOfChild = viewGroup.indexOfChild(view);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                viewGroup.removeView(view);
                a aVar = new a(this, getContext());
                if (viewGroup instanceof RelativeLayout) {
                    aVar.setId(view.getId());
                }
                viewGroup.addView(aVar, indexOfChild, layoutParams);
                aVar.addView(view);
                aVar.addView(this);
            }
            return this;
        }
        throw new IllegalStateException("targetView can not be null");
    }

    public Drawable getBadgeBackground() {
        return this.d;
    }

    public int getBadgeBackgroundColor() {
        return this.a;
    }

    public int getBadgeGravity() {
        return this.p;
    }

    public int getBadgeNumber() {
        return this.j;
    }

    public String getBadgeText() {
        return this.k;
    }

    public int getBadgeTextColor() {
        return this.c;
    }

    public PointF getDragCenter() {
        if (!this.l || !this.m) {
            return null;
        }
        return this.B;
    }

    public View getTargetView() {
        return this.F;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.N == null) {
            c(this.F);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        b bVar = this.L;
        if (bVar != null && bVar.isRunning()) {
            this.L.a(canvas);
        } else if (this.k != null) {
            f();
            float badgeCircleRadius = getBadgeCircleRadius();
            float a2 = this.s * (1.0f - (d.a(this.C, this.B) / this.t));
            if (!this.l || !this.m) {
                d();
                a(canvas, this.A, badgeCircleRadius);
                return;
            }
            this.u = d.b(this.B, this.C);
            b(this.o);
            boolean z = a2 < ((float) c.a(getContext(), 1.5f));
            this.v = z;
            if (z) {
                e(3);
                a(canvas, this.B, badgeCircleRadius);
                return;
            }
            e(2);
            a(canvas, a2, badgeCircleRadius);
            a(canvas, this.B, badgeCircleRadius);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.G = i;
        this.H = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0014, code lost:
        if (r0 != 6) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ac  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                        }
                    }
                } else if (this.m) {
                    this.B.x = motionEvent.getRawX();
                    this.B.y = motionEvent.getRawY();
                    invalidate();
                }
                return !this.m || super.onTouchEvent(motionEvent);
            }
            if (motionEvent.getPointerId(motionEvent.getActionIndex()) == 0 && this.m) {
                this.m = false;
                i();
            }
            if (!this.m) {
            }
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.l && motionEvent.getPointerId(motionEvent.getActionIndex()) == 0) {
            RectF rectF = this.x;
            if (x > rectF.left && x < rectF.right && y > rectF.top && y < rectF.bottom && this.k != null) {
                g();
                this.m = true;
                e(1);
                this.s = c.a(getContext(), 7.0f);
                getParent().requestDisallowInterceptTouchEvent(true);
                a(true);
                this.B.x = motionEvent.getRawX();
                this.B.y = motionEvent.getRawY();
            }
        }
        if (!this.m) {
        }
    }

    private QBadgeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private QBadgeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e();
    }

    private void c() {
        if (this.k != null && this.f) {
            Bitmap bitmap = this.e;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.e.recycle();
            }
            float badgeCircleRadius = getBadgeCircleRadius();
            if (this.k.isEmpty() || this.k.length() == 1) {
                int i = ((int) badgeCircleRadius) * 2;
                this.e = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(this.e);
                canvas.drawCircle(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f, canvas.getWidth() / 2.0f, this.J);
                return;
            }
            this.e = Bitmap.createBitmap((int) (this.w.width() + (this.i * 2.0f)), (int) (this.w.height() + this.i), Bitmap.Config.ARGB_4444);
            Canvas canvas2 = new Canvas(this.e);
            if (Build.VERSION.SDK_INT >= 21) {
                canvas2.drawRoundRect(0.0f, 0.0f, canvas2.getWidth(), canvas2.getHeight(), canvas2.getHeight() / 2.0f, canvas2.getHeight() / 2.0f, this.J);
            } else {
                canvas2.drawRoundRect(new RectF(0.0f, 0.0f, canvas2.getWidth(), canvas2.getHeight()), canvas2.getHeight() / 2.0f, canvas2.getHeight() / 2.0f, this.J);
            }
        }
    }

    private void b(boolean z) {
        int a2 = c.a(getContext(), 1.0f);
        int a3 = c.a(getContext(), 1.5f);
        int i = this.u;
        if (i == 1) {
            a2 = c.a(getContext(), 1.0f);
            a3 = c.a(getContext(), -1.5f);
        } else if (i == 2) {
            a2 = c.a(getContext(), -1.0f);
            a3 = c.a(getContext(), -1.5f);
        } else if (i == 3) {
            a2 = c.a(getContext(), -1.0f);
            a3 = c.a(getContext(), 1.5f);
        } else if (i == 4) {
            a2 = c.a(getContext(), 1.0f);
            a3 = c.a(getContext(), 1.5f);
        }
        this.J.setShadowLayer(z ? c.a(getContext(), 2.0f) : 0.0f, a2, a3, 855638016);
    }

    public void b() {
        PointF pointF = this.B;
        pointF.x = -1000.0f;
        pointF.y = -1000.0f;
        this.u = 4;
        a(false);
        getParent().requestDisallowInterceptTouchEvent(false);
        invalidate();
    }

    protected Bitmap a() {
        Bitmap createBitmap = Bitmap.createBitmap(((int) this.x.width()) + c.a(getContext(), 3.0f), ((int) this.x.height()) + c.a(getContext(), 3.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        a(canvas, new PointF(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f), getBadgeCircleRadius());
        return createBitmap;
    }

    @Override // q.rorbin.badgeview.a
    public q.rorbin.badgeview.a b(int i) {
        if (i == 8388659 || i == 8388661 || i == 8388691 || i == 8388693 || i == 17 || i == 49 || i == 81 || i == 8388627 || i == 8388629) {
            this.p = i;
            invalidate();
            return this;
        }
        throw new IllegalStateException("only support Gravity.START | Gravity.TOP , Gravity.END | Gravity.TOP , Gravity.START | Gravity.BOTTOM , Gravity.END | Gravity.BOTTOM , Gravity.CENTER , Gravity.CENTER | Gravity.TOP , Gravity.CENTER | Gravity.BOTTOM ,Gravity.CENTER | Gravity.START , Gravity.CENTER | Gravity.END");
    }

    public q.rorbin.badgeview.a d(int i) {
        this.j = i;
        int i2 = this.j;
        if (i2 < 0) {
            this.k = "";
        } else if (i2 > 99) {
            this.k = this.n ? String.valueOf(i2) : "99+";
        } else if (i2 > 0 && i2 <= 99) {
            this.k = String.valueOf(i2);
        } else if (this.j == 0) {
            this.k = null;
        }
        h();
        invalidate();
        return this;
    }

    protected void a(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (z) {
            this.N.addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else {
            a(this.F);
        }
    }

    @Override // q.rorbin.badgeview.a
    public q.rorbin.badgeview.a c(int i) {
        this.a = i;
        if (this.a == 0) {
            this.I.setXfermode(null);
        } else {
            this.I.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        invalidate();
        return this;
    }

    private void a(Canvas canvas, float f, float f2) {
        float f3;
        float f4;
        float f5;
        PointF pointF = this.B;
        float f6 = pointF.y;
        PointF pointF2 = this.C;
        float f7 = f6 - pointF2.y;
        float f8 = pointF.x - pointF2.x;
        this.E.clear();
        if (f8 != 0.0f) {
            double d = (-1.0d) / (f7 / f8);
            d.a(this.B, f2, Double.valueOf(d), this.E);
            d.a(this.C, f, Double.valueOf(d), this.E);
        } else {
            d.a(this.B, f2, Double.valueOf(0.0d), this.E);
            d.a(this.C, f, Double.valueOf(0.0d), this.E);
        }
        this.y.reset();
        Path path = this.y;
        PointF pointF3 = this.C;
        float f9 = pointF3.x;
        float f10 = pointF3.y;
        int i = this.u;
        path.addCircle(f9, f10, f, (i == 1 || i == 2) ? Path.Direction.CCW : Path.Direction.CW);
        PointF pointF4 = this.D;
        PointF pointF5 = this.C;
        float f11 = pointF5.x;
        PointF pointF6 = this.B;
        pointF4.x = (f11 + pointF6.x) / 2.0f;
        pointF4.y = (pointF5.y + pointF6.y) / 2.0f;
        this.y.moveTo(this.E.get(2).x, this.E.get(2).y);
        Path path2 = this.y;
        PointF pointF7 = this.D;
        path2.quadTo(pointF7.x, pointF7.y, this.E.get(0).x, this.E.get(0).y);
        this.y.lineTo(this.E.get(1).x, this.E.get(1).y);
        Path path3 = this.y;
        PointF pointF8 = this.D;
        path3.quadTo(pointF8.x, pointF8.y, this.E.get(3).x, this.E.get(3).y);
        this.y.lineTo(this.E.get(2).x, this.E.get(2).y);
        this.y.close();
        canvas.drawPath(this.y, this.J);
        if (this.b != 0 && this.g > 0.0f) {
            this.y.reset();
            this.y.moveTo(this.E.get(2).x, this.E.get(2).y);
            Path path4 = this.y;
            PointF pointF9 = this.D;
            path4.quadTo(pointF9.x, pointF9.y, this.E.get(0).x, this.E.get(0).y);
            this.y.moveTo(this.E.get(1).x, this.E.get(1).y);
            Path path5 = this.y;
            PointF pointF10 = this.D;
            path5.quadTo(pointF10.x, pointF10.y, this.E.get(3).x, this.E.get(3).y);
            int i2 = this.u;
            if (i2 == 1 || i2 == 2) {
                float f12 = this.E.get(2).x;
                PointF pointF11 = this.C;
                f3 = f12 - pointF11.x;
                f5 = pointF11.y;
                f4 = this.E.get(2).y;
            } else {
                float f13 = this.E.get(3).x;
                PointF pointF12 = this.C;
                f3 = f13 - pointF12.x;
                f5 = pointF12.y;
                f4 = this.E.get(3).y;
            }
            double atan = Math.atan((f5 - f4) / f3);
            int i3 = this.u;
            float a2 = 360.0f - ((float) d.a(d.a(atan, i3 + (-1) == 0 ? 4 : i3 - 1)));
            if (Build.VERSION.SDK_INT >= 21) {
                Path path6 = this.y;
                PointF pointF13 = this.C;
                float f14 = pointF13.x;
                float f15 = pointF13.y;
                path6.addArc(f14 - f, f15 - f, f14 + f, f15 + f, a2, 180.0f);
            } else {
                Path path7 = this.y;
                PointF pointF14 = this.C;
                float f16 = pointF14.x;
                float f17 = pointF14.y;
                path7.addArc(new RectF(f16 - f, f17 - f, f16 + f, f17 + f), a2, 180.0f);
            }
            canvas.drawPath(this.y, this.K);
        }
    }

    private void e(int i) {
        a.AbstractC0195a aVar = this.M;
        if (aVar != null) {
            aVar.a(i, this, this.F);
        }
    }

    private void a(Canvas canvas, PointF pointF, float f) {
        if (pointF.x != -1000.0f || pointF.y != -1000.0f) {
            if (this.k.isEmpty() || this.k.length() == 1) {
                RectF rectF = this.x;
                float f2 = pointF.x;
                float f3 = (int) f;
                rectF.left = f2 - f3;
                float f4 = pointF.y;
                rectF.top = f4 - f3;
                rectF.right = f2 + f3;
                rectF.bottom = f3 + f4;
                if (this.d != null) {
                    a(canvas);
                } else {
                    canvas.drawCircle(f2, f4, f, this.J);
                    if (this.b != 0 && this.g > 0.0f) {
                        canvas.drawCircle(pointF.x, pointF.y, f, this.K);
                    }
                }
            } else {
                this.x.left = pointF.x - ((this.w.width() / 2.0f) + this.i);
                this.x.top = pointF.y - ((this.w.height() / 2.0f) + (this.i * 0.5f));
                this.x.right = pointF.x + (this.w.width() / 2.0f) + this.i;
                this.x.bottom = pointF.y + (this.w.height() / 2.0f) + (this.i * 0.5f);
                float height = this.x.height() / 2.0f;
                if (this.d != null) {
                    a(canvas);
                } else {
                    canvas.drawRoundRect(this.x, height, height, this.J);
                    if (this.b != 0 && this.g > 0.0f) {
                        canvas.drawRoundRect(this.x, height, height, this.K);
                    }
                }
            }
            if (!this.k.isEmpty()) {
                String str = this.k;
                float f5 = pointF.x;
                RectF rectF2 = this.x;
                float f6 = rectF2.bottom + rectF2.top;
                Paint.FontMetrics fontMetrics = this.z;
                canvas.drawText(str, f5, ((f6 - fontMetrics.bottom) - fontMetrics.top) / 2.0f, this.I);
            }
        }
    }

    private void a(Canvas canvas) {
        this.J.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        RectF rectF = this.x;
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        if (this.f) {
            i3 = i + this.e.getWidth();
            i4 = this.e.getHeight() + i2;
            canvas.saveLayer(i, i2, i3, i4, null, 31);
        }
        this.d.setBounds(i, i2, i3, i4);
        this.d.draw(canvas);
        if (this.f) {
            this.J.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(this.e, i, i2, this.J);
            canvas.restore();
            this.J.setXfermode(null);
            if (this.k.isEmpty() || this.k.length() == 1) {
                canvas.drawCircle(this.x.centerX(), this.x.centerY(), this.x.width() / 2.0f, this.K);
                return;
            }
            RectF rectF2 = this.x;
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, this.x.height() / 2.0f, this.K);
            return;
        }
        canvas.drawRect(this.x, this.K);
    }

    protected void a(PointF pointF) {
        if (this.k != null) {
            b bVar = this.L;
            if (bVar == null || !bVar.isRunning()) {
                a(true);
                this.L = new b(a(), pointF, this);
                this.L.start();
                d(0);
            }
        }
    }

    @Override // q.rorbin.badgeview.a
    public q.rorbin.badgeview.a a(int i, float f, boolean z) {
        this.b = i;
        if (z) {
            f = c.a(getContext(), f);
        }
        this.g = f;
        invalidate();
        return this;
    }

    @Override // q.rorbin.badgeview.a
    public q.rorbin.badgeview.a a(int i) {
        this.c = i;
        invalidate();
        return this;
    }

    @Override // q.rorbin.badgeview.a
    public q.rorbin.badgeview.a a(float f, boolean z) {
        if (z) {
            f = c.a(getContext(), f);
        }
        this.i = f;
        c();
        invalidate();
        return this;
    }
}
