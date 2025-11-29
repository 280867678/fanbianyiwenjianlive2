package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.view.animation.Animation;
import android.widget.ImageView;
import p006b.p028g.p038l.C1132w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.swiperefreshlayout.widget.a */
/* loaded from: classes.dex */
public class C0787a extends ImageView {

    /* renamed from: a */
    private Animation.AnimationListener f3971a;

    /* renamed from: b */
    int f3972b;

    /* renamed from: androidx.swiperefreshlayout.widget.a$a */
    /* loaded from: classes.dex */
    private class C0788a extends OvalShape {

        /* renamed from: a */
        private RadialGradient f3973a;

        /* renamed from: b */
        private Paint f3974b = new Paint();

        C0788a(int i) {
            C0787a.this.f3972b = i;
            m4543a((int) rect().width());
        }

        /* renamed from: a */
        private void m4543a(int i) {
            float f = i / 2;
            RadialGradient radialGradient = new RadialGradient(f, f, C0787a.this.f3972b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f3973a = radialGradient;
            this.f3974b.setShader(radialGradient);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width;
            float width2 = C0787a.this.getWidth() / 2;
            float height = C0787a.this.getHeight() / 2;
            canvas.drawCircle(width2, height, width2, this.f3974b);
            canvas.drawCircle(width2, height, width - C0787a.this.f3972b, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f, float f2) {
            super.onResize(f, f2);
            m4543a((int) f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0787a(Context context, int i) {
        super(context);
        ShapeDrawable shapeDrawable;
        float f = getContext().getResources().getDisplayMetrics().density;
        int i2 = (int) (1.75f * f);
        int i3 = (int) (0.0f * f);
        this.f3972b = (int) (3.5f * f);
        if (m4541a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            C1132w.m6335v0(this, f * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new C0788a(this.f3972b));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f3972b, i3, i2, 503316480);
            int i4 = this.f3972b;
            setPadding(i4, i4, i4, i4);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(i);
        C1132w.m6327r0(this, shapeDrawable);
    }

    /* renamed from: a */
    private boolean m4541a() {
        return Build.VERSION.SDK_INT >= 21;
    }

    /* renamed from: b */
    public void mo4717b(Animation.AnimationListener animationListener) {
        this.f3971a = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f3971a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f3971a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!m4541a()) {
            setMeasuredDimension(getMeasuredWidth() + (this.f3972b * 2), getMeasuredHeight() + (this.f3972b * 2));
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i);
        }
    }
}
