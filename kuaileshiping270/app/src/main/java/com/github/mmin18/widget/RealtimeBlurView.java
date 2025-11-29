package com.github.mmin18.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import com.github.mmin18.realtimeblurview.R$styleable;
import com.google.android.exoplayer2.util.AbstractC1466hh;
import com.google.android.exoplayer2.util.C1396fh;
import com.google.android.exoplayer2.util.C1431gh;
import com.google.android.exoplayer2.util.C1500ih;
import com.google.android.exoplayer2.util.C1535jh;

/* loaded from: classes6.dex */
public class RealtimeBlurView extends View {
    public static int OooOOoo;
    public static OooO0O0 OooOo0 = new OooO0O0(null);
    public static int OooOo00;
    public Bitmap OooO;
    public float OooO0Oo;
    public float OooO0o;
    public int OooO0o0;
    public boolean OooO0oo;
    public Bitmap OooOO0;
    public Canvas OooOO0O;
    public boolean OooOO0o;
    public View OooOOOo;
    public boolean OooOOo0;
    public final Rect OooOOO = new Rect();
    public final Rect OooOOOO = new Rect();
    public final ViewTreeObserver.OnPreDrawListener OooOOo = new OooO00o();
    public final AbstractC1466hh OooO0oO = getBlurImpl();
    public Paint OooOOO0 = new Paint();

