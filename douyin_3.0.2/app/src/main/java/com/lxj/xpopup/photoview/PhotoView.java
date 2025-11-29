package com.lxj.xpopup.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes2.dex */
public class PhotoView extends AppCompatImageView {

    /* renamed from: a */
    public View$OnLayoutChangeListenerC4578k f25868a;

    /* renamed from: b */
    private ImageView.ScaleType f25869b;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m10531b();
    }

    /* renamed from: b */
    private void m10531b() {
        this.f25868a = new View$OnLayoutChangeListenerC4578k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f25869b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f25869b = null;
        }
    }

    public View$OnLayoutChangeListenerC4578k getAttacher() {
        return this.f25868a;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f25868a.m10463g();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f25868a.m10456j();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f25868a.m10500a(onLongClickListener);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f25868a.m10501a(onClickListener);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        View$OnLayoutChangeListenerC4578k kVar = this.f25868a;
        if (kVar == null) {
            this.f25869b = scaleType;
        } else {
            kVar.m10498a(scaleType);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        View$OnLayoutChangeListenerC4578k kVar = this.f25868a;
        if (kVar != null) {
            kVar.m10458i();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        View$OnLayoutChangeListenerC4578k kVar = this.f25868a;
        if (kVar != null) {
            kVar.m10458i();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        View$OnLayoutChangeListenerC4578k kVar = this.f25868a;
        if (kVar != null) {
            kVar.m10458i();
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f25868a.m10458i();
        }
        return frame;
    }

    public void setRotationTo(float f) {
        this.f25868a.m10484b(f);
    }

    public void setRotationBy(float f) {
        this.f25868a.m10477c(f);
    }

    /* renamed from: a */
    public boolean m10536a() {
        return this.f25868a.m10460h();
    }

    public void setZoomable(boolean z) {
        this.f25868a.m10479b(z);
    }

    public RectF getDisplayRect() {
        return this.f25868a.m10485b();
    }

    /* renamed from: a */
    public void m10532a(Matrix matrix) {
        this.f25868a.m10483b(matrix);
    }

    /* renamed from: b */
    public boolean m10530b(Matrix matrix) {
        return this.f25868a.m10505a(matrix);
    }

    /* renamed from: c */
    public void m10529c(Matrix matrix) {
        this.f25868a.m10476c(matrix);
    }

    /* renamed from: d */
    public boolean m10528d(Matrix matrix) {
        return this.f25868a.m10505a(matrix);
    }

    public float getMinimumScale() {
        return this.f25868a.m10478c();
    }

    public float getMediumScale() {
        return this.f25868a.m10474d();
    }

    public float getMaximumScale() {
        return this.f25868a.m10470e();
    }

    public float getScale() {
        return this.f25868a.m10466f();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f25868a.m10486a(z);
    }

    public void setMinimumScale(float f) {
        this.f25868a.m10473d(f);
    }

    public void setMediumScale(float f) {
        this.f25868a.m10469e(f);
    }

    public void setMaximumScale(float f) {
        this.f25868a.m10465f(f);
    }

    /* renamed from: a */
    public void m10535a(float f, float f2, float f3) {
        this.f25868a.m10509a(f, f2, f3);
    }

    public void setOnMatrixChangeListener(AbstractC4571d dVar) {
        this.f25868a.m10496a(dVar);
    }

    public void setOnPhotoTapListener(AbstractC4573f fVar) {
        this.f25868a.m10494a(fVar);
    }

    public void setOnOutsidePhotoTapListener(AbstractC4572e eVar) {
        this.f25868a.m10495a(eVar);
    }

    public void setOnViewTapListener(AbstractC4577j jVar) {
        this.f25868a.m10490a(jVar);
    }

    public void setOnViewDragListener(AbstractC4576i iVar) {
        this.f25868a.m10491a(iVar);
    }

    public void setScale(float f) {
        this.f25868a.m10462g(f);
    }

    /* renamed from: a */
    public void m10533a(float f, boolean z) {
        this.f25868a.m10507a(f, z);
    }

    /* renamed from: a */
    public void m10534a(float f, float f2, float f3, boolean z) {
        this.f25868a.m10508a(f, f2, f3, z);
    }

    public void setZoomTransitionDuration(int i) {
        this.f25868a.m10506a(i);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f25868a.m10502a(onDoubleTapListener);
    }

    public void setOnScaleChangeListener(AbstractC4574g gVar) {
        this.f25868a.m10493a(gVar);
    }

    public void setOnSingleFlingListener(AbstractC4575h hVar) {
        this.f25868a.m10492a(hVar);
    }
}
