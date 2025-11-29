package cc.shinichi.library.view.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes.dex */
public class PhotoView extends AppCompatImageView {

    /* renamed from: a */
    private PhotoViewAttacher f8894a;

    /* renamed from: b */
    private ImageView.ScaleType f8895b;

    /* renamed from: c */
    private int f8896c;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m29840b();
    }

    /* renamed from: b */
    private void m29840b() {
        this.f8894a = new PhotoViewAttacher(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f8895b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f8895b = null;
        }
    }

    public PhotoViewAttacher getAttacher() {
        return this.f8894a;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f8894a.m29772g();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        PhotoViewAttacher kVar = this.f8894a;
        if (kVar == null) {
            this.f8895b = scaleType;
        } else {
            kVar.m29807a(scaleType);
        }
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f8894a.m29765j();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f8894a.m29809a(onLongClickListener);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f8894a.m29810a(onClickListener);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        PhotoViewAttacher kVar = this.f8894a;
        if (kVar != null) {
            kVar.m29767i();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        PhotoViewAttacher kVar = this.f8894a;
        if (kVar != null) {
            kVar.m29767i();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        PhotoViewAttacher kVar = this.f8894a;
        if (kVar != null) {
            kVar.m29767i();
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f8894a.m29767i();
        }
        return frame;
    }

    public void setRotationTo(float f) {
        this.f8894a.m29793b(f);
    }

    public void setRotationBy(float f) {
        this.f8894a.m29786c(f);
    }

    /* renamed from: a */
    public boolean m29846a() {
        return this.f8894a.m29769h();
    }

    public void setZoomable(boolean z) {
        this.f8894a.m29788b(z);
    }

    public RectF getDisplayRect() {
        return this.f8894a.m29794b();
    }

    /* renamed from: a */
    public void m29842a(Matrix matrix) {
        this.f8894a.m29792b(matrix);
    }

    /* renamed from: b */
    public boolean m29839b(Matrix matrix) {
        return this.f8894a.m29814a(matrix);
    }

    /* renamed from: c */
    public void m29838c(Matrix matrix) {
        this.f8894a.m29785c(matrix);
    }

    /* renamed from: d */
    public boolean m29837d(Matrix matrix) {
        return this.f8894a.m29814a(matrix);
    }

    public float getMinimumScale() {
        return this.f8894a.m29787c();
    }

    public void setMinimumScale(float f) {
        this.f8894a.m29782d(f);
    }

    public float getMediumScale() {
        return this.f8894a.m29783d();
    }

    public void setMediumScale(float f) {
        this.f8894a.m29778e(f);
    }

    public float getMaximumScale() {
        return this.f8894a.m29779e();
    }

    public void setMaximumScale(float f) {
        this.f8894a.m29774f(f);
    }

    public float getScale() {
        return this.f8894a.m29775f();
    }

    public void setScale(float f) {
        this.f8894a.m29771g(f);
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f8894a.m29795a(z);
    }

    /* renamed from: a */
    public void m29845a(float f, float f2, float f3) {
        this.f8894a.m29818a(f, f2, f3);
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener dVar) {
        this.f8894a.m29805a(dVar);
    }

    public void setOnPhotoTapListener(OnPhotoTapListener fVar) {
        this.f8894a.m29803a(fVar);
    }

    public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener eVar) {
        this.f8894a.m29804a(eVar);
    }

    public void setOnViewTapListener(OnViewTapListener jVar) {
        this.f8894a.m29799a(jVar);
    }

    public void setOnViewDragListener(OnViewDragListener iVar) {
        this.f8894a.m29800a(iVar);
    }

    /* renamed from: a */
    public void m29843a(float f, boolean z) {
        this.f8894a.m29816a(f, z);
    }

    /* renamed from: a */
    public void m29844a(float f, float f2, float f3, boolean z) {
        this.f8894a.m29817a(f, f2, f3, z);
    }

    public void setZoomTransitionDuration(int i) {
        this.f8894a.m29815a(i);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f8894a.m29811a(onDoubleTapListener);
    }

    public void setOnScaleChangeListener(OnScaleChangedListener gVar) {
        this.f8894a.m29802a(gVar);
    }

    public void setOnSingleFlingListener(OnSingleFlingListener hVar) {
        this.f8894a.m29801a(hVar);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return m29841a(motionEvent) || super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private boolean m29841a(@NonNull MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        if (action != 0 && action != 5 && action != 261) {
            return false;
        }
        this.f8896c = Math.max(this.f8896c, pointerCount);
        return true;
    }

    public int getMaxTouchCount() {
        return this.f8896c;
    }
}
