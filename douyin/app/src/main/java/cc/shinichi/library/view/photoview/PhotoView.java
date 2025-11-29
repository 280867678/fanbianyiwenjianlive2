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
    private k q0;
    private ImageView.ScaleType r0;
    private int s0;

    public PhotoView(Context context) {
        this(context, null);
    }

    private void b() {
        this.q0 = new k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.r0;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.r0 = null;
        }
    }

    public boolean a() {
        return this.q0.i();
    }

    public boolean c(Matrix matrix) {
        return this.q0.c(matrix);
    }

    public boolean d(Matrix matrix) {
        return this.q0.c(matrix);
    }

    public k getAttacher() {
        return this.q0;
    }

    public RectF getDisplayRect() {
        return this.q0.a();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.q0.b();
    }

    public int getMaxTouchCount() {
        return this.s0;
    }

    public float getMaximumScale() {
        return this.q0.c();
    }

    public float getMediumScale() {
        return this.q0.d();
    }

    public float getMinimumScale() {
        return this.q0.e();
    }

    public float getScale() {
        return this.q0.f();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.q0.g();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return a(motionEvent) || super.onTouchEvent(motionEvent);
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.q0.a(z);
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.q0.j();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        k kVar = this.q0;
        if (kVar != null) {
            kVar.j();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        k kVar = this.q0;
        if (kVar != null) {
            kVar.j();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        k kVar = this.q0;
        if (kVar != null) {
            kVar.j();
        }
    }

    public void setMaximumScale(float f) {
        this.q0.b(f);
    }

    public void setMediumScale(float f) {
        this.q0.c(f);
    }

    public void setMinimumScale(float f) {
        this.q0.d(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.q0.a(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.q0.a(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.q0.a(onLongClickListener);
    }

    public void setOnMatrixChangeListener(d dVar) {
        this.q0.a(dVar);
    }

    public void setOnOutsidePhotoTapListener(e eVar) {
        this.q0.a(eVar);
    }

    public void setOnPhotoTapListener(f fVar) {
        this.q0.a(fVar);
    }

    public void setOnScaleChangeListener(g gVar) {
        this.q0.a(gVar);
    }

    public void setOnSingleFlingListener(h hVar) {
        this.q0.a(hVar);
    }

    public void setOnViewDragListener(i iVar) {
        this.q0.a(iVar);
    }

    public void setOnViewTapListener(j jVar) {
        this.q0.a(jVar);
    }

    public void setRotationBy(float f) {
        this.q0.e(f);
    }

    public void setRotationTo(float f) {
        this.q0.f(f);
    }

    public void setScale(float f) {
        this.q0.g(f);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        k kVar = this.q0;
        if (kVar == null) {
            this.r0 = scaleType;
        } else {
            kVar.a(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.q0.a(i);
    }

    public void setZoomable(boolean z) {
        this.q0.b(z);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(Matrix matrix) {
        this.q0.a(matrix);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }

    public void a(float f, float f2, float f3) {
        this.q0.a(f, f2, f3);
    }

    public void a(float f, boolean z) {
        this.q0.a(f, z);
    }

    public void a(float f, float f2, float f3, boolean z) {
        this.q0.a(f, f2, f3, z);
    }

    private boolean a(@NonNull MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        if (action != 0 && action != 5 && action != 261) {
            return false;
        }
        this.s0 = Math.max(this.s0, pointerCount);
        return true;
    }

    public void b(Matrix matrix) {
        this.q0.b(matrix);
    }
}
