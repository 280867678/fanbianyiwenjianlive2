package com.seven.movie.uploadfilm.app.service;

import android.net.Uri;
import com.alipay.sdk.util.C1050l;
import com.jess.arms.integration.AppManager;
import com.luck.picture.lib.PictureSelectionModel;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnResultCallbackListener;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia;
import com.seven.movie.uploadfilm.app.utils.VideoCtlManager;
import com.seven.movie.uploadfilm.mvp.model.data.GlideEngine;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u001eJ\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010\"\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u0017J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001a\u0010\u001a\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u0015¨\u0006&"}, m104d2 = {"Lcom/seven/movie/uploadfilm/app/service/ChoosePictureMedia;", "", "()V", "callbackSelectMedia", "Lcom/seven/movie/commonservice/uploadfile/service/CallbackSelectMedia;", "getCallbackSelectMedia", "()Lcom/seven/movie/commonservice/uploadfile/service/CallbackSelectMedia;", "setCallbackSelectMedia", "(Lcom/seven/movie/commonservice/uploadfile/service/CallbackSelectMedia;)V", "localMedias", "", "Lcom/luck/picture/lib/entity/LocalMedia;", "getLocalMedias", "()Ljava/util/List;", "setLocalMedias", "(Ljava/util/List;)V", "mediaType", "", "getMediaType", "()I", "setMediaType", "(I)V", "phoneMedias", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "getPhoneMedias", "setPhoneMedias", "selectNum", "getSelectNum", "setSelectNum", "openChooseMedia", "", "isCamera", "", "openImgMedia", "openVideoMedia", "phoneMedia", "selectMedia", "MediaResultCall", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes5.dex */
public final class ChoosePictureMedia {
    @Nullable
    private CallbackSelectMedia callbackSelectMedia;
    private int selectNum = 1;
    private int mediaType = 1;
    @NotNull
    private List<PhoneMedia> phoneMedias = new ArrayList();
    @NotNull
    private List<LocalMedia> localMedias = new ArrayList();

    public final int getSelectNum() {
        return this.selectNum;
    }

    public final void setSelectNum(int i) {
        this.selectNum = i;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final void setMediaType(int i) {
        this.mediaType = i;
    }

    @NotNull
    public final List<PhoneMedia> getPhoneMedias() {
        return this.phoneMedias;
    }

    public final void setPhoneMedias(@NotNull List<PhoneMedia> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.phoneMedias = list;
    }

    @NotNull
    public final List<LocalMedia> getLocalMedias() {
        return this.localMedias;
    }

    public final void setLocalMedias(@NotNull List<LocalMedia> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.localMedias = list;
    }

    @Nullable
    public final CallbackSelectMedia getCallbackSelectMedia() {
        return this.callbackSelectMedia;
    }

    public final void setCallbackSelectMedia(@Nullable CallbackSelectMedia callbackSelectMedia) {
        this.callbackSelectMedia = callbackSelectMedia;
    }

    public final void openChooseMedia(int i, boolean z) {
        this.mediaType = i;
        if (i == 1) {
            openImgMedia(z);
        }
    }

    public final void openChooseMedia(int i) {
        openChooseMedia(i, false);
    }

    public final void openImgMedia() {
        openImgMedia(false);
    }

    public final void openImgMedia(boolean z) {
        this.mediaType = 1;
        int i = this.selectNum == 1 ? 1 : 2;
        List<LocalMedia> selectMedia = selectMedia();
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        PictureSelector.create(appManager.getTopActivity()).openGallery(PictureMimeType.ofImage()).imageEngine(GlideEngine.createGlideEngine()).setPictureWindowAnimationStyle(new PictureWindowAnimationStyle()).setRecyclerAnimationMode(-1).isWithVideoImage(true).imageSpanCount(4).isReturnEmpty(false).maxSelectNum(this.selectNum).selectionData(selectMedia).closeAndroidQChangeWH(false).closeAndroidQChangeVideoWH(!SdkVersionUtils.checkedAndroid_Q()).setRequestedOrientation(1).isOriginalImageControl(false).isPreviewImage(false).isPreviewVideo(false).isCamera(z).isEnableCrop(false).showCropFrame(false).showCropGrid(false).selectionMode(i).isPageStrategy(false).withAspectRatio(1, 1).isZoomAnim(true).hideBottomControls(true).minimumCompressSize(100).forResult(new MediaResultCall());
    }

    public final void openVideoMedia(@Nullable PhoneMedia phoneMedia) {
        this.mediaType = 2;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        int i = 0;
        PictureSelectionModel videoMinSecond = PictureSelector.create(appManager.getTopActivity()).openGallery(PictureMimeType.ofVideo()).imageEngine(GlideEngine.createGlideEngine()).setPictureWindowAnimationStyle(new PictureWindowAnimationStyle()).setRecyclerAnimationMode(-1).isWithVideoImage(true).maxVideoSelectNum(1).imageSpanCount(4).isReturnEmpty(false).closeAndroidQChangeWH(true).closeAndroidQChangeVideoWH(!SdkVersionUtils.checkedAndroid_Q()).setRequestedOrientation(1).isOriginalImageControl(false).isPreviewImage(false).isPreviewVideo(false).isZoomAnim(true).isCamera(false).minimumCompressSize(100).videoMinSecond(phoneMedia != null ? phoneMedia.getMinDuration() : 0);
        if (phoneMedia != null) {
            i = phoneMedia.getMaxDuration();
        }
        videoMinSecond.videoMaxSecond(i).queryMaxFileSize(phoneMedia != null ? phoneMedia.getFileMaxSize() : 0.0f).forResult(new MediaResultCall());
    }

    private final List<LocalMedia> selectMedia() {
        ArrayList arrayList = new ArrayList();
        List<PhoneMedia> list = this.phoneMedias;
        boolean z = false;
        if (list == null || list.isEmpty()) {
            return arrayList;
        }
        List<LocalMedia> list2 = this.localMedias;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        }
        if (z) {
            return arrayList;
        }
        for (PhoneMedia phoneMedia : this.phoneMedias) {
            for (LocalMedia localMedia : this.localMedias) {
                if (phoneMedia.getFileId() == ((int) localMedia.getId())) {
                    arrayList.add(localMedia);
                }
            }
        }
        return arrayList;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bH\u0016¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/uploadfilm/app/service/ChoosePictureMedia$MediaResultCall;", "Lcom/luck/picture/lib/listener/OnResultCallbackListener;", "Lcom/luck/picture/lib/entity/LocalMedia;", "(Lcom/seven/movie/uploadfilm/app/service/ChoosePictureMedia;)V", "onCancel", "", "onResult", C1050l.f661c, "", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes5.dex */
    public final class MediaResultCall implements OnResultCallbackListener<LocalMedia> {
        @Override // com.luck.picture.lib.listener.OnResultCallbackListener
        public void onCancel() {
        }

        public MediaResultCall() {
        }

        @Override // com.luck.picture.lib.listener.OnResultCallbackListener
        public void onResult(@Nullable List<LocalMedia> list) {
            String path;
            ChoosePictureMedia.this.getLocalMedias().clear();
            ChoosePictureMedia.this.getLocalMedias().addAll(list != null ? list : new ArrayList<>());
            ArrayList arrayList = new ArrayList();
            if (list == null) {
                list = new ArrayList<>();
            }
            for (LocalMedia localMedia : list) {
                PhoneMedia phoneMedia = new PhoneMedia();
                phoneMedia.setFileId((int) localMedia.getId());
                if (localMedia.isCut() && !localMedia.isCompressed()) {
                    path = localMedia.getCutPath();
                } else if (localMedia.isCompressed() || (localMedia.isCut() && localMedia.isCompressed())) {
                    path = localMedia.getCompressPath();
                } else {
                    path = localMedia.getPath();
                }
                if (ChoosePictureMedia.this.getMediaType() == 2) {
                    phoneMedia.setDuration(localMedia.getDuration());
                    if (PictureMimeType.isContent(path) && !localMedia.isCut() && !localMedia.isCompressed()) {
                        AppManager appManager = AppManager.getAppManager();
                        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                        path = FileUtil.getRealPathFromURI(appManager.getTopActivity(), Uri.parse(path));
                    }
                    VideoCtlManager videoCtlManager = VideoCtlManager.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(path, "path");
                    videoCtlManager.initVideo(path);
                    phoneMedia.setCoverVideoPath(VideoCtlManager.INSTANCE.getCoverVideoPath());
                }
                Intrinsics.checkNotNullExpressionValue(path, "path");
                phoneMedia.setFilePath(path);
                phoneMedia.setMediaType(ChoosePictureMedia.this.getMediaType());
                arrayList.add(phoneMedia);
            }
            CallbackSelectMedia callbackSelectMedia = ChoosePictureMedia.this.getCallbackSelectMedia();
            if (callbackSelectMedia != null) {
                callbackSelectMedia.selectMedia(arrayList);
            }
        }
    }
}
