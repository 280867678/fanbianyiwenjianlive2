package uk.p611co.senab2.photoview2;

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
import uk.p611co.senab2.photoview2.View$OnTouchListenerC22295d;

/* renamed from: uk.co.senab2.photoview2.PhotoView */
/* loaded from: classes.dex */
public class PhotoView extends ImageView implements AbstractC22290c {

    /* renamed from: a */
    private View$OnTouchListenerC22295d f67803a;

    /* renamed from: f */
    private ImageView.ScaleType f67804f;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        m79c();
    }

    /* renamed from: c */
    protected void m79c() {
        View$OnTouchListenerC22295d dVar = this.f67803a;
        if (dVar == null || dVar.m28c() == null) {
            this.f67803a = new View$OnTouchListenerC22295d(this);
        }
        ImageView.ScaleType scaleType = this.f67804f;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f67804f = null;
        }
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setRotationTo(float f) {
        this.f67803a.setRotationTo(f);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setRotationBy(float f) {
        this.f67803a.setRotationBy(f);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    /* renamed from: b */
    public boolean mo33b() {
        return this.f67803a.mo33b();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public RectF getDisplayRect() {
        return this.f67803a.getDisplayRect();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    /* renamed from: b */
    public void mo31b(Matrix matrix) {
        this.f67803a.mo31b(matrix);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    /* renamed from: a */
    public boolean mo41a(Matrix matrix) {
        return this.f67803a.mo41a(matrix);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public float getMinimumScale() {
        return this.f67803a.getMinimumScale();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public float getMediumScale() {
        return this.f67803a.getMediumScale();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public float getMaximumScale() {
        return this.f67803a.getMaximumScale();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public float getScale() {
        return this.f67803a.getScale();
    }

    @Override // android.widget.ImageView, uk.p611co.senab2.photoview2.AbstractC22290c
    public ImageView.ScaleType getScaleType() {
        return this.f67803a.getScaleType();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f67803a.m16g();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f67803a.setAllowParentInterceptOnEdge(z);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setMinimumScale(float f) {
        this.f67803a.setMinimumScale(f);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setMediumScale(float f) {
        this.f67803a.setMediumScale(f);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setMaximumScale(float f) {
        this.f67803a.setMaximumScale(f);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setScaleLevels(float f, float f2, float f3) {
        this.f67803a.setScaleLevels(f, f2, f3);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        View$OnTouchListenerC22295d dVar = this.f67803a;
        if (dVar != null) {
            dVar.m17f();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        View$OnTouchListenerC22295d dVar = this.f67803a;
        if (dVar != null) {
            dVar.m17f();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        View$OnTouchListenerC22295d dVar = this.f67803a;
        if (dVar != null) {
            dVar.m17f();
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        View$OnTouchListenerC22295d dVar = this.f67803a;
        if (dVar != null) {
            dVar.m17f();
        }
        return frame;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnMatrixChangeListener(View$OnTouchListenerC22295d.AbstractC22300c cVar) {
        this.f67803a.setOnMatrixChangeListener(cVar);
    }

    @Override // android.view.View, uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f67803a.setOnLongClickListener(onLongClickListener);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnPhotoTapListener(View$OnTouchListenerC22295d.AbstractC22301d dVar) {
        this.f67803a.setOnPhotoTapListener(dVar);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnViewTapListener(View$OnTouchListenerC22295d.AbstractC22304g gVar) {
        this.f67803a.setOnViewTapListener(gVar);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setScale(float f) {
        this.f67803a.setScale(f);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setScale(float f, boolean z) {
        this.f67803a.setScale(f, z);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setScale(float f, float f2, float f3, boolean z) {
        this.f67803a.setScale(f, f2, f3, z);
    }

    @Override // android.widget.ImageView, uk.p611co.senab2.photoview2.AbstractC22290c
    public void setScaleType(ImageView.ScaleType scaleType) {
        View$OnTouchListenerC22295d dVar = this.f67803a;
        if (dVar != null) {
            dVar.setScaleType(scaleType);
        } else {
            this.f67804f = scaleType;
        }
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setZoomable(boolean z) {
        this.f67803a.setZoomable(z);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public Bitmap getVisibleRectangleBitmap() {
        return this.f67803a.getVisibleRectangleBitmap();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setZoomTransitionDuration(int i) {
        this.f67803a.setZoomTransitionDuration(i);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public AbstractC22290c getIPhotoViewImplementation() {
        return this.f67803a;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f67803a.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnScaleChangeListener(View$OnTouchListenerC22295d.AbstractC22302e eVar) {
        this.f67803a.setOnScaleChangeListener(eVar);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnSingleFlingListener(View$OnTouchListenerC22295d.AbstractC22303f fVar) {
        this.f67803a.setOnSingleFlingListener(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        this.f67803a.m46a();
        this.f67803a.m15h();
        this.f67803a = null;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        m79c();
        super.onAttachedToWindow();
    }

    /* renamed from: d */
    public void m78d() {
        View$OnTouchListenerC22295d dVar = this.f67803a;
        if (dVar != null) {
            dVar.m46a();
            this.f67803a.m15h();
        }
    }
}
