package com.luck.picture.lib;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraX;
import androidx.camera.view.CameraView;
import androidx.lifecycle.LifecycleOwner;
import com.luck.picture.lib.camera.CustomCameraView;
import com.luck.picture.lib.camera.listener.CameraListener;
import com.luck.picture.lib.camera.view.CaptureLayout;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.dialog.PictureCustomDialog;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.listener.OnResultCallbackListener;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import com.yanzhenjie.permission.Permission;
import java.io.File;
import java.lang.ref.WeakReference;

public class PictureCustomCameraActivity extends PictureSelectorCameraEmptyActivity {
    private static final String TAG = PictureCustomCameraActivity.class.getSimpleName();
    protected boolean isEnterSetting;
    private CustomCameraView mCameraView;

    public boolean isImmersive() {
        return false;
    }

    protected void onCreate(Bundle bundle) {
        getWindow().setFlags(1024, 1024);
        getWindow().setFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR, BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        getWindow().setFlags(BasePopupFlag.TOUCHABLE, BasePopupFlag.TOUCHABLE);
        if (VERSION.SDK_INT >= 28) {
            LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        getWindow().addFlags(128);
        super.onCreate(bundle);
        bundle = Permission.READ_EXTERNAL_STORAGE;
        boolean checkSelfPermission = PermissionChecker.checkSelfPermission(this, bundle);
        String str = Permission.WRITE_EXTERNAL_STORAGE;
        Object obj = (checkSelfPermission && PermissionChecker.checkSelfPermission(this, str)) ? 1 : null;
        if (obj == null) {
            PermissionChecker.requestPermissions(this, new String[]{bundle, str}, 1);
            return;
        }
        bundle = Permission.CAMERA;
        if (PermissionChecker.checkSelfPermission(this, bundle)) {
            bundle = Permission.RECORD_AUDIO;
            if (PermissionChecker.checkSelfPermission(this, bundle)) {
                createCameraView();
            } else {
                PermissionChecker.requestPermissions(this, new String[]{bundle}, 4);
            }
        } else {
            PermissionChecker.requestPermissions(this, new String[]{bundle}, 2);
        }
    }

    private void createCameraView() {
        if (this.mCameraView == null) {
            this.mCameraView = new CustomCameraView(getContext());
            setContentView(this.mCameraView);
            initView();
        }
    }

    protected void onResume() {
        super.onResume();
        if (this.isEnterSetting) {
            Object obj = (PermissionChecker.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) && PermissionChecker.checkSelfPermission(this, Permission.WRITE_EXTERNAL_STORAGE)) ? 1 : null;
            if (obj == null) {
                showPermissionsDialog(false, getString(R.string.picture_jurisdiction));
            } else if (!PermissionChecker.checkSelfPermission(this, Permission.CAMERA)) {
                showPermissionsDialog(false, getString(R.string.picture_camera));
            } else if (PermissionChecker.checkSelfPermission(this, Permission.RECORD_AUDIO)) {
                createCameraView();
            } else {
                showPermissionsDialog(false, getString(R.string.picture_audio));
            }
            this.isEnterSetting = false;
        }
    }

    protected void initView() {
        this.mCameraView.setPictureSelectionConfig(this.config);
        this.mCameraView.setBindToLifecycle((LifecycleOwner) new WeakReference(this).get());
        int i = this.config.recordVideoSecond;
        if (i > 0) {
            this.mCameraView.setRecordVideoMaxTime(i);
        }
        i = this.config.recordVideoMinSecond;
        if (i > 0) {
            this.mCameraView.setRecordVideoMinTime(i);
        }
        CameraView cameraView = this.mCameraView.getCameraView();
        if (cameraView != null && this.config.isCameraAroundState) {
            cameraView.toggleCamera();
        }
        CaptureLayout captureLayout = this.mCameraView.getCaptureLayout();
        if (captureLayout != null) {
            captureLayout.setButtonFeatures(this.config.buttonFeatures);
        }
        this.mCameraView.setImageCallbackListener(new -$$Lambda$PictureCustomCameraActivity$IsPjvXD-XOh7qOaPNJfnKp6ymRg());
        this.mCameraView.setCameraListener(new CameraListener() {
            public void onPictureSuccess(@NonNull File file) {
                PictureCustomCameraActivity.this.config.cameraMimeType = PictureMimeType.ofImage();
                Intent intent = new Intent();
                intent.putExtra(PictureConfig.EXTRA_MEDIA_PATH, file.getAbsolutePath());
                intent.putExtra(PictureConfig.EXTRA_CONFIG, PictureCustomCameraActivity.this.config);
                file = PictureCustomCameraActivity.this;
                if (file.config.camera) {
                    file.dispatchHandleCamera(intent);
                    return;
                }
                file.setResult(-1, intent);
                PictureCustomCameraActivity.this.onBackPressed();
            }

            public void onRecordSuccess(@NonNull File file) {
                PictureCustomCameraActivity.this.config.cameraMimeType = PictureMimeType.ofVideo();
                Intent intent = new Intent();
                intent.putExtra(PictureConfig.EXTRA_MEDIA_PATH, file.getAbsolutePath());
                intent.putExtra(PictureConfig.EXTRA_CONFIG, PictureCustomCameraActivity.this.config);
                file = PictureCustomCameraActivity.this;
                if (file.config.camera) {
                    file.dispatchHandleCamera(intent);
                    return;
                }
                file.setResult(-1, intent);
                PictureCustomCameraActivity.this.onBackPressed();
            }

            public void onError(int i, @NonNull String str, @Nullable Throwable th) {
                i = PictureCustomCameraActivity.TAG;
                th = new StringBuilder();
                th.append("onError: ");
                th.append(str);
                Log.i(i, th.toString());
            }
        });
        this.mCameraView.setOnClickListener(new -$$Lambda$PictureCustomCameraActivity$d3QBwOQVIvqZ1fx0Hy2pBZxBw7M());
    }

