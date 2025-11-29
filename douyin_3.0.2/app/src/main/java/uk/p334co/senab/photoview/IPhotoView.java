package uk.p334co.senab.photoview;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import uk.p334co.senab.photoview.View$OnTouchListenerC6619e;

/* renamed from: uk.co.senab.photoview.d */
/* loaded from: classes2.dex */
public interface IPhotoView {

    /* renamed from: a */
    public static final float f34575a = 3.0f;

    /* renamed from: b */
    public static final float f34576b = 1.75f;

    /* renamed from: c */
    public static final float f34577c = 1.0f;

    /* renamed from: d */
    public static final int f34578d = 200;

    /* renamed from: a */
    void mo61a(float f, float f2, float f3);

    /* renamed from: a */
    void mo59a(float f, float f2, float f3, boolean z);

    /* renamed from: a */
    void mo58a(float f, boolean z);

    /* renamed from: a */
    boolean mo64a();

    /* renamed from: a */
    boolean mo57a(Matrix matrix);

    /* renamed from: b */
    void mo44b(Matrix matrix);

    RectF getDisplayRect();

    IPhotoView getIPhotoViewImplementation();

    float getMaximumScale();

    float getMediumScale();

    float getMinimumScale();

    View$OnTouchListenerC6619e.AbstractC6630h getOnViewTapListener();

    float getScale();

    ImageView.ScaleType getScaleType();

    Bitmap getVisibleRectangleBitmap();

    void setAllowParentInterceptOnEdge(boolean z);

    void setMaximumScale(float f);

    void setMediumScale(float f);

    void setMinimumScale(float f);

    void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener);

    void setOnLongClickListener(View.OnLongClickListener onLongClickListener);

    void setOnMatrixChangeListener(View$OnTouchListenerC6619e.AbstractC6625c cVar);

    void setOnPhotoTapListener(View$OnTouchListenerC6619e.AbstractC6626d dVar);

    void setOnRotateListener(View$OnTouchListenerC6619e.AbstractC6627e eVar);

    void setOnScaleChangeListener(View$OnTouchListenerC6619e.AbstractC6628f fVar);

    void setOnSingleFlingListener(View$OnTouchListenerC6619e.AbstractC6629g gVar);

    void setOnViewTapListener(View$OnTouchListenerC6619e.AbstractC6630h hVar);

    void setRotationBy(float f);

    void setRotationTo(float f);

    void setScale(float f);

    void setScaleType(ImageView.ScaleType scaleType);

    void setZoomTransitionDuration(int i);

    void setZoomable(boolean z);
}
