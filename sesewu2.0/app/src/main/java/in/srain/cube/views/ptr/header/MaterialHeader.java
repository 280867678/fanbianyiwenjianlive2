package in.srain.cube.views.ptr.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import in.srain.cube.views.ptr.PtrFrameLayout;
import tencent.p485or.PtrUIHandler;
import tencent.p485or.PtrUIHandlerHook;
import tencent.p516pr.C4382a;
import tencent.p547qr.PtrIndicator;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class MaterialHeader extends View implements PtrUIHandler {

    /* renamed from: a */
    public C4382a f4912a;

    /* renamed from: c */
    public PtrFrameLayout f4914c;

    /* renamed from: b */
    public float f4913b = 1.0f;

    /* renamed from: d */
    public Animation f4915d = new C0787a();

    /* renamed from: in.srain.cube.views.ptr.header.MaterialHeader$a */
    /* loaded from: classes.dex */
    public class C0787a extends Animation {
        public C0787a() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            MaterialHeader materialHeader = MaterialHeader.this;
            float f2 = 1.0f - f;
            materialHeader.f4913b = f2;
            materialHeader.f4912a.f17331c.f17368v = (int) (f2 * 255.0f);
            materialHeader.invalidate();
        }
    }

    /* renamed from: in.srain.cube.views.ptr.header.MaterialHeader$b */
    /* loaded from: classes.dex */
    public class C0788b extends PtrUIHandlerHook {
        public C0788b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialHeader materialHeader = MaterialHeader.this;
            materialHeader.startAnimation(materialHeader.f4915d);
        }
    }

    /* renamed from: in.srain.cube.views.ptr.header.MaterialHeader$c  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationAnimation$AnimationListenerC0789c implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ PtrUIHandlerHook f4916a;

        public animationAnimation$AnimationListenerC0789c(MaterialHeader materialHeader, PtrUIHandlerHook dVar) {
            this.f4916a = dVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            PtrUIHandlerHook dVar = this.f4916a;
            Runnable runnable = dVar.f16591a;
            if (runnable != null) {
                runnable.run();
            }
            dVar.f16592b = (byte) 2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public MaterialHeader(Context context) {
        super(context);
        m9986f();
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: a */
    public void mo5284a(PtrFrameLayout ptrFrameLayout) {
        this.f4912a.stop();
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: b */
    public void mo5283b(PtrFrameLayout ptrFrameLayout) {
        this.f4913b = 1.0f;
        this.f4912a.stop();
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: c */
    public void mo5282c(PtrFrameLayout ptrFrameLayout, boolean z, byte b, PtrIndicator aVar) {
        float min = Math.min(1.0f, aVar.m4475a());
        if (b == 2) {
            C4382a.C4386d dVar = this.f4912a.f17331c;
            dVar.f17368v = (int) (255.0f * min);
            if (!dVar.f17362p) {
                dVar.f17362p = true;
                dVar.m4894a();
            }
            C4382a aVar2 = this.f4912a;
            float min2 = Math.min(0.8f, min * 0.8f);
            C4382a.C4386d dVar2 = aVar2.f17331c;
            dVar2.f17352f = 0.0f;
            dVar2.m4894a();
            C4382a.C4386d dVar3 = aVar2.f17331c;
            dVar3.f17353g = min2;
            dVar3.m4894a();
            C4382a aVar3 = this.f4912a;
            float min3 = Math.min(1.0f, min);
            C4382a.C4386d dVar4 = aVar3.f17331c;
            if (min3 != dVar4.f17364r) {
                dVar4.f17364r = min3;
                dVar4.m4894a();
            }
            C4382a.C4386d dVar5 = this.f4912a.f17331c;
            dVar5.f17354h = ((min * 2.0f) + ((0.4f * min) - 0.25f)) * 0.5f;
            dVar5.m4894a();
            invalidate();
        }
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: d */
    public void mo5281d(PtrFrameLayout ptrFrameLayout) {
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: e */
    public void mo5280e(PtrFrameLayout ptrFrameLayout) {
        C4382a aVar = this.f4912a;
        aVar.f17331c.f17368v = NeuQuant.maxnetpos;
        aVar.start();
    }

    /* renamed from: f */
    public final void m9986f() {
        C4382a aVar = new C4382a(getContext(), this);
        this.f4912a = aVar;
        aVar.f17341m = -1;
        aVar.f17331c.f17369w = -1;
        aVar.setCallback(this);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (drawable == this.f4912a) {
            invalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int save = canvas.save();
        Rect bounds = this.f4912a.getBounds();
        canvas.translate(outline.m3593x(getMeasuredWidth(), (int) this.f4912a.f17338j, 2, getPaddingLeft()), getPaddingTop());
        float f = this.f4913b;
        canvas.scale(f, f, bounds.exactCenterX(), bounds.exactCenterY());
        this.f4912a.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C4382a aVar = this.f4912a;
        int i5 = (int) aVar.f17339k;
        aVar.setBounds(0, 0, i5, i5);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + ((int) this.f4912a.f17339k), 1073741824));
    }

    public void setColorSchemeColors(int[] iArr) {
        C4382a.C4386d dVar = this.f4912a.f17331c;
        dVar.f17357k = iArr;
        dVar.f17358l = 0;
        dVar.f17358l = 0;
        invalidate();
    }

    public void setPtrFrameLayout(PtrFrameLayout ptrFrameLayout) {
        C0788b bVar = new C0788b();
        this.f4915d.setDuration(200L);
        this.f4915d.setAnimationListener(new animationAnimation$AnimationListenerC0789c(this, bVar));
        this.f4914c = ptrFrameLayout;
        ptrFrameLayout.setRefreshCompleteHook(bVar);
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m9986f();
    }

    public MaterialHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m9986f();
    }
}
