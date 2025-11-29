package uk.p361co.senab.photoview;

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
import uk.p361co.senab.photoview.View$OnTouchListenerC7687e;

/* renamed from: uk.co.senab.photoview.PhotoView */
/* loaded from: classes2.dex */
public class PhotoView extends ImageView implements IPhotoView {

    /* renamed from: e */
    private View$OnTouchListenerC7687e f38064e;

    /* renamed from: f */
    private ImageView.ScaleType f38065f;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        m103b();
    }

    /* renamed from: b */
    protected void m103b() {
        View$OnTouchListenerC7687e eVar = this.f38064e;
        if (eVar == null || eVar.m40c() == null) {
            this.f38064e = new View$OnTouchListenerC7687e(this);
        }
        ImageView.ScaleType scaleType = this.f38065f;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f38065f = null;
        }
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setRotationTo(float f) {
        this.f38064e.setRotationTo(f);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setRotationBy(float f) {
        this.f38064e.setRotationBy(f);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: a */
    public boolean mo64a() {
        return this.f38064e.mo64a();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public RectF getDisplayRect() {
        return this.f38064e.getDisplayRect();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: b */
    public void mo44b(Matrix matrix) {
        this.f38064e.mo44b(matrix);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: a */
    public boolean mo57a(Matrix matrix) {
        return this.f38064e.mo57a(matrix);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public float getMinimumScale() {
        return this.f38064e.getMinimumScale();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public float getMediumScale() {
        return this.f38064e.getMediumScale();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public float getMaximumScale() {
        return this.f38064e.getMaximumScale();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public float getScale() {
        return this.f38064e.getScale();
    }

    @Override // android.widget.ImageView, uk.p361co.senab.photoview.IPhotoView
    public ImageView.ScaleType getScaleType() {
        return this.f38064e.getScaleType();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f38064e.m28f();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f38064e.setAllowParentInterceptOnEdge(z);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setMinimumScale(float f) {
        this.f38064e.setMinimumScale(f);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setMediumScale(float f) {
        this.f38064e.setMediumScale(f);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setMaximumScale(float f) {
        this.f38064e.setMaximumScale(f);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo61a(float f, float f2, float f3) {
        this.f38064e.mo61a(f, f2, f3);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        View$OnTouchListenerC7687e eVar = this.f38064e;
        if (eVar != null) {
            eVar.m31e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        View$OnTouchListenerC7687e eVar = this.f38064e;
        if (eVar != null) {
            eVar.m31e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        View$OnTouchListenerC7687e eVar = this.f38064e;
        if (eVar != null) {
            eVar.m31e();
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        View$OnTouchListenerC7687e eVar = this.f38064e;
        if (eVar != null) {
            eVar.m31e();
        }
        return frame;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnMatrixChangeListener(View$OnTouchListenerC7687e.AbstractC7693c cVar) {
        this.f38064e.setOnMatrixChangeListener(cVar);
    }

    @Override // android.view.View, uk.p361co.senab.photoview.IPhotoView
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f38064e.setOnLongClickListener(onLongClickListener);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnPhotoTapListener(View$OnTouchListenerC7687e.AbstractC7694d dVar) {
        this.f38064e.setOnPhotoTapListener(dVar);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnRotateListener(View$OnTouchListenerC7687e.AbstractC7695e eVar) {
        this.f38064e.setOnRotateListener(eVar);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public View$OnTouchListenerC7687e.AbstractC7698h getOnViewTapListener() {
        return this.f38064e.getOnViewTapListener();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnViewTapListener(View$OnTouchListenerC7687e.AbstractC7698h hVar) {
        this.f38064e.setOnViewTapListener(hVar);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setScale(float f) {
        this.f38064e.setScale(f);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo58a(float f, boolean z) {
        this.f38064e.mo58a(f, z);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo59a(float f, float f2, float f3, boolean z) {
        this.f38064e.mo59a(f, f2, f3, z);
    }

    @Override // android.widget.ImageView, uk.p361co.senab.photoview.IPhotoView
    public void setScaleType(ImageView.ScaleType scaleType) {
        View$OnTouchListenerC7687e eVar = this.f38064e;
        if (eVar != null) {
            eVar.setScaleType(scaleType);
        } else {
            this.f38065f = scaleType;
        }
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setZoomable(boolean z) {
        this.f38064e.setZoomable(z);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public Bitmap getVisibleRectangleBitmap() {
        return this.f38064e.getVisibleRectangleBitmap();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setZoomTransitionDuration(int i) {
        this.f38064e.setZoomTransitionDuration(i);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public IPhotoView getIPhotoViewImplementation() {
        return this.f38064e;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f38064e.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnScaleChangeListener(View$OnTouchListenerC7687e.AbstractC7696f fVar) {
        this.f38064e.setOnScaleChangeListener(fVar);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnSingleFlingListener(View$OnTouchListenerC7687e.AbstractC7697g gVar) {
        this.f38064e.setOnSingleFlingListener(gVar);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.f38064e.m46b();
        this.f38064e = null;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        m103b();
        super.onAttachedToWindow();
    }
}
