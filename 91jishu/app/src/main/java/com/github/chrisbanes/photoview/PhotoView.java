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
    private View$OnTouchListenerC4225k f15797c;

    /* renamed from: d */
    private ImageView.ScaleType f15798d;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12392c();
    }

    /* renamed from: c */
    private void m12392c() {
        this.f15797c = new View$OnTouchListenerC4225k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f15798d;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f15798d = null;
        }
    }

    public View$OnTouchListenerC4225k getAttacher() {
        return this.f15797c;
    }

    public RectF getDisplayRect() {
        return this.f15797c.m12374D();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f15797c.m12371G();
    }

    public float getMaximumScale() {
        return this.f15797c.m12368J();
    }

    public float getMediumScale() {
        return this.f15797c.m12367K();
    }

    public float getMinimumScale() {
        return this.f15797c.m12366L();
    }

    public float getScale() {
        return this.f15797c.m12365M();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f15797c.m12364N();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f15797c.m12361Q(z);
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f15797c.m12324n0();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        View$OnTouchListenerC4225k view$OnTouchListenerC4225k = this.f15797c;
        if (view$OnTouchListenerC4225k != null) {
            view$OnTouchListenerC4225k.m12324n0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        View$OnTouchListenerC4225k view$OnTouchListenerC4225k = this.f15797c;
        if (view$OnTouchListenerC4225k != null) {
            view$OnTouchListenerC4225k.m12324n0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        View$OnTouchListenerC4225k view$OnTouchListenerC4225k = this.f15797c;
        if (view$OnTouchListenerC4225k != null) {
            view$OnTouchListenerC4225k.m12324n0();
        }
    }

    public void setMaximumScale(float f) {
        this.f15797c.m12359S(f);
    }

    public void setMediumScale(float f) {
        this.f15797c.m12358T(f);
    }

    public void setMinimumScale(float f) {
        this.f15797c.m12357U(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f15797c.m12356V(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f15797c.m12355W(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f15797c.m12354X(onLongClickListener);
    }

    public void setOnMatrixChangeListener(AbstractC4218d abstractC4218d) {
        this.f15797c.m12353Y(abstractC4218d);
    }

    public void setOnOutsidePhotoTapListener(AbstractC4219e abstractC4219e) {
        this.f15797c.m12352Z(abstractC4219e);
    }

    public void setOnPhotoTapListener(AbstractC4220f abstractC4220f) {
        this.f15797c.m12350a0(abstractC4220f);
    }

    public void setOnScaleChangeListener(AbstractC4221g abstractC4221g) {
        this.f15797c.m12348b0(abstractC4221g);
    }

    public void setOnSingleFlingListener(AbstractC4222h abstractC4222h) {
        this.f15797c.m12346c0(abstractC4222h);
    }

    public void setOnViewDragListener(AbstractC4223i abstractC4223i) {
        this.f15797c.m12344d0(abstractC4223i);
    }

    public void setOnViewTapListener(AbstractC4224j abstractC4224j) {
        this.f15797c.m12342e0(abstractC4224j);
    }

    public void setRotationBy(float f) {
        this.f15797c.m12340f0(f);
    }

    public void setRotationTo(float f) {
        this.f15797c.m12338g0(f);
    }

    public void setScale(float f) {
        this.f15797c.m12336h0(f);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        View$OnTouchListenerC4225k view$OnTouchListenerC4225k = this.f15797c;
        if (view$OnTouchListenerC4225k == null) {
            this.f15798d = scaleType;
        } else {
            view$OnTouchListenerC4225k.m12330k0(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.f15797c.m12328l0(i);
    }

    public void setZoomable(boolean z) {
        this.f15797c.m12326m0(z);
    }
}
