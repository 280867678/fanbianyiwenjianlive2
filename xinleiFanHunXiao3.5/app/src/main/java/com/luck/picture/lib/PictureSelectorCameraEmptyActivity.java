package com.luck.picture.lib;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.immersive.ImmersiveManage;
import com.luck.picture.lib.listener.OnCallbackListener;
import com.luck.picture.lib.listener.OnCustomCameraInterfaceListener;
import com.luck.picture.lib.listener.OnResultCallbackListener;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.tools.BitmapUtils;
import com.luck.picture.lib.tools.MediaUtils;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.luck.picture.lib.tools.ToastUtils;
import com.luck.picture.lib.tools.ValueOf;
import com.yalantis1.ucrop1.UCrop;
import com.yanzhenjie.permission.runtime.Permission;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class PictureSelectorCameraEmptyActivity extends PictureBaseActivity {
    @Override // com.luck.picture.lib.PictureBaseActivity
    public void immersive() {
        ImmersiveManage.immersiveAboveAPI23(this, ContextCompat.getColor(this, C3201R.C3203color.picture_color_transparent), ContextCompat.getColor(this, C3201R.C3203color.picture_color_transparent), this.openWhiteStatusBar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig == null) {
            closeActivity();
        } else if (!pictureSelectionConfig.isUseCustomCamera) {
            if (bundle == null) {
                if (!PermissionChecker.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) || !PermissionChecker.checkSelfPermission(this, Permission.WRITE_EXTERNAL_STORAGE)) {
                    PermissionChecker.requestPermissions(this, new String[]{Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE}, 1);
                } else {
                    OnCustomCameraInterfaceListener onCustomCameraInterfaceListener = PictureSelectionConfig.onCustomCameraInterfaceListener;
                    if (onCustomCameraInterfaceListener == null) {
                        onTakePhoto();
                    } else if (this.config.chooseMode == 2) {
                        onCustomCameraInterfaceListener.onCameraClick(getContext(), this.config, 2);
                    } else {
                        onCustomCameraInterfaceListener.onCameraClick(getContext(), this.config, 1);
                    }
                }
            }
            setTheme(C3201R.C3209style.Picture_Theme_Translucent);
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public int getResourceId() {
        return C3201R.C3207layout.picture_empty;
    }

    private void onTakePhoto() {
        if (PermissionChecker.checkSelfPermission(this, Permission.CAMERA)) {
            boolean z = true;
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig != null && pictureSelectionConfig.isUseCustomCamera) {
                z = PermissionChecker.checkSelfPermission(this, Permission.RECORD_AUDIO);
            }
            if (z) {
                startCamera();
            } else {
                PermissionChecker.requestPermissions(this, new String[]{Permission.RECORD_AUDIO}, 4);
            }
        } else {
            PermissionChecker.requestPermissions(this, new String[]{Permission.CAMERA}, 2);
        }
    }

    private void startCamera() {
        int i = this.config.chooseMode;
        if (i == 0 || i == 1) {
            startOpenCamera();
        } else if (i == 2) {
            startOpenCameraVideo();
        } else if (i == 3) {
            startOpenCameraAudio();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        OnResultCallbackListener onResultCallbackListener;
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 69) {
                singleCropHandleResult(intent);
            } else if (i == 909) {
                dispatchHandleCamera(intent);
            }
        } else if (i2 == 0) {
            if (!(this.config == null || (onResultCallbackListener = PictureSelectionConfig.listener) == null)) {
                onResultCallbackListener.onCancel();
            }
            closeActivity();
        } else if (i2 == 96 && intent != null) {
            ToastUtils.m1314s(getContext(), ((Throwable) intent.getSerializableExtra(UCrop.EXTRA_ERROR)).getMessage());
        }
    }

    protected void singleCropHandleResult(Intent intent) {
        int i;
        if (intent != null) {
            final ArrayList arrayList = new ArrayList();
            Uri output = UCrop.getOutput(intent);
            if (output != null) {
                String path = output.getPath();
                boolean isEmpty = TextUtils.isEmpty(path);
                PictureSelectionConfig pictureSelectionConfig = this.config;
                LocalMedia localMedia = new LocalMedia(pictureSelectionConfig.cameraPath, 0L, false, pictureSelectionConfig.isCamera ? 1 : 0, 0, pictureSelectionConfig.chooseMode);
                if (SdkVersionUtils.checkedAndroid_Q()) {
                    int lastIndexOf = this.config.cameraPath.lastIndexOf("/") + 1;
                    localMedia.setId(lastIndexOf > 0 ? ValueOf.toLong(this.config.cameraPath.substring(lastIndexOf)) : -1L);
                    localMedia.setAndroidQToPath(path);
                    if (!isEmpty) {
                        localMedia.setSize(new File(path).length());
                    } else if (PictureMimeType.isContent(this.config.cameraPath)) {
                        String path2 = PictureFileUtils.getPath(this, Uri.parse(this.config.cameraPath));
                        localMedia.setSize(!TextUtils.isEmpty(path2) ? new File(path2).length() : 0L);
                    } else {
                        localMedia.setSize(new File(this.config.cameraPath).length());
                    }
                } else {
                    localMedia.setId(System.currentTimeMillis());
                    localMedia.setSize(new File(isEmpty ? localMedia.getPath() : path).length());
                }
                localMedia.setCut(!isEmpty);
                localMedia.setCutPath(path);
                localMedia.setMimeType(PictureMimeType.getImageMimeType(path));
                localMedia.setOrientation(-1);
                int i2 = 0;
                if (PictureMimeType.isContent(localMedia.getPath())) {
                    if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                        int[] videoSizeForUri = MediaUtils.getVideoSizeForUri(getContext(), Uri.parse(localMedia.getPath()));
                        i2 = videoSizeForUri[0];
                        i = videoSizeForUri[1];
                    } else {
                        if (PictureMimeType.isHasImage(localMedia.getMimeType())) {
                            int[] imageSizeForUri = MediaUtils.getImageSizeForUri(getContext(), Uri.parse(localMedia.getPath()));
                            i2 = imageSizeForUri[0];
                            i = imageSizeForUri[1];
                        }
                        i = 0;
                    }
                    localMedia.setWidth(i2);
                    localMedia.setHeight(i);
                    Context context = getContext();
                    PictureSelectionConfig pictureSelectionConfig2 = this.config;
                    MediaUtils.setOrientationAsynchronous(context, localMedia, pictureSelectionConfig2.isAndroidQChangeWH, pictureSelectionConfig2.isAndroidQChangeVideoWH, new OnCallbackListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorCameraEmptyActivity$mzXyoSVEUUfM--xYhCR3_j-ZlwU
                        @Override // com.luck.picture.lib.listener.OnCallbackListener
                        public final void onCall(Object obj) {
                            PictureSelectorCameraEmptyActivity.this.m1316x8d863898(arrayList, (LocalMedia) obj);
                        }
                    });
                }
                if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                    int[] videoSizeForUrl = MediaUtils.getVideoSizeForUrl(localMedia.getPath());
                    i2 = videoSizeForUrl[0];
                    i = videoSizeForUrl[1];
                } else {
                    if (PictureMimeType.isHasImage(localMedia.getMimeType())) {
                        int[] imageSizeForUrl = MediaUtils.getImageSizeForUrl(localMedia.getPath());
                        i2 = imageSizeForUrl[0];
                        i = imageSizeForUrl[1];
                    }
                    i = 0;
                }
                localMedia.setWidth(i2);
                localMedia.setHeight(i);
                Context context2 = getContext();
                PictureSelectionConfig pictureSelectionConfig22 = this.config;
                MediaUtils.setOrientationAsynchronous(context2, localMedia, pictureSelectionConfig22.isAndroidQChangeWH, pictureSelectionConfig22.isAndroidQChangeVideoWH, new OnCallbackListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorCameraEmptyActivity$mzXyoSVEUUfM--xYhCR3_j-ZlwU
                    @Override // com.luck.picture.lib.listener.OnCallbackListener
                    public final void onCall(Object obj) {
                        PictureSelectorCameraEmptyActivity.this.m1316x8d863898(arrayList, (LocalMedia) obj);
                    }
                });
            }
        }
    }

    /* renamed from: lambda$singleCropHandleResult$0$PictureSelectorCameraEmptyActivity */
    public /* synthetic */ void m1316x8d863898(List list, LocalMedia localMedia) {
        list.add(localMedia);
        handlerResult(list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void dispatchHandleCamera(final Intent intent) {
        final boolean z = this.config.chooseMode == PictureMimeType.ofAudio();
        PictureSelectionConfig pictureSelectionConfig = this.config;
        pictureSelectionConfig.cameraPath = z ? getAudioPath(intent) : pictureSelectionConfig.cameraPath;
        if (!TextUtils.isEmpty(this.config.cameraPath)) {
            showPleaseDialog();
            PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<LocalMedia>() { // from class: com.luck.picture.lib.PictureSelectorCameraEmptyActivity.1
                @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
                public LocalMedia doInBackground() {
                    LocalMedia localMedia = new LocalMedia();
                    String str = z ? "audio/mpeg" : "";
                    int[] iArr = new int[2];
                    long j = 0;
                    if (!z) {
                        if (PictureMimeType.isContent(PictureSelectorCameraEmptyActivity.this.config.cameraPath)) {
                            String path = PictureFileUtils.getPath(PictureSelectorCameraEmptyActivity.this.getContext(), Uri.parse(PictureSelectorCameraEmptyActivity.this.config.cameraPath));
                            if (!TextUtils.isEmpty(path)) {
                                File file = new File(path);
                                str = PictureMimeType.getMimeType(PictureSelectorCameraEmptyActivity.this.config.cameraMimeType);
                                localMedia.setSize(file.length());
                            }
                            if (PictureMimeType.isHasImage(str)) {
                                iArr = MediaUtils.getImageSizeForUrlToAndroidQ(PictureSelectorCameraEmptyActivity.this.getContext(), PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                            } else if (PictureMimeType.isHasVideo(str)) {
                                iArr = MediaUtils.getVideoSizeForUri(PictureSelectorCameraEmptyActivity.this.getContext(), Uri.parse(PictureSelectorCameraEmptyActivity.this.config.cameraPath));
                                j = MediaUtils.extractDuration(PictureSelectorCameraEmptyActivity.this.getContext(), SdkVersionUtils.checkedAndroid_Q(), PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                            }
                            int lastIndexOf = PictureSelectorCameraEmptyActivity.this.config.cameraPath.lastIndexOf("/") + 1;
                            localMedia.setId(lastIndexOf > 0 ? ValueOf.toLong(PictureSelectorCameraEmptyActivity.this.config.cameraPath.substring(lastIndexOf)) : -1L);
                            localMedia.setRealPath(path);
                            Intent intent2 = intent;
                            localMedia.setAndroidQToPath(intent2 != null ? intent2.getStringExtra(PictureConfig.EXTRA_MEDIA_PATH) : null);
                        } else {
                            File file2 = new File(PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                            String mimeType = PictureMimeType.getMimeType(PictureSelectorCameraEmptyActivity.this.config.cameraMimeType);
                            localMedia.setSize(file2.length());
                            if (PictureMimeType.isHasImage(mimeType)) {
                                BitmapUtils.rotateImage(PictureFileUtils.readPictureDegree(PictureSelectorCameraEmptyActivity.this.getContext(), PictureSelectorCameraEmptyActivity.this.config.cameraPath), PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                                iArr = MediaUtils.getImageSizeForUrl(PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                            } else if (PictureMimeType.isHasVideo(mimeType)) {
                                iArr = MediaUtils.getVideoSizeForUrl(PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                                j = MediaUtils.extractDuration(PictureSelectorCameraEmptyActivity.this.getContext(), SdkVersionUtils.checkedAndroid_Q(), PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                            }
                            localMedia.setId(System.currentTimeMillis());
                            str = mimeType;
                        }
                        localMedia.setPath(PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                        localMedia.setDuration(j);
                        localMedia.setMimeType(str);
                        localMedia.setWidth(iArr[0]);
                        localMedia.setHeight(iArr[1]);
                        if (!SdkVersionUtils.checkedAndroid_Q() || !PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                            localMedia.setParentFolderName("Camera");
                        } else {
                            localMedia.setParentFolderName(Environment.DIRECTORY_MOVIES);
                        }
                        localMedia.setChooseModel(PictureSelectorCameraEmptyActivity.this.config.chooseMode);
                        localMedia.setBucketId(MediaUtils.getCameraFirstBucketId(PictureSelectorCameraEmptyActivity.this.getContext()));
                        Context context = PictureSelectorCameraEmptyActivity.this.getContext();
                        PictureSelectionConfig pictureSelectionConfig2 = PictureSelectorCameraEmptyActivity.this.config;
                        MediaUtils.setOrientationSynchronous(context, localMedia, pictureSelectionConfig2.isAndroidQChangeWH, pictureSelectionConfig2.isAndroidQChangeVideoWH);
                    }
                    return localMedia;
                }

                public void onSuccess(LocalMedia localMedia) {
                    int dCIMLastImageId;
                    PictureSelectorCameraEmptyActivity.this.dismissDialog();
                    if (!SdkVersionUtils.checkedAndroid_Q()) {
                        PictureSelectorCameraEmptyActivity pictureSelectorCameraEmptyActivity = PictureSelectorCameraEmptyActivity.this;
                        PictureSelectionConfig pictureSelectionConfig2 = pictureSelectorCameraEmptyActivity.config;
                        if (pictureSelectionConfig2.isFallbackVersion3) {
                            new PictureMediaScannerConnection(pictureSelectorCameraEmptyActivity.getContext(), PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                        } else {
                            pictureSelectorCameraEmptyActivity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(pictureSelectionConfig2.cameraPath))));
                        }
                    }
                    PictureSelectorCameraEmptyActivity.this.dispatchCameraHandleResult(localMedia);
                    if (!SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isHasImage(localMedia.getMimeType()) && (dCIMLastImageId = MediaUtils.getDCIMLastImageId(PictureSelectorCameraEmptyActivity.this.getContext())) != -1) {
                        MediaUtils.removeMedia(PictureSelectorCameraEmptyActivity.this.getContext(), dCIMLastImageId);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchCameraHandleResult(LocalMedia localMedia) {
        boolean isHasImage = PictureMimeType.isHasImage(localMedia.getMimeType());
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (!pictureSelectionConfig.enableCrop || !isHasImage) {
            PictureSelectionConfig pictureSelectionConfig2 = this.config;
            if (!pictureSelectionConfig2.isCompress || !isHasImage || pictureSelectionConfig2.isCheckOriginalImage) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(localMedia);
                onResult(arrayList);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(localMedia);
            compressImage(arrayList2);
            return;
        }
        String str = pictureSelectionConfig.cameraPath;
        pictureSelectionConfig.originalPath = str;
        startCrop(str, localMedia.getMimeType());
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        closeActivity();
                        ToastUtils.m1314s(getContext(), getString(C3201R.string.picture_audio));
                        return;
                    }
                    onTakePhoto();
                }
            } else if (iArr.length <= 0 || iArr[0] != 0) {
                closeActivity();
                ToastUtils.m1314s(getContext(), getString(C3201R.string.picture_camera));
            } else {
                onTakePhoto();
            }
        } else if (iArr.length <= 0 || iArr[0] != 0) {
            ToastUtils.m1314s(getContext(), getString(C3201R.string.picture_jurisdiction));
            closeActivity();
        } else {
            PermissionChecker.requestPermissions(this, new String[]{Permission.CAMERA}, 2);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        closeActivity();
    }
}