    public /* synthetic */ void lambda$initView$0$PictureCustomCameraActivity(File file, ImageView imageView) {
        if (this.config != null) {
            ImageEngine imageEngine = PictureSelectionConfig.imageEngine;
            if (imageEngine != null && file != null) {
                imageEngine.loadImage(getContext(), file.getAbsolutePath(), imageView);
            }
        }
    }

    public /* synthetic */ void lambda$initView$1$PictureCustomCameraActivity() {
        onBackPressed();
    }

    public void onBackPressed() {
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig != null && pictureSelectionConfig.camera) {
            OnResultCallbackListener onResultCallbackListener = PictureSelectionConfig.listener;
            if (onResultCallbackListener != null) {
                onResultCallbackListener.onCancel();
            }
        }
        closeActivity();
    }

    @SuppressLint({"RestrictedApi"})
    protected void onDestroy() {
        if (this.mCameraView != null) {
            CameraX.unbindAll();
            this.mCameraView = null;
        }
        super.onDestroy();
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        showPermissionsDialog(false, getString(R.string.picture_audio));
                    } else {
                        createCameraView();
                    }
                }
            } else if (iArr.length <= 0 || iArr[0] != 0) {
                showPermissionsDialog(true, getString(R.string.picture_camera));
            } else {
                i = Permission.RECORD_AUDIO;
                if (PermissionChecker.checkSelfPermission(this, i) != null) {
                    createCameraView();
                } else {
                    PermissionChecker.requestPermissions(this, new String[]{i}, 4);
                }
            }
        } else if (iArr.length <= 0 || iArr[0] != 0) {
            showPermissionsDialog(true, getString(R.string.picture_jurisdiction));
        } else {
            PermissionChecker.requestPermissions(this, new String[]{Permission.CAMERA}, 2);
        }
    }

    protected void showPermissionsDialog(boolean z, String str) {
        if (!isFinishing()) {
            z = new PictureCustomDialog(getContext(), R.layout.picture_wind_base_dialog);
            z.setCancelable(false);
            z.setCanceledOnTouchOutside(false);
            Button button = (Button) z.findViewById(R.id.btn_cancel);
            Button button2 = (Button) z.findViewById(R.id.btn_commit);
            button2.setText(getString(R.string.picture_go_setting));
            TextView textView = (TextView) z.findViewById(R.id.tv_content);
            ((TextView) z.findViewById(R.id.tvTitle)).setText(getString(R.string.picture_prompt));
            textView.setText(str);
            button.setOnClickListener(new -$$Lambda$PictureCustomCameraActivity$9Bml8qgkRf9jYn2Ar2EWb6ypSt4(this, z));
            button2.setOnClickListener(new -$$Lambda$PictureCustomCameraActivity$joMwNokskT_x_m_24Xpq3BxwU5U(this, z));
            z.show();
        }
    }

    public /* synthetic */ void lambda$showPermissionsDialog$2$PictureCustomCameraActivity(PictureCustomDialog pictureCustomDialog, View view) {
        if (isFinishing() == null) {
            pictureCustomDialog.dismiss();
        }
        closeActivity();
    }

    public /* synthetic */ void lambda$showPermissionsDialog$3$PictureCustomCameraActivity(PictureCustomDialog pictureCustomDialog, View view) {
        if (isFinishing() == null) {
            pictureCustomDialog.dismiss();
        }
        PermissionChecker.launchAppDetailsSettings(getContext());
        this.isEnterSetting = true;
    }
}
