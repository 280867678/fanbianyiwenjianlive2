package com.luck.picture.lib;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.luck.picture.lib.app.PictureAppMaster;
import com.luck.picture.lib.compress.Luban;
import com.luck.picture.lib.compress.OnCompressListener;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.dialog.PictureCustomDialog;
import com.luck.picture.lib.dialog.PictureLoadingDialog;
import com.luck.picture.lib.engine.PictureSelectorEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.immersive.ImmersiveManage;
import com.luck.picture.lib.immersive.NavBarUtils;
import com.luck.picture.lib.language.PictureLanguageUtils;
import com.luck.picture.lib.listener.OnResultCallbackListener;
import com.luck.picture.lib.model.LocalMediaPageLoader;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import com.luck.picture.lib.style.PictureParameterStyle;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.thread.PictureThreadUtils$SimpleTask;
import com.luck.picture.lib.tools.AndroidQTransformUtils;
import com.luck.picture.lib.tools.AttrsUtils;
import com.luck.picture.lib.tools.DateUtils;
import com.luck.picture.lib.tools.DoubleUtils;
import com.luck.picture.lib.tools.MediaUtils;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.luck.picture.lib.tools.StringUtils;
import com.luck.picture.lib.tools.ToastUtils;
import com.luck.picture.lib.tools.VoiceUtils;
import com.yalantis1.ucrop1.UCrop;
import com.yalantis1.ucrop1.UCrop.Options;
import com.yalantis1.ucrop1.model.CutInfo;
import com.yanzhenjie.permission.Permission;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public abstract class PictureBaseActivity extends AppCompatActivity {
    protected int colorPrimary;
    protected int colorPrimaryDark;
    protected PictureSelectionConfig config;
    protected View container;
    private int index = 0;
    protected boolean isHasMore = true;
    protected boolean isOnSaveInstanceState;
    protected Handler mHandler;
    protected PictureLoadingDialog mLoadingDialog;
    protected int mPage = 1;
    protected boolean numComplete;
    protected boolean openWhiteStatusBar;
    protected List<LocalMedia> selectionMedias;

    protected Context getContext() {
        return this;
    }

    public abstract int getResourceId();

    protected void initCompleteText(int i) {
    }

    protected void initCompleteText(List<LocalMedia> list) {
    }

    protected void initPictureSelectorStyle() {
    }

    protected void initWidgets() {
    }

    public boolean isImmersive() {
        return true;
    }

    public boolean isRequestedOrientation() {
        return true;
    }

    protected void showPermissionsDialog(boolean z, String str) {
    }

    public void immersive() {
        ImmersiveManage.immersiveAboveAPI23(this, this.colorPrimaryDark, this.colorPrimary, this.openWhiteStatusBar);
    }

    protected void onCreate(Bundle bundle) {
        String str = PictureConfig.EXTRA_CONFIG;
        if (bundle != null) {
            this.config = (PictureSelectionConfig) bundle.getParcelable(str);
        }
        if (this.config == null) {
            this.config = getIntent() != null ? (PictureSelectionConfig) getIntent().getParcelableExtra(str) : this.config;
        }
        checkConfigNull();
        PictureLanguageUtils.setAppLanguage(getContext(), this.config.language);
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (!pictureSelectionConfig.camera) {
            int i = pictureSelectionConfig.themeStyleId;
            if (i == 0) {
                i = R.style.picture_default_style;
            }
            setTheme(i);
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        super.onCreate(bundle);
        newCreateEngine();
        newCreateResultCallbackListener();
        if (isRequestedOrientation() != null) {
            setNewRequestedOrientation();
        }
        this.mHandler = new Handler(Looper.getMainLooper());
        initConfig();
        if (isImmersive() != null) {
            immersive();
        }
        bundle = this.config.style;
        if (bundle != null) {
            bundle = bundle.pictureNavBarColor;
            if (bundle != null) {
                NavBarUtils.setNavBarColor(this, bundle);
            }
        }
        bundle = getResourceId();
        if (bundle != null) {
            setContentView(bundle);
        }
        initWidgets();
        initPictureSelectorStyle();
        this.isOnSaveInstanceState = null;
    }

    private void newCreateEngine() {
        if (PictureSelectionConfig.imageEngine == null) {
            PictureSelectorEngine pictureSelectorEngine = PictureAppMaster.getInstance().getPictureSelectorEngine();
            if (pictureSelectorEngine != null) {
                PictureSelectionConfig.imageEngine = pictureSelectorEngine.createEngine();
            }
        }
    }

    private void newCreateResultCallbackListener() {
        if (this.config.isCallbackMode && PictureSelectionConfig.listener == null) {
            PictureSelectorEngine pictureSelectorEngine = PictureAppMaster.getInstance().getPictureSelectorEngine();
            if (pictureSelectorEngine != null) {
                PictureSelectionConfig.listener = pictureSelectorEngine.getResultCallbackListener();
            }
        }
    }

    protected void attachBaseContext(Context context) {
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig == null) {
            super.attachBaseContext(context);
        } else {
            super.attachBaseContext(PictureContextWrapper.wrap(context, pictureSelectionConfig.language));
        }
    }

    private void checkConfigNull() {
        if (this.config == null) {
            this.config = PictureSelectionConfig.getInstance();
        }
    }

    protected void setNewRequestedOrientation() {
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig != null && !pictureSelectionConfig.camera) {
            setRequestedOrientation(pictureSelectionConfig.requestedOrientation);
        }
    }

    private void initConfig() {
        List list = this.config.selectionMedias;
        if (list == null) {
            list = new ArrayList();
        }
        this.selectionMedias = list;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        PictureParameterStyle pictureParameterStyle = pictureSelectionConfig.style;
        int i;
        if (pictureParameterStyle != null) {
            this.openWhiteStatusBar = pictureParameterStyle.isChangeStatusBarFontColor;
            i = pictureParameterStyle.pictureTitleBarBackgroundColor;
            if (i != 0) {
                this.colorPrimary = i;
            }
            i = this.config.style.pictureStatusBarColor;
            if (i != 0) {
                this.colorPrimaryDark = i;
            }
            pictureSelectionConfig = this.config;
            pictureParameterStyle = pictureSelectionConfig.style;
            this.numComplete = pictureParameterStyle.isOpenCompletedNumStyle;
            pictureSelectionConfig.checkNumMode = pictureParameterStyle.isOpenCheckNumStyle;
        } else {
            this.openWhiteStatusBar = pictureSelectionConfig.isChangeStatusBarFontColor;
            if (!this.openWhiteStatusBar) {
                this.openWhiteStatusBar = AttrsUtils.getTypeValueBoolean(this, R.attr.picture_statusFontColor);
            }
            this.numComplete = this.config.isOpenStyleNumComplete;
            if (!this.numComplete) {
                this.numComplete = AttrsUtils.getTypeValueBoolean(this, R.attr.picture_style_numComplete);
            }
            pictureSelectionConfig = this.config;
            pictureSelectionConfig.checkNumMode = pictureSelectionConfig.isOpenStyleCheckNumMode;
            if (!pictureSelectionConfig.checkNumMode) {
                pictureSelectionConfig.checkNumMode = AttrsUtils.getTypeValueBoolean(this, R.attr.picture_style_checkNumMode);
            }
            i = this.config.titleBarBackgroundColor;
            if (i != 0) {
                this.colorPrimary = i;
            } else {
                this.colorPrimary = AttrsUtils.getTypeValueColor(this, R.attr.colorPrimary);
            }
            i = this.config.pictureStatusBarColor;
            if (i != 0) {
                this.colorPrimaryDark = i;
            } else {
                this.colorPrimaryDark = AttrsUtils.getTypeValueColor(this, R.attr.colorPrimaryDark);
            }
        }
        if (this.config.openClickSound) {
            VoiceUtils.getInstance().init(getContext());
        }
    }

    protected void onSaveInstanceState(@NotNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.isOnSaveInstanceState = true;
        bundle.putParcelable(PictureConfig.EXTRA_CONFIG, this.config);
    }

    protected void showPleaseDialog() {
        try {
            if (!isFinishing()) {
                if (this.mLoadingDialog == null) {
                    this.mLoadingDialog = new PictureLoadingDialog(getContext());
                }
                if (this.mLoadingDialog.isShowing()) {
                    this.mLoadingDialog.dismiss();
                }
                this.mLoadingDialog.show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void dismissDialog() {
        if (!isFinishing()) {
            try {
                if (this.mLoadingDialog != null && this.mLoadingDialog.isShowing()) {
                    this.mLoadingDialog.dismiss();
                }
            } catch (Exception e) {
                this.mLoadingDialog = null;
                e.printStackTrace();
            }
        }
    }

    protected void compressImage(final List<LocalMedia> list) {
        showPleaseDialog();
        if (PictureSelectionConfig.cacheResourcesEngine != null) {
            PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<List<LocalMedia>>() {
                public List<LocalMedia> doInBackground() {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        LocalMedia localMedia = (LocalMedia) list.get(i);
                        if (localMedia != null) {
                            if (!PictureMimeType.isHasHttp(localMedia.getPath())) {
                                localMedia.setAndroidQToPath(PictureSelectionConfig.cacheResourcesEngine.onCachePath(PictureBaseActivity.this.getContext(), localMedia.getPath()));
                            }
                        }
                    }
                    return list;
                }

                public void onSuccess(List<LocalMedia> list) {
                    PictureBaseActivity.this.compressToLuban(list);
                }
            });
        } else {
            compressToLuban(list);
        }
    }

    private void compressToLuban(final List<LocalMedia> list) {
        if (this.config.synOrAsy) {
            PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<List<File>>() {
                public List<File> doInBackground() throws Exception {
                    return Luban.with(PictureBaseActivity.this.getContext()).loadMediaData(list).isCamera(PictureBaseActivity.this.config.camera).setTargetDir(PictureBaseActivity.this.config.compressSavePath).setCompressQuality(PictureBaseActivity.this.config.compressQuality).setFocusAlpha(PictureBaseActivity.this.config.focusAlpha).setNewCompressFileName(PictureBaseActivity.this.config.renameCompressFileName).ignoreBy(PictureBaseActivity.this.config.minimumCompressSize).get();
                }

                public void onSuccess(List<File> list) {
                    if (list == null || list.size() <= 0 || list.size() != list.size()) {
                        PictureBaseActivity.this.onResult(list);
                    } else {
                        PictureBaseActivity.this.handleCompressCallBack(list, list);
                    }
                }
            });
        } else {
            Luban.with(this).loadMediaData(list).ignoreBy(this.config.minimumCompressSize).isCamera(this.config.camera).setCompressQuality(this.config.compressQuality).setTargetDir(this.config.compressSavePath).setFocusAlpha(this.config.focusAlpha).setNewCompressFileName(this.config.renameCompressFileName).setCompressListener(new OnCompressListener() {
                public void onStart() {
                }

                public void onSuccess(List<LocalMedia> list) {
                    PictureBaseActivity.this.onResult(list);
                }

                public void onError(Throwable th) {
                    PictureBaseActivity.this.onResult(list);
                }
            }).launch();
        }
    }

    private void handleCompressCallBack(List<LocalMedia> list, List<File> list2) {
        if (list != null) {
            if (list2 != null) {
                boolean checkedAndroid_Q = SdkVersionUtils.checkedAndroid_Q();
                int size = list.size();
                if (list2.size() == size) {
                    for (int i = 0; i < size; i++) {
                        File file = (File) list2.get(i);
                        if (file != null) {
                            String absolutePath = file.getAbsolutePath();
                            LocalMedia localMedia = (LocalMedia) list.get(i);
                            boolean z = true;
                            Object obj = (TextUtils.isEmpty(absolutePath) || !PictureMimeType.isHasHttp(absolutePath)) ? null : 1;
                            boolean isHasVideo = PictureMimeType.isHasVideo(localMedia.getMimeType());
                            if (isHasVideo || obj != null) {
                                z = false;
                            }
                            localMedia.setCompressed(z);
                            if (isHasVideo || obj != null) {
                                absolutePath = null;
                            }
                            localMedia.setCompressPath(absolutePath);
                            if (checkedAndroid_Q) {
                                localMedia.setAndroidQToPath(localMedia.getCompressPath());
                            }
                        }
                    }
                }
                onResult(list);
                return;
            }
        }
        closeActivity();
    }

    protected void startCrop(final String str, final String str2) {
        if (!DoubleUtils.isFastDoubleClick()) {
            if (TextUtils.isEmpty(str)) {
                ToastUtils.s(this, getString(R.string.picture_not_crop_data));
                return;
            }
            final Options basicOptions = basicOptions();
            if (PictureSelectionConfig.cacheResourcesEngine != null) {
                PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<String>() {
                    public String doInBackground() {
                        return PictureSelectionConfig.cacheResourcesEngine.onCachePath(PictureBaseActivity.this.getContext(), str);
                    }

                    public void onSuccess(String str) {
                        PictureBaseActivity.this.startSingleCropActivity(str, str, str2, basicOptions);
                    }
                });
            } else {
                startSingleCropActivity(str, null, str2, basicOptions);
            }
        }
    }

    private void startSingleCropActivity(String str, String str2, String str3, Options options) {
        boolean isHasHttp = PictureMimeType.isHasHttp(str);
        str3 = str3.replace("image/", ".");
        String diskCacheDir = PictureFileUtils.getDiskCacheDir(getContext());
        if (TextUtils.isEmpty(this.config.renameCropFileName)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(DateUtils.getCreateFileName("IMG_CROP_"));
            stringBuilder.append(str3);
            str3 = stringBuilder.toString();
        } else {
            str3 = this.config.renameCropFileName;
        }
        File file = new File(diskCacheDir, str3);
        if (TextUtils.isEmpty(str2) == null) {
            str = Uri.fromFile(new File(str2));
        } else {
            if (!isHasHttp) {
                if (SdkVersionUtils.checkedAndroid_Q() == null) {
                    str = Uri.fromFile(new File(str));
                }
            }
            str = Uri.parse(str);
        }
        str = UCrop.of(str, Uri.fromFile(file)).withOptions(options);
        str2 = this.config.windowAnimationStyle;
        str.startAnimationActivity(this, str2 != null ? str2.activityCropEnterAnimation : R.anim.picture_anim_enter);
    }

    protected void startCrop(final ArrayList<CutInfo> arrayList) {
        if (!DoubleUtils.isFastDoubleClick()) {
            if (arrayList != null) {
                if (arrayList.size() != 0) {
                    final Options basicOptions = basicOptions(arrayList);
                    final int size = arrayList.size();
                    int i = 0;
                    this.index = 0;
                    if (this.config.chooseMode == PictureMimeType.ofAll() && this.config.isWithVideoImage) {
                        if (PictureMimeType.isHasVideo(size > 0 ? ((CutInfo) arrayList.get(this.index)).getMimeType() : "")) {
                            while (i < size) {
                                CutInfo cutInfo = (CutInfo) arrayList.get(i);
                                if (cutInfo != null && PictureMimeType.isHasImage(cutInfo.getMimeType())) {
                                    this.index = i;
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                    if (PictureSelectionConfig.cacheResourcesEngine != null) {
                        PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<List<CutInfo>>() {
                            public List<CutInfo> doInBackground() {
                                for (int i = 0; i < size; i++) {
                                    CutInfo cutInfo = (CutInfo) arrayList.get(i);
                                    Object onCachePath = PictureSelectionConfig.cacheResourcesEngine.onCachePath(PictureBaseActivity.this.getContext(), cutInfo.getPath());
                                    if (!TextUtils.isEmpty(onCachePath)) {
                                        cutInfo.setAndroidQToPath(onCachePath);
                                    }
                                }
                                return arrayList;
                            }

                            public void onSuccess(List<CutInfo> list) {
                                if (PictureBaseActivity.this.index < size) {
                                    PictureBaseActivity pictureBaseActivity = PictureBaseActivity.this;
                                    pictureBaseActivity.startMultipleCropActivity((CutInfo) list.get(pictureBaseActivity.index), size, basicOptions);
                                }
                            }
                        });
                    } else {
                        i = this.index;
                        if (i < size) {
                            startMultipleCropActivity((CutInfo) arrayList.get(i), size, basicOptions);
                        }
                    }
                    return;
                }
            }
            ToastUtils.s(this, getString(R.string.picture_not_crop_data));
        }
    }

    private void startMultipleCropActivity(CutInfo cutInfo, int i, Options options) {
        String path = cutInfo.getPath();
        String mimeType = cutInfo.getMimeType();
        boolean isHasHttp = PictureMimeType.isHasHttp(path);
        if (TextUtils.isEmpty(cutInfo.getAndroidQToPath())) {
            if (!isHasHttp) {
                if (SdkVersionUtils.checkedAndroid_Q() == null) {
                    cutInfo = Uri.fromFile(new File(path));
                }
            }
            cutInfo = Uri.parse(path);
        } else {
            cutInfo = Uri.fromFile(new File(cutInfo.getAndroidQToPath()));
        }
        path = mimeType.replace("image/", ".");
        String diskCacheDir = PictureFileUtils.getDiskCacheDir(this);
        if (TextUtils.isEmpty(this.config.renameCropFileName)) {
            i = new StringBuilder();
            i.append(DateUtils.getCreateFileName("IMG_CROP_"));
            i.append(path);
            i = i.toString();
        } else {
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (!pictureSelectionConfig.camera) {
                if (i != 1) {
                    i = StringUtils.rename(pictureSelectionConfig.renameCropFileName);
                }
            }
            i = this.config.renameCropFileName;
        }
        cutInfo = UCrop.of(cutInfo, Uri.fromFile(new File(diskCacheDir, i))).withOptions(options);
        i = this.config.windowAnimationStyle;
        cutInfo.startAnimationMultipleCropActivity(this, i != 0 ? i.activityCropEnterAnimation : R.anim.picture_anim_enter);
    }

    private Options basicOptions() {
        return basicOptions(null);
    }

    private Options basicOptions(ArrayList<CutInfo> arrayList) {
        int i;
        int i2;
        int i3;
        boolean z;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        PictureCropParameterStyle pictureCropParameterStyle = pictureSelectionConfig.cropStyle;
        int i4 = 0;
        if (pictureCropParameterStyle != null) {
            i = pictureCropParameterStyle.cropTitleBarBackgroundColor;
            if (i == 0) {
                i = 0;
            }
            i2 = this.config.cropStyle.cropStatusBarColorPrimaryDark;
            if (i2 == 0) {
                i2 = 0;
            }
            i3 = this.config.cropStyle.cropTitleColor;
            if (i3 == 0) {
                i3 = 0;
            }
            z = this.config.cropStyle.isChangeStatusBarFontColor;
        } else {
            i = pictureSelectionConfig.cropTitleBarBackgroundColor;
            if (i == 0) {
                i = AttrsUtils.getTypeValueColor(this, R.attr.picture_crop_toolbar_bg);
            }
            i2 = this.config.cropStatusBarColorPrimaryDark;
            if (i2 == 0) {
                i2 = AttrsUtils.getTypeValueColor(this, R.attr.picture_crop_status_color);
            }
            i3 = this.config.cropTitleColor;
            if (i3 == 0) {
                i3 = AttrsUtils.getTypeValueColor(this, R.attr.picture_crop_title_color);
            }
            z = this.config.isChangeStatusBarFontColor;
            if (!z) {
                z = AttrsUtils.getTypeValueBoolean(this, R.attr.picture_statusFontColor);
            }
        }
        Options options = this.config.uCropOptions;
        if (options == null) {
            options = new Options();
        }
        options.isOpenWhiteStatusBar(z);
        options.setToolbarColor(i);
        options.setStatusBarColor(i2);
        options.setToolbarWidgetColor(i3);
        options.setCircleDimmedLayer(this.config.circleDimmedLayer);
        options.setDimmedLayerColor(this.config.circleDimmedColor);
        options.setDimmedLayerBorderColor(this.config.circleDimmedBorderColor);
        options.setCircleStrokeWidth(this.config.circleStrokeWidth);
        options.setShowCropFrame(this.config.showCropFrame);
        options.setDragFrameEnabled(this.config.isDragFrame);
        options.setShowCropGrid(this.config.showCropGrid);
        options.setScaleEnabled(this.config.scaleEnabled);
        options.setRotateEnabled(this.config.rotateEnabled);
        options.isMultipleSkipCrop(this.config.isMultipleSkipCrop);
        options.setHideBottomControls(this.config.hideBottomControls);
        options.setCompressionQuality(this.config.cropCompressQuality);
        options.setRenameCropFileName(this.config.renameCropFileName);
        options.isCamera(this.config.camera);
        options.setCutListData(arrayList);
        options.isWithVideoImage(this.config.isWithVideoImage);
        options.setFreeStyleCropEnabled(this.config.freeStyleCropEnabled);
        arrayList = this.config.windowAnimationStyle;
        options.setCropExitAnimation(arrayList != null ? arrayList.activityCropExitAnimation : null);
        arrayList = this.config.cropStyle;
        if (arrayList != null) {
            i4 = arrayList.cropNavBarColor;
        }
        options.setNavBarColor(i4);
        arrayList = this.config;
        options.withAspectRatio((float) arrayList.aspect_ratio_x, (float) arrayList.aspect_ratio_y);
        options.isMultipleRecyclerAnimation(this.config.isMultipleRecyclerAnimation);
        arrayList = this.config;
        i = arrayList.cropWidth;
        if (i > 0) {
            arrayList = arrayList.cropHeight;
            if (arrayList > null) {
                options.withMaxResultSize(i, arrayList);
            }
        }
        return options;
    }

    protected void handlerResult(List<LocalMedia> list) {
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (!pictureSelectionConfig.isCompress || pictureSelectionConfig.isCheckOriginalImage) {
            onResult(list);
        } else {
            compressImage(list);
        }
    }

    protected void createNewFolder(List<LocalMediaFolder> list) {
        if (list.size() == 0) {
            int i;
            LocalMediaFolder localMediaFolder = new LocalMediaFolder();
            if (this.config.chooseMode == PictureMimeType.ofAudio()) {
                i = R.string.picture_all_audio;
            } else {
                i = R.string.picture_camera_roll;
            }
            localMediaFolder.setName(getString(i));
            localMediaFolder.setFirstImagePath("");
            localMediaFolder.setCameraFolder(true);
            localMediaFolder.setBucketId(-1);
            localMediaFolder.setChecked(true);
            list.add(localMediaFolder);
        }
    }

    protected LocalMediaFolder getImageFolder(String str, String str2, List<LocalMediaFolder> list) {
        if (!PictureMimeType.isContent(str)) {
            str2 = str;
        }
        str2 = new File(str2).getParentFile();
        for (LocalMediaFolder localMediaFolder : list) {
            if (str2 != null && localMediaFolder.getName().equals(str2.getName())) {
                return localMediaFolder;
            }
        }
        LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
        localMediaFolder2.setName(str2 != null ? str2.getName() : "");
        localMediaFolder2.setFirstImagePath(str);
        list.add(localMediaFolder2);
        return localMediaFolder2;
    }

    protected void onResult(List<LocalMedia> list) {
        if (SdkVersionUtils.checkedAndroid_Q() && this.config.isAndroidQTransform) {
            showPleaseDialog();
            onResultToAndroidAsy(list);
            return;
        }
        dismissDialog();
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.camera && pictureSelectionConfig.selectionMode == 2 && this.selectionMedias != null) {
            list.addAll(list.size() > 0 ? list.size() - 1 : 0, this.selectionMedias);
        }
        if (this.config.isCheckOriginalImage) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                LocalMedia localMedia = (LocalMedia) list.get(i);
                localMedia.setOriginal(true);
                localMedia.setOriginalPath(localMedia.getPath());
            }
        }
        OnResultCallbackListener onResultCallbackListener = PictureSelectionConfig.listener;
        if (onResultCallbackListener != null) {
            onResultCallbackListener.onResult(list);
        } else {
            setResult(-1, PictureSelector.putIntentResult(list));
        }
        closeActivity();
    }

    private void onResultToAndroidAsy(final List<LocalMedia> list) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<List<LocalMedia>>() {
            public List<LocalMedia> doInBackground() {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    LocalMedia localMedia = (LocalMedia) list.get(i);
                    if (localMedia != null) {
                        if (!TextUtils.isEmpty(localMedia.getPath())) {
                            Object obj = (localMedia.isCut() || localMedia.isCompressed() || !TextUtils.isEmpty(localMedia.getAndroidQToPath())) ? null : 1;
                            if (obj == null || !PictureMimeType.isContent(localMedia.getPath())) {
                                if (localMedia.isCut() && localMedia.isCompressed()) {
                                    localMedia.setAndroidQToPath(localMedia.getCompressPath());
                                }
                            } else if (!PictureMimeType.isHasHttp(localMedia.getPath())) {
                                localMedia.setAndroidQToPath(AndroidQTransformUtils.copyPathToAndroidQ(PictureBaseActivity.this.getContext(), localMedia.getPath(), localMedia.getWidth(), localMedia.getHeight(), localMedia.getMimeType(), PictureBaseActivity.this.config.cameraFileName));
                            }
                            if (PictureBaseActivity.this.config.isCheckOriginalImage) {
                                localMedia.setOriginal(true);
                                localMedia.setOriginalPath(localMedia.getAndroidQToPath());
                            }
                        }
                    }
                }
                return list;
            }

            public void onSuccess(List<LocalMedia> list) {
                PictureBaseActivity.this.dismissDialog();
                if (list != null) {
                    PictureBaseActivity pictureBaseActivity = PictureBaseActivity.this;
                    PictureSelectionConfig pictureSelectionConfig = pictureBaseActivity.config;
                    if (pictureSelectionConfig.camera && pictureSelectionConfig.selectionMode == 2 && pictureBaseActivity.selectionMedias != null) {
                        list.addAll(list.size() > 0 ? list.size() - 1 : 0, PictureBaseActivity.this.selectionMedias);
                    }
                    OnResultCallbackListener onResultCallbackListener = PictureSelectionConfig.listener;
                    if (onResultCallbackListener != null) {
                        onResultCallbackListener.onResult(list);
                    } else {
                        PictureBaseActivity.this.setResult(-1, PictureSelector.putIntentResult(list));
                    }
                    PictureBaseActivity.this.closeActivity();
                }
            }
        });
    }

    protected void closeActivity() {
        finish();
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.camera) {
            overridePendingTransition(0, R.anim.picture_anim_fade_out);
        } else {
            int i;
            PictureWindowAnimationStyle pictureWindowAnimationStyle = pictureSelectionConfig.windowAnimationStyle;
            if (pictureWindowAnimationStyle != null) {
                i = pictureWindowAnimationStyle.activityExitAnimation;
                if (i != 0) {
                    overridePendingTransition(0, i);
                }
            }
            i = R.anim.picture_anim_exit;
            overridePendingTransition(0, i);
        }
        if (this.config.camera) {
            if ((getContext() instanceof PictureSelectorCameraEmptyActivity) || (getContext() instanceof PictureCustomCameraActivity)) {
                releaseResultListener();
            }
        } else if (getContext() instanceof PictureSelectorActivity) {
            releaseResultListener();
            if (this.config.openClickSound) {
                VoiceUtils.getInstance().releaseSoundPool();
            }
        }
    }

    protected void onDestroy() {
        Dialog dialog = this.mLoadingDialog;
        if (dialog != null) {
            dialog.dismiss();
            this.mLoadingDialog = null;
        }
        super.onDestroy();
    }

    protected String getAudioPath(Intent intent) {
        if (intent != null && this.config.chooseMode == PictureMimeType.ofAudio()) {
            try {
                intent = intent.getData();
                if (intent != null) {
                    return VERSION.SDK_INT <= 19 ? intent.getPath() : MediaUtils.getAudioFilePathFromUri(getContext(), intent);
                }
            } catch (Intent intent2) {
                intent2.printStackTrace();
            }
        }
        return "";
    }

    protected void startOpenCamera() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            Parcelable createImageUri;
            String str = "open is camera error，the uri is empty ";
            if (SdkVersionUtils.checkedAndroid_Q()) {
                createImageUri = MediaUtils.createImageUri(getApplicationContext(), this.config.suffixType);
                if (createImageUri != null) {
                    this.config.cameraPath = createImageUri.toString();
                } else {
                    ToastUtils.s(getContext(), str);
                    if (this.config.camera) {
                        closeActivity();
                    }
                    return;
                }
            }
            String str2;
            int i = this.config.chooseMode;
            if (i == 0) {
                i = 1;
            }
            if (TextUtils.isEmpty(this.config.cameraFileName)) {
                str2 = "";
            } else {
                boolean isSuffixOfImage = PictureMimeType.isSuffixOfImage(this.config.cameraFileName);
                PictureSelectionConfig pictureSelectionConfig = this.config;
                pictureSelectionConfig.cameraFileName = !isSuffixOfImage ? StringUtils.renameSuffix(pictureSelectionConfig.cameraFileName, ".jpg") : pictureSelectionConfig.cameraFileName;
                PictureSelectionConfig pictureSelectionConfig2 = this.config;
                boolean z = pictureSelectionConfig2.camera;
                str2 = pictureSelectionConfig2.cameraFileName;
                if (!z) {
                    str2 = StringUtils.rename(str2);
                }
            }
            Context applicationContext = getApplicationContext();
            PictureSelectionConfig pictureSelectionConfig3 = this.config;
            File createCameraFile = PictureFileUtils.createCameraFile(applicationContext, i, str2, pictureSelectionConfig3.suffixType, pictureSelectionConfig3.outPutCameraPath);
            if (createCameraFile != null) {
                this.config.cameraPath = createCameraFile.getAbsolutePath();
                createImageUri = PictureFileUtils.parUri(this, createCameraFile);
            } else {
                ToastUtils.s(getContext(), str);
                if (this.config.camera) {
                    closeActivity();
                }
            }
            this.config.cameraMimeType = PictureMimeType.ofImage();
            if (this.config.isCameraAroundState) {
                intent.putExtra(PictureConfig.CAMERA_FACING, 1);
            }
            intent.putExtra("output", createImageUri);
            startActivityForResult(intent, 909);
        }
    }

    protected void startOpenCameraVideo() {
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            Parcelable createVideoUri;
            String str = "open is camera error，the uri is empty ";
            if (SdkVersionUtils.checkedAndroid_Q()) {
                createVideoUri = MediaUtils.createVideoUri(getApplicationContext(), this.config.suffixType);
                if (createVideoUri != null) {
                    this.config.cameraPath = createVideoUri.toString();
                } else {
                    ToastUtils.s(getContext(), str);
                    if (this.config.camera) {
                        closeActivity();
                    }
                    return;
                }
            }
            String str2;
            int i = this.config.chooseMode;
            if (i == 0) {
                i = 2;
            }
            if (TextUtils.isEmpty(this.config.cameraFileName)) {
                str2 = "";
            } else {
                boolean isSuffixOfImage = PictureMimeType.isSuffixOfImage(this.config.cameraFileName);
                PictureSelectionConfig pictureSelectionConfig = this.config;
                pictureSelectionConfig.cameraFileName = isSuffixOfImage ? StringUtils.renameSuffix(pictureSelectionConfig.cameraFileName, ".mp4") : pictureSelectionConfig.cameraFileName;
                PictureSelectionConfig pictureSelectionConfig2 = this.config;
                boolean z = pictureSelectionConfig2.camera;
                str2 = pictureSelectionConfig2.cameraFileName;
                if (!z) {
                    str2 = StringUtils.rename(str2);
                }
            }
            Context applicationContext = getApplicationContext();
            PictureSelectionConfig pictureSelectionConfig3 = this.config;
            File createCameraFile = PictureFileUtils.createCameraFile(applicationContext, i, str2, pictureSelectionConfig3.suffixType, pictureSelectionConfig3.outPutCameraPath);
            if (createCameraFile != null) {
                this.config.cameraPath = createCameraFile.getAbsolutePath();
                createVideoUri = PictureFileUtils.parUri(this, createCameraFile);
            } else {
                ToastUtils.s(getContext(), str);
                if (this.config.camera) {
                    closeActivity();
                }
            }
            this.config.cameraMimeType = PictureMimeType.ofVideo();
            intent.putExtra("output", createVideoUri);
            if (this.config.isCameraAroundState) {
                intent.putExtra(PictureConfig.CAMERA_FACING, 1);
            }
            intent.putExtra(PictureConfig.EXTRA_QUICK_CAPTURE, this.config.isQuickCapture);
            intent.putExtra("android.intent.extra.durationLimit", this.config.recordVideoSecond);
            intent.putExtra("android.intent.extra.videoQuality", this.config.videoQuality);
            startActivityForResult(intent, 909);
        }
    }

    public void startOpenCameraAudio() {
        String str = Permission.RECORD_AUDIO;
        if (PermissionChecker.checkSelfPermission(this, str)) {
            Intent intent = new Intent("android.provider.MediaStore.RECORD_SOUND");
            if (intent.resolveActivity(getPackageManager()) != null) {
                this.config.cameraMimeType = PictureMimeType.ofAudio();
                startActivityForResult(intent, 909);
                return;
            }
            return;
        }
        PermissionChecker.requestPermissions(this, new String[]{str}, 3);
    }

    private void releaseResultListener() {
        if (this.config != null) {
            PictureSelectionConfig.destroy();
            LocalMediaPageLoader.setInstanceNull();
            PictureThreadUtils.cancel(PictureThreadUtils.getIoPool());
        }
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 3) {
            return;
        }
        if (iArr[0] == 0) {
            i = new Intent("android.provider.MediaStore.RECORD_SOUND");
            if (i.resolveActivity(getPackageManager()) != null) {
                startActivityForResult(i, 909);
                return;
            }
            return;
        }
        ToastUtils.s(getContext(), getString(R.string.picture_audio));
    }

    protected void showPromptDialog(String str) {
        if (!isFinishing()) {
            Dialog pictureCustomDialog = new PictureCustomDialog(getContext(), R.layout.picture_prompt_dialog);
            TextView textView = (TextView) pictureCustomDialog.findViewById(R.id.btnOk);
            ((TextView) pictureCustomDialog.findViewById(R.id.tv_content)).setText(str);
            textView.setOnClickListener(new -$$Lambda$PictureBaseActivity$-bvsXD9WQydPpsTHM1mfy4FuA4g(this, pictureCustomDialog));
            pictureCustomDialog.show();
        }
    }

    public /* synthetic */ void lambda$showPromptDialog$0$PictureBaseActivity(PictureCustomDialog pictureCustomDialog, View view) {
        if (isFinishing() == null) {
            pictureCustomDialog.dismiss();
        }
    }

    protected void sortFolder(List<LocalMediaFolder> list) {
        Collections.sort(list, -$$Lambda$PictureBaseActivity$_cfblVyTo016LVC9z1wi55KosoU.INSTANCE);
    }

    static /* synthetic */ int lambda$sortFolder$1(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.getData() != null) {
            if (localMediaFolder2.getData() != null) {
                return Integer.compare(localMediaFolder2.getImageNum(), localMediaFolder.getImageNum());
            }
        }
        return null;
    }
}
