package androidx.camera.view;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.TextureView.SurfaceTextureListener;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.Preview.SurfaceProvider;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.SurfaceRequest.Result;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.core.content.ContextCompat;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.Executor;

final class TextureViewImplementation extends PreviewViewImplementation {
    private static final String TAG = "TextureViewImpl";
    ListenableFuture<Result> mSurfaceReleaseFuture;
    SurfaceRequest mSurfaceRequest;
    SurfaceTexture mSurfaceTexture;
    TextureView mTextureView;

    TextureViewImplementation() {
    }

    @Nullable
    View getPreview() {
        return this.mTextureView;
    }

    @NonNull
    public SurfaceProvider getSurfaceProvider() {
        return new -$$Lambda$TextureViewImplementation$XgqhEkmrW85l6BejpQN4wcoi9P0();
    }

    public /* synthetic */ void lambda$getSurfaceProvider$1$TextureViewImplementation(SurfaceRequest surfaceRequest) {
        this.mResolution = surfaceRequest.getResolution();
        initializePreview();
        SurfaceRequest surfaceRequest2 = this.mSurfaceRequest;
        if (surfaceRequest2 != null) {
            surfaceRequest2.willNotProvideSurface();
        }
        this.mSurfaceRequest = surfaceRequest;
        surfaceRequest.addRequestCancellationListener(ContextCompat.getMainExecutor(this.mTextureView.getContext()), new -$$Lambda$TextureViewImplementation$5NYN23w3krkEcu8qdO4pYRVHnmQ(this, surfaceRequest));
        tryToProvidePreviewSurface();
    }

    public /* synthetic */ void lambda$getSurfaceProvider$0$TextureViewImplementation(SurfaceRequest surfaceRequest) {
        SurfaceRequest surfaceRequest2 = this.mSurfaceRequest;
        if (surfaceRequest2 != null && surfaceRequest2 == surfaceRequest) {
            this.mSurfaceRequest = null;
            this.mSurfaceReleaseFuture = null;
        }
    }

    public void initializePreview() {
        Preconditions.checkNotNull(this.mParent);
        Preconditions.checkNotNull(this.mResolution);
        this.mTextureView = new TextureView(this.mParent.getContext());
        this.mTextureView.setLayoutParams(new LayoutParams(this.mResolution.getWidth(), this.mResolution.getHeight()));
        this.mTextureView.setSurfaceTextureListener(new SurfaceTextureListener() {
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                i = TextureViewImplementation.this;
                i.mSurfaceTexture = surfaceTexture;
                i.tryToProvidePreviewSurface();
            }

            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                surfaceTexture = new StringBuilder();
                surfaceTexture.append("onSurfaceTextureSizeChanged(width:");
                surfaceTexture.append(i);
                surfaceTexture.append(", height: ");
                surfaceTexture.append(i2);
                surfaceTexture.append(" )");
                Log.d(TextureViewImplementation.TAG, surfaceTexture.toString());
            }

            public boolean onSurfaceTextureDestroyed(final SurfaceTexture surfaceTexture) {
                TextureViewImplementation textureViewImplementation = TextureViewImplementation.this;
                textureViewImplementation.mSurfaceTexture = null;
                if (textureViewImplementation.mSurfaceRequest == null) {
                    ListenableFuture listenableFuture = textureViewImplementation.mSurfaceReleaseFuture;
                    if (listenableFuture != null) {
                        Futures.addCallback(listenableFuture, new FutureCallback<Result>() {
                            public void onSuccess(Result result) {
                                Preconditions.checkState(result.getResultCode() != 3 ? true : null, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                                surfaceTexture.release();
                            }

                            public void onFailure(Throwable th) {
                                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
                            }
                        }, ContextCompat.getMainExecutor(TextureViewImplementation.this.mTextureView.getContext()));
                        return null;
                    }
                }
                return true;
            }
        });
        this.mParent.removeAllViews();
        this.mParent.addView(this.mTextureView);
    }

    void tryToProvidePreviewSurface() {
        Size size = this.mResolution;
        if (size != null) {
            SurfaceTexture surfaceTexture = this.mSurfaceTexture;
            if (surfaceTexture == null) {
                return;
            }
            if (this.mSurfaceRequest != null) {
                surfaceTexture.setDefaultBufferSize(size.getWidth(), this.mResolution.getHeight());
                Surface surface = new Surface(this.mSurfaceTexture);
                ListenableFuture future = CallbackToFutureAdapter.getFuture(new -$$Lambda$TextureViewImplementation$gXACiFKHKklRXpW-l9D1anoNeic(this, surface));
                this.mSurfaceReleaseFuture = future;
                this.mSurfaceReleaseFuture.addListener(new -$$Lambda$TextureViewImplementation$DcccDK6Uc6TT8LKCNr9D4Ob6X30(this, surface, future), ContextCompat.getMainExecutor(this.mTextureView.getContext()));
                this.mSurfaceRequest = null;
                onSurfaceProvided();
            }
        }
    }

    public /* synthetic */ Object lambda$tryToProvidePreviewSurface$2$TextureViewImplementation(Surface surface, Completer completer) throws Exception {
        SurfaceRequest surfaceRequest = this.mSurfaceRequest;
        Executor directExecutor = CameraXExecutors.directExecutor();
        Objects.requireNonNull(completer);
        surfaceRequest.provideSurface(surface, directExecutor, new -$$Lambda$K8R1nxorC_-fhJS80SsYrGI5qJg(completer));
        completer = new StringBuilder();
        completer.append("provideSurface[request=");
        completer.append(this.mSurfaceRequest);
        completer.append(" surface=");
        completer.append(surface);
        completer.append("]");
        return completer.toString();
    }

    public /* synthetic */ void lambda$tryToProvidePreviewSurface$3$TextureViewImplementation(Surface surface, ListenableFuture listenableFuture) {
        surface.release();
        if (this.mSurfaceReleaseFuture == listenableFuture) {
            this.mSurfaceReleaseFuture = null;
        }
    }
}
