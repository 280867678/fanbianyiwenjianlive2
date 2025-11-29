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

/* loaded from: classes.dex */
public class PhotoView extends ImageView {

    /* renamed from: a */
    private PhotoViewAttacher f14874a;

    /* renamed from: b */
    private ImageView.ScaleType f14875b;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m9923a();
    }

    /* renamed from: a */
    private void m9923a() {
        this.f14874a = new PhotoViewAttacher(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f14875b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f14875b = null;
        }
    }

    public PhotoViewAttacher getAttacher() {
        return this.f14874a;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f14874a.m9867f();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f14874a.m9862h();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f14874a.m9897a(onLongClickListener);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f14874a.m9898a(onClickListener);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        PhotoViewAttacher kVar = this.f14874a;
        if (kVar == null) {
            this.f14875b = scaleType;
        } else {
            kVar.m9896a(scaleType);
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        PhotoViewAttacher kVar = this.f14874a;
        if (kVar != null) {
            kVar.m9864g();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        PhotoViewAttacher kVar = this.f14874a;
        if (kVar != null) {
            kVar.m9864g();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        PhotoViewAttacher kVar = this.f14874a;
        if (kVar != null) {
            kVar.m9864g();
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f14874a.m9864g();
        }
        return frame;
    }

    public void setRotationTo(float f) {
        this.f14874a.m9906a(f);
    }

    public void setRotationBy(float f) {
        this.f14874a.m9882b(f);
    }

    public void setZoomable(boolean z) {
        this.f14874a.m9877b(z);
    }

    public RectF getDisplayRect() {
        return this.f14874a.m9907a();
    }

    public float getMinimumScale() {
        return this.f14874a.m9883b();
    }

    public float getMediumScale() {
        return this.f14874a.m9876c();
    }

    public float getMaximumScale() {
        return this.f14874a.m9873d();
    }

    public float getScale() {
        return this.f14874a.m9870e();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f14874a.m9884a(z);
    }

    public void setMinimumScale(float f) {
        this.f14874a.m9875c(f);
    }

    public void setMediumScale(float f) {
        this.f14874a.m9872d(f);
    }

    public void setMaximumScale(float f) {
        this.f14874a.m9869e(f);
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener dVar) {
        this.f14874a.m9894a(dVar);
    }

    public void setOnPhotoTapListener(OnPhotoTapListener fVar) {
        this.f14874a.m9892a(fVar);
    }

    public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener eVar) {
        this.f14874a.m9893a(eVar);
    }

    public void setOnViewTapListener(OnViewTapListener jVar) {
        this.f14874a.m9888a(jVar);
    }

    public void setOnViewDragListener(OnViewDragListener iVar) {
        this.f14874a.m9889a(iVar);
    }

    public void setScale(float f) {
        this.f14874a.m9866f(f);
    }

    public void setZoomTransitionDuration(int i) {
        this.f14874a.m9903a(i);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f14874a.m9899a(onDoubleTapListener);
    }

    public void setOnScaleChangeListener(OnScaleChangedListener gVar) {
        this.f14874a.m9891a(gVar);
    }

    public void setOnSingleFlingListener(OnSingleFlingListener hVar) {
        this.f14874a.m9890a(hVar);
    }
}
