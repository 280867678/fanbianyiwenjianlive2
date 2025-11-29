package uk.p361co.senab.photoview;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import uk.p361co.senab.photoview.View$OnTouchListenerC7687e;

/* renamed from: uk.co.senab.photoview.d */
/* loaded from: classes2.dex */
public interface IPhotoView {

    /* renamed from: a */
    public static final float f38093a = 3.0f;

    /* renamed from: b */
    public static final float f38094b = 1.75f;

    /* renamed from: c */
    public static final float f38095c = 1.0f;

    /* renamed from: d */
    public static final int f38096d = 200;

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

    View$OnTouchListenerC7687e.AbstractC7698h getOnViewTapListener();

    float getScale();

    ImageView.ScaleType getScaleType();

    Bitmap getVisibleRectangleBitmap();

    void setAllowParentInterceptOnEdge(boolean z);

    void setMaximumScale(float f);

    void setMediumScale(float f);

    void setMinimumScale(float f);

    void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener);

    void setOnLongClickListener(View.OnLongClickListener onLongClickListener);

    void setOnMatrixChangeListener(View$OnTouchListenerC7687e.AbstractC7693c cVar);

    void setOnPhotoTapListener(View$OnTouchListenerC7687e.AbstractC7694d dVar);

    void setOnRotateListener(View$OnTouchListenerC7687e.AbstractC7695e eVar);

    void setOnScaleChangeListener(View$OnTouchListenerC7687e.AbstractC7696f fVar);

    void setOnSingleFlingListener(View$OnTouchListenerC7687e.AbstractC7697g gVar);

    void setOnViewTapListener(View$OnTouchListenerC7687e.AbstractC7698h hVar);

    void setRotationBy(float f);

    void setRotationTo(float f);

    void setScale(float f);

    void setScaleType(ImageView.ScaleType scaleType);

    void setZoomTransitionDuration(int i);

    void setZoomable(boolean z);
}
