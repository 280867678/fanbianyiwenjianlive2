package com.lxj.xpopup.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.p004v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import p067e.p273q.p276c.p280e.OnMatrixChangedListener;
import p067e.p273q.p276c.p280e.OnOutsidePhotoTapListener;
import p067e.p273q.p276c.p280e.OnPhotoTapListener;
import p067e.p273q.p276c.p280e.OnScaleChangedListener;
import p067e.p273q.p276c.p280e.OnSingleFlingListener;
import p067e.p273q.p276c.p280e.OnViewDragListener;
import p067e.p273q.p276c.p280e.OnViewTapListener;
import p067e.p273q.p276c.p280e.PhotoViewAttacher;

/* loaded from: classes.dex */
public class PhotoView extends AppCompatImageView {

    /* renamed from: b */
    public PhotoViewAttacher f4183b;

    /* renamed from: c */
    public ImageView.ScaleType f4184c;

    public PhotoView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m18590a() {
        this.f4183b = new PhotoViewAttacher(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f4184c;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f4184c = null;
        }
    }

    /* renamed from: b */
    public boolean m18588b(Matrix matrix) {
        return this.f4183b.m4833c(matrix);
    }

    public PhotoViewAttacher getAttacher() {
        return this.f4183b;
    }

    public RectF getDisplayRect() {
        return this.f4183b.m4831d();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f4183b.m4824f();
    }

    public float getMaximumScale() {
        return this.f4183b.m4821g();
    }

    public float getMediumScale() {
        return this.f4183b.m4819h();
    }

    public float getMinimumScale() {
        return this.f4183b.m4817i();
    }

    public float getScale() {
        return this.f4183b.m4815j();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f4183b.m4813k();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f4183b.m4843a(z);
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f4183b.m4809m();
        }
        return frame;
    }

    @Override // android.support.p004v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        PhotoViewAttacher kVar = this.f4183b;
        if (kVar != null) {
            kVar.m4809m();
        }
    }

    @Override // android.support.p004v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        PhotoViewAttacher kVar = this.f4183b;
        if (kVar != null) {
            kVar.m4809m();
        }
    }

    @Override // android.support.p004v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        PhotoViewAttacher kVar = this.f4183b;
        if (kVar != null) {
            kVar.m4809m();
        }
    }

    public void setMaximumScale(float f) {
        this.f4183b.m4856a(f);
    }

    public void setMediumScale(float f) {
        this.f4183b.m4841b(f);
    }

    public void setMinimumScale(float f) {
        this.f4183b.m4834c(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f4183b.setOnClickListener(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f4183b.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f4183b.setOnLongClickListener(onLongClickListener);
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener dVar) {
        this.f4183b.setOnMatrixChangeListener(dVar);
    }

    public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener eVar) {
        this.f4183b.setOnOutsidePhotoTapListener(eVar);
    }

    public void setOnPhotoTapListener(OnPhotoTapListener fVar) {
        this.f4183b.setOnPhotoTapListener(fVar);
    }

    public void setOnScaleChangeListener(OnScaleChangedListener gVar) {
        this.f4183b.setOnScaleChangeListener(gVar);
    }

    public void setOnSingleFlingListener(OnSingleFlingListener hVar) {
        this.f4183b.setOnSingleFlingListener(hVar);
    }

    public void setOnViewDragListener(OnViewDragListener iVar) {
        this.f4183b.setOnViewDragListener(iVar);
    }

    public void setOnViewTapListener(OnViewTapListener jVar) {
        this.f4183b.setOnViewTapListener(jVar);
    }

    public void setRotationBy(float f) {
        this.f4183b.m4830d(f);
    }

    public void setRotationTo(float f) {
        this.f4183b.m4826e(f);
    }

    public void setScale(float f) {
        this.f4183b.m4823f(f);
    }

    public void setScaleLevels(float f, float f2, float f3) {
        this.f4183b.m4855a(f, f2, f3);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        PhotoViewAttacher kVar = this.f4183b;
        if (kVar == null) {
            this.f4184c = scaleType;
        } else {
            kVar.m4848a(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.f4183b.m4852a(i);
    }

    public void setZoomable(boolean z) {
        this.f4183b.m4836b(z);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setScale(float f, boolean z) {
        this.f4183b.m4853a(f, z);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m18590a();
    }

    public void setScale(float f, float f2, float f3, boolean z) {
        this.f4183b.m4854a(f, f2, f3, z);
    }

    /* renamed from: a */
    public void m18589a(Matrix matrix) {
        this.f4183b.m4840b(matrix);
    }
}
