package com.slzhibo.library.ui.view.widget.badgeView;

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
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.p365k.Badge;
import p067e.slzhibo.library.ui.view.widget.p365k.BadgeAnimator;
import p067e.slzhibo.library.ui.view.widget.p365k.MathUtil;
import p067e.slzhibo.library.utils.SystemUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.badgeView.QBadgeView */
/* loaded from: classes2.dex */
public class QBadgeView extends View implements Badge {

    /* renamed from: A */
    public Paint.FontMetrics f8287A;

    /* renamed from: B */
    public PointF f8288B;

    /* renamed from: C */
    public PointF f8289C;

    /* renamed from: D */
    public PointF f8290D;

    /* renamed from: E */
    public PointF f8291E;

    /* renamed from: F */
    public List<PointF> f8292F;

    /* renamed from: G */
    public View f8293G;

    /* renamed from: H */
    public int f8294H;

    /* renamed from: I */
    public int f8295I;

    /* renamed from: J */
    public TextPaint f8296J;

    /* renamed from: K */
    public Paint f8297K;

    /* renamed from: L */
    public Paint f8298L;

    /* renamed from: M */
    public BadgeAnimator f8299M;

    /* renamed from: N */
    public Badge.AbstractC5813a f8300N;

    /* renamed from: O */
    public ViewGroup f8301O;

    /* renamed from: P */
    public boolean f8302P;

    /* renamed from: b */
    public int f8303b;

    /* renamed from: c */
    public int f8304c;

    /* renamed from: d */
    public int f8305d;

    /* renamed from: e */
    public Drawable f8306e;

    /* renamed from: f */
    public Bitmap f8307f;

    /* renamed from: g */
    public boolean f8308g;

    /* renamed from: h */
    public float f8309h;

    /* renamed from: i */
    public float f8310i;

    /* renamed from: j */
    public float f8311j;

    /* renamed from: k */
    public int f8312k;

    /* renamed from: l */
    public String f8313l;

    /* renamed from: m */
    public boolean f8314m;

    /* renamed from: n */
    public boolean f8315n;

    /* renamed from: o */
    public boolean f8316o;

    /* renamed from: p */
    public boolean f8317p;

    /* renamed from: q */
    public int f8318q;

    /* renamed from: r */
    public float f8319r;

    /* renamed from: s */
    public float f8320s;

    /* renamed from: t */
    public float f8321t;

    /* renamed from: u */
    public float f8322u;

    /* renamed from: v */
    public int f8323v;

    /* renamed from: w */
    public boolean f8324w;

    /* renamed from: x */
    public RectF f8325x;

    /* renamed from: y */
    public RectF f8326y;

    /* renamed from: z */
    public Path f8327z;

    /* renamed from: com.slzhibo.library.ui.view.widget.badgeView.QBadgeView$a */
    /* loaded from: classes2.dex */
    public class C2866a extends ViewGroup {
        public C2866a(QBadgeView qBadgeView, Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
            if (!(getParent() instanceof RelativeLayout)) {
                super.dispatchRestoreInstanceState(sparseArray);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            }
        }

