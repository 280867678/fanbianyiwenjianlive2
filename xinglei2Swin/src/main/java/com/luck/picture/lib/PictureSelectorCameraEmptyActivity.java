package com.luck.picture.lib;

import android.app.Activity;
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
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.thread.PictureThreadUtils$SimpleTask;
import com.luck.picture.lib.tools.BitmapUtils;
import com.luck.picture.lib.tools.MediaUtils;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.luck.picture.lib.tools.ToastUtils;
import com.luck.picture.lib.tools.ValueOf;
import com.yalantis1.ucrop1.UCrop;
import com.yanzhenjie.permission.Permission;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class PictureSelectorCameraEmptyActivity extends PictureBaseActivity {
    public void immersive() {
        ImmersiveManage.immersiveAboveAPI23(this, ContextCompat.getColor(this, R.color.picture_color_transparent), ContextCompat.getColor(this, R.color.picture_color_transparent), this.openWhiteStatusBar);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig == null) {
            closeActivity();
            return;
        }
        if (!pictureSelectionConfig.isUseCustomCamera) {
            if (bundle == null) {
                bundle = Permission.READ_EXTERNAL_STORAGE;
                boolean checkSelfPermission = PermissionChecker.checkSelfPermission(this, bundle);
                String str = Permission.WRITE_EXTERNAL_STORAGE;
                if (checkSelfPermission && PermissionChecker.checkSelfPermission(this, str)) {
                    bundle = PictureSelectionConfig.onCustomCameraInterfaceListener;
                    if (bundle == null) {
                        onTakePhoto();
                    } else if (this.config.chooseMode == 2) {
                        bundle.onCameraClick(getContext(), this.config, 2);
                    } else {
                        bundle.onCameraClick(getContext(), this.config, 1);
                    }
                } else {
                    PermissionChecker.requestPermissions(this, new String[]{bundle, str}, 1);
                }
            }
            setTheme(R.style.Picture_Theme_Translucent);
        }
    }

    public int getResourceId() {
        return R.layout.picture_empty;
    }

    private void onTakePhoto() {
        String str = Permission.CAMERA;
        if (PermissionChecker.checkSelfPermission(this, str)) {
            boolean z = true;
            PictureSelectionConfig pictureSelectionConfig = this.config;
            String str2 = Permission.RECORD_AUDIO;
            if (pictureSelectionConfig != null && pictureSelectionConfig.isUseCustomCamera) {
                z = PermissionChecker.checkSelfPermission(this, str2);
            }
            if (z) {
                startCamera();
                return;
            } else {
                PermissionChecker.requestPermissions(this, new String[]{str2}, 4);
                return;
            }
        }
        PermissionChecker.requestPermissions(this, new String[]{str}, 2);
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

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 69) {
                singleCropHandleResult(intent);
            } else if (i == 909) {
                dispatchHandleCamera(intent);
            }
        } else if (i2 == 0) {
            if (this.config != 0) {
                i = PictureSelectionConfig.listener;
                if (i != 0) {
                    i.onCancel();
                }
            }
            closeActivity();
        } else if (i2 == 96 && intent != null) {
            ToastUtils.s(getContext(), ((Throwable) intent.getSerializableExtra(UCrop.EXTRA_ERROR)).getMessage());
        }
    }

    protected void singleCropHandleResult(Intent intent) {
        if (intent != null) {
            List arrayList = new ArrayList();
            intent = UCrop.getOutput(intent);
            if (intent != null) {
                PictureSelectionConfig pictureSelectionConfig;
                intent = intent.getPath();
                boolean isEmpty = TextUtils.isEmpty(intent);
                PictureSelectionConfig pictureSelectionConfig2 = this.config;
                LocalMedia localMedia = new LocalMedia(pictureSelectionConfig2.cameraPath, 0, false, pictureSelectionConfig2.isCamera, 0, pictureSelectionConfig2.chooseMode);
                if (SdkVersionUtils.checkedAndroid_Q()) {
                    int lastIndexOf = this.config.cameraPath.lastIndexOf("/") + 1;
                    localMedia.setId(lastIndexOf > 0 ? ValueOf.toLong(this.config.cameraPath.substring(lastIndexOf)) : -1);
                    localMedia.setAndroidQToPath(intent);
                    if (!isEmpty) {
                        localMedia.setSize(new File(intent).length());
                    } else if (PictureMimeType.isContent(this.config.cameraPath)) {
                        Object path = PictureFileUtils.getPath(this, Uri.parse(this.config.cameraPath));
                        localMedia.setSize(!TextUtils.isEmpty(path) ? new File(path).length() : 0);
                    } else {
                        localMedia.setSize(new File(this.config.cameraPath).length());
                    }
                } else {
                    localMedia.setId(System.currentTimeMillis());
                    localMedia.setSize(new File(isEmpty ? localMedia.getPath() : intent).length());
                }
                localMedia.setCut(isEmpty ^ true);
                localMedia.setCutPath(intent);
                localMedia.setMimeType(PictureMimeType.getImageMimeType(intent));
                localMedia.setOrientation(-1);
                int i = 0;
                if (PictureMimeType.isContent(localMedia.getPath()) != null) {
                    if (PictureMimeType.isHasVideo(localMedia.getMimeType()) != null) {
                        intent = MediaUtils.getVideoSizeForUri(getContext(), Uri.parse(localMedia.getPath()));
                        i = intent[0];
                        intent = intent[1];
                    } else if (PictureMimeType.isHasImage(localMedia.getMimeType()) != null) {
                        intent = MediaUtils.getImageSizeForUri(getContext(), Uri.parse(localMedia.getPath()));
                        i = intent[0];
                        intent = intent[1];
                    }
                    localMedia.setWidth(i);
                    localMedia.setHeight(intent);
                    intent = getContext();
                    pictureSelectionConfig = this.config;
                    MediaUtils.setOrientationAsynchronous(intent, localMedia, pictureSelectionConfig.isAndroidQChangeWH, pictureSelectionConfig.isAndroidQChangeVideoWH, new -$$Lambda$PictureSelectorCameraEmptyActivity$mzXyoSVEUUfM--xYhCR3_j-ZlwU(this, arrayList));
                }
                if (PictureMimeType.isHasVideo(localMedia.getMimeType()) != null) {
                    intent = MediaUtils.getVideoSizeForUrl(localMedia.getPath());
                    i = intent[0];
                    intent = intent[1];
                } else if (PictureMimeType.isHasImage(localMedia.getMimeType()) != null) {
                    intent = MediaUtils.getImageSizeForUrl(localMedia.getPath());
                    i = intent[0];
                    intent = intent[1];
                }
                localMedia.setWidth(i);
                localMedia.setHeight(intent);
                intent = getContext();
                pictureSelectionConfig = this.config;
                MediaUtils.setOrientationAsynchronous(intent, localMedia, pictureSelectionConfig.isAndroidQChangeWH, pictureSelectionConfig.isAndroidQChangeVideoWH, new -$$Lambda$PictureSelectorCameraEmptyActivity$mzXyoSVEUUfM--xYhCR3_j-ZlwU(this, arrayList));
                intent = null;
                localMedia.setWidth(i);
                localMedia.setHeight(intent);
                intent = getContext();
                pictureSelectionConfig = this.config;
                MediaUtils.setOrientationAsynchronous(intent, localMedia, pictureSelectionConfig.isAndroidQChangeWH, pictureSelectionConfig.isAndroidQChangeVideoWH, new -$$Lambda$PictureSelectorCameraEmptyActivity$mzXyoSVEUUfM--xYhCR3_j-ZlwU(this, arrayList));
            }
        }
    }

    public /* synthetic */ void lambda$singleCropHandleResult$0$PictureSelectorCameraEmptyActivity(List list, LocalMedia localMedia) {
        list.add(localMedia);
        handlerResult(list);
    }

    protected void dispatchHandleCamera(final Intent intent) {
        final boolean z = this.config.chooseMode == PictureMimeType.ofAudio();
        PictureSelectionConfig pictureSelectionConfig = this.config;
        pictureSelectionConfig.cameraPath = z ? getAudioPath(intent) : pictureSelectionConfig.cameraPath;
        if (!TextUtils.isEmpty(this.config.cameraPath)) {
            showPleaseDialog();
            PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<LocalMedia>() {
                public LocalMedia doInBackground() {
                    LocalMedia localMedia = new LocalMedia();
                    String str = z ? "audio/mpeg" : "";
                    int[] iArr = new int[2];
                    long j = 0;
                    if (!z) {
                        String path;
                        File file;
                        if (PictureMimeType.isContent(PictureSelectorCameraEmptyActivity.this.config.cameraPath)) {
                            path = PictureFileUtils.getPath(PictureSelectorCameraEmptyActivity.this.getContext(), Uri.parse(PictureSelectorCameraEmptyActivity.this.config.cameraPath));
                            if (!TextUtils.isEmpty(path)) {
                                file = new File(path);
                                String mimeType = PictureMimeType.getMimeType(PictureSelectorCameraEmptyActivity.this.config.cameraMimeType);
                                localMedia.setSize(file.length());
                                str = mimeType;
                            }
                            if (PictureMimeType.isHasImage(str)) {
                                iArr = MediaUtils.getImageSizeForUrlToAndroidQ(PictureSelectorCameraEmptyActivity.this.getContext(), PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                            } else if (PictureMimeType.isHasVideo(str)) {
                                iArr = MediaUtils.getVideoSizeForUri(PictureSelectorCameraEmptyActivity.this.getContext(), Uri.parse(PictureSelectorCameraEmptyActivity.this.config.cameraPath));
                                j = MediaUtils.extractDuration(PictureSelectorCameraEmptyActivity.this.getContext(), SdkVersionUtils.checkedAndroid_Q(), PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                            }
                            int lastIndexOf = PictureSelectorCameraEmptyActivity.this.config.cameraPath.lastIndexOf("/") + 1;
                            localMedia.setId(lastIndexOf > 0 ? ValueOf.toLong(PictureSelectorCameraEmptyActivity.this.config.cameraPath.substring(lastIndexOf)) : -1);
                            localMedia.setRealPath(path);
                            Intent intent = intent;
                            localMedia.setAndroidQToPath(intent != null ? intent.getStringExtra(PictureConfig.EXTRA_MEDIA_PATH) : null);
                        } else {
                            file = new File(PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                            path = PictureMimeType.getMimeType(PictureSelectorCameraEmptyActivity.this.config.cameraMimeType);
                            localMedia.setSize(file.length());
                            if (PictureMimeType.isHasImage(path)) {
                                BitmapUtils.rotateImage(PictureFileUtils.readPictureDegree(PictureSelectorCameraEmptyActivity.this.getContext(), PictureSelectorCameraEmptyActivity.this.config.cameraPath), PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                                iArr = MediaUtils.getImageSizeForUrl(PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                            } else if (PictureMimeType.isHasVideo(path)) {
                                iArr = MediaUtils.getVideoSizeForUrl(PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                                j = MediaUtils.extractDuration(PictureSelectorCameraEmptyActivity.this.getContext(), SdkVersionUtils.checkedAndroid_Q(), PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                            }
                            localMedia.setId(System.currentTimeMillis());
                            str = path;
                        }
                        localMedia.setPath(PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                        localMedia.setDuration(j);
                        localMedia.setMimeType(str);
                        localMedia.setWidth(iArr[0]);
                        localMedia.setHeight(iArr[1]);
                        if (SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                            localMedia.setParentFolderName(Environment.DIRECTORY_MOVIES);
                        } else {
                            localMedia.setParentFolderName("Camera");
                        }
                        localMedia.setChooseModel(PictureSelectorCameraEmptyActivity.this.config.chooseMode);
                        localMedia.setBucketId(MediaUtils.getCameraFirstBucketId(PictureSelectorCameraEmptyActivity.this.getContext()));
                        Context context = PictureSelectorCameraEmptyActivity.this.getContext();
                        PictureSelectionConfig pictureSelectionConfig = PictureSelectorCameraEmptyActivity.this.config;
                        MediaUtils.setOrientationSynchronous(context, localMedia, pictureSelectionConfig.isAndroidQChangeWH, pictureSelectionConfig.isAndroidQChangeVideoWH);
                    }
                    return localMedia;
                }

                public void onSuccess(LocalMedia localMedia) {
                    PictureSelectorCameraEmptyActivity.this.dismissDialog();
                    if (!SdkVersionUtils.checkedAndroid_Q()) {
                        Activity activity = PictureSelectorCameraEmptyActivity.this;
                        PictureSelectionConfig pictureSelectionConfig = activity.config;
                        if (pictureSelectionConfig.isFallbackVersion3) {
                            PictureMediaScannerConnection pictureMediaScannerConnection = new PictureMediaScannerConnection(activity.getContext(), PictureSelectorCameraEmptyActivity.this.config.cameraPath);
                        } else {
                            activity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(pictureSelectionConfig.cameraPath))));
                        }
                    }
                    PictureSelectorCameraEmptyActivity.this.dispatchCameraHandleResult(localMedia);
                    if (!SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isHasImage(localMedia.getMimeType()) != null) {
                        localMedia = MediaUtils.getDCIMLastImageId(PictureSelectorCameraEmptyActivity.this.getContext());
                        if (localMedia != -1) {
                            MediaUtils.removeMedia(PictureSelectorCameraEmptyActivity.this.getContext(), localMedia);
                        }
                    }
                }
            });
        }
    }

    private void dispatchCameraHandleResult(LocalMedia localMedia) {
        boolean isHasImage = PictureMimeType.isHasImage(localMedia.getMimeType());
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.enableCrop && isHasImage) {
            String str = pictureSelectionConfig.cameraPath;
            pictureSelectionConfig.originalPath = str;
            startCrop(str, localMedia.getMimeType());
            return;
        }
        pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.isCompress && isHasImage && !pictureSelectionConfig.isCheckOriginalImage) {
            List arrayList = new ArrayList();
            arrayList.add(localMedia);
            compressImage(arrayList);
            return;
        }
        arrayList = new ArrayList();
        arrayList.add(localMedia);
        onResult(arrayList);
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        closeActivity();
                        ToastUtils.s(getContext(), getString(R.string.picture_audio));
                        return;
                    }
                    onTakePhoto();
                }
            } else if (iArr.length <= 0 || iArr[0] != 0) {
                closeActivity();
                ToastUtils.s(getContext(), getString(R.string.picture_camera));
            } else {
                onTakePhoto();
            }
        } else if (iArr.length <= 0 || iArr[0] != 0) {
            ToastUtils.s(getContext(), getString(R.string.picture_jurisdiction));
            closeActivity();
        } else {
            PermissionChecker.requestPermissions(this, new String[]{Permission.CAMERA}, 2);
        }
    }

    public void onBackPressed() {
        super.onBackPressed();
        closeActivity();
    }
}
