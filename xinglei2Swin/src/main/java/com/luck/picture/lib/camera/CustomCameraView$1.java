package com.luck.picture.lib.camera;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.VideoCapture.OnVideoSavedCallback;
import androidx.camera.view.CameraView.CaptureMode;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.R;
import com.luck.picture.lib.camera.listener.CaptureListener;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.thread.PictureThreadUtils$SimpleTask;
import com.luck.picture.lib.tools.AndroidQTransformUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import java.io.File;

class CustomCameraView$1 implements CaptureListener {
    final /* synthetic */ CustomCameraView this$0;

    public void recordZoom(float f) {
    }

    CustomCameraView$1(CustomCameraView customCameraView) {
        this.this$0 = customCameraView;
    }

    public void takePictures() {
        CustomCameraView.access$000(this.this$0).setVisibility(4);
        CustomCameraView.access$100(this.this$0).setVisibility(4);
        CustomCameraView.access$200(this.this$0).setCaptureMode(CaptureMode.IMAGE);
        File createImageFile = this.this$0.createImageFile();
        if (createImageFile != null) {
            CustomCameraView.access$302(this.this$0, createImageFile);
            CustomCameraView.access$200(this.this$0).takePicture(createImageFile, ContextCompat.getMainExecutor(this.this$0.getContext()), new CustomCameraView$MyImageResultCallback(this.this$0.getContext(), CustomCameraView.access$400(this.this$0), createImageFile, CustomCameraView.access$500(this.this$0), CustomCameraView.access$600(this.this$0), CustomCameraView.access$700(this.this$0), CustomCameraView.access$800(this.this$0)));
        }
    }

    public void recordStart() {
        CustomCameraView.access$000(this.this$0).setVisibility(4);
        CustomCameraView.access$100(this.this$0).setVisibility(4);
        CustomCameraView.access$200(this.this$0).setCaptureMode(CaptureMode.VIDEO);
        CustomCameraView.access$200(this.this$0).startRecording(this.this$0.createVideoFile(), ContextCompat.getMainExecutor(this.this$0.getContext()), new OnVideoSavedCallback() {
            public void onVideoSaved(@NonNull final File file) {
                CustomCameraView.access$902(CustomCameraView$1.this.this$0, file);
                if (CustomCameraView.access$1000(CustomCameraView$1.this.this$0) >= 1500 || !CustomCameraView.access$900(CustomCameraView$1.this.this$0).exists() || !CustomCameraView.access$900(CustomCameraView$1.this.this$0).delete()) {
                    if (SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isContent(CustomCameraView.access$400(CustomCameraView$1.this.this$0).cameraPath)) {
                        PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<Boolean>() {
                            public Boolean doInBackground() {
                                return Boolean.valueOf(AndroidQTransformUtils.copyPathToDCIM(CustomCameraView$1.this.this$0.getContext(), file, Uri.parse(CustomCameraView.access$400(CustomCameraView$1.this.this$0).cameraPath)));
                            }

                            public void onSuccess(Boolean bool) {
                                PictureThreadUtils.cancel(PictureThreadUtils.getIoPool());
                            }
                        });
                    }
                    CustomCameraView.access$1100(CustomCameraView$1.this.this$0).setVisibility(0);
                    CustomCameraView.access$200(CustomCameraView$1.this.this$0).setVisibility(4);
                    if (CustomCameraView.access$1100(CustomCameraView$1.this.this$0).isAvailable() != null) {
                        file = CustomCameraView$1.this.this$0;
                        CustomCameraView.access$1200(file, CustomCameraView.access$900(file));
                    } else {
                        CustomCameraView.access$1100(CustomCameraView$1.this.this$0).setSurfaceTextureListener(CustomCameraView.access$1300(CustomCameraView$1.this.this$0));
                    }
                }
            }

            public void onError(int i, @NonNull String str, @Nullable Throwable th) {
                if (CustomCameraView.access$800(CustomCameraView$1.this.this$0) != null) {
                    CustomCameraView.access$800(CustomCameraView$1.this.this$0).onError(i, str, th);
                }
            }
        });
    }

    public void recordShort(long j) {
        CustomCameraView.access$1002(this.this$0, j);
        CustomCameraView.access$000(this.this$0).setVisibility(0);
        CustomCameraView.access$100(this.this$0).setVisibility(0);
        CustomCameraView.access$600(this.this$0).resetCaptureLayout();
        CustomCameraView.access$600(this.this$0).setTextWithAnimation(this.this$0.getContext().getString(R.string.picture_recording_time_is_short));
        CustomCameraView.access$200(this.this$0).stopRecording();
    }

    public void recordEnd(long j) {
        CustomCameraView.access$1002(this.this$0, j);
        CustomCameraView.access$200(this.this$0).stopRecording();
    }

    public void recordError() {
        if (CustomCameraView.access$800(this.this$0) != null) {
            CustomCameraView.access$800(this.this$0).onError(0, "An unknown error", null);
        }
    }
}
