package androidx.camera.view;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.camera.core.Preview.SurfaceProvider;
import androidx.camera.core.SurfaceRequest;
import androidx.core.content.ContextCompat;
import androidx.core.util.Preconditions;

final class SurfaceViewImplementation extends PreviewViewImplementation {
    private static final String TAG = "SurfaceViewImpl";
    private SurfaceProvider mSurfaceProvider = new -$$Lambda$SurfaceViewImplementation$4ioEpZ83zUIKYiZzuIV7VdhLHDU();
    final SurfaceRequestCallback mSurfaceRequestCallback = new SurfaceRequestCallback();
    SurfaceView mSurfaceView;

    class SurfaceRequestCallback implements Callback {
        @Nullable
        private Size mCurrentSurfaceSize;
        @Nullable
        private SurfaceRequest mSurfaceRequest;
        @Nullable
        private Size mTargetSize;
        private boolean mWasSurfaceProvided = null;

        SurfaceRequestCallback() {
        }

        @UiThread
        void setSurfaceRequest(@NonNull SurfaceRequest surfaceRequest) {
            cancelPreviousRequest();
            this.mSurfaceRequest = surfaceRequest;
            surfaceRequest = surfaceRequest.getResolution();
            this.mTargetSize = surfaceRequest;
            if (!tryToComplete()) {
                Log.d(SurfaceViewImplementation.TAG, "Wait for new Surface creation.");
                SurfaceViewImplementation.this.mSurfaceView.getHolder().setFixedSize(surfaceRequest.getWidth(), surfaceRequest.getHeight());
            }
        }

        @UiThread
        private boolean tryToComplete() {
            Surface surface = SurfaceViewImplementation.this.mSurfaceView.getHolder().getSurface();
            if (!canProvideSurface()) {
                return false;
            }
            Log.d(SurfaceViewImplementation.TAG, "Surface set on Preview.");
            this.mSurfaceRequest.provideSurface(surface, ContextCompat.getMainExecutor(SurfaceViewImplementation.this.mSurfaceView.getContext()), -$$Lambda$SurfaceViewImplementation$SurfaceRequestCallback$ylR0NKdu9BLnNlHrGPzfpYLWdGI.INSTANCE);
            this.mWasSurfaceProvided = true;
            SurfaceViewImplementation.this.onSurfaceProvided();
            return true;
        }

        private boolean canProvideSurface() {
            if (this.mSurfaceRequest != null) {
                Size size = this.mTargetSize;
                if (size != null && size.equals(this.mCurrentSurfaceSize)) {
                    return true;
                }
            }
            return false;
        }

        @UiThread
        private void cancelPreviousRequest() {
            if (this.mSurfaceRequest != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Request canceled: ");
                stringBuilder.append(this.mSurfaceRequest);
                Log.d(SurfaceViewImplementation.TAG, stringBuilder.toString());
                this.mSurfaceRequest.willNotProvideSurface();
            }
        }

        @UiThread
        private void invalidateSurface() {
            if (this.mSurfaceRequest != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Surface invalidated ");
                stringBuilder.append(this.mSurfaceRequest);
                Log.d(SurfaceViewImplementation.TAG, stringBuilder.toString());
                this.mSurfaceRequest.getDeferrableSurface().close();
            }
        }

        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            Log.d(SurfaceViewImplementation.TAG, "Surface created.");
        }

        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            surfaceHolder = new StringBuilder();
            surfaceHolder.append("Surface changed. Size: ");
            surfaceHolder.append(i2);
            surfaceHolder.append("x");
            surfaceHolder.append(i3);
            Log.d(SurfaceViewImplementation.TAG, surfaceHolder.toString());
            this.mCurrentSurfaceSize = new Size(i2, i3);
            tryToComplete();
        }

        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            Log.d(SurfaceViewImplementation.TAG, "Surface destroyed.");
            if (this.mWasSurfaceProvided != null) {
                invalidateSurface();
            } else {
                cancelPreviousRequest();
            }
            this.mSurfaceRequest = null;
            this.mCurrentSurfaceSize = null;
            this.mTargetSize = null;
        }
    }

    SurfaceViewImplementation() {
    }

    public /* synthetic */ void lambda$new$1$SurfaceViewImplementation(SurfaceRequest surfaceRequest) {
        this.mResolution = surfaceRequest.getResolution();
        initializePreview();
        this.mSurfaceView.post(new -$$Lambda$SurfaceViewImplementation$3vDax71VxcfBnvHmmtA0r3a0-dQ(this, surfaceRequest));
    }

    public /* synthetic */ void lambda$new$0$SurfaceViewImplementation(SurfaceRequest surfaceRequest) {
        this.mSurfaceRequestCallback.setSurfaceRequest(surfaceRequest);
    }

    void initializePreview() {
        Preconditions.checkNotNull(this.mParent);
        Preconditions.checkNotNull(this.mResolution);
        this.mSurfaceView = new SurfaceView(this.mParent.getContext());
        this.mSurfaceView.setLayoutParams(new LayoutParams(this.mResolution.getWidth(), this.mResolution.getHeight()));
        this.mParent.removeAllViews();
        this.mParent.addView(this.mSurfaceView);
        this.mSurfaceView.getHolder().addCallback(this.mSurfaceRequestCallback);
    }

    @Nullable
    View getPreview() {
        return this.mSurfaceView;
    }

    @NonNull
    public SurfaceProvider getSurfaceProvider() {
        return this.mSurfaceProvider;
    }
}
