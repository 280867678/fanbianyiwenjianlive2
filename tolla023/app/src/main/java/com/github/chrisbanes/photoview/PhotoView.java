package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes.dex */
public class PhotoView extends AppCompatImageView {

    /* renamed from: c */
    private View$OnTouchListenerC4298k f15970c;

    /* renamed from: d */
    private ImageView.ScaleType f15971d;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m13302c();
    }

    /* renamed from: c */
    private void m13302c() {
        this.f15970c = new View$OnTouchListenerC4298k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f15971d;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f15971d = null;
        }
    }

    public View$OnTouchListenerC4298k getAttacher() {
        return this.f15970c;
    }

    public RectF getDisplayRect() {
        return this.f15970c.m13284D();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f15970c.m13281G();
    }

    public float getMaximumScale() {
        return this.f15970c.m13278J();
    }

    public float getMediumScale() {
        return this.f15970c.m13277K();
    }

    public float getMinimumScale() {
        return this.f15970c.m13276L();
    }

    public float getScale() {
        return this.f15970c.m13275M();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f15970c.m13274N();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f15970c.m13271Q(z);
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f15970c.m13234n0();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        View$OnTouchListenerC4298k view$OnTouchListenerC4298k = this.f15970c;
        if (view$OnTouchListenerC4298k != null) {
            view$OnTouchListenerC4298k.m13234n0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        View$OnTouchListenerC4298k view$OnTouchListenerC4298k = this.f15970c;
        if (view$OnTouchListenerC4298k != null) {
            view$OnTouchListenerC4298k.m13234n0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        View$OnTouchListenerC4298k view$OnTouchListenerC4298k = this.f15970c;
        if (view$OnTouchListenerC4298k != null) {
            view$OnTouchListenerC4298k.m13234n0();
        }
    }

    public void setMaximumScale(float f) {
        this.f15970c.m13269S(f);
    }

    public void setMediumScale(float f) {
        this.f15970c.m13268T(f);
    }

    public void setMinimumScale(float f) {
        this.f15970c.m13267U(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f15970c.m13266V(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f15970c.m13265W(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f15970c.m13264X(onLongClickListener);
    }

    public void setOnMatrixChangeListener(AbstractC4291d abstractC4291d) {
        this.f15970c.m13263Y(abstractC4291d);
    }

    public void setOnOutsidePhotoTapListener(AbstractC4292e abstractC4292e) {
        this.f15970c.m13262Z(abstractC4292e);
    }

    public void setOnPhotoTapListener(AbstractC4293f abstractC4293f) {
        this.f15970c.m13260a0(abstractC4293f);
    }

    public void setOnScaleChangeListener(AbstractC4294g abstractC4294g) {
        this.f15970c.m13258b0(abstractC4294g);
    }

    public void setOnSingleFlingListener(AbstractC4295h abstractC4295h) {
        this.f15970c.m13256c0(abstractC4295h);
    }

    public void setOnViewDragListener(AbstractC4296i abstractC4296i) {
        this.f15970c.m13254d0(abstractC4296i);
    }

    public void setOnViewTapListener(AbstractC4297j abstractC4297j) {
        this.f15970c.m13252e0(abstractC4297j);
    }

    public void setRotationBy(float f) {
        this.f15970c.m13250f0(f);
    }

    public void setRotationTo(float f) {
        this.f15970c.m13248g0(f);
    }

    public void setScale(float f) {
        this.f15970c.m13246h0(f);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        View$OnTouchListenerC4298k view$OnTouchListenerC4298k = this.f15970c;
        if (view$OnTouchListenerC4298k == null) {
            this.f15971d = scaleType;
        } else {
            view$OnTouchListenerC4298k.m13240k0(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.f15970c.m13238l0(i);
    }

    public void setZoomable(boolean z) {
        this.f15970c.m13236m0(z);
    }
}
