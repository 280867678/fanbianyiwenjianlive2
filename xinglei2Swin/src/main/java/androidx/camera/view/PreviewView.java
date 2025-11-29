package androidx.camera.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnLayoutChangeListener;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.MeteringPointFactory;
import androidx.camera.core.Preview.SurfaceProvider;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.view.preview.transform.PreviewTransform;
import androidx.core.util.Preconditions;

public class PreviewView extends FrameLayout {
    private static final ImplementationMode DEFAULT_IMPL_MODE = ImplementationMode.SURFACE_VIEW;
    @VisibleForTesting
    @Nullable
    PreviewViewImplementation mImplementation;
    private final OnLayoutChangeListener mOnLayoutChangeListener;
    @NonNull
    private ImplementationMode mPreferredImplementationMode;
    @NonNull
    private PreviewTransform mPreviewTransform;

    /* renamed from: androidx.camera.view.PreviewView$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$view$PreviewView$ImplementationMode = new int[ImplementationMode.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = androidx.camera.view.PreviewView.ImplementationMode.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$camera$view$PreviewView$ImplementationMode = r0;
            r0 = $SwitchMap$androidx$camera$view$PreviewView$ImplementationMode;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.camera.view.PreviewView.ImplementationMode.SURFACE_VIEW;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$camera$view$PreviewView$ImplementationMode;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.camera.view.PreviewView.ImplementationMode.TEXTURE_VIEW;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.PreviewView.2.<clinit>():void");
        }
    }

    public enum ImplementationMode {
        SURFACE_VIEW,
        TEXTURE_VIEW
    }

    public enum ScaleType {
        FILL_START,
        FILL_CENTER,
        FILL_END,
        FIT_START,
        FIT_CENTER,
        FIT_END
    }

    public PreviewView(@NonNull Context context) {
        this(context, null);
    }

    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mPreferredImplementationMode = DEFAULT_IMPL_MODE;
        this.mPreviewTransform = new PreviewTransform();
        this.mOnLayoutChangeListener = new OnLayoutChangeListener() {
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                view = PreviewView.this.mImplementation;
                if (view != null) {
                    view.redrawPreview();
                }
            }
        };
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        addOnLayoutChangeListener(this.mOnLayoutChangeListener);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.mOnLayoutChangeListener);
    }

    public void setPreferredImplementationMode(@NonNull ImplementationMode implementationMode) {
        this.mPreferredImplementationMode = implementationMode;
    }

    @NonNull
    public ImplementationMode getPreferredImplementationMode() {
        return this.mPreferredImplementationMode;
    }

    @UiThread
    @NonNull
    public SurfaceProvider createSurfaceProvider(@Nullable CameraInfo cameraInfo) {
        Threads.checkMainThread();
        removeAllViews();
        this.mImplementation = computeImplementation(computeImplementationMode(cameraInfo, this.mPreferredImplementationMode));
        this.mImplementation.init(this, this.mPreviewTransform);
        return this.mImplementation.getSurfaceProvider();
    }

    public void setScaleType(@NonNull ScaleType scaleType) {
        this.mPreviewTransform.setScaleType(scaleType);
        scaleType = this.mImplementation;
        if (scaleType != null) {
            scaleType.redrawPreview();
        }
    }

    @NonNull
    public ScaleType getScaleType() {
        return this.mPreviewTransform.getScaleType();
    }

    @NonNull
    public MeteringPointFactory createMeteringPointFactory(@NonNull CameraSelector cameraSelector) {
        Preconditions.checkNotNull(this.mImplementation);
        return new PreviewViewMeteringPointFactory(getDisplay(), cameraSelector, this.mImplementation.getResolution(), this.mPreviewTransform.getScaleType(), getWidth(), getHeight());
    }

    @NonNull
    private ImplementationMode computeImplementationMode(@Nullable CameraInfo cameraInfo, @NonNull ImplementationMode implementationMode) {
        return (cameraInfo == null || cameraInfo.getImplementationType().equals(CameraInfo.IMPLEMENTATION_TYPE_CAMERA2_LEGACY) != null) ? ImplementationMode.TEXTURE_VIEW : implementationMode;
    }

    @NonNull
    private PreviewViewImplementation computeImplementation(@NonNull ImplementationMode implementationMode) {
        int i = AnonymousClass2.$SwitchMap$androidx$camera$view$PreviewView$ImplementationMode[implementationMode.ordinal()];
        if (i == 1) {
            return new SurfaceViewImplementation();
        }
        if (i == 2) {
            return new TextureViewImplementation();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsupported implementation mode ");
        stringBuilder.append(implementationMode);
        throw new IllegalStateException(stringBuilder.toString());
    }
}
