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
    private PhotoViewAttacher f10418a;

    /* renamed from: b */
    private ImageView.ScaleType f10419b;

    /* renamed from: c */
    private int f10420c;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m33697b();
    }

    /* renamed from: b */
    private void m33697b() {
        this.f10418a = new PhotoViewAttacher(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f10419b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f10419b = null;
        }
    }

    public PhotoViewAttacher getAttacher() {
        return this.f10418a;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f10418a.m33629g();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        PhotoViewAttacher kVar = this.f10418a;
        if (kVar == null) {
            this.f10419b = scaleType;
        } else {
            kVar.m33664a(scaleType);
        }
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f10418a.m33622j();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f10418a.m33666a(onLongClickListener);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f10418a.m33667a(onClickListener);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        PhotoViewAttacher kVar = this.f10418a;
        if (kVar != null) {
            kVar.m33624i();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        PhotoViewAttacher kVar = this.f10418a;
        if (kVar != null) {
            kVar.m33624i();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        PhotoViewAttacher kVar = this.f10418a;
        if (kVar != null) {
            kVar.m33624i();
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f10418a.m33624i();
        }
        return frame;
    }

    public void setRotationTo(float f) {
        this.f10418a.m33650b(f);
    }

    public void setRotationBy(float f) {
        this.f10418a.m33643c(f);
    }

    /* renamed from: a */
    public boolean m33703a() {
        return this.f10418a.m33626h();
    }

    public void setZoomable(boolean z) {
        this.f10418a.m33645b(z);
    }

    public RectF getDisplayRect() {
        return this.f10418a.m33651b();
    }

    /* renamed from: a */
    public void m33699a(Matrix matrix) {
        this.f10418a.m33649b(matrix);
    }

    /* renamed from: b */
    public boolean m33696b(Matrix matrix) {
        return this.f10418a.m33671a(matrix);
    }

    /* renamed from: c */
    public void m33695c(Matrix matrix) {
        this.f10418a.m33642c(matrix);
    }

    /* renamed from: d */
    public boolean m33694d(Matrix matrix) {
        return this.f10418a.m33671a(matrix);
    }

    public float getMinimumScale() {
        return this.f10418a.m33644c();
    }

    public void setMinimumScale(float f) {
        this.f10418a.m33639d(f);
    }

    public float getMediumScale() {
        return this.f10418a.m33640d();
    }

    public void setMediumScale(float f) {
        this.f10418a.m33635e(f);
    }

    public float getMaximumScale() {
        return this.f10418a.m33636e();
    }

    public void setMaximumScale(float f) {
        this.f10418a.m33631f(f);
    }

    public float getScale() {
        return this.f10418a.m33632f();
    }

    public void setScale(float f) {
        this.f10418a.m33628g(f);
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f10418a.m33652a(z);
    }

    /* renamed from: a */
    public void m33702a(float f, float f2, float f3) {
        this.f10418a.m33675a(f, f2, f3);
    }

    public void setOnMatrixChangeListener(OnMatrixChangedListener dVar) {
        this.f10418a.m33662a(dVar);
    }

    public void setOnPhotoTapListener(OnPhotoTapListener fVar) {
        this.f10418a.m33660a(fVar);
    }

    public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener eVar) {
        this.f10418a.m33661a(eVar);
    }

    public void setOnViewTapListener(OnViewTapListener jVar) {
        this.f10418a.m33656a(jVar);
    }

    public void setOnViewDragListener(OnViewDragListener iVar) {
        this.f10418a.m33657a(iVar);
    }

    /* renamed from: a */
    public void m33700a(float f, boolean z) {
        this.f10418a.m33673a(f, z);
    }

    /* renamed from: a */
    public void m33701a(float f, float f2, float f3, boolean z) {
        this.f10418a.m33674a(f, f2, f3, z);
    }

    public void setZoomTransitionDuration(int i) {
        this.f10418a.m33672a(i);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f10418a.m33668a(onDoubleTapListener);
    }

    public void setOnScaleChangeListener(OnScaleChangedListener gVar) {
        this.f10418a.m33659a(gVar);
    }

    public void setOnSingleFlingListener(OnSingleFlingListener hVar) {
        this.f10418a.m33658a(hVar);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return m33698a(motionEvent) || super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private boolean m33698a(@NonNull MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        if (action != 0 && action != 5 && action != 261) {
            return false;
        }
        this.f10420c = Math.max(this.f10420c, pointerCount);
        return true;
    }

    public int getMaxTouchCount() {
        return this.f10420c;
    }
}
