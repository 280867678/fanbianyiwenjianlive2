package com.luck.picture.lib.camera;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.camera.core.ImageCapture.OnImageSavedCallback;
import androidx.camera.core.ImageCapture.OutputFileResults;
import androidx.camera.core.ImageCaptureException;
import com.luck.picture.lib.camera.listener.CameraListener;
import com.luck.picture.lib.camera.listener.ImageCallbackListener;
import com.luck.picture.lib.camera.view.CaptureLayout;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.thread.PictureThreadUtils$SimpleTask;
import com.luck.picture.lib.tools.AndroidQTransformUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import java.io.File;
import java.lang.ref.WeakReference;

class CustomCameraView$MyImageResultCallback implements OnImageSavedCallback {
    private WeakReference<CameraListener> mCameraListenerReference;
    private WeakReference<CaptureLayout> mCaptureLayoutReference;
    private WeakReference<PictureSelectionConfig> mConfigReference;
    private WeakReference<Context> mContextReference;
    private WeakReference<File> mFileReference;
    private WeakReference<ImageCallbackListener> mImageCallbackListenerReference;
    private WeakReference<ImageView> mImagePreviewReference;

    public CustomCameraView$MyImageResultCallback(Context context, PictureSelectionConfig pictureSelectionConfig, File file, ImageView imageView, CaptureLayout captureLayout, ImageCallbackListener imageCallbackListener, CameraListener cameraListener) {
        this.mContextReference = new WeakReference(context);
        this.mConfigReference = new WeakReference(pictureSelectionConfig);
        this.mFileReference = new WeakReference(file);
        this.mImagePreviewReference = new WeakReference(imageView);
        this.mCaptureLayoutReference = new WeakReference(captureLayout);
        this.mImageCallbackListenerReference = new WeakReference(imageCallbackListener);
        this.mCameraListenerReference = new WeakReference(cameraListener);
    }

    public void onImageSaved(@NonNull OutputFileResults outputFileResults) {
        if (!(this.mConfigReference.get() == null || SdkVersionUtils.checkedAndroid_Q() == null || PictureMimeType.isContent(((PictureSelectionConfig) this.mConfigReference.get()).cameraPath) == null)) {
            PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<Boolean>() {
                public Boolean doInBackground() {
                    return Boolean.valueOf(AndroidQTransformUtils.copyPathToDCIM((Context) CustomCameraView$MyImageResultCallback.this.mContextReference.get(), (File) CustomCameraView$MyImageResultCallback.this.mFileReference.get(), Uri.parse(((PictureSelectionConfig) CustomCameraView$MyImageResultCallback.this.mConfigReference.get()).cameraPath)));
                }

                public void onSuccess(Boolean bool) {
                    PictureThreadUtils.cancel(PictureThreadUtils.getIoPool());
                }
            });
        }
        if (!(this.mImageCallbackListenerReference.get() == null || this.mFileReference.get() == null || this.mImagePreviewReference.get() == null)) {
            ((ImageCallbackListener) this.mImageCallbackListenerReference.get()).onLoadImage((File) this.mFileReference.get(), (ImageView) this.mImagePreviewReference.get());
        }
        if (this.mImagePreviewReference.get() != null) {
            ((ImageView) this.mImagePreviewReference.get()).setVisibility(0);
        }
        if (this.mCaptureLayoutReference.get() != null) {
            ((CaptureLayout) this.mCaptureLayoutReference.get()).startTypeBtnAnimator();
        }
    }

    public void onError(@NonNull ImageCaptureException imageCaptureException) {
        if (this.mCameraListenerReference.get() != null) {
            ((CameraListener) this.mCameraListenerReference.get()).onError(imageCaptureException.getImageCaptureError(), imageCaptureException.getMessage(), imageCaptureException.getCause());
        }
    }
}
