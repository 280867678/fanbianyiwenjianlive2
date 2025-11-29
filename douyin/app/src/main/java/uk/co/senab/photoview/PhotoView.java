package uk.co.senab.photoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import uk.co.senab.photoview.e;

/* loaded from: classes2.dex */
public class PhotoView extends ImageView implements d {
    private e o0;
    private ImageView.ScaleType p0;

    public PhotoView(Context context) {
        this(context, null);
    }

    @Override // uk.co.senab.photoview.d
    public boolean a() {
        return this.o0.a();
    }

    protected void b() {
        e eVar = this.o0;
        if (eVar == null || eVar.d() == null) {
            this.o0 = new e(this);
        }
        ImageView.ScaleType scaleType = this.p0;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.p0 = null;
        }
    }

    @Override // uk.co.senab.photoview.d
    public RectF getDisplayRect() {
        return this.o0.getDisplayRect();
    }

    @Override // uk.co.senab.photoview.d
    public d getIPhotoViewImplementation() {
        return this.o0;
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.o0.c();
    }

    @Override // uk.co.senab.photoview.d
    public float getMaximumScale() {
        return this.o0.getMaximumScale();
    }

    @Override // uk.co.senab.photoview.d
    public float getMediumScale() {
        return this.o0.getMediumScale();
    }

    @Override // uk.co.senab.photoview.d
    public float getMinimumScale() {
        return this.o0.getMinimumScale();
    }

    @Override // uk.co.senab.photoview.d
    public e.k getOnViewTapListener() {
        return this.o0.getOnViewTapListener();
    }

    @Override // uk.co.senab.photoview.d
    public float getScale() {
        return this.o0.getScale();
    }

    @Override // android.widget.ImageView, uk.co.senab.photoview.d
    public ImageView.ScaleType getScaleType() {
        return this.o0.getScaleType();
    }

    @Override // uk.co.senab.photoview.d
    public Bitmap getVisibleRectangleBitmap() {
        return this.o0.getVisibleRectangleBitmap();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        b();
        super.onAttachedToWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.o0.b();
        this.o0 = null;
        super.onDetachedFromWindow();
    }

    @Override // uk.co.senab.photoview.d
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.o0.setAllowParentInterceptOnEdge(z);
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        e eVar = this.o0;
        if (eVar != null) {
            eVar.f();
        }
        return frame;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        e eVar = this.o0;
        if (eVar != null) {
            eVar.f();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        e eVar = this.o0;
        if (eVar != null) {
            eVar.f();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        e eVar = this.o0;
        if (eVar != null) {
            eVar.f();
        }
    }

    @Override // uk.co.senab.photoview.d
    public void setMaximumScale(float f) {
        this.o0.setMaximumScale(f);
    }

    @Override // uk.co.senab.photoview.d
    public void setMediumScale(float f) {
        this.o0.setMediumScale(f);
    }

    @Override // uk.co.senab.photoview.d
    public void setMinimumScale(float f) {
        this.o0.setMinimumScale(f);
    }

    @Override // uk.co.senab.photoview.d
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.o0.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View, uk.co.senab.photoview.d
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.o0.setOnLongClickListener(onLongClickListener);
    }

    @Override // uk.co.senab.photoview.d
    public void setOnMatrixChangeListener(e.f fVar) {
        this.o0.setOnMatrixChangeListener(fVar);
    }

    @Override // uk.co.senab.photoview.d
    public void setOnPhotoTapListener(e.g gVar) {
        this.o0.setOnPhotoTapListener(gVar);
    }

    @Override // uk.co.senab.photoview.d
    public void setOnRotateListener(e.h hVar) {
        this.o0.setOnRotateListener(hVar);
    }

    @Override // uk.co.senab.photoview.d
    public void setOnScaleChangeListener(e.i iVar) {
        this.o0.setOnScaleChangeListener(iVar);
    }

    @Override // uk.co.senab.photoview.d
    public void setOnSingleFlingListener(e.j jVar) {
        this.o0.setOnSingleFlingListener(jVar);
    }

    @Override // uk.co.senab.photoview.d
    public void setOnViewTapListener(e.k kVar) {
        this.o0.setOnViewTapListener(kVar);
    }

    @Override // uk.co.senab.photoview.d
    public void setRotationBy(float f) {
        this.o0.setRotationBy(f);
    }

    @Override // uk.co.senab.photoview.d
    public void setRotationTo(float f) {
        this.o0.setRotationTo(f);
    }

    @Override // uk.co.senab.photoview.d
    public void setScale(float f) {
        this.o0.setScale(f);
    }

    @Override // android.widget.ImageView, uk.co.senab.photoview.d
    public void setScaleType(ImageView.ScaleType scaleType) {
        e eVar = this.o0;
        if (eVar != null) {
            eVar.setScaleType(scaleType);
        } else {
            this.p0 = scaleType;
        }
    }

    @Override // uk.co.senab.photoview.d
    public void setZoomTransitionDuration(int i) {
        this.o0.setZoomTransitionDuration(i);
    }

    @Override // uk.co.senab.photoview.d
    public void setZoomable(boolean z) {
        this.o0.setZoomable(z);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // uk.co.senab.photoview.d
    public void a(Matrix matrix) {
        this.o0.a(matrix);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        b();
    }

    @Override // uk.co.senab.photoview.d
    public void a(float f, boolean z) {
        this.o0.a(f, z);
    }

    @Override // uk.co.senab.photoview.d
    public void a(float f, float f2, float f3, boolean z) {
        this.o0.a(f, f2, f3, z);
    }

    @Override // uk.co.senab.photoview.d
    public boolean b(Matrix matrix) {
        return this.o0.b(matrix);
    }

    @Override // uk.co.senab.photoview.d
    public void b(float f, float f2, float f3) {
        this.o0.b(f, f2, f3);
    }
}
