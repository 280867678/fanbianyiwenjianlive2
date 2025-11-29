package cc.shinichi.library.view.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public class PhotoView extends AppCompatImageView {

    /* renamed from: a */
    private View$OnLayoutChangeListenerC1098k f3326a;

    /* renamed from: b */
    private ImageView.ScaleType f3327b;

    /* renamed from: c */
    private int f3328c;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m69761b();
    }

    /* renamed from: b */
    private void m69761b() {
        this.f3326a = new View$OnLayoutChangeListenerC1098k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f3327b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f3327b = null;
        }
    }

    public View$OnLayoutChangeListenerC1098k getAttacher() {
        return this.f3326a;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f3326a.m69703g();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        View$OnLayoutChangeListenerC1098k kVar = this.f3326a;
        if (kVar == null) {
            this.f3327b = scaleType;
        } else {
            kVar.m69731a(scaleType);
        }
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f3326a.m69696j();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f3326a.setOnLongClickListener(onLongClickListener);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f3326a.setOnClickListener(onClickListener);
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        View$OnLayoutChangeListenerC1098k kVar = this.f3326a;
        if (kVar != null) {
            kVar.m69698i();
        }
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        View$OnLayoutChangeListenerC1098k kVar = this.f3326a;
        if (kVar != null) {
            kVar.m69698i();
        }
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        View$OnLayoutChangeListenerC1098k kVar = this.f3326a;
        if (kVar != null) {
            kVar.m69698i();
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f3326a.m69698i();
        }
        return frame;
    }

    public void setRotationTo(float f) {
        this.f3326a.m69724b(f);
    }

    public void setRotationBy(float f) {
        this.f3326a.m69717c(f);
    }

    /* renamed from: a */
    public boolean m69764a() {
        return this.f3326a.m69700h();
    }

    public void setZoomable(boolean z) {
        this.f3326a.m69719b(z);
    }

    public RectF getDisplayRect() {
        return this.f3326a.m69725b();
    }

    /* renamed from: a */
    public void m69763a(Matrix matrix) {
        this.f3326a.m69723b(matrix);
    }

    /* renamed from: b */
    public boolean m69760b(Matrix matrix) {
        return this.f3326a.m69735a(matrix);
    }

    /* renamed from: c */
    public void m69759c(Matrix matrix) {
        this.f3326a.m69716c(matrix);
    }

    /* renamed from: d */
    public boolean m69758d(Matrix matrix) {
        return this.f3326a.m69735a(matrix);
    }

    public float getMinimumScale() {
        return this.f3326a.m69718c();
    }

    public void setMinimumScale(float f) {
        this.f3326a.m69713d(f);
    }

    public float getMediumScale() {
        return this.f3326a.m69714d();
    }

    public void setMediumScale(float f) {
        this.f3326a.m69709e(f);
    }

    public float getMaximumScale() {
        return this.f3326a.m69710e();
    }

    public void setMaximumScale(float f) {
        this.f3326a.m69705f(f);
    }

    public float getScale() {
        return this.f3326a.m69706f();
    }

    public void setScale(float f) {
        this.f3326a.m69702g(f);
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f3326a.m69726a(z);
    }

    public void setScaleLevels(float f, float f2, float f3) {
        this.f3326a.m69739a(f, f2, f3);
    }

    public void setOnMatrixChangeListener(AbstractC1091d dVar) {
        this.f3326a.setOnMatrixChangeListener(dVar);
    }

    public void setOnPhotoTapListener(AbstractC1093f fVar) {
        this.f3326a.setOnPhotoTapListener(fVar);
    }

    public void setOnOutsidePhotoTapListener(AbstractC1092e eVar) {
        this.f3326a.setOnOutsidePhotoTapListener(eVar);
    }

    public void setOnViewTapListener(AbstractC1097j jVar) {
        this.f3326a.setOnViewTapListener(jVar);
    }

    public void setOnViewDragListener(AbstractC1096i iVar) {
        this.f3326a.setOnViewDragListener(iVar);
    }

    public void setScale(float f, boolean z) {
        this.f3326a.m69737a(f, z);
    }

    public void setScale(float f, float f2, float f3, boolean z) {
        this.f3326a.m69738a(f, f2, f3, z);
    }

    public void setZoomTransitionDuration(int i) {
        this.f3326a.m69736a(i);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f3326a.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnScaleChangeListener(AbstractC1094g gVar) {
        this.f3326a.setOnScaleChangeListener(gVar);
    }

    public void setOnSingleFlingListener(AbstractC1095h hVar) {
        this.f3326a.setOnSingleFlingListener(hVar);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return m69762a(motionEvent) || super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private boolean m69762a(@AbstractC0208af MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        if (action != 0 && action != 5 && action != 261) {
            return false;
        }
        this.f3328c = Math.max(this.f3328c, pointerCount);
        return true;
    }

    public int getMaxTouchCount() {
        return this.f3328c;
    }
}