        @Override // android.view.View
        public void onMeasure(int i, int i2) {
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
                view2.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), AntiCollisionHashMap.MAXIMUM_CAPACITY));
            }
            setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public QBadgeView(Context context) {
        this(context, null);
    }

    private float getBadgeCircleRadius() {
        float f;
        float f2;
        if (this.f8313l.isEmpty()) {
            return this.f8311j;
        }
        if (this.f8313l.length() != 1) {
            return this.f8326y.height() / 2.0f;
        }
        if (this.f8325x.height() > this.f8325x.width()) {
            f2 = this.f8325x.height() / 2.0f;
            f = this.f8311j;
        } else {
            f2 = this.f8325x.width() / 2.0f;
            f = this.f8311j;
        }
        return f2 + (f * 0.5f);
    }

    /* renamed from: a */
    public Badge m14235a(View view) {
        if (view != null) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            ViewParent parent = view.getParent();
            if (parent == null || !(parent instanceof ViewGroup)) {
                throw new IllegalStateException("targetView must have a parent");
            }
            this.f8293G = view;
            if (parent instanceof C2866a) {
                ((C2866a) parent).addView(this);
            } else {
                ViewGroup viewGroup = (ViewGroup) parent;
                int indexOfChild = viewGroup.indexOfChild(view);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                viewGroup.removeView(view);
                C2866a aVar = new C2866a(this, getContext());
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

    /* renamed from: b */
    public final void m14233b(View view) {
        if (view.getParent() != null && (view.getParent() instanceof View)) {
            m14233b((View) view.getParent());
        } else if (view instanceof ViewGroup) {
            this.f8301O = (ViewGroup) view;
        }
    }

    /* renamed from: c */
    public final void m14230c(View view) {
        this.f8301O = (ViewGroup) view.getRootView();
        if (this.f8301O == null) {
            m14233b(view);
        }
    }

    /* renamed from: d */
    public Badge m14227d(int i) {
        this.f8312k = i;
        int i2 = this.f8312k;
        if (i2 < 0) {
            this.f8313l = "有";
        } else if (i2 > 99) {
            this.f8313l = this.f8316o ? String.valueOf(i2) : "99+";
        } else if (i2 > 0 && i2 <= 99) {
            this.f8313l = String.valueOf(i2);
        } else if (this.f8312k == 0) {
            this.f8313l = null;
        }
        m14222h();
        invalidate();
        return this;
    }

    /* renamed from: e */
    public final void m14226e() {
        setLayerType(1, null);
        this.f8325x = new RectF();
        this.f8326y = new RectF();
        this.f8327z = new Path();
        this.f8288B = new PointF();
        this.f8289C = new PointF();
        this.f8290D = new PointF();
        this.f8291E = new PointF();
        this.f8292F = new ArrayList();
        this.f8296J = new TextPaint();
        this.f8296J.setAntiAlias(true);
        this.f8296J.setSubpixelText(true);
        this.f8296J.setFakeBoldText(true);
        this.f8296J.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f8297K = new Paint();
        this.f8297K.setAntiAlias(true);
        this.f8297K.setStyle(Paint.Style.FILL);
        this.f8298L = new Paint();
        this.f8298L.setAntiAlias(true);
        this.f8298L.setStyle(Paint.Style.STROKE);
        this.f8303b = -1552832;
        this.f8305d = -1;
        this.f8310i = SystemUtils.m1600a(11.0f);
        this.f8311j = SystemUtils.m1600a(5.0f);
        this.f8312k = 0;
        this.f8318q = 8388661;
        this.f8319r = SystemUtils.m1600a(1.0f);
        this.f8320s = SystemUtils.m1600a(1.0f);
        this.f8322u = SystemUtils.m1600a(90.0f);
        this.f8317p = true;
        this.f8308g = false;
        if (Build.VERSION.SDK_INT >= 21) {
            setTranslationZ(1000.0f);
        }
    }

    /* renamed from: f */
    public final void m14224f() {
        m14229c(this.f8317p);
        this.f8297K.setColor(this.f8303b);
        this.f8298L.setColor(this.f8304c);
        this.f8298L.setStrokeWidth(this.f8309h);
        this.f8296J.setColor(this.f8305d);
        this.f8296J.setTextAlign(Paint.Align.CENTER);
    }

    /* renamed from: g */
    public final void m14223g() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        PointF pointF = this.f8290D;
        PointF pointF2 = this.f8288B;
        pointF.x = pointF2.x + iArr[0];
        pointF.y = pointF2.y + iArr[1];
    }

    public Drawable getBadgeBackground() {
        return this.f8306e;
    }

    public int getBadgeBackgroundColor() {
        return this.f8303b;
    }

    public int getBadgeGravity() {
        return this.f8318q;
    }

    public int getBadgeNumber() {
        return this.f8312k;
    }

    public String getBadgeText() {
        return this.f8313l;
    }

    public int getBadgeTextColor() {
        return this.f8305d;
    }

    public PointF getDragCenter() {
        if (!this.f8314m || !this.f8315n) {
            return null;
        }
        return this.f8289C;
    }

    public View getTargetView() {
        return this.f8293G;
    }

    /* renamed from: h */
    public final void m14222h() {
        RectF rectF = this.f8325x;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        if (TextUtils.isEmpty(this.f8313l)) {
            RectF rectF2 = this.f8325x;
            rectF2.right = 0.0f;
            rectF2.bottom = 0.0f;
        } else {
            this.f8296J.setTextSize(this.f8310i);
            this.f8325x.right = this.f8296J.measureText(this.f8313l);
            this.f8287A = this.f8296J.getFontMetrics();
            RectF rectF3 = this.f8325x;
            Paint.FontMetrics fontMetrics = this.f8287A;
            rectF3.bottom = fontMetrics.descent - fontMetrics.ascent;
        }
        m14234b();
    }

    /* renamed from: i */
    public final void m14221i() {
        if (this.f8324w) {
            m14236a(this.f8289C);
            m14225e(5);
            return;
        }
        m14220j();
        m14225e(4);
    }

    /* renamed from: j */
    public void m14220j() {
        PointF pointF = this.f8289C;
        pointF.x = -1000.0f;
        pointF.y = -1000.0f;
        this.f8323v = 4;
        m14232b(false);
        getParent().requestDisallowInterceptTouchEvent(false);
        invalidate();
    }

    /* renamed from: k */
    public Badge m14219k() {
        this.f8312k = -1;
        this.f8313l = "有";
        m14222h();
        invalidate();
        return this;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f8301O == null) {
            m14230c(this.f8293G);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        BadgeAnimator bVar = this.f8299M;
        if (bVar != null && bVar.isRunning()) {
            this.f8299M.m2715a(canvas);
        } else if (this.f8313l != null) {
            m14224f();
            float badgeCircleRadius = getBadgeCircleRadius();
            float a = this.f8321t * (1.0f - (MathUtil.m2709a(this.f8290D, this.f8289C) / this.f8322u));
            if (!this.f8314m || !this.f8315n) {
                m14231c();
                m14237a(canvas, this.f8288B, badgeCircleRadius);
                return;
            }
            this.f8323v = MathUtil.m2708b(this.f8289C, this.f8290D);
            m14229c(this.f8317p);
            boolean z = a < SystemUtils.m1600a(1.5f);
            this.f8324w = z;
            if (z) {
                m14225e(3);
                m14237a(canvas, this.f8289C, badgeCircleRadius);
                return;
            }
            m14225e(2);
            m14238a(canvas, a, badgeCircleRadius);
            m14237a(canvas, this.f8289C, badgeCircleRadius);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f8294H = i;
        this.f8295I = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0014, code lost:
        if (r0 != 6) goto L_0x00a3;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0045
            if (r0 == r2) goto L_0x0031
            r3 = 2
            if (r0 == r3) goto L_0x0018
            r3 = 3
            if (r0 == r3) goto L_0x0031
            r3 = 5
            if (r0 == r3) goto L_0x0045
            r3 = 6
            if (r0 == r3) goto L_0x0031
            goto L_0x00a3
        L_0x0018:
            boolean r0 = r6.f8315n
            if (r0 == 0) goto L_0x00a3
            android.graphics.PointF r0 = r6.f8289C
            float r3 = r7.getRawX()
            r0.x = r3
            android.graphics.PointF r0 = r6.f8289C
            float r3 = r7.getRawY()
            r0.y = r3
            r6.invalidate()
            goto L_0x00a3
        L_0x0031:
            int r0 = r7.getActionIndex()
            int r0 = r7.getPointerId(r0)
            if (r0 != 0) goto L_0x00a3
            boolean r0 = r6.f8315n
            if (r0 == 0) goto L_0x00a3
            r6.f8315n = r1
            r6.m14221i()
            goto L_0x00a3
        L_0x0045:
            float r0 = r7.getX()
            float r3 = r7.getY()
            boolean r4 = r6.f8314m
            if (r4 == 0) goto L_0x00a3
            int r4 = r7.getActionIndex()
            int r4 = r7.getPointerId(r4)
            if (r4 != 0) goto L_0x00a3
            android.graphics.RectF r4 = r6.f8326y
            float r5 = r4.left
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x00a3
            float r5 = r4.right
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x00a3
            float r0 = r4.top
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x00a3
            float r0 = r4.bottom
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x00a3
            java.lang.String r0 = r6.f8313l
            if (r0 == 0) goto L_0x00a3
            r6.m14223g()
            r6.f8315n = r2
            r6.m14225e(r2)
            r0 = 1088421888(0x40e00000, float:7.0)
            float r0 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r0)
            r6.f8321t = r0
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            r6.m14232b(r2)
            android.graphics.PointF r0 = r6.f8289C
            float r3 = r7.getRawX()
            r0.x = r3
            android.graphics.PointF r0 = r6.f8289C
            float r3 = r7.getRawY()
            r0.y = r3
        L_0x00a3:
            boolean r0 = r6.f8315n
            if (r0 != 0) goto L_0x00ad
            boolean r7 = super.onTouchEvent(r7)
            if (r7 == 0) goto L_0x00ae
        L_0x00ad:
            r1 = 1
        L_0x00ae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.widget.badgeView.QBadgeView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public QBadgeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QBadgeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14226e();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m14229c(boolean r9) {
        /*
            r8 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r0)
            int r1 = (int) r1
            r2 = 1069547520(0x3fc00000, float:1.5)
            float r3 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r2)
            int r3 = (int) r3
            int r4 = r8.f8323v
            r5 = 1
            r6 = -1077936128(0xffffffffbfc00000, float:-1.5)
            if (r4 == r5) goto L_0x003f
            r5 = 2
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r4 == r5) goto L_0x0035
            r5 = 3
            if (r4 == r5) goto L_0x002b
            r5 = 4
            if (r4 == r5) goto L_0x0021
            goto L_0x0049
        L_0x0021:
            float r0 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r0)
            int r1 = (int) r0
            float r0 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r2)
            goto L_0x0048
        L_0x002b:
            float r0 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r7)
            int r1 = (int) r0
            float r0 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r2)
            goto L_0x0048
        L_0x0035:
            float r0 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r7)
            int r1 = (int) r0
            float r0 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r6)
            goto L_0x0048
        L_0x003f:
            float r0 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r0)
            int r1 = (int) r0
            float r0 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r6)
        L_0x0048:
            int r3 = (int) r0
        L_0x0049:
            android.graphics.Paint r0 = r8.f8297K
            if (r9 == 0) goto L_0x0054
            r9 = 1073741824(0x40000000, float:2.0)
            float r9 = p067e.p304t.p305a.p432i.SystemUtils.m1600a(r9)
            goto L_0x0055
        L_0x0054:
            r9 = 0
        L_0x0055:
            float r1 = (float) r1
            float r2 = (float) r3
            r3 = 855638016(0x33000000, float:2.9802322E-8)
            r0.setShadowLayer(r9, r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.widget.badgeView.QBadgeView.m14229c(boolean):void");
    }

    /* renamed from: b */
    public void m14232b(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (z) {
            this.f8301O.addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else {
            m14235a(this.f8293G);
        }
    }

    /* renamed from: b */
    public final void m14234b() {
        if (this.f8313l != null && this.f8308g) {
            Bitmap bitmap = this.f8307f;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f8307f.recycle();
            }
            float badgeCircleRadius = getBadgeCircleRadius();
            if (this.f8313l.isEmpty() || this.f8313l.length() == 1) {
                int i = ((int) badgeCircleRadius) * 2;
                this.f8307f = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(this.f8307f);
                canvas.drawCircle(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f, canvas.getWidth() / 2.0f, this.f8297K);
                return;
            }
            this.f8307f = Bitmap.createBitmap((int) (this.f8325x.width() + (this.f8311j * 2.0f)), (int) (this.f8325x.height() + this.f8311j), Bitmap.Config.ARGB_4444);
            Canvas canvas2 = new Canvas(this.f8307f);
            if (Build.VERSION.SDK_INT >= 21) {
                canvas2.drawRoundRect(0.0f, 0.0f, canvas2.getWidth(), canvas2.getHeight(), canvas2.getHeight() / 2.0f, canvas2.getHeight() / 2.0f, this.f8297K);
            } else {
                canvas2.drawRoundRect(new RectF(0.0f, 0.0f, canvas2.getWidth(), canvas2.getHeight()), canvas2.getHeight() / 2.0f, canvas2.getHeight() / 2.0f, this.f8297K);
            }
        }
    }

    /* renamed from: d */
    public Badge m14228d() {
        this.f8312k = 0;
        this.f8313l = null;
        m14222h();
        invalidate();
        return this;
    }

    /* renamed from: c */
    public final void m14231c() {
        float height = this.f8325x.height() > this.f8325x.width() ? this.f8325x.height() : this.f8325x.width();
        switch (this.f8318q) {
            case 17:
                PointF pointF = this.f8288B;
                pointF.x = this.f8294H / 2.0f;
                pointF.y = this.f8295I / 2.0f;
                break;
            case 49:
                PointF pointF2 = this.f8288B;
                pointF2.x = this.f8294H / 2.0f;
                pointF2.y = this.f8320s + this.f8311j + (this.f8325x.height() / 2.0f);
                break;
            case 81:
                PointF pointF3 = this.f8288B;
                pointF3.x = this.f8294H / 2.0f;
                pointF3.y = this.f8295I - ((this.f8320s + this.f8311j) + (this.f8325x.height() / 2.0f));
                break;
            case 8388627:
                PointF pointF4 = this.f8288B;
                pointF4.x = this.f8319r + this.f8311j + (height / 2.0f);
                pointF4.y = this.f8295I / 2.0f;
                break;
            case 8388629:
                PointF pointF5 = this.f8288B;
                pointF5.x = this.f8294H - ((this.f8319r + this.f8311j) + (height / 2.0f));
                pointF5.y = this.f8295I / 2.0f;
                break;
            case 8388659:
                PointF pointF6 = this.f8288B;
                float f = this.f8319r;
                float f2 = this.f8311j;
                pointF6.x = f + f2 + (height / 2.0f);
                pointF6.y = this.f8320s + f2 + (this.f8325x.height() / 2.0f);
                break;
            case 8388661:
                if (!this.f8302P) {
                    PointF pointF7 = this.f8288B;
                    float f3 = this.f8319r;
                    float f4 = this.f8311j;
                    pointF7.x = this.f8294H - ((f3 + f4) + (height / 2.0f));
                    pointF7.y = this.f8320s + f4 + (this.f8325x.height() / 2.0f);
                    break;
                } else {
                    PointF pointF8 = this.f8288B;
                    pointF8.x = this.f8294H - (height / 2.0f);
                    pointF8.y = this.f8325x.height() / 2.0f;
                    break;
                }
            case 8388691:
                PointF pointF9 = this.f8288B;
                float f5 = this.f8319r;
                float f6 = this.f8311j;
                pointF9.x = f5 + f6 + (height / 2.0f);
                pointF9.y = this.f8295I - ((this.f8320s + f6) + (this.f8325x.height() / 2.0f));
                break;
            case 8388693:
                PointF pointF10 = this.f8288B;
                float f7 = this.f8319r;
                float f8 = this.f8311j;
                pointF10.x = this.f8294H - ((f7 + f8) + (height / 2.0f));
                pointF10.y = this.f8295I - ((this.f8320s + f8) + (this.f8325x.height() / 2.0f));
                break;
        }
        m14223g();
    }

    /* renamed from: a */
    public Bitmap m14240a() {
        Bitmap createBitmap = Bitmap.createBitmap((int) (this.f8326y.width() + SystemUtils.m1600a(2.0f)), (int) (this.f8326y.height() + SystemUtils.m1600a(2.0f)), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        m14237a(canvas, new PointF(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f), getBadgeCircleRadius());
        return createBitmap;
    }

    /* renamed from: a */
    public final void m14238a(Canvas canvas, float f, float f2) {
        float f3;
        float f4;
        float f5;
        PointF pointF = this.f8289C;
        float f6 = pointF.y;
        PointF pointF2 = this.f8290D;
        float f7 = f6 - pointF2.y;
        float f8 = pointF.x - pointF2.x;
        this.f8292F.clear();
        if (f8 != 0.0f) {
            double d = f7 / f8;
            Double.isNaN(d);
            double d2 = (-1.0d) / d;
            MathUtil.m2710a(this.f8289C, f2, Double.valueOf(d2), this.f8292F);
            MathUtil.m2710a(this.f8290D, f, Double.valueOf(d2), this.f8292F);
        } else {
            MathUtil.m2710a(this.f8289C, f2, Double.valueOf(0.0d), this.f8292F);
            MathUtil.m2710a(this.f8290D, f, Double.valueOf(0.0d), this.f8292F);
        }
        this.f8327z.reset();
        Path path = this.f8327z;
        PointF pointF3 = this.f8290D;
        float f9 = pointF3.x;
        float f10 = pointF3.y;
        int i = this.f8323v;
        path.addCircle(f9, f10, f, (i == 1 || i == 2) ? Path.Direction.CCW : Path.Direction.CW);
        PointF pointF4 = this.f8291E;
        PointF pointF5 = this.f8290D;
        float f11 = pointF5.x;
        PointF pointF6 = this.f8289C;
        pointF4.x = (f11 + pointF6.x) / 2.0f;
        pointF4.y = (pointF5.y + pointF6.y) / 2.0f;
        this.f8327z.moveTo(this.f8292F.get(2).x, this.f8292F.get(2).y);
        Path path2 = this.f8327z;
        PointF pointF7 = this.f8291E;
        path2.quadTo(pointF7.x, pointF7.y, this.f8292F.get(0).x, this.f8292F.get(0).y);
        this.f8327z.lineTo(this.f8292F.get(1).x, this.f8292F.get(1).y);
        Path path3 = this.f8327z;
        PointF pointF8 = this.f8291E;
        path3.quadTo(pointF8.x, pointF8.y, this.f8292F.get(3).x, this.f8292F.get(3).y);
        this.f8327z.lineTo(this.f8292F.get(2).x, this.f8292F.get(2).y);
        this.f8327z.close();
        canvas.drawPath(this.f8327z, this.f8297K);
        if (this.f8304c != 0 && this.f8309h > 0.0f) {
            this.f8327z.reset();
            this.f8327z.moveTo(this.f8292F.get(2).x, this.f8292F.get(2).y);
            Path path4 = this.f8327z;
            PointF pointF9 = this.f8291E;
            path4.quadTo(pointF9.x, pointF9.y, this.f8292F.get(0).x, this.f8292F.get(0).y);
            this.f8327z.moveTo(this.f8292F.get(1).x, this.f8292F.get(1).y);
            Path path5 = this.f8327z;
            PointF pointF10 = this.f8291E;
            path5.quadTo(pointF10.x, pointF10.y, this.f8292F.get(3).x, this.f8292F.get(3).y);
            int i2 = this.f8323v;
            if (i2 == 1 || i2 == 2) {
                float f12 = this.f8292F.get(2).x;
                PointF pointF11 = this.f8290D;
                f3 = f12 - pointF11.x;
                f5 = pointF11.y;
                f4 = this.f8292F.get(2).y;
            } else {
                float f13 = this.f8292F.get(3).x;
                PointF pointF12 = this.f8290D;
                f3 = f13 - pointF12.x;
                f5 = pointF12.y;
                f4 = this.f8292F.get(3).y;
            }
            double atan = Math.atan((f5 - f4) / f3);
            int i3 = this.f8323v;
            float a = 360.0f - ((float) MathUtil.m2712a(MathUtil.m2711a(atan, i3 + (-1) == 0 ? 4 : i3 - 1)));
            if (Build.VERSION.SDK_INT >= 21) {
                Path path6 = this.f8327z;
                PointF pointF13 = this.f8290D;
                float f14 = pointF13.x;
                float f15 = pointF13.y;
                path6.addArc(f14 - f, f15 - f, f14 + f, f15 + f, a, 180.0f);
            } else {
                Path path7 = this.f8327z;
                PointF pointF14 = this.f8290D;
                float f16 = pointF14.x;
                float f17 = pointF14.y;
                path7.addArc(new RectF(f16 - f, f17 - f, f16 + f, f17 + f), a, 180.0f);
            }
            canvas.drawPath(this.f8327z, this.f8298L);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p365k.Badge
    /* renamed from: b */
    public Badge mo2720b(float f, boolean z) {
        if (z) {
            f = SystemUtils.m1600a(f);
        }
        this.f8310i = f;
        m14222h();
        invalidate();
        return this;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p365k.Badge
    /* renamed from: b */
    public Badge mo2719b(int i) {
        if (i == 8388659 || i == 8388661 || i == 8388691 || i == 8388693 || i == 17 || i == 49 || i == 81 || i == 8388627 || i == 8388629) {
            this.f8318q = i;
            invalidate();
            return this;
        }
        throw new IllegalStateException("only support Gravity.START | Gravity.TOP , Gravity.END | Gravity.TOP , Gravity.START | Gravity.BOTTOM , Gravity.END | Gravity.BOTTOM , Gravity.CENTER , Gravity.CENTER | Gravity.TOP , Gravity.CENTER | Gravity.BOTTOM ,Gravity.CENTER | Gravity.START , Gravity.CENTER | Gravity.END");
    }

    /* renamed from: e */
    public final void m14225e(int i) {
        Badge.AbstractC5813a aVar = this.f8300N;
        if (aVar != null) {
            aVar.m2717a(i, this, this.f8293G);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p365k.Badge
    /* renamed from: c */
    public Badge mo2718c(int i) {
        this.f8303b = i;
        if (this.f8303b == 0) {
            this.f8296J.setXfermode(null);
        } else {
            this.f8296J.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        invalidate();
        return this;
    }

    /* renamed from: a */
    public final void m14237a(Canvas canvas, PointF pointF, float f) {
        if (pointF.x != -1000.0f || pointF.y != -1000.0f) {
            if (this.f8302P) {
                f /= 2.0f;
            }
            if (this.f8313l.isEmpty() || this.f8313l.length() == 1) {
                RectF rectF = this.f8326y;
                float f2 = pointF.x;
                float f3 = (int) f;
                rectF.left = f2 - f3;
                float f4 = pointF.y;
                rectF.top = f4 - f3;
                rectF.right = f2 + f3;
                rectF.bottom = f3 + f4;
                if (this.f8306e != null) {
                    m14239a(canvas);
                } else {
                    canvas.drawCircle(f2, f4, f, this.f8297K);
                    if (this.f8304c != 0 && this.f8309h > 0.0f) {
                        canvas.drawCircle(pointF.x, pointF.y, f, this.f8298L);
                    }
                }
            } else {
                this.f8326y.left = pointF.x - ((this.f8325x.width() / 2.0f) + this.f8311j);
                this.f8326y.top = pointF.y - ((this.f8325x.height() / 2.0f) + (this.f8311j * 0.5f));
                this.f8326y.right = pointF.x + (this.f8325x.width() / 2.0f) + this.f8311j;
                this.f8326y.bottom = pointF.y + (this.f8325x.height() / 2.0f) + (this.f8311j * 0.5f);
                float height = this.f8326y.height() / 2.0f;
                if (this.f8306e != null) {
                    m14239a(canvas);
                } else {
                    canvas.drawRoundRect(this.f8326y, height, height, this.f8297K);
                    if (this.f8304c != 0 && this.f8309h > 0.0f) {
                        canvas.drawRoundRect(this.f8326y, height, height, this.f8298L);
                    }
                }
            }
            if (!this.f8313l.isEmpty() && this.f8312k > 0) {
                String str = this.f8313l;
                float f5 = pointF.x;
                RectF rectF2 = this.f8326y;
                float f6 = rectF2.bottom + rectF2.top;
                Paint.FontMetrics fontMetrics = this.f8287A;
                canvas.drawText(str, f5, ((f6 - fontMetrics.bottom) - fontMetrics.top) / 2.0f, this.f8296J);
            }
        }
    }

    /* renamed from: a */
    public final void m14239a(Canvas canvas) {
        this.f8297K.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        RectF rectF = this.f8326y;
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int i3 = (int) rectF.right;
        int i4 = (int) rectF.bottom;
        if (this.f8308g) {
            i3 = i + this.f8307f.getWidth();
            i4 = this.f8307f.getHeight() + i2;
            canvas.saveLayer(i, i2, i3, i4, null, 31);
        }
        this.f8306e.setBounds(i, i2, i3, i4);
        this.f8306e.draw(canvas);
        if (this.f8308g) {
            this.f8297K.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(this.f8307f, i, i2, this.f8297K);
            canvas.restore();
            this.f8297K.setXfermode(null);
            if (this.f8313l.isEmpty() || this.f8313l.length() == 1) {
                canvas.drawCircle(this.f8326y.centerX(), this.f8326y.centerY(), this.f8326y.width() / 2.0f, this.f8298L);
                return;
            }
            RectF rectF2 = this.f8326y;
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, this.f8326y.height() / 2.0f, this.f8298L);
            return;
        }
        canvas.drawRect(this.f8326y, this.f8298L);
    }

    /* renamed from: a */
    public void m14236a(PointF pointF) {
        if (this.f8313l != null) {
            BadgeAnimator bVar = this.f8299M;
            if (bVar == null || !bVar.isRunning()) {
                m14232b(true);
                this.f8299M = new BadgeAnimator(m14240a(), pointF, this);
                this.f8299M.start();
                m14227d(0);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p365k.Badge
    /* renamed from: a */
    public Badge mo2722a(int i, float f, boolean z) {
        this.f8304c = i;
        if (z) {
            f = SystemUtils.m1600a(f);
        }
        this.f8309h = f;
        invalidate();
        return this;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p365k.Badge
    /* renamed from: a */
    public Badge mo2723a(int i) {
        this.f8305d = i;
        invalidate();
        return this;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p365k.Badge
    /* renamed from: a */
    public Badge mo2724a(float f, boolean z) {
        if (z) {
            f = SystemUtils.m1600a(f);
        }
        this.f8311j = f;
        m14234b();
        invalidate();
        return this;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p365k.Badge
    /* renamed from: a */
    public Badge mo2721a(boolean z) {
        this.f8302P = z;
        return this;
    }
}
