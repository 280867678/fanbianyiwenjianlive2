package uk.p611co.senab2.photoview2;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import uk.p611co.senab2.photoview2.View$OnTouchListenerC22295d;

/* renamed from: uk.co.senab2.photoview2.c */
/* loaded from: classes.dex */
public interface AbstractC22290c {

    /* renamed from: b */
    public static final float f67821b = 3.0f;

    /* renamed from: c */
    public static final float f67822c = 1.75f;

    /* renamed from: d */
    public static final float f67823d = 1.0f;

    /* renamed from: e */
    public static final int f67824e = 200;

    /* renamed from: a */
    boolean mo41a(Matrix matrix);

    /* renamed from: b */
    void mo31b(Matrix matrix);

    /* renamed from: b */
    boolean mo33b();

    RectF getDisplayRect();

    AbstractC22290c getIPhotoViewImplementation();

    float getMaximumScale();

    float getMediumScale();

    float getMinimumScale();

    float getScale();

    ImageView.ScaleType getScaleType();

    Bitmap getVisibleRectangleBitmap();

    void setAllowParentInterceptOnEdge(boolean z);

    void setMaximumScale(float f);

    void setMediumScale(float f);

    void setMinimumScale(float f);

    void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener);

    void setOnLongClickListener(View.OnLongClickListener onLongClickListener);

    void setOnMatrixChangeListener(View$OnTouchListenerC22295d.AbstractC22300c cVar);

    void setOnPhotoTapListener(View$OnTouchListenerC22295d.AbstractC22301d dVar);

    void setOnScaleChangeListener(View$OnTouchListenerC22295d.AbstractC22302e eVar);

    void setOnSingleFlingListener(View$OnTouchListenerC22295d.AbstractC22303f fVar);

    void setOnViewTapListener(View$OnTouchListenerC22295d.AbstractC22304g gVar);

    void setRotationBy(float f);

    void setRotationTo(float f);

    void setScale(float f);

    void setScale(float f, float f2, float f3, boolean z);

    void setScale(float f, boolean z);

    void setScaleLevels(float f, float f2, float f3);

    void setScaleType(ImageView.ScaleType scaleType);

    void setZoomTransitionDuration(int i);

    void setZoomable(boolean z);
}
