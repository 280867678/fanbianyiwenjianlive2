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
    private View$OnTouchListenerC4203k f15784c;

    /* renamed from: d */
    private ImageView.ScaleType f15785d;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m18058c();
    }

    /* renamed from: c */
    private void m18058c() {
        this.f15784c = new View$OnTouchListenerC4203k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f15785d;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f15785d = null;
        }
    }

    public View$OnTouchListenerC4203k getAttacher() {
        return this.f15784c;
    }

    public RectF getDisplayRect() {
        return this.f15784c.mo14952D();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f15784c.mo14953G();
    }

    public float getMaximumScale() {
        return this.f15784c.mo14954J();
    }

    public float getMediumScale() {
        return this.f15784c.mo14955K();
    }

    public float getMinimumScale() {
        return this.f15784c.mo14956L();
    }

    public float getScale() {
        return this.f15784c.mo14957M();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f15784c.mo14958N();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f15784c.mo14959Q(z);
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f15784c.mo14981n0();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        View$OnTouchListenerC4203k view$OnTouchListenerC4203k = this.f15784c;
        if (view$OnTouchListenerC4203k != null) {
            view$OnTouchListenerC4203k.mo14981n0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        View$OnTouchListenerC4203k view$OnTouchListenerC4203k = this.f15784c;
        if (view$OnTouchListenerC4203k != null) {
            view$OnTouchListenerC4203k.mo14981n0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        View$OnTouchListenerC4203k view$OnTouchListenerC4203k = this.f15784c;
        if (view$OnTouchListenerC4203k != null) {
            view$OnTouchListenerC4203k.mo14981n0();
        }
    }

    public void setMaximumScale(float f) {
        this.f15784c.mo14960S(f);
    }

    public void setMediumScale(float f) {
        this.f15784c.mo14961T(f);
    }

    public void setMinimumScale(float f) {
        this.f15784c.mo14962U(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f15784c.mo14963V(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f15784c.mo14964W(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f15784c.mo14965X(onLongClickListener);
    }

    public void setOnMatrixChangeListener(AbstractC4196d abstractC4196d) {
        this.f15784c.mo14966Y(abstractC4196d);
    }

    public void setOnOutsidePhotoTapListener(AbstractC4197e abstractC4197e) {
        this.f15784c.mo14967Z(abstractC4197e);
    }

    public void setOnPhotoTapListener(AbstractC4198f abstractC4198f) {
        this.f15784c.mo14968a0(abstractC4198f);
    }

    public void setOnScaleChangeListener(AbstractC4199g abstractC4199g) {
        this.f15784c.mo14969b0(abstractC4199g);
    }

    public void setOnSingleFlingListener(AbstractC4200h abstractC4200h) {
        this.f15784c.mo14970c0(abstractC4200h);
    }

    public void setOnViewDragListener(AbstractC4201i abstractC4201i) {
        this.f15784c.mo14971d0(abstractC4201i);
    }

    public void setOnViewTapListener(AbstractC4202j abstractC4202j) {
        this.f15784c.mo14972e0(abstractC4202j);
    }

    public void setRotationBy(float f) {
        this.f15784c.mo14973f0(f);
    }

    public void setRotationTo(float f) {
        this.f15784c.mo14974g0(f);
    }

    public void setScale(float f) {
        this.f15784c.mo14975h0(f);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        View$OnTouchListenerC4203k view$OnTouchListenerC4203k = this.f15784c;
        if (view$OnTouchListenerC4203k == null) {
            this.f15785d = scaleType;
        } else {
            view$OnTouchListenerC4203k.mo14978k0(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.f15784c.mo14979l0(i);
    }

    public void setZoomable(boolean z) {
        this.f15784c.mo14980m0(z);
    }
}
