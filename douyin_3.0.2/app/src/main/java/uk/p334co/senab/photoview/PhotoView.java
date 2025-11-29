package uk.p334co.senab.photoview;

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
import uk.p334co.senab.photoview.View$OnTouchListenerC6619e;

/* renamed from: uk.co.senab.photoview.PhotoView */
/* loaded from: classes2.dex */
public class PhotoView extends ImageView implements IPhotoView {

    /* renamed from: e */
    private View$OnTouchListenerC6619e f34546e;

    /* renamed from: f */
    private ImageView.ScaleType f34547f;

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
        View$OnTouchListenerC6619e eVar = this.f34546e;
        if (eVar == null || eVar.m40c() == null) {
            this.f34546e = new View$OnTouchListenerC6619e(this);
        }
        ImageView.ScaleType scaleType = this.f34547f;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f34547f = null;
        }
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setRotationTo(float f) {
        this.f34546e.setRotationTo(f);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setRotationBy(float f) {
        this.f34546e.setRotationBy(f);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: a */
    public boolean mo64a() {
        return this.f34546e.mo64a();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public RectF getDisplayRect() {
        return this.f34546e.getDisplayRect();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: b */
    public void mo44b(Matrix matrix) {
        this.f34546e.mo44b(matrix);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: a */
    public boolean mo57a(Matrix matrix) {
        return this.f34546e.mo57a(matrix);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public float getMinimumScale() {
        return this.f34546e.getMinimumScale();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public float getMediumScale() {
        return this.f34546e.getMediumScale();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public float getMaximumScale() {
        return this.f34546e.getMaximumScale();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public float getScale() {
        return this.f34546e.getScale();
    }

    @Override // android.widget.ImageView, uk.p334co.senab.photoview.IPhotoView
    public ImageView.ScaleType getScaleType() {
        return this.f34546e.getScaleType();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f34546e.m28f();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f34546e.setAllowParentInterceptOnEdge(z);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setMinimumScale(float f) {
        this.f34546e.setMinimumScale(f);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setMediumScale(float f) {
        this.f34546e.setMediumScale(f);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setMaximumScale(float f) {
        this.f34546e.setMaximumScale(f);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo61a(float f, float f2, float f3) {
        this.f34546e.mo61a(f, f2, f3);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        View$OnTouchListenerC6619e eVar = this.f34546e;
        if (eVar != null) {
            eVar.m31e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        View$OnTouchListenerC6619e eVar = this.f34546e;
        if (eVar != null) {
            eVar.m31e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        View$OnTouchListenerC6619e eVar = this.f34546e;
        if (eVar != null) {
            eVar.m31e();
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        View$OnTouchListenerC6619e eVar = this.f34546e;
        if (eVar != null) {
            eVar.m31e();
        }
        return frame;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnMatrixChangeListener(View$OnTouchListenerC6619e.AbstractC6625c cVar) {
        this.f34546e.setOnMatrixChangeListener(cVar);
    }

    @Override // android.view.View, uk.p334co.senab.photoview.IPhotoView
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f34546e.setOnLongClickListener(onLongClickListener);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnPhotoTapListener(View$OnTouchListenerC6619e.AbstractC6626d dVar) {
        this.f34546e.setOnPhotoTapListener(dVar);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnRotateListener(View$OnTouchListenerC6619e.AbstractC6627e eVar) {
        this.f34546e.setOnRotateListener(eVar);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public View$OnTouchListenerC6619e.AbstractC6630h getOnViewTapListener() {
        return this.f34546e.getOnViewTapListener();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnViewTapListener(View$OnTouchListenerC6619e.AbstractC6630h hVar) {
        this.f34546e.setOnViewTapListener(hVar);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setScale(float f) {
        this.f34546e.setScale(f);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo58a(float f, boolean z) {
        this.f34546e.mo58a(f, z);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo59a(float f, float f2, float f3, boolean z) {
        this.f34546e.mo59a(f, f2, f3, z);
    }

    @Override // android.widget.ImageView, uk.p334co.senab.photoview.IPhotoView
    public void setScaleType(ImageView.ScaleType scaleType) {
        View$OnTouchListenerC6619e eVar = this.f34546e;
        if (eVar != null) {
            eVar.setScaleType(scaleType);
        } else {
            this.f34547f = scaleType;
        }
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setZoomable(boolean z) {
        this.f34546e.setZoomable(z);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public Bitmap getVisibleRectangleBitmap() {
        return this.f34546e.getVisibleRectangleBitmap();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setZoomTransitionDuration(int i) {
        this.f34546e.setZoomTransitionDuration(i);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public IPhotoView getIPhotoViewImplementation() {
        return this.f34546e;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f34546e.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnScaleChangeListener(View$OnTouchListenerC6619e.AbstractC6628f fVar) {
        this.f34546e.setOnScaleChangeListener(fVar);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnSingleFlingListener(View$OnTouchListenerC6619e.AbstractC6629g gVar) {
        this.f34546e.setOnSingleFlingListener(gVar);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.f34546e.m46b();
        this.f34546e = null;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        m103b();
        super.onAttachedToWindow();
    }
}
