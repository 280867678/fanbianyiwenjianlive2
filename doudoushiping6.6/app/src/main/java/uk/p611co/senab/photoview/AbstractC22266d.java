package uk.p611co.senab.photoview;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import uk.p611co.senab.photoview.View$OnTouchListenerC22267e;

/* renamed from: uk.co.senab.photoview.d */
/* loaded from: classes.dex */
public interface AbstractC22266d {

    /* renamed from: a */
    public static final float f67750a = 3.0f;

    /* renamed from: b */
    public static final float f67751b = 1.75f;

    /* renamed from: c */
    public static final float f67752c = 1.0f;

    /* renamed from: d */
    public static final int f67753d = 200;

    /* renamed from: a */
    boolean mo119a();

    /* renamed from: a */
    boolean mo114a(Matrix matrix);

    /* renamed from: b */
    void mo105b(Matrix matrix);

    Matrix getDisplayMatrix();

    RectF getDisplayRect();

    AbstractC22266d getIPhotoViewImplementation();

    @Deprecated
    float getMaxScale();

    float getMaximumScale();

    float getMediumScale();

    @Deprecated
    float getMidScale();

    @Deprecated
    float getMinScale();

    float getMinimumScale();

    @Deprecated
    View$OnTouchListenerC22267e.AbstractC22273d getOnPhotoTapListener();

    @Deprecated
    View$OnTouchListenerC22267e.AbstractC22276g getOnViewTapListener();

    float getScale();

    ImageView.ScaleType getScaleType();

    Bitmap getVisibleRectangleBitmap();

    void setAllowParentInterceptOnEdge(boolean z);

    @Deprecated
    void setMaxScale(float f);

    void setMaximumScale(float f);

    void setMediumScale(float f);

    @Deprecated
    void setMidScale(float f);

    @Deprecated
    void setMinScale(float f);

    void setMinimumScale(float f);

    void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener);

    void setOnLongClickListener(View.OnLongClickListener onLongClickListener);

    void setOnMatrixChangeListener(View$OnTouchListenerC22267e.AbstractC22272c cVar);

    void setOnPhotoTapListener(View$OnTouchListenerC22267e.AbstractC22273d dVar);

    void setOnScaleChangeListener(View$OnTouchListenerC22267e.AbstractC22274e eVar);

    void setOnSingleFlingListener(View$OnTouchListenerC22267e.AbstractC22275f fVar);

    void setOnViewTapListener(View$OnTouchListenerC22267e.AbstractC22276g gVar);

    void setPhotoViewRotation(float f);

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
