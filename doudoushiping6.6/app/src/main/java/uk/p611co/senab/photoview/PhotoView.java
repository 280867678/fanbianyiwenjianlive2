package uk.p611co.senab.photoview;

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
import uk.p611co.senab.photoview.View$OnTouchListenerC22267e;

/* renamed from: uk.co.senab.photoview.PhotoView */
/* loaded from: classes.dex */
public class PhotoView extends ImageView implements AbstractC22266d {

    /* renamed from: e */
    private View$OnTouchListenerC22267e f67723e;

    /* renamed from: f */
    private ImageView.ScaleType f67724f;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        m151b();
    }

    /* renamed from: b */
    protected void m151b() {
        View$OnTouchListenerC22267e eVar = this.f67723e;
        if (eVar == null || eVar.m102c() == null) {
            this.f67723e = new View$OnTouchListenerC22267e(this);
        }
        ImageView.ScaleType scaleType = this.f67724f;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f67724f = null;
        }
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setPhotoViewRotation(float f) {
        this.f67723e.setRotationTo(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setRotationTo(float f) {
        this.f67723e.setRotationTo(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setRotationBy(float f) {
        this.f67723e.setRotationBy(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    /* renamed from: a */
    public boolean mo119a() {
        return this.f67723e.mo119a();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public RectF getDisplayRect() {
        return this.f67723e.getDisplayRect();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public Matrix getDisplayMatrix() {
        return this.f67723e.getDisplayMatrix();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    /* renamed from: b */
    public void mo105b(Matrix matrix) {
        this.f67723e.mo105b(matrix);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    /* renamed from: a */
    public boolean mo114a(Matrix matrix) {
        return this.f67723e.mo114a(matrix);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public float getMinScale() {
        return getMinimumScale();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public float getMinimumScale() {
        return this.f67723e.getMinimumScale();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public float getMidScale() {
        return getMediumScale();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public float getMediumScale() {
        return this.f67723e.getMediumScale();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public float getMaxScale() {
        return getMaximumScale();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public float getMaximumScale() {
        return this.f67723e.getMaximumScale();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public float getScale() {
        return this.f67723e.getScale();
    }

    @Override // android.widget.ImageView, uk.p611co.senab.photoview.AbstractC22266d
    public ImageView.ScaleType getScaleType() {
        return this.f67723e.getScaleType();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f67723e.setAllowParentInterceptOnEdge(z);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public void setMinScale(float f) {
        setMinimumScale(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setMinimumScale(float f) {
        this.f67723e.setMinimumScale(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public void setMidScale(float f) {
        setMediumScale(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setMediumScale(float f) {
        this.f67723e.setMediumScale(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public void setMaxScale(float f) {
        setMaximumScale(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setMaximumScale(float f) {
        this.f67723e.setMaximumScale(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setScaleLevels(float f, float f2, float f3) {
        this.f67723e.setScaleLevels(f, f2, f3);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        View$OnTouchListenerC22267e eVar = this.f67723e;
        if (eVar != null) {
            eVar.m98d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        View$OnTouchListenerC22267e eVar = this.f67723e;
        if (eVar != null) {
            eVar.m98d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        View$OnTouchListenerC22267e eVar = this.f67723e;
        if (eVar != null) {
            eVar.m98d();
        }
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnMatrixChangeListener(View$OnTouchListenerC22267e.AbstractC22272c cVar) {
        this.f67723e.setOnMatrixChangeListener(cVar);
    }

    @Override // android.view.View, uk.p611co.senab.photoview.AbstractC22266d
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f67723e.setOnLongClickListener(onLongClickListener);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnPhotoTapListener(View$OnTouchListenerC22267e.AbstractC22273d dVar) {
        this.f67723e.setOnPhotoTapListener(dVar);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public View$OnTouchListenerC22267e.AbstractC22273d getOnPhotoTapListener() {
        return this.f67723e.getOnPhotoTapListener();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnViewTapListener(View$OnTouchListenerC22267e.AbstractC22276g gVar) {
        this.f67723e.setOnViewTapListener(gVar);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public View$OnTouchListenerC22267e.AbstractC22276g getOnViewTapListener() {
        return this.f67723e.getOnViewTapListener();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setScale(float f) {
        this.f67723e.setScale(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setScale(float f, boolean z) {
        this.f67723e.setScale(f, z);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setScale(float f, float f2, float f3, boolean z) {
        this.f67723e.setScale(f, f2, f3, z);
    }

    @Override // android.widget.ImageView, uk.p611co.senab.photoview.AbstractC22266d
    public void setScaleType(ImageView.ScaleType scaleType) {
        View$OnTouchListenerC22267e eVar = this.f67723e;
        if (eVar != null) {
            eVar.setScaleType(scaleType);
        } else {
            this.f67724f = scaleType;
        }
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setZoomable(boolean z) {
        this.f67723e.setZoomable(z);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public Bitmap getVisibleRectangleBitmap() {
        return this.f67723e.getVisibleRectangleBitmap();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setZoomTransitionDuration(int i) {
        this.f67723e.setZoomTransitionDuration(i);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public AbstractC22266d getIPhotoViewImplementation() {
        return this.f67723e;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f67723e.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnScaleChangeListener(View$OnTouchListenerC22267e.AbstractC22274e eVar) {
        this.f67723e.setOnScaleChangeListener(eVar);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnSingleFlingListener(View$OnTouchListenerC22267e.AbstractC22275f fVar) {
        this.f67723e.setOnSingleFlingListener(fVar);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.f67723e.m107b();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        m151b();
        super.onAttachedToWindow();
    }
}
