package com.lxj.xpopup.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import e.q.c.e.d;
import e.q.c.e.e;
import e.q.c.e.f;
import e.q.c.e.g;
import e.q.c.e.h;
import e.q.c.e.i;
import e.q.c.e.j;
import e.q.c.e.k;

/* loaded from: classes.dex */
public class PhotoView extends AppCompatImageView {

    /* renamed from: b  reason: collision with root package name */
    public k f2896b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView.ScaleType f2897c;

    public PhotoView(Context context) {
        this(context, null);
    }

    public final void a() {
        this.f2896b = new k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f2897c;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f2897c = null;
        }
    }

    public boolean b(Matrix matrix) {
        return this.f2896b.c(matrix);
    }

    public k getAttacher() {
        return this.f2896b;
    }

    public RectF getDisplayRect() {
        return this.f2896b.d();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f2896b.f();
    }

    public float getMaximumScale() {
        return this.f2896b.g();
    }

    public float getMediumScale() {
        return this.f2896b.h();
    }

    public float getMinimumScale() {
        return this.f2896b.i();
    }

    public float getScale() {
        return this.f2896b.j();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f2896b.k();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f2896b.a(z);
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i2, int i3, int i4, int i5) {
        boolean frame = super.setFrame(i2, i3, i4, i5);
        if (frame) {
            this.f2896b.m();
        }
        return frame;
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        k kVar = this.f2896b;
        if (kVar != null) {
            kVar.m();
        }
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i2) {
        super.setImageResource(i2);
        k kVar = this.f2896b;
        if (kVar != null) {
            kVar.m();
        }
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        k kVar = this.f2896b;
        if (kVar != null) {
            kVar.m();
        }
    }

    public void setMaximumScale(float f2) {
        this.f2896b.a(f2);
    }

    public void setMediumScale(float f2) {
        this.f2896b.b(f2);
    }

    public void setMinimumScale(float f2) {
        this.f2896b.c(f2);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f2896b.setOnClickListener(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f2896b.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2896b.setOnLongClickListener(onLongClickListener);
    }

    public void setOnMatrixChangeListener(d dVar) {
        this.f2896b.setOnMatrixChangeListener(dVar);
    }

    public void setOnOutsidePhotoTapListener(e eVar) {
        this.f2896b.setOnOutsidePhotoTapListener(eVar);
    }

    public void setOnPhotoTapListener(f fVar) {
        this.f2896b.setOnPhotoTapListener(fVar);
    }

    public void setOnScaleChangeListener(g gVar) {
        this.f2896b.setOnScaleChangeListener(gVar);
    }

    public void setOnSingleFlingListener(h hVar) {
        this.f2896b.setOnSingleFlingListener(hVar);
    }

    public void setOnViewDragListener(i iVar) {
        this.f2896b.setOnViewDragListener(iVar);
    }

    public void setOnViewTapListener(j jVar) {
        this.f2896b.setOnViewTapListener(jVar);
    }

    public void setRotationBy(float f2) {
        this.f2896b.d(f2);
    }

    public void setRotationTo(float f2) {
        this.f2896b.e(f2);
    }

    public void setScale(float f2) {
        this.f2896b.f(f2);
    }

    public void setScaleLevels(float f2, float f3, float f4) {
        this.f2896b.a(f2, f3, f4);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        k kVar = this.f2896b;
        if (kVar == null) {
            this.f2897c = scaleType;
        } else {
            kVar.a(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i2) {
        this.f2896b.a(i2);
    }

    public void setZoomable(boolean z) {
        this.f2896b.b(z);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setScale(float f2, boolean z) {
        this.f2896b.a(f2, z);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    public void setScale(float f2, float f3, float f4, boolean z) {
        this.f2896b.a(f2, f3, f4, z);
    }

    public void a(Matrix matrix) {
        this.f2896b.b(matrix);
    }
}
