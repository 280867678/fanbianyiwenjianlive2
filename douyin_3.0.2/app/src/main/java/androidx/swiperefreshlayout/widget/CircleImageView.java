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
    private static final int f7114b = 503316480;

    /* renamed from: c */
    private static final int f7115c = 1023410176;

    /* renamed from: d */
    private static final float f7116d = 0.0f;

    /* renamed from: e */
    private static final float f7117e = 1.75f;

    /* renamed from: f */
    private static final float f7118f = 3.5f;

    /* renamed from: g */
    private static final int f7119g = 4;

    /* renamed from: a */
    int f7120a;

    /* renamed from: h */
    private Animation.AnimationListener f7121h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CircleImageView(Context context, int i) {
        super(context);
        ShapeDrawable shapeDrawable;
        float f = getContext().getResources().getDisplayMetrics().density;
        int i2 = (int) (1.75f * f);
        int i3 = (int) (0.0f * f);
        this.f7120a = (int) (f7118f * f);
        if (m31729a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            ViewCompat.m35199m(this, f * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new C0960a(this.f7120a));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f7120a, i3, i2, f7114b);
            int i4 = this.f7120a;
            setPadding(i4, i4, i4, i4);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(i);
        ViewCompat.m35300a(this, shapeDrawable);
    }

    /* renamed from: a */
    private boolean m31729a() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!m31729a()) {
            setMeasuredDimension(getMeasuredWidth() + (this.f7120a * 2), getMeasuredHeight() + (this.f7120a * 2));
        }
    }

    /* renamed from: a */
    public void m31727a(Animation.AnimationListener animationListener) {
        this.f7121h = animationListener;
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f7121h;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f7121h;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    /* renamed from: a */
    public void m31728a(int i) {
        setBackgroundColor(ContextCompat.m35928c(getContext(), i));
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
    private class C0960a extends OvalShape {

        /* renamed from: b */
        private RadialGradient f7123b;

        /* renamed from: c */
        private Paint f7124c = new Paint();

        C0960a(int i) {
            CircleImageView.this.f7120a = i;
            m31726a((int) rect().width());
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f, float f2) {
            super.onResize(f, f2);
            m31726a((int) f);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width;
            float width2 = CircleImageView.this.getWidth() / 2;
            float height = CircleImageView.this.getHeight() / 2;
            canvas.drawCircle(width2, height, width2, this.f7124c);
            canvas.drawCircle(width2, height, width - CircleImageView.this.f7120a, paint);
        }

        /* renamed from: a */
        private void m31726a(int i) {
            float f = i / 2;
            this.f7123b = new RadialGradient(f, f, CircleImageView.this.f7120a, new int[]{CircleImageView.f7115c, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f7124c.setShader(this.f7123b);
        }
    }
}
