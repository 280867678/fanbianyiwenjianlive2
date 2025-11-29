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
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.swiperefreshlayout.widget.a */
/* loaded from: classes.dex */
public class CircleImageView extends ImageView {

    /* renamed from: b */
    private static final int f8500b = 503316480;

    /* renamed from: c */
    private static final int f8501c = 1023410176;

    /* renamed from: d */
    private static final float f8502d = 0.0f;

    /* renamed from: e */
    private static final float f8503e = 1.75f;

    /* renamed from: f */
    private static final float f8504f = 3.5f;

    /* renamed from: g */
    private static final int f8505g = 4;

    /* renamed from: a */
    int f8506a;

    /* renamed from: h */
    private Animation.AnimationListener f8507h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CircleImageView(Context context, int i) {
        super(context);
        ShapeDrawable shapeDrawable;
        float f = getContext().getResources().getDisplayMetrics().density;
        int i2 = (int) (1.75f * f);
        int i3 = (int) (0.0f * f);
        this.f8506a = (int) (f8504f * f);
        if (m35715a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            ViewCompat.m38961m(this, f * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new C1121a(this.f8506a));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f8506a, i3, i2, f8500b);
            int i4 = this.f8506a;
            setPadding(i4, i4, i4, i4);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(i);
        ViewCompat.m39067a(this, shapeDrawable);
    }

    /* renamed from: a */
    private boolean m35715a() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!m35715a()) {
            setMeasuredDimension(getMeasuredWidth() + (this.f8506a * 2), getMeasuredHeight() + (this.f8506a * 2));
        }
    }

    /* renamed from: a */
    public void m35713a(Animation.AnimationListener animationListener) {
        this.f8507h = animationListener;
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f8507h;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f8507h;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    /* renamed from: a */
    public void m35714a(int i) {
        setBackgroundColor(ContextCompat.m39724c(getContext(), i));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i);
        }
    }

    /* compiled from: CircleImageView.java */
    /* renamed from: androidx.swiperefreshlayout.widget.a$a */
    /* loaded from: classes.dex */
    private class C1121a extends OvalShape {

        /* renamed from: b */
        private RadialGradient f8509b;

        /* renamed from: c */
        private Paint f8510c = new Paint();

        C1121a(int i) {
            CircleImageView.this.f8506a = i;
            m35712a((int) rect().width());
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f, float f2) {
            super.onResize(f, f2);
            m35712a((int) f);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width;
            float width2 = CircleImageView.this.getWidth() / 2;
            float height = CircleImageView.this.getHeight() / 2;
            canvas.drawCircle(width2, height, width2, this.f8510c);
            canvas.drawCircle(width2, height, width - CircleImageView.this.f8506a, paint);
        }

        /* renamed from: a */
        private void m35712a(int i) {
            float f = i / 2;
            this.f8509b = new RadialGradient(f, f, CircleImageView.this.f8506a, new int[]{CircleImageView.f8501c, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f8510c.setShader(this.f8509b);
        }
    }
}
