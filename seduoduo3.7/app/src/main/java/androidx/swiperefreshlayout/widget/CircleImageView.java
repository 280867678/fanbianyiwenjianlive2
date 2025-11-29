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
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class CircleImageView extends ImageView {

    /* renamed from: a */
    public Animation.AnimationListener f5837a;

    /* renamed from: b */
    public int f5838b;

    /* loaded from: classes.dex */
    private class OvalShadow extends OvalShape {

        /* renamed from: a */
        public RadialGradient f5839a;

        /* renamed from: b */
        public Paint f5840b = new Paint();

        public OvalShadow(int i) {
            CircleImageView.this.f5838b = i;
            m36721a((int) rect().width());
        }

        /* renamed from: a */
        public final void m36721a(int i) {
            float f = i / 2;
            this.f5839a = new RadialGradient(f, f, CircleImageView.this.f5838b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f5840b.setShader(this.f5839a);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width;
            float width2 = CircleImageView.this.getWidth() / 2;
            float height = CircleImageView.this.getHeight() / 2;
            canvas.drawCircle(width2, height, width2, this.f5840b);
            canvas.drawCircle(width2, height, width - CircleImageView.this.f5838b, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void onResize(float f, float f2) {
            super.onResize(f, f2);
            m36721a((int) f);
        }
    }

    public CircleImageView(Context context, int i) {
        super(context);
        ShapeDrawable shapeDrawable;
        float f = getContext().getResources().getDisplayMetrics().density;
        int i2 = (int) (1.75f * f);
        int i3 = (int) (0.0f * f);
        this.f5838b = (int) (3.5f * f);
        if (m36723a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            ViewCompat.m39654a(this, f * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShadow(this.f5838b));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f5838b, i3, i2, 503316480);
            int i4 = this.f5838b;
            setPadding(i4, i4, i4, i4);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(i);
        ViewCompat.m39644a(this, shapeDrawable);
    }

    /* renamed from: a */
    public final boolean m36723a() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f5837a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f5837a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!m36723a()) {
            setMeasuredDimension(getMeasuredWidth() + (this.f5838b * 2), getMeasuredHeight() + (this.f5838b * 2));
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i);
        }
    }

    /* renamed from: a */
    public void m36722a(Animation.AnimationListener animationListener) {
        this.f5837a = animationListener;
    }
}
