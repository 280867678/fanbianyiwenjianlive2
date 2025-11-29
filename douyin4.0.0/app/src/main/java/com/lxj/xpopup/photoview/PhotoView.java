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
    public View$OnLayoutChangeListenerC4967k f28052a;

    /* renamed from: b */
    private ImageView.ScaleType f28053b;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12944b();
    }

    /* renamed from: b */
    private void m12944b() {
        this.f28052a = new View$OnLayoutChangeListenerC4967k(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f28053b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f28053b = null;
        }
    }

    public View$OnLayoutChangeListenerC4967k getAttacher() {
        return this.f28052a;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f28052a.m12876g();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f28052a.m12869j();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f28052a.m12913a(onLongClickListener);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f28052a.m12914a(onClickListener);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        View$OnLayoutChangeListenerC4967k kVar = this.f28052a;
        if (kVar == null) {
            this.f28053b = scaleType;
        } else {
            kVar.m12911a(scaleType);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        View$OnLayoutChangeListenerC4967k kVar = this.f28052a;
        if (kVar != null) {
            kVar.m12871i();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        View$OnLayoutChangeListenerC4967k kVar = this.f28052a;
        if (kVar != null) {
            kVar.m12871i();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        View$OnLayoutChangeListenerC4967k kVar = this.f28052a;
        if (kVar != null) {
            kVar.m12871i();
        }
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f28052a.m12871i();
        }
        return frame;
    }

    public void setRotationTo(float f) {
        this.f28052a.m12897b(f);
    }

    public void setRotationBy(float f) {
        this.f28052a.m12890c(f);
    }

    /* renamed from: a */
    public boolean m12949a() {
        return this.f28052a.m12873h();
    }

    public void setZoomable(boolean z) {
        this.f28052a.m12892b(z);
    }

    public RectF getDisplayRect() {
        return this.f28052a.m12898b();
    }

    /* renamed from: a */
    public void m12945a(Matrix matrix) {
        this.f28052a.m12896b(matrix);
    }

    /* renamed from: b */
    public boolean m12943b(Matrix matrix) {
        return this.f28052a.m12918a(matrix);
    }

    /* renamed from: c */
    public void m12942c(Matrix matrix) {
        this.f28052a.m12889c(matrix);
    }

    /* renamed from: d */
    public boolean m12941d(Matrix matrix) {
        return this.f28052a.m12918a(matrix);
    }

    public float getMinimumScale() {
        return this.f28052a.m12891c();
    }

    public float getMediumScale() {
        return this.f28052a.m12887d();
    }

    public float getMaximumScale() {
        return this.f28052a.m12883e();
    }

    public float getScale() {
        return this.f28052a.m12879f();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f28052a.m12899a(z);
    }

    public void setMinimumScale(float f) {
        this.f28052a.m12886d(f);
    }

    public void setMediumScale(float f) {
        this.f28052a.m12882e(f);
    }

    public void setMaximumScale(float f) {
        this.f28052a.m12878f(f);
    }

    /* renamed from: a */
    public void m12948a(float f, float f2, float f3) {
        this.f28052a.m12922a(f, f2, f3);
    }

    public void setOnMatrixChangeListener(AbstractC4960d dVar) {
        this.f28052a.m12909a(dVar);
    }

    public void setOnPhotoTapListener(AbstractC4962f fVar) {
        this.f28052a.m12907a(fVar);
    }

    public void setOnOutsidePhotoTapListener(AbstractC4961e eVar) {
        this.f28052a.m12908a(eVar);
    }

    public void setOnViewTapListener(AbstractC4966j jVar) {
        this.f28052a.m12903a(jVar);
    }

    public void setOnViewDragListener(AbstractC4965i iVar) {
        this.f28052a.m12904a(iVar);
    }

    public void setScale(float f) {
        this.f28052a.m12875g(f);
    }

    /* renamed from: a */
    public void m12946a(float f, boolean z) {
        this.f28052a.m12920a(f, z);
    }

    /* renamed from: a */
    public void m12947a(float f, float f2, float f3, boolean z) {
        this.f28052a.m12921a(f, f2, f3, z);
    }

    public void setZoomTransitionDuration(int i) {
        this.f28052a.m12919a(i);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f28052a.m12915a(onDoubleTapListener);
    }

    public void setOnScaleChangeListener(AbstractC4963g gVar) {
        this.f28052a.m12906a(gVar);
    }

    public void setOnSingleFlingListener(AbstractC4964h hVar) {
        this.f28052a.m12905a(hVar);
    }
}
