package com.github.anzewei.parallaxbacklayout.widget;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.annotation.IntDef;
import androidx.core.view.ViewCompat;
import com.github.anzewei.parallaxbacklayout.C2407d;
import com.github.anzewei.parallaxbacklayout.p176a.CoverTransform;
import com.github.anzewei.parallaxbacklayout.p176a.ITransform;
import com.github.anzewei.parallaxbacklayout.p176a.ParallaxTransform;
import com.github.anzewei.parallaxbacklayout.p176a.SlideTransform;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class ParallaxBackLayout extends FrameLayout {

    /* renamed from: a */
    public static final int f15003a = 1;

    /* renamed from: b */
    public static final int f15004b = 0;

    /* renamed from: c */
    public static final int f15005c = 2;

    /* renamed from: d */
    public static final int f15006d = -1;

    /* renamed from: e */
    public static final int f15007e = 0;

    /* renamed from: f */
    public static final int f15008f = 1;

    /* renamed from: g */
    static final /* synthetic */ boolean f15009g = !ParallaxBackLayout.class.desiredAssertionStatus();

    /* renamed from: h */
    private static final int f15010h = -1728053248;

    /* renamed from: i */
    private static final int f15011i = 255;

    /* renamed from: j */
    private static final float f15012j = 0.5f;

    /* renamed from: k */
    private static final int f15013k = 0;

    /* renamed from: l */
    private static final int f15014l = 1;

    /* renamed from: A */
    private boolean f15015A;

    /* renamed from: B */
    private int f15016B;

    /* renamed from: n */
    private Activity f15019n;

    /* renamed from: q */
    private View f15022q;

    /* renamed from: s */
    private AbstractC2413b f15024s;

    /* renamed from: t */
    private ITransform f15025t;

    /* renamed from: u */
    private int f15026u;

    /* renamed from: w */
    private int f15028w;

    /* renamed from: y */
    private AbstractC2412a f15030y;

    /* renamed from: z */
    private Drawable f15031z;

    /* renamed from: m */
    private float f15018m = 0.5f;

    /* renamed from: o */
    private Rect f15020o = new Rect();

    /* renamed from: p */
    private boolean f15021p = true;

    /* renamed from: v */
    private int f15027v = 1;

    /* renamed from: x */
    private int f15029x = 1;

    /* renamed from: C */
    private int f15017C = -1;

    /* renamed from: r */
    private C2407d f15023r = C2407d.m26480a(this, new C2414c());

    @IntDef({1, 2, 4, 8})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Edge {
    }

    @IntDef({1, 0})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface EdgeMode {
    }

    @IntDef({0, 1, 2, -1})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface LayoutType {
    }

    /* renamed from: com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC2412a {
        /* renamed from: a */
        void mo26425a(Canvas canvas);

        /* renamed from: a */
        boolean mo26426a();
    }

    /* renamed from: com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC2413b {
        /* renamed from: a */
        void mo12132a(float f);

        /* renamed from: a */
        void mo12131a(int i);
    }

    public ParallaxBackLayout(Context context) {
        super(context);
        setEdgeFlag(1);
    }

    @Override // android.view.View
    @TargetApi(20)
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        if (this.f15022q.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f15022q.getLayoutParams();
            this.f15020o.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + systemWindowInsetTop, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        m26443a();
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f15021p || !this.f15030y.mo26426a()) {
            return false;
        }
        try {
            return this.f15023r.m26488a(motionEvent);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f15021p || !this.f15030y.mo26426a()) {
            return false;
        }
        this.f15023r.m26471b(motionEvent);
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f15015A = true;
        if (this.f15022q != null) {
            int i5 = this.f15026u;
            int i6 = this.f15028w;
            Log.d("View", "left = " + i + " top = " + i2);
            ViewGroup.LayoutParams layoutParams = this.f15022q.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i5 += marginLayoutParams.leftMargin;
                i6 += marginLayoutParams.topMargin;
            }
            View view = this.f15022q;
            view.layout(i5, i6, view.getMeasuredWidth() + i5, this.f15022q.getMeasuredHeight() + i6);
        }
        this.f15015A = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f15015A) {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f15023r.m26479a(true)) {
            ViewCompat.m38979h(this);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Log.d("View", "drawChild");
        boolean z = view == this.f15022q;
        if (this.f15021p) {
            m26439a(canvas, view);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f15021p && z && this.f15023r.m26469c() != 0) {
            m26436b(canvas, view);
        }
        return drawChild;
    }

    private void setContentView(View view) {
        this.f15022q = view;
    }

    /* renamed from: a */
    private void m26443a() {
        Rect rect = this.f15020o;
        if (rect != null) {
            if (this.f15027v == 0) {
                this.f15023r.m26475b(Math.max(getWidth(), getHeight()));
                return;
            }
            int i = this.f15017C;
            if (i == 4) {
                this.f15023r.m26475b(rect.top + this.f15023r.m26500a());
            } else if (i == 8) {
                this.f15023r.m26475b(rect.bottom + this.f15023r.m26500a());
            } else if (i == 1) {
                C2407d dVar = this.f15023r;
                dVar.m26475b(dVar.m26500a() + this.f15020o.left);
            } else {
                C2407d dVar2 = this.f15023r;
                dVar2.m26475b(dVar2.m26500a() + this.f15020o.right);
            }
        }
    }

    /* renamed from: a */
    private void m26439a(Canvas canvas, View view) {
        if (this.f15026u != 0 || this.f15028w != 0) {
            int save = canvas.save();
            this.f15025t.mo26516a(canvas, this, view);
            this.f15030y.mo26425a(canvas);
            canvas.restoreToCount(save);
        }
    }

    /* renamed from: b */
    private void m26436b(Canvas canvas, View view) {
        if (this.f15026u != 0 || this.f15028w != 0) {
            int i = this.f15017C;
            if (i == 1) {
                this.f15031z.setBounds(view.getLeft() - this.f15031z.getIntrinsicWidth(), view.getTop(), view.getLeft(), view.getBottom());
            } else if (i == 2) {
                this.f15031z.setBounds(view.getRight(), view.getTop(), view.getRight() + this.f15031z.getIntrinsicWidth(), view.getBottom());
            } else if (i == 8) {
                this.f15031z.setBounds(view.getLeft(), view.getBottom(), view.getRight(), view.getBottom() + this.f15031z.getIntrinsicHeight());
            } else if (i == 4) {
                this.f15031z.setBounds(view.getLeft(), (view.getTop() - this.f15031z.getIntrinsicHeight()) + getSystemTop(), view.getRight(), view.getTop() + getSystemTop());
            }
            this.f15031z.draw(canvas);
        }
    }

    public void setEnableGesture(boolean z) {
        this.f15021p = z;
    }

    public void setSlideCallback(AbstractC2413b bVar) {
        this.f15024s = bVar;
    }

    public void setScrollThresHold(float f) {
        if (f >= 1.0f || f <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.f15018m = f;
    }

    /* renamed from: a */
    public void m26440a(Activity activity) {
        this.f15019n = activity;
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
        viewGroup.removeView(viewGroup2);
        addView(viewGroup2, -1, -1);
        setContentView(viewGroup2);
        viewGroup.addView(this);
    }

    public void setEdgeMode(int i) {
        this.f15027v = i;
        m26443a();
    }

    /* renamed from: a */
    public boolean m26442a(int i) {
        int i2;
        if (!this.f15021p || !this.f15030y.mo26426a()) {
            return false;
        }
        int width = getWidth();
        this.f15016B = this.f15017C;
        int i3 = this.f15016B;
        if (i3 == 4) {
            i2 = getHeight();
            width = 0;
        } else if (i3 != 8) {
            switch (i3) {
                case 1:
                    i2 = 0;
                    break;
                case 2:
                    width = -getWidth();
                    i2 = 0;
                    break;
                default:
                    width = 0;
                    i2 = 0;
                    break;
            }
        } else {
            i2 = -getHeight();
            width = 0;
        }
        if (!this.f15023r.m26484a(this.f15022q, width, i2, i)) {
            return false;
        }
        ViewCompat.m38979h(this);
        postInvalidate();
        return true;
    }

    public void setShadowDrawable(Drawable drawable) {
        this.f15031z = drawable;
    }

    public void setBackgroundView(AbstractC2412a aVar) {
        this.f15030y = aVar;
    }

    public int getEdgeFlag() {
        return this.f15017C;
    }

    @TargetApi(16)
    public void setEdgeFlag(int i) {
        if (this.f15017C != i) {
            this.f15017C = i;
            this.f15023r.m26494a(i);
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
            if (i == 1) {
                orientation = GradientDrawable.Orientation.RIGHT_LEFT;
            } else if (i == 4) {
                orientation = GradientDrawable.Orientation.BOTTOM_TOP;
            } else if (i == 2) {
                orientation = GradientDrawable.Orientation.LEFT_RIGHT;
            } else if (i == 8) {
                orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (Build.VERSION.SDK_INT < 16) {
                this.f15031z = null;
            }
            Drawable drawable = this.f15031z;
            if (drawable == null) {
                ShadowDrawable aVar = new ShadowDrawable(orientation, new int[]{1711276032, 285212672, 0});
                aVar.setGradientRadius(90.0f);
                aVar.setSize(50, 50);
                this.f15031z = aVar;
            } else if (drawable instanceof ShadowDrawable) {
                ((ShadowDrawable) drawable).setOrientation(orientation);
            }
            m26443a();
        }
    }

    public int getSystemTop() {
        return this.f15020o.top;
    }

    public int getSystemLeft() {
        return this.f15020o.left;
    }

    public int getLayoutType() {
        return this.f15029x;
    }

    /* renamed from: a */
    public void m26441a(int i, ITransform bVar) {
        this.f15029x = i;
        switch (i) {
            case -1:
                if (f15009g || bVar != null) {
                    this.f15025t = bVar;
                    return;
                }
                throw new AssertionError();
            case 0:
                this.f15025t = new CoverTransform();
                return;
            case 1:
                this.f15025t = new ParallaxTransform();
                return;
            case 2:
                this.f15025t = new SlideTransform();
                return;
            default:
                return;
        }
    }

    /* renamed from: com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout$c */
    /* loaded from: classes.dex */
    private class C2414c extends C2407d.AbstractC2410a {

        /* renamed from: b */
        private float f15033b;

        private C2414c() {
        }

        @Override // com.github.anzewei.parallaxbacklayout.C2407d.AbstractC2410a
        /* renamed from: b */
        public boolean mo26418b(View view, int i) {
            boolean c = ParallaxBackLayout.this.f15023r.m26466c(ParallaxBackLayout.this.f15017C, i);
            if (c) {
                ParallaxBackLayout parallaxBackLayout = ParallaxBackLayout.this;
                parallaxBackLayout.f15016B = parallaxBackLayout.f15017C;
            }
            boolean z = false;
            if (ParallaxBackLayout.this.f15017C == 1 || ParallaxBackLayout.this.f15017C == 2) {
                z = !ParallaxBackLayout.this.f15023r.m26474b(2, i);
            } else if (ParallaxBackLayout.this.f15017C == 8 || ParallaxBackLayout.this.f15017C == 4) {
                z = !ParallaxBackLayout.this.f15023r.m26474b(1, i);
            }
            return c & z;
        }

        @Override // com.github.anzewei.parallaxbacklayout.C2407d.AbstractC2410a
        /* renamed from: a */
        public int mo26423a(View view) {
            return ParallaxBackLayout.this.f15017C & 3;
        }

        @Override // com.github.anzewei.parallaxbacklayout.C2407d.AbstractC2410a
        /* renamed from: b */
        public int mo26419b(View view) {
            return ParallaxBackLayout.this.f15017C & 12;
        }

        @Override // com.github.anzewei.parallaxbacklayout.C2407d.AbstractC2410a
        /* renamed from: a */
        public void mo26420a(View view, int i, int i2, int i3, int i4) {
            super.mo26420a(view, i, i2, i3, i4);
            if ((ParallaxBackLayout.this.f15016B & 1) != 0) {
                this.f15033b = Math.abs((i - ParallaxBackLayout.this.f15020o.left) / ParallaxBackLayout.this.f15022q.getWidth());
            }
            if ((ParallaxBackLayout.this.f15016B & 2) != 0) {
                this.f15033b = Math.abs((i - ParallaxBackLayout.this.f15020o.left) / ParallaxBackLayout.this.f15022q.getWidth());
            }
            if ((ParallaxBackLayout.this.f15016B & 8) != 0) {
                this.f15033b = Math.abs((i2 - ParallaxBackLayout.this.getSystemTop()) / ParallaxBackLayout.this.f15022q.getHeight());
            }
            if ((ParallaxBackLayout.this.f15016B & 4) != 0) {
                this.f15033b = Math.abs(i2 / ParallaxBackLayout.this.f15022q.getHeight());
            }
            ParallaxBackLayout.this.f15026u = i;
            ParallaxBackLayout.this.f15028w = i2;
            ParallaxBackLayout.this.invalidate();
            if (ParallaxBackLayout.this.f15024s != null) {
                ParallaxBackLayout.this.f15024s.mo12132a(this.f15033b);
            }
            if (this.f15033b >= 0.999f && !ParallaxBackLayout.this.f15019n.isFinishing()) {
                ParallaxBackLayout.this.f15019n.finish();
                ParallaxBackLayout.this.f15019n.overridePendingTransition(0, 0);
            }
        }

        @Override // com.github.anzewei.parallaxbacklayout.C2407d.AbstractC2410a
        /* renamed from: a */
        public void mo26422a(View view, float f, float f2) {
            int i;
            int width = view.getWidth();
            int height = view.getHeight();
            int i2 = ParallaxBackLayout.this.f15020o.left;
            if ((ParallaxBackLayout.this.f15016B & 1) != 0) {
                i2 = (f < 0.0f || this.f15033b <= ParallaxBackLayout.this.f15018m) ? ParallaxBackLayout.this.f15020o.left : ParallaxBackLayout.this.f15020o.left + width;
            }
            if ((ParallaxBackLayout.this.f15016B & 2) != 0) {
                i2 = (f > 0.0f || this.f15033b <= ParallaxBackLayout.this.f15018m) ? ParallaxBackLayout.this.f15020o.left : (-width) + ParallaxBackLayout.this.f15020o.left;
            }
            if ((ParallaxBackLayout.this.f15016B & 4) != 0) {
                i = (f2 < 0.0f || this.f15033b <= ParallaxBackLayout.this.f15018m) ? 0 : height;
            } else {
                i = 0;
            }
            if ((ParallaxBackLayout.this.f15016B & 8) != 0) {
                i = (f2 > 0.0f || this.f15033b <= ParallaxBackLayout.this.f15018m) ? 0 : (-height) + ParallaxBackLayout.this.getSystemTop();
            }
            ParallaxBackLayout.this.f15023r.m26493a(i2, i);
            ParallaxBackLayout.this.invalidate();
        }

        @Override // com.github.anzewei.parallaxbacklayout.C2407d.AbstractC2410a
        /* renamed from: a */
        public void mo26424a(int i) {
            super.mo26424a(i);
            if (ParallaxBackLayout.this.f15024s != null) {
                ParallaxBackLayout.this.f15024s.mo12131a(i);
            }
        }

        @Override // com.github.anzewei.parallaxbacklayout.C2407d.AbstractC2410a
        /* renamed from: a */
        public int mo26421a(View view, int i, int i2) {
            int i3 = ParallaxBackLayout.this.f15020o.left;
            if ((ParallaxBackLayout.this.f15016B & 1) != 0) {
                return Math.min(view.getWidth(), Math.max(i, 0));
            }
            return (ParallaxBackLayout.this.f15016B & 2) != 0 ? Math.min(ParallaxBackLayout.this.f15020o.left, Math.max(i, -view.getWidth())) : i3;
        }

        @Override // com.github.anzewei.parallaxbacklayout.C2407d.AbstractC2410a
        /* renamed from: b */
        public int mo26417b(View view, int i, int i2) {
            int top2 = ParallaxBackLayout.this.f15022q.getTop();
            if ((ParallaxBackLayout.this.f15016B & 8) != 0) {
                return Math.min(0, Math.max(i, -view.getHeight()));
            }
            return (ParallaxBackLayout.this.f15016B & 4) != 0 ? Math.min(view.getHeight(), Math.max(i, 0)) : top2;
        }
    }
}
