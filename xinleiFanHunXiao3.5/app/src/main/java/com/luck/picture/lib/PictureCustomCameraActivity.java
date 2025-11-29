package com.luck.picture.lib;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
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
import com.luck.picture.lib.camera.listener.ClickListener;
import com.luck.picture.lib.camera.listener.ImageCallbackListener;
import com.luck.picture.lib.camera.view.CaptureLayout;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.dialog.PictureCustomDialog;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.listener.OnResultCallbackListener;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupFlag;
import com.yanzhenjie.permission.runtime.Permission;
import java.io.File;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class PictureCustomCameraActivity extends PictureSelectorCameraEmptyActivity {
    private static final String TAG = PictureCustomCameraActivity.class.getSimpleName();
    protected boolean isEnterSetting;
    private CustomCameraView mCameraView;

    @Override // com.luck.picture.lib.PictureBaseActivity, android.app.Activity
    public boolean isImmersive() {
        return false;
    }

    @Override // com.luck.picture.lib.PictureSelectorCameraEmptyActivity, com.luck.picture.lib.PictureBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        getWindow().setFlags(1024, 1024);
        getWindow().setFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR, BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        getWindow().setFlags(BasePopupFlag.TOUCHABLE, BasePopupFlag.TOUCHABLE);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        getWindow().addFlags(128);
        super.onCreate(bundle);
        if (!(PermissionChecker.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) && PermissionChecker.checkSelfPermission(this, Permission.WRITE_EXTERNAL_STORAGE))) {
            PermissionChecker.requestPermissions(this, new String[]{Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE}, 1);
        } else if (!PermissionChecker.checkSelfPermission(this, Permission.CAMERA)) {
            PermissionChecker.requestPermissions(this, new String[]{Permission.CAMERA}, 2);
        } else if (PermissionChecker.checkSelfPermission(this, Permission.RECORD_AUDIO)) {
            createCameraView();
        } else {
            PermissionChecker.requestPermissions(this, new String[]{Permission.RECORD_AUDIO}, 4);
        }
    }

    private void createCameraView() {
        if (this.mCameraView == null) {
            this.mCameraView = new CustomCameraView(getContext());
            setContentView(this.mCameraView);
            initView();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.isEnterSetting) {
            if (!(PermissionChecker.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) && PermissionChecker.checkSelfPermission(this, Permission.WRITE_EXTERNAL_STORAGE))) {
                showPermissionsDialog(false, getString(C3201R.string.picture_jurisdiction));
            } else if (!PermissionChecker.checkSelfPermission(this, Permission.CAMERA)) {
                showPermissionsDialog(false, getString(C3201R.string.picture_camera));
            } else if (PermissionChecker.checkSelfPermission(this, Permission.RECORD_AUDIO)) {
                createCameraView();
            } else {
                showPermissionsDialog(false, getString(C3201R.string.picture_audio));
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
        int i2 = this.config.recordVideoMinSecond;
        if (i2 > 0) {
            this.mCameraView.setRecordVideoMinTime(i2);
        }
        CameraView cameraView = this.mCameraView.getCameraView();
        if (cameraView != null && this.config.isCameraAroundState) {
            cameraView.toggleCamera();
        }
        CaptureLayout captureLayout = this.mCameraView.getCaptureLayout();
        if (captureLayout != null) {
            captureLayout.setButtonFeatures(this.config.buttonFeatures);
        }
        this.mCameraView.setImageCallbackListener(new ImageCallbackListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureCustomCameraActivity$IsPjvXD-XOh7qOaPNJfnKp6ymRg
            @Override // com.luck.picture.lib.camera.listener.ImageCallbackListener
            public final void onLoadImage(File file, ImageView imageView) {
                PictureCustomCameraActivity.this.lambda$initView$0$PictureCustomCameraActivity(file, imageView);
            }
        });
        this.mCameraView.setCameraListener(new CameraListener() { // from class: com.luck.picture.lib.PictureCustomCameraActivity.1
            @Override // com.luck.picture.lib.camera.listener.CameraListener
            public void onPictureSuccess(@NonNull File file) {
                PictureCustomCameraActivity.this.config.cameraMimeType = PictureMimeType.ofImage();
                Intent intent = new Intent();
                intent.putExtra(PictureConfig.EXTRA_MEDIA_PATH, file.getAbsolutePath());
                intent.putExtra(PictureConfig.EXTRA_CONFIG, PictureCustomCameraActivity.this.config);
                PictureCustomCameraActivity pictureCustomCameraActivity = PictureCustomCameraActivity.this;
                if (pictureCustomCameraActivity.config.camera) {
                    pictureCustomCameraActivity.dispatchHandleCamera(intent);
                    return;
                }
                pictureCustomCameraActivity.setResult(-1, intent);
                PictureCustomCameraActivity.this.lambda$initView$1$PictureCustomCameraActivity();
            }

            @Override // com.luck.picture.lib.camera.listener.CameraListener
            public void onRecordSuccess(@NonNull File file) {
                PictureCustomCameraActivity.this.config.cameraMimeType = PictureMimeType.ofVideo();
                Intent intent = new Intent();
                intent.putExtra(PictureConfig.EXTRA_MEDIA_PATH, file.getAbsolutePath());
                intent.putExtra(PictureConfig.EXTRA_CONFIG, PictureCustomCameraActivity.this.config);
                PictureCustomCameraActivity pictureCustomCameraActivity = PictureCustomCameraActivity.this;
                if (pictureCustomCameraActivity.config.camera) {
                    pictureCustomCameraActivity.dispatchHandleCamera(intent);
                    return;
                }
                pictureCustomCameraActivity.setResult(-1, intent);
                PictureCustomCameraActivity.this.lambda$initView$1$PictureCustomCameraActivity();
            }

            @Override // com.luck.picture.lib.camera.listener.CameraListener
            public void onError(int i3, @NonNull String str, @Nullable Throwable th) {
                String str2 = PictureCustomCameraActivity.TAG;
                Log.i(str2, "onError: " + str);
            }
        });
        this.mCameraView.setOnClickListener(new ClickListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureCustomCameraActivity$d3QBwOQVIvqZ1fx0Hy2pBZxBw7M
            @Override // com.luck.picture.lib.camera.listener.ClickListener
            public final void onClick() {
                PictureCustomCameraActivity.this.lambda$initView$1$PictureCustomCameraActivity();
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$PictureCustomCameraActivity(File file, ImageView imageView) {
        ImageEngine imageEngine;
        if (this.config != null && (imageEngine = PictureSelectionConfig.imageEngine) != null && file != null) {
            imageEngine.loadImage(getContext(), file.getAbsolutePath(), imageView);
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorCameraEmptyActivity, androidx.activity.ComponentActivity, android.app.Activity
    /* renamed from: onBackPressed */
    public void lambda$initView$1$PictureCustomCameraActivity() {
        OnResultCallbackListener onResultCallbackListener;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (!(pictureSelectionConfig == null || !pictureSelectionConfig.camera || (onResultCallbackListener = PictureSelectionConfig.listener) == null)) {
            onResultCallbackListener.onCancel();
        }
        closeActivity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    @SuppressLint({"RestrictedApi"})
    public void onDestroy() {
        if (this.mCameraView != null) {
            CameraX.unbindAll();
            this.mCameraView = null;
        }
        super.onDestroy();
    }

    @Override // com.luck.picture.lib.PictureSelectorCameraEmptyActivity, com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        showPermissionsDialog(false, getString(C3201R.string.picture_audio));
                    } else {
                        createCameraView();
                    }
                }
            } else if (iArr.length <= 0 || iArr[0] != 0) {
                showPermissionsDialog(true, getString(C3201R.string.picture_camera));
            } else if (PermissionChecker.checkSelfPermission(this, Permission.RECORD_AUDIO)) {
                createCameraView();
            } else {
                PermissionChecker.requestPermissions(this, new String[]{Permission.RECORD_AUDIO}, 4);
            }
        } else if (iArr.length <= 0 || iArr[0] != 0) {
            showPermissionsDialog(true, getString(C3201R.string.picture_jurisdiction));
        } else {
            PermissionChecker.requestPermissions(this, new String[]{Permission.CAMERA}, 2);
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    protected void showPermissionsDialog(boolean z, String str) {
        if (!isFinishing()) {
            final PictureCustomDialog pictureCustomDialog = new PictureCustomDialog(getContext(), C3201R.C3207layout.picture_wind_base_dialog);
            pictureCustomDialog.setCancelable(false);
            pictureCustomDialog.setCanceledOnTouchOutside(false);
            Button button = (Button) pictureCustomDialog.findViewById(C3201R.C3205id.btn_commit);
            button.setText(getString(C3201R.string.picture_go_setting));
            ((TextView) pictureCustomDialog.findViewById(C3201R.C3205id.tvTitle)).setText(getString(C3201R.string.picture_prompt));
            ((TextView) pictureCustomDialog.findViewById(C3201R.C3205id.tv_content)).setText(str);
            ((Button) pictureCustomDialog.findViewById(C3201R.C3205id.btn_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureCustomCameraActivity$9Bml8qgkRf9jYn2Ar2EWb6ypSt4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PictureCustomCameraActivity.this.lambda$showPermissionsDialog$2$PictureCustomCameraActivity(pictureCustomDialog, view);
                }
            });
            button.setOnClickListener(new View.OnClickListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureCustomCameraActivity$joMwNokskT_x_m_24Xpq3BxwU5U
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PictureCustomCameraActivity.this.lambda$showPermissionsDialog$3$PictureCustomCameraActivity(pictureCustomDialog, view);
                }
            });
            pictureCustomDialog.show();
        }
    }

    public /* synthetic */ void lambda$showPermissionsDialog$2$PictureCustomCameraActivity(PictureCustomDialog pictureCustomDialog, View view) {
        if (!isFinishing()) {
            pictureCustomDialog.dismiss();
        }
        closeActivity();
    }

    public /* synthetic */ void lambda$showPermissionsDialog$3$PictureCustomCameraActivity(PictureCustomDialog pictureCustomDialog, View view) {
        if (!isFinishing()) {
            pictureCustomDialog.dismiss();
        }
        PermissionChecker.launchAppDetailsSettings(getContext());
        this.isEnterSetting = true;
    }
}
