package com.seven.movie.uploadfilm.mvp.model.data;

import android.app.Activity;
import android.net.Uri;
import android.util.Log;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnResultCallbackListener;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.seven.movie.common.BrandDataManager;
import com.seven.movie.commonres.utils.data.UploadInfoUtils;
import java.util.List;

/* loaded from: classes5.dex */
public class PicManager {
    private static PicManager mPicManager;
    private SelectPicListener selectPicListener;

    /* loaded from: classes5.dex */
    public interface SelectPicListener {

        /* renamed from: com.seven.movie.uploadfilm.mvp.model.data.PicManager$SelectPicListener$-CC */
        /* loaded from: classes5.dex */
        public final /* synthetic */ class CC {
            public static void $default$getSelectData(SelectPicListener selectPicListener, List list) {
            }
        }

        void cancel();

        void getSelectData(LocalMedia localMedia);

        void getSelectData(List<LocalMedia> list);
    }

    public static PicManager getInstance() {
        if (mPicManager == null) {
            mPicManager = new PicManager();
        }
        return mPicManager;
    }

    public void initVideoSelectInfo(Activity activity) {
        PictureSelector.create(activity).openGallery(PictureMimeType.ofVideo()).imageEngine(GlideEngine.createGlideEngine()).setPictureWindowAnimationStyle(new PictureWindowAnimationStyle()).setRecyclerAnimationMode(-1).isWithVideoImage(true).maxVideoSelectNum(1).imageSpanCount(4).isReturnEmpty(false).closeAndroidQChangeWH(true).closeAndroidQChangeVideoWH(!SdkVersionUtils.checkedAndroid_Q()).setRequestedOrientation(1).isOriginalImageControl(false).isPreviewImage(false).isPreviewVideo(false).isZoomAnim(true).isCamera(false).minimumCompressSize(100).videoMinSecond(UploadInfoUtils.getUploadConfig().getMinDuration()).videoMaxSecond(BrandDataManager.getInstance().videoMaxDuration()).queryMaxFileSize(UploadInfoUtils.getUploadConfig().getLongMaxSize()).forResult(new MyResultCallback(activity));
    }

    public void initPicSelectInfo(Activity activity, boolean z, boolean z2) {
        PictureSelector.create(activity).openGallery(PictureMimeType.ofImage()).imageEngine(GlideEngine.createGlideEngine()).setPictureWindowAnimationStyle(new PictureWindowAnimationStyle()).setRecyclerAnimationMode(-1).isWithVideoImage(true).imageSpanCount(4).isReturnEmpty(false).closeAndroidQChangeWH(false).closeAndroidQChangeVideoWH(!SdkVersionUtils.checkedAndroid_Q()).setRequestedOrientation(1).isOriginalImageControl(false).isPreviewImage(false).isPreviewVideo(false).isCamera(z2).isEnableCrop(z).showCropFrame(z).showCropGrid(z).selectionMode(1).withAspectRatio(1, 1).isZoomAnim(true).hideBottomControls(!z).minimumCompressSize(100).forResult(new MyResultCallback(activity));
    }

    public void initPicSelectInfo(Activity activity, int i) {
        PictureSelector.create(activity).openGallery(PictureMimeType.ofImage()).imageEngine(GlideEngine.createGlideEngine()).setPictureWindowAnimationStyle(new PictureWindowAnimationStyle()).setRecyclerAnimationMode(-1).isWithVideoImage(true).imageSpanCount(4).isReturnEmpty(false).closeAndroidQChangeWH(false).closeAndroidQChangeVideoWH(!SdkVersionUtils.checkedAndroid_Q()).setRequestedOrientation(1).isOriginalImageControl(false).isPreviewImage(false).isPreviewVideo(false).isCamera(false).isEnableCrop(false).showCropFrame(false).showCropGrid(false).selectionMode(i == 1 ? 1 : 2).withAspectRatio(1, 1).isZoomAnim(true).hideBottomControls(true).minimumCompressSize(100).forResult(new MyResultCallback(activity));
    }

    public void initPicSelectInfo(Activity activity, boolean z) {
        initPicSelectInfo(activity, z, z);
    }

    /* loaded from: classes6.dex */
    public class MyResultCallback implements OnResultCallbackListener<LocalMedia> {
        String TAG = "PicManager";
        private Activity mActivity;

        public MyResultCallback(Activity activity) {
            PicManager.this = r1;
            this.mActivity = activity;
        }

        @Override // com.luck.picture.lib.listener.OnResultCallbackListener
        public void onResult(List<LocalMedia> list) {
            String str;
            for (LocalMedia localMedia : list) {
                String str2 = this.TAG;
                Log.e(str2, "是否压缩:" + localMedia.isCompressed());
                String str3 = this.TAG;
                Log.e(str3, "压缩:" + localMedia.getCompressPath());
                String str4 = this.TAG;
                Log.e(str4, "原图:" + localMedia.getPath());
                String str5 = this.TAG;
                Log.e(str5, "是否裁剪:" + localMedia.isCut());
                String str6 = this.TAG;
                Log.e(str6, "裁剪:" + localMedia.getCutPath());
                String str7 = this.TAG;
                Log.e(str7, "是否开启原图:" + localMedia.isOriginal());
                String str8 = this.TAG;
                Log.e(str8, "原图路径:" + localMedia.getOriginalPath());
                String str9 = this.TAG;
                Log.e(str9, "Android Q 特有Path:" + localMedia.getAndroidQToPath());
                String str10 = this.TAG;
                Log.e(str10, "宽高: " + localMedia.getWidth() + "x" + localMedia.getHeight());
                String str11 = this.TAG;
                StringBuilder sb = new StringBuilder();
                sb.append("Size: ");
                sb.append(localMedia.getSize());
                Log.e(str11, sb.toString());
            }
            LocalMedia localMedia2 = list.get(0);
            if (localMedia2.isCut() && !localMedia2.isCompressed()) {
                str = localMedia2.getCutPath();
            } else if (localMedia2.isCompressed() || (localMedia2.isCut() && localMedia2.isCompressed())) {
                str = localMedia2.getCompressPath();
            } else {
                str = localMedia2.getPath();
            }
            if (PictureMimeType.isContent(str) && !localMedia2.isCut() && !localMedia2.isCompressed()) {
                str = String.valueOf(Uri.parse(str));
            }
            String str12 = this.TAG;
            Log.e(str12, "url = " + str);
            String str13 = this.TAG;
            Log.e(str13, "time = " + localMedia2.getDuration());
            if (PicManager.this.selectPicListener != null) {
                PicManager.this.selectPicListener.getSelectData(localMedia2);
                PicManager.this.selectPicListener.getSelectData(list);
            }
        }

        @Override // com.luck.picture.lib.listener.OnResultCallbackListener
        public void onCancel() {
            if (PicManager.this.selectPicListener != null) {
                PicManager.this.selectPicListener.cancel();
            }
            Log.i(this.TAG, "PictureSelector Cancel");
        }
    }

    public void setPicListener(SelectPicListener selectPicListener) {
        this.selectPicListener = selectPicListener;
    }
}
