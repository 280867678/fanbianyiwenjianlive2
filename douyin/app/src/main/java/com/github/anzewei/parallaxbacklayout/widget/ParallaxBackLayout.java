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
import com.github.anzewei.parallaxbacklayout.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class ParallaxBackLayout extends FrameLayout {
    private static final int F0 = -1728053248;
    private static final int G0 = 255;
    private static final float H0 = 0.5f;
    private static final int I0 = 0;
    private static final int J0 = 1;
    public static final int K0 = 1;
    public static final int L0 = 0;
    public static final int M0 = 2;
    public static final int N0 = -1;
    public static final int O0 = 0;
    public static final int P0 = 1;
    static final /* synthetic */ boolean Q0 = false;
    private b A0;
    private Drawable B0;
    private boolean C0;
    private int D0;
    private Activity p0;
    private View s0;
    private c u0;
    private com.github.anzewei.parallaxbacklayout.e.b v0;
    private int w0;
    private int y0;
    private float o0 = 0.5f;
    private Rect q0 = new Rect();
    private boolean r0 = true;
    private int x0 = 1;
    private int z0 = 1;
    private int E0 = -1;
    private com.github.anzewei.parallaxbacklayout.d t0 = com.github.anzewei.parallaxbacklayout.d.a(this, new d());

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

    /* loaded from: classes.dex */
    public interface b {
        boolean a();

        void draw(Canvas canvas);
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(float f);

        void a(int i);
    }

    /* loaded from: classes.dex */
    private class d extends d.c {

        /* renamed from: a  reason: collision with root package name */
        private float f4419a;

        private d() {
        }

        @Override // com.github.anzewei.parallaxbacklayout.d.c
        public int a(View view) {
            return ParallaxBackLayout.this.E0 & 3;
        }

        @Override // com.github.anzewei.parallaxbacklayout.d.c
        public boolean b(View view, int i) {
            boolean z;
            boolean d2 = ParallaxBackLayout.this.t0.d(ParallaxBackLayout.this.E0, i);
            if (d2) {
                ParallaxBackLayout parallaxBackLayout = ParallaxBackLayout.this;
                parallaxBackLayout.D0 = parallaxBackLayout.E0;
            }
            boolean z2 = false;
            if (ParallaxBackLayout.this.E0 == 1 || ParallaxBackLayout.this.E0 == 2) {
                z = ParallaxBackLayout.this.t0.a(2, i);
            } else {
                if (ParallaxBackLayout.this.E0 == 8 || ParallaxBackLayout.this.E0 == 4) {
                    z = ParallaxBackLayout.this.t0.a(1, i);
                }
                return d2 & z2;
            }
            z2 = !z;
            return d2 & z2;
        }

        @Override // com.github.anzewei.parallaxbacklayout.d.c
        public void c(int i) {
            super.c(i);
            if (ParallaxBackLayout.this.u0 != null) {
                ParallaxBackLayout.this.u0.a(i);
            }
        }

        @Override // com.github.anzewei.parallaxbacklayout.d.c
        public void a(View view, int i, int i2, int i3, int i4) {
            super.a(view, i, i2, i3, i4);
            if ((ParallaxBackLayout.this.D0 & 1) != 0) {
                this.f4419a = Math.abs((i - ParallaxBackLayout.this.q0.left) / ParallaxBackLayout.this.s0.getWidth());
            }
            if ((ParallaxBackLayout.this.D0 & 2) != 0) {
                this.f4419a = Math.abs((i - ParallaxBackLayout.this.q0.left) / ParallaxBackLayout.this.s0.getWidth());
            }
            if ((ParallaxBackLayout.this.D0 & 8) != 0) {
                this.f4419a = Math.abs((i2 - ParallaxBackLayout.this.getSystemTop()) / ParallaxBackLayout.this.s0.getHeight());
            }
            if ((ParallaxBackLayout.this.D0 & 4) != 0) {
                this.f4419a = Math.abs(i2 / ParallaxBackLayout.this.s0.getHeight());
            }
            ParallaxBackLayout.this.w0 = i;
            ParallaxBackLayout.this.y0 = i2;
            ParallaxBackLayout.this.invalidate();
            if (ParallaxBackLayout.this.u0 != null) {
                ParallaxBackLayout.this.u0.a(this.f4419a);
            }
            if (this.f4419a >= 0.999f && !ParallaxBackLayout.this.p0.isFinishing()) {
                ParallaxBackLayout.this.p0.finish();
                ParallaxBackLayout.this.p0.overridePendingTransition(0, 0);
            }
        }

        @Override // com.github.anzewei.parallaxbacklayout.d.c
        public int b(View view) {
            return ParallaxBackLayout.this.E0 & 12;
        }

        @Override // com.github.anzewei.parallaxbacklayout.d.c
        public int b(View view, int i, int i2) {
            int top2 = ParallaxBackLayout.this.s0.getTop();
            if ((ParallaxBackLayout.this.D0 & 8) != 0) {
                return Math.min(0, Math.max(i, -view.getHeight()));
            }
            return (ParallaxBackLayout.this.D0 & 4) != 0 ? Math.min(view.getHeight(), Math.max(i, 0)) : top2;
        }

        @Override // com.github.anzewei.parallaxbacklayout.d.c
        public void a(View view, float f, float f2) {
            int width = view.getWidth();
            int height = view.getHeight();
            int i = ParallaxBackLayout.this.q0.left;
            if ((ParallaxBackLayout.this.D0 & 1) != 0) {
                i = (f < 0.0f || this.f4419a <= ParallaxBackLayout.this.o0) ? ParallaxBackLayout.this.q0.left : ParallaxBackLayout.this.q0.left + width;
            }
            if ((ParallaxBackLayout.this.D0 & 2) != 0) {
                i = (f > 0.0f || this.f4419a <= ParallaxBackLayout.this.o0) ? ParallaxBackLayout.this.q0.left : (-width) + ParallaxBackLayout.this.q0.left;
            }
            int i2 = ((ParallaxBackLayout.this.D0 & 4) == 0 || f2 < 0.0f || this.f4419a <= ParallaxBackLayout.this.o0) ? 0 : height;
            if ((ParallaxBackLayout.this.D0 & 8) != 0) {
                i2 = (f2 > 0.0f || this.f4419a <= ParallaxBackLayout.this.o0) ? 0 : (-height) + ParallaxBackLayout.this.getSystemTop();
            }
            ParallaxBackLayout.this.t0.e(i, i2);
            ParallaxBackLayout.this.invalidate();
        }

        @Override // com.github.anzewei.parallaxbacklayout.d.c
        public int a(View view, int i, int i2) {
            int i3 = ParallaxBackLayout.this.q0.left;
            if ((ParallaxBackLayout.this.D0 & 1) != 0) {
                return Math.min(view.getWidth(), Math.max(i, 0));
            }
            return (ParallaxBackLayout.this.D0 & 2) != 0 ? Math.min(ParallaxBackLayout.this.q0.left, Math.max(i, -view.getWidth())) : i3;
        }
    }

    public ParallaxBackLayout(Context context) {
        super(context);
        setEdgeFlag(1);
    }

    private void setContentView(View view) {
        this.s0 = view;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.t0.a(true)) {
            ViewCompat.x0(this);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Log.d("View", "drawChild");
        boolean z = view == this.s0;
        if (this.r0) {
            b(canvas, view);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.r0 && z && this.t0.i() != 0) {
            a(canvas, view);
        }
        return drawChild;
    }

    public int getEdgeFlag() {
        return this.E0;
    }

    public int getLayoutType() {
        return this.z0;
    }

    public int getSystemLeft() {
        return this.q0.left;
    }

    public int getSystemTop() {
        return this.q0.top;
    }

    @Override // android.view.View
    @TargetApi(20)
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        if (this.s0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.s0.getLayoutParams();
            this.q0.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + systemWindowInsetTop, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        a();
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.r0 && this.A0.a()) {
            try {
                return this.t0.b(motionEvent);
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.C0 = true;
        if (this.s0 != null) {
            int i5 = this.w0;
            int i6 = this.y0;
            Log.d("View", "left = " + i + " top = " + i2);
            ViewGroup.LayoutParams layoutParams = this.s0.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i5 += marginLayoutParams.leftMargin;
                i6 += marginLayoutParams.topMargin;
            }
            View view = this.s0;
            view.layout(i5, i6, view.getMeasuredWidth() + i5, this.s0.getMeasuredHeight() + i6);
        }
        this.C0 = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.r0 || !this.A0.a()) {
            return false;
        }
        this.t0.a(motionEvent);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.C0) {
            super.requestLayout();
        }
    }

    public void setBackgroundView(b bVar) {
        this.A0 = bVar;
    }

    @TargetApi(16)
    public void setEdgeFlag(int i) {
        if (this.E0 != i) {
            this.E0 = i;
            this.t0.f(i);
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
            if (i == 1) {
                orientation = GradientDrawable.Orientation.RIGHT_LEFT;
            } else if (i == 4) {
                orientation = GradientDrawable.Orientation.BOTTOM_TOP;
            } else if (i != 2 && i == 8) {
                orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (Build.VERSION.SDK_INT < 16) {
                this.B0 = null;
            }
            Drawable drawable = this.B0;
            if (drawable == null) {
                com.github.anzewei.parallaxbacklayout.widget.a aVar = new com.github.anzewei.parallaxbacklayout.widget.a(orientation, new int[]{1711276032, 285212672, 0});
                aVar.setGradientRadius(90.0f);
                aVar.setSize(50, 50);
                this.B0 = aVar;
            } else if (drawable instanceof com.github.anzewei.parallaxbacklayout.widget.a) {
                ((com.github.anzewei.parallaxbacklayout.widget.a) drawable).setOrientation(orientation);
            }
            a();
        }
    }

    public void setEdgeMode(int i) {
        this.x0 = i;
        a();
    }

    public void setEnableGesture(boolean z) {
        this.r0 = z;
    }

    public void setScrollThresHold(float f) {
        if (f >= 1.0f || f <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.o0 = f;
    }

    public void setShadowDrawable(Drawable drawable) {
        this.B0 = drawable;
    }

    public void setSlideCallback(c cVar) {
        this.u0 = cVar;
    }

    private void a() {
        Rect rect = this.q0;
        if (rect != null) {
            if (this.x0 == 0) {
                this.t0.e(Math.max(getWidth(), getHeight()));
                return;
            }
            int i = this.E0;
            if (i == 4) {
                com.github.anzewei.parallaxbacklayout.d dVar = this.t0;
                dVar.e(rect.top + dVar.f());
            } else if (i == 8) {
                com.github.anzewei.parallaxbacklayout.d dVar2 = this.t0;
                dVar2.e(rect.bottom + dVar2.f());
            } else if (i == 1) {
                com.github.anzewei.parallaxbacklayout.d dVar3 = this.t0;
                dVar3.e(dVar3.f() + this.q0.left);
            } else {
                com.github.anzewei.parallaxbacklayout.d dVar4 = this.t0;
                dVar4.e(dVar4.f() + this.q0.right);
            }
        }
    }

    private void b(Canvas canvas, View view) {
        if (this.w0 != 0 || this.y0 != 0) {
            int save = canvas.save();
            this.v0.a(canvas, this, view);
            this.A0.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    private void a(Canvas canvas, View view) {
        if (this.w0 != 0 || this.y0 != 0) {
            int i = this.E0;
            if (i == 1) {
                this.B0.setBounds(view.getLeft() - this.B0.getIntrinsicWidth(), view.getTop(), view.getLeft(), view.getBottom());
            } else if (i == 2) {
                this.B0.setBounds(view.getRight(), view.getTop(), view.getRight() + this.B0.getIntrinsicWidth(), view.getBottom());
            } else if (i == 8) {
                this.B0.setBounds(view.getLeft(), view.getBottom(), view.getRight(), view.getBottom() + this.B0.getIntrinsicHeight());
            } else if (i == 4) {
                this.B0.setBounds(view.getLeft(), (view.getTop() - this.B0.getIntrinsicHeight()) + getSystemTop(), view.getRight(), view.getTop() + getSystemTop());
            }
            this.B0.draw(canvas);
        }
    }

    public void a(Activity activity) {
        this.p0 = activity;
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
        viewGroup.removeView(viewGroup2);
        addView(viewGroup2, -1, -1);
        setContentView(viewGroup2);
        viewGroup.addView(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(int r7) {
        /*
            r6 = this;
            boolean r0 = r6.r0
            r1 = 0
            if (r0 == 0) goto L_0x004c
            com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout$b r0 = r6.A0
            boolean r0 = r0.a()
            if (r0 != 0) goto L_0x000e
            goto L_0x004c
        L_0x000e:
            int r0 = r6.getWidth()
            int r2 = r6.E0
            r6.D0 = r2
            int r2 = r6.D0
            r3 = 1
            if (r2 == r3) goto L_0x0026
            r0 = 2
            if (r2 == r0) goto L_0x0035
            r0 = 4
            if (r2 == r0) goto L_0x002e
            r0 = 8
            if (r2 == r0) goto L_0x0028
            r0 = 0
        L_0x0026:
            r2 = 0
            goto L_0x003b
        L_0x0028:
            int r0 = r6.getHeight()
            int r0 = -r0
            goto L_0x0032
        L_0x002e:
            int r0 = r6.getHeight()
        L_0x0032:
            r2 = r0
            r0 = 0
            goto L_0x003b
        L_0x0035:
            int r0 = r6.getWidth()
            int r0 = -r0
            goto L_0x0026
        L_0x003b:
            com.github.anzewei.parallaxbacklayout.d r4 = r6.t0
            android.view.View r5 = r6.s0
            boolean r7 = r4.a(r5, r0, r2, r7)
            if (r7 == 0) goto L_0x004c
            androidx.core.view.ViewCompat.x0(r6)
            r6.postInvalidate()
            return r3
        L_0x004c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.anzewei.parallaxbacklayout.widget.ParallaxBackLayout.a(int):boolean");
    }

    public void a(int i, com.github.anzewei.parallaxbacklayout.e.b bVar) {
        this.z0 = i;
        if (i == -1) {
            this.v0 = bVar;
        } else if (i == 0) {
            this.v0 = new com.github.anzewei.parallaxbacklayout.e.a();
        } else if (i == 1) {
            this.v0 = new com.github.anzewei.parallaxbacklayout.e.c();
        } else if (i == 2) {
            this.v0 = new com.github.anzewei.parallaxbacklayout.e.d();
        }
    }
}
