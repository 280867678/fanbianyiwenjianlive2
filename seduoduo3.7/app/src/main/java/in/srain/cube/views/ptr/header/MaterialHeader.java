package in.srain.cube.views.ptr.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.lody.virtual.remote.InstalledAppInfo;
import in.srain.cube.views.ptr.PtrFrameLayout;
import in.srain.cube.views.ptr.PtrUIHandler;
import in.srain.cube.views.ptr.PtrUIHandlerHook;
import in.srain.cube.views.ptr.indicator.PtrIndicator;

/* loaded from: classes2.dex */
public class MaterialHeader extends View implements PtrUIHandler {

    /* renamed from: a */
    public MaterialProgressDrawable f35394a;

    /* renamed from: c */
    public PtrFrameLayout f35396c;

    /* renamed from: b */
    public float f35395b = 1.0f;

    /* renamed from: d */
    public Animation f35397d = new Animation() { // from class: in.srain.cube.views.ptr.header.MaterialHeader.1
        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            MaterialHeader.this.f35395b = 1.0f - f;
            MaterialHeader.this.f35394a.setAlpha((int) (MaterialHeader.this.f35395b * 255.0f));
            MaterialHeader.this.invalidate();
        }
    };

    public MaterialHeader(Context context) {
        super(context);
        m5876a();
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: b */
    public void mo5817b(PtrFrameLayout ptrFrameLayout) {
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: d */
    public void mo5812d(PtrFrameLayout ptrFrameLayout) {
        this.f35395b = 1.0f;
        this.f35394a.stop();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (drawable == this.f35394a) {
            invalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int save = canvas.save();
        Rect bounds = this.f35394a.getBounds();
        canvas.translate(getPaddingLeft() + ((getMeasuredWidth() - this.f35394a.getIntrinsicWidth()) / 2), getPaddingTop());
        float f = this.f35395b;
        canvas.scale(f, f, bounds.exactCenterX(), bounds.exactCenterY());
        this.f35394a.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int intrinsicHeight = this.f35394a.getIntrinsicHeight();
        this.f35394a.setBounds(0, 0, intrinsicHeight, intrinsicHeight);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.f35394a.getIntrinsicHeight() + getPaddingTop() + getPaddingBottom(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
    }

    public void setColorSchemeColors(int[] iArr) {
        this.f35394a.m5862a(iArr);
        invalidate();
    }

    public void setPtrFrameLayout(PtrFrameLayout ptrFrameLayout) {
        final PtrUIHandlerHook ptrUIHandlerHook = new PtrUIHandlerHook() { // from class: in.srain.cube.views.ptr.header.MaterialHeader.2
            @Override // java.lang.Runnable
            public void run() {
                MaterialHeader materialHeader = MaterialHeader.this;
                materialHeader.startAnimation(materialHeader.f35397d);
            }
        };
        this.f35397d.setDuration(200L);
        this.f35397d.setAnimationListener(new Animation.AnimationListener() { // from class: in.srain.cube.views.ptr.header.MaterialHeader.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                ptrUIHandlerHook.m5880a();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        this.f35396c = ptrFrameLayout;
        this.f35396c.setRefreshCompleteHook(ptrUIHandlerHook);
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: c */
    public void mo5814c(PtrFrameLayout ptrFrameLayout) {
        this.f35394a.setAlpha(255);
        this.f35394a.start();
    }

    /* renamed from: a */
    public final void m5876a() {
        this.f35394a = new MaterialProgressDrawable(getContext(), this);
        this.f35394a.m5866a(-1);
        this.f35394a.setCallback(this);
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5876a();
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: a */
    public void mo5821a(PtrFrameLayout ptrFrameLayout) {
        this.f35394a.stop();
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: a */
    public void mo5820a(PtrFrameLayout ptrFrameLayout, boolean z, byte b, PtrIndicator ptrIndicator) {
        float min = Math.min(1.0f, ptrIndicator.m5798b());
        if (b == 2) {
            this.f35394a.setAlpha((int) (255.0f * min));
            this.f35394a.m5863a(true);
            this.f35394a.m5867a(0.0f, Math.min(0.8f, min * 0.8f));
            this.f35394a.m5868a(Math.min(1.0f, min));
            this.f35394a.m5860b((((0.4f * min) - 0.25f) + (min * 2.0f)) * 0.5f);
            invalidate();
        }
    }

    public MaterialHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m5876a();
    }
}