    /* loaded from: classes6.dex */
    public class OooO00o implements ViewTreeObserver.OnPreDrawListener {
        public OooO00o() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            int[] iArr = new int[2];
            Bitmap bitmap = RealtimeBlurView.this.OooOO0;
            View view = RealtimeBlurView.this.OooOOOo;
            if (view != null && RealtimeBlurView.this.isShown() && RealtimeBlurView.this.OooOO0o()) {
                boolean z = RealtimeBlurView.this.OooOO0 != bitmap;
                view.getLocationOnScreen(iArr);
                RealtimeBlurView.this.getLocationOnScreen(iArr);
                int i = (-iArr[0]) + iArr[0];
                int i2 = (-iArr[1]) + iArr[1];
                RealtimeBlurView.this.OooO.eraseColor(RealtimeBlurView.this.OooO0o0 & 16777215);
                int save = RealtimeBlurView.this.OooOO0O.save();
                RealtimeBlurView.this.OooOO0o = true;
                RealtimeBlurView.OooO0oO();
                try {
                    RealtimeBlurView.this.OooOO0O.scale((RealtimeBlurView.this.OooO.getWidth() * 1.0f) / RealtimeBlurView.this.getWidth(), (RealtimeBlurView.this.OooO.getHeight() * 1.0f) / RealtimeBlurView.this.getHeight());
                    RealtimeBlurView.this.OooOO0O.translate(-i, -i2);
                    if (view.getBackground() != null) {
                        view.getBackground().draw(RealtimeBlurView.this.OooOO0O);
                    }
                    view.draw(RealtimeBlurView.this.OooOO0O);
                } catch (OooO0O0 unused) {
                } catch (Throwable th) {
                    RealtimeBlurView.this.OooOO0o = false;
                    RealtimeBlurView.OooO0oo();
                    RealtimeBlurView.this.OooOO0O.restoreToCount(save);
                    throw th;
                }
                RealtimeBlurView.this.OooOO0o = false;
                RealtimeBlurView.OooO0oo();
                RealtimeBlurView.this.OooOO0O.restoreToCount(save);
                RealtimeBlurView realtimeBlurView = RealtimeBlurView.this;
                realtimeBlurView.OooOO0(realtimeBlurView.OooO, RealtimeBlurView.this.OooOO0);
                if (z || RealtimeBlurView.this.OooOOo0) {
                    RealtimeBlurView.this.invalidate();
                }
            }
            return true;
        }
    }

    /* loaded from: classes6.dex */
    public static class OooO0O0 extends RuntimeException {
        public OooO0O0() {
        }

        public /* synthetic */ OooO0O0(OooO00o oooO00o) {
            this();
        }
    }

    public RealtimeBlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RealtimeBlurView);
        this.OooO0o = obtainStyledAttributes.getDimension(R$styleable.RealtimeBlurView_realtimeBlurRadius, TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
        this.OooO0Oo = obtainStyledAttributes.getFloat(R$styleable.RealtimeBlurView_realtimeDownsampleFactor, 4.0f);
        this.OooO0o0 = obtainStyledAttributes.getColor(R$styleable.RealtimeBlurView_realtimeOverlayColor, -1426063361);
        obtainStyledAttributes.recycle();
    }

    public static /* synthetic */ int OooO0oO() {
        int i = OooOOoo;
        OooOOoo = i + 1;
        return i;
    }

    public static /* synthetic */ int OooO0oo() {
        int i = OooOOoo;
        OooOOoo = i - 1;
        return i;
    }

    public void OooOO0(Bitmap bitmap, Bitmap bitmap2) {
        this.OooO0oO.OooO00o(bitmap, bitmap2);
    }

    public void OooOO0O(Canvas canvas, Bitmap bitmap, int i) {
        if (bitmap != null) {
            this.OooOOO.right = bitmap.getWidth();
            this.OooOOO.bottom = bitmap.getHeight();
            this.OooOOOO.right = getWidth();
            this.OooOOOO.bottom = getHeight();
            canvas.drawBitmap(bitmap, this.OooOOO, this.OooOOOO, (Paint) null);
        }
        this.OooOOO0.setColor(i);
        canvas.drawRect(this.OooOOOO, this.OooOOO0);
    }

    public boolean OooOO0o() {
        Bitmap bitmap;
        float f = this.OooO0o;
        if (f == 0.0f) {
            OooOOO0();
            return false;
        }
        float f2 = this.OooO0Oo;
        float f3 = f / f2;
        if (f3 > 25.0f) {
            f2 = (f2 * f3) / 25.0f;
            f3 = 25.0f;
        }
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(1, (int) (width / f2));
        int max2 = Math.max(1, (int) (height / f2));
        boolean z = this.OooO0oo;
        if (this.OooOO0O == null || (bitmap = this.OooOO0) == null || bitmap.getWidth() != max || this.OooOO0.getHeight() != max2) {
            OooOOO();
            try {
                Bitmap createBitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                this.OooO = createBitmap;
                if (createBitmap == null) {
                    OooOOO0();
                    return false;
                }
                this.OooOO0O = new Canvas(this.OooO);
                Bitmap createBitmap2 = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                this.OooOO0 = createBitmap2;
                if (createBitmap2 == null) {
                    OooOOO0();
                    return false;
                }
                z = true;
            } catch (OutOfMemoryError unused) {
                OooOOO0();
                return false;
            } catch (Throwable unused2) {
                OooOOO0();
                return false;
            }
        }
        if (z) {
            if (!this.OooO0oO.OooO0O0(getContext(), this.OooO, f3)) {
                return false;
            }
            this.OooO0oo = false;
        }
        return true;
    }

    public final void OooOOO() {
        Bitmap bitmap = this.OooO;
        if (bitmap != null) {
            bitmap.recycle();
            this.OooO = null;
        }
        Bitmap bitmap2 = this.OooOO0;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.OooOO0 = null;
        }
    }

    public void OooOOO0() {
        OooOOO();
        this.OooO0oO.release();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.OooOO0o) {
            throw OooOo0;
        } else if (OooOOoo <= 0) {
            super.draw(canvas);
        }
    }

    public View getActivityDecorView() {
        Context context = getContext();
        for (int i = 0; i < 4 && context != null && !(context instanceof Activity) && (context instanceof ContextWrapper); i++) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return ((Activity) context).getWindow().getDecorView();
        }
        return null;
    }

    public AbstractC1466hh getBlurImpl() {
        if (OooOo00 == 0 && Build.VERSION.SDK_INT >= 17) {
            try {
                C1396fh fhVar = new C1396fh();
                Bitmap createBitmap = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                fhVar.OooO0O0(getContext(), createBitmap, 4.0f);
                fhVar.release();
                createBitmap.recycle();
                OooOo00 = 3;
            } catch (Throwable unused) {
            }
        }
        if (OooOo00 == 0) {
            try {
                getClass().getClassLoader().loadClass("androidx.renderscript.RenderScript");
                C1431gh ghVar = new C1431gh();
                Bitmap createBitmap2 = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                ghVar.OooO0O0(getContext(), createBitmap2, 4.0f);
                ghVar.release();
                createBitmap2.recycle();
                OooOo00 = 1;
            } catch (Throwable unused2) {
            }
        }
        if (OooOo00 == 0) {
            try {
                getClass().getClassLoader().loadClass("androidx.renderscript.RenderScript");
                C1535jh jhVar = new C1535jh();
                Bitmap createBitmap3 = Bitmap.createBitmap(4, 4, Bitmap.Config.ARGB_8888);
                jhVar.OooO0O0(getContext(), createBitmap3, 4.0f);
                jhVar.release();
                createBitmap3.recycle();
                OooOo00 = 2;
            } catch (Throwable unused3) {
            }
        }
        if (OooOo00 == 0) {
            OooOo00 = -1;
        }
        int i = OooOo00;
        if (i == 1) {
            return new C1431gh();
        }
        if (i == 2) {
            return new C1535jh();
        }
        if (i != 3) {
            return new C1500ih();
        }
        return new C1396fh();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View activityDecorView = getActivityDecorView();
        this.OooOOOo = activityDecorView;
        boolean z = false;
        if (activityDecorView != null) {
            activityDecorView.getViewTreeObserver().addOnPreDrawListener(this.OooOOo);
            if (this.OooOOOo.getRootView() != getRootView()) {
                z = true;
            }
            this.OooOOo0 = z;
            if (z) {
                this.OooOOOo.postInvalidate();
                return;
            }
            return;
        }
        this.OooOOo0 = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        View view = this.OooOOOo;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.OooOOo);
        }
        OooOOO0();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        OooOO0O(canvas, this.OooOO0, this.OooO0o0);
    }

    public void setBlurRadius(float f) {
        if (this.OooO0o != f) {
            this.OooO0o = f;
            this.OooO0oo = true;
            invalidate();
        }
    }

    public void setDownsampleFactor(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Downsample factor must be greater than 0.");
        } else if (this.OooO0Oo != f) {
            this.OooO0Oo = f;
            this.OooO0oo = true;
            OooOOO();
            invalidate();
        }
    }

    public void setOverlayColor(int i) {
        if (this.OooO0o0 != i) {
            this.OooO0o0 = i;
            invalidate();
        }
    }
}
