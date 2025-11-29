package com.seven.movie.search.img;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.widget.ImageView;
import android.widget.Toast;
import com.alipay.sdk.util.C1050l;
import com.common.use.util.FileIOUtils;
import com.common.use.util.ImageUtils;
import com.facebook.common.util.UriUtil;
import com.luck.picture.lib.PictureSelectionModel;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnImageCompleteCallback;
import com.luck.picture.lib.listener.OnResultCallbackListener;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import com.seven.movie.common.utils.UriUtils;
import com.seven.movie.commonres.image.HImageConfig;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0004\t\n\u000b\fB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/search/img/SelectImg;", "", "()V", "choosePicListener", "Lcom/seven/movie/search/img/SelectImg$ChoosePicListener;", "chooseImg", "", "activity", "Landroid/app/Activity;", "ChoosePicListener", "Companion", "ImgEngine", "ResultCallback", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class SelectImg {
    public static final Companion Companion = new Companion(null);
    public static final int MAX_IMG_FILE_SIZE = 3145728;
    public static final int MAX_IMG_PX_SIZE = 4000;
    private ChoosePicListener choosePicListener;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/search/img/SelectImg$ChoosePicListener;", "", "selectImg", "", "imgPath", "", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface ChoosePicListener {
        void selectImg(@NotNull String str);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/search/img/SelectImg$Companion;", "", "()V", "MAX_IMG_FILE_SIZE", "", "MAX_IMG_PX_SIZE", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void chooseImg(@Nullable Activity activity, @NotNull ChoosePicListener choosePicListener) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(choosePicListener, "choosePicListener");
        this.choosePicListener = choosePicListener;
        PictureSelectionModel minimumCompressSize = PictureSelector.create(activity).openGallery(PictureMimeType.ofImage()).imageEngine((activity == null || (applicationContext = activity.getApplicationContext()) == null) ? null : new ImgEngine(applicationContext)).setPictureWindowAnimationStyle(new PictureWindowAnimationStyle()).setRecyclerAnimationMode(-1).isWithVideoImage(true).maxSelectNum(1).imageSpanCount(4).isReturnEmpty(false).closeAndroidQChangeWH(true).setRequestedOrientation(-1).isOriginalImageControl(false).isPreviewImage(false).isPreviewVideo(false).isZoomAnim(true).isCamera(false).isPageStrategy(false).minimumCompressSize(100);
        Intrinsics.checkNotNull(activity);
        minimumCompressSize.forResult(new ResultCallback(choosePicListener, activity));
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u00020\t2\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/search/img/SelectImg$ResultCallback;", "Lcom/luck/picture/lib/listener/OnResultCallbackListener;", "Lcom/luck/picture/lib/entity/LocalMedia;", "choosePicListener", "Lcom/seven/movie/search/img/SelectImg$ChoosePicListener;", "context", "Landroid/content/Context;", "(Lcom/seven/movie/search/img/SelectImg$ChoosePicListener;Landroid/content/Context;)V", "onCancel", "", "onResult", C1050l.f661c, "", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public static final class ResultCallback implements OnResultCallbackListener<LocalMedia> {
        private ChoosePicListener choosePicListener;
        private Context context;

        @Override // com.luck.picture.lib.listener.OnResultCallbackListener
        public void onCancel() {
        }

        public ResultCallback(@NotNull ChoosePicListener choosePicListener, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(choosePicListener, "choosePicListener");
            Intrinsics.checkNotNullParameter(context, "context");
            this.choosePicListener = choosePicListener;
            this.context = context;
        }

        @Override // com.luck.picture.lib.listener.OnResultCallbackListener
        public void onResult(@Nullable List<LocalMedia> list) {
            String str;
            File imgFile;
            boolean startsWith$default;
            Boolean bool = null;
            LocalMedia localMedia = list != null ? list.get(0) : null;
            if (localMedia != null) {
                str = localMedia.getPath();
            } else {
                str = null;
            }
            if (str != null) {
                if (str != null) {
                    String lowerCase = str.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                    if (lowerCase != null) {
                        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(lowerCase, UriUtil.LOCAL_CONTENT_SCHEME, false, 2, null);
                        bool = Boolean.valueOf(startsWith$default);
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
            }
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                imgFile = UriUtils.uri2File(Uri.parse(str));
            } else {
                imgFile = new File(str);
            }
            if (!imgFile.exists()) {
                Toast.makeText(this.context, "选择的图片找不到了！", 0).show();
                return;
            }
            int[] size = ImageUtils.getSize(imgFile);
            if (size == null || size.length < 2) {
                Toast.makeText(this.context, "图片过大，请压缩后再搜索！", 0).show();
            } else if (size[0] > 4000 || size[1] > 4000) {
                Toast.makeText(this.context, "图片过大，请压缩后再搜索！", 0).show();
            } else {
                Intrinsics.checkNotNullExpressionValue(imgFile, "imgFile");
                String curImgPath = imgFile.getAbsolutePath();
                if (imgFile.length() > ((long) SelectImg.MAX_IMG_FILE_SIZE)) {
                    byte[] bitmap2Bytes = ImageUtils.bitmap2Bytes(ImageUtils.compressByQuality(ImageUtils.getBitmap(imgFile), 10), Bitmap.CompressFormat.JPEG);
                    StringBuilder sb = new StringBuilder();
                    File externalStorageDirectory = Environment.getExternalStorageDirectory();
                    Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "Environment.getExternalStorageDirectory()");
                    sb.append(externalStorageDirectory.getAbsolutePath());
                    sb.append(File.separator);
                    sb.append("temp");
                    File file = new File(sb.toString());
                    if (!FileIOUtils.isFileExists(file)) {
                        FileIOUtils.createOrExistsDir(file);
                    }
                    curImgPath = file.getAbsolutePath() + File.separator + "imgTemp.jpg";
                    File file2 = new File(curImgPath);
                    if (!FileIOUtils.isFileExists(file2)) {
                        FileIOUtils.deleteFileByPath(curImgPath);
                    }
                    FileIOUtils.writeFileFromBytesByChannel(file2, bitmap2Bytes, true);
                }
                ChoosePicListener choosePicListener = this.choosePicListener;
                if (choosePicListener != null) {
                    Intrinsics.checkNotNullExpressionValue(curImgPath, "curImgPath");
                    choosePicListener.selectImg(curImgPath);
                }
            }
        }
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u000e\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u000f\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J*\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J4\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/search/img/SelectImg$ImgEngine;", "Lcom/luck/picture/lib/engine/ImageEngine;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "imgLoader", "Lcom/seven/movie/commonres/image/HImageConfig;", "loadAsGifImage", "", "url", "", "imageView", "Landroid/widget/ImageView;", "loadFolderImage", "loadGridImage", "loadImage", "longImageView", "Lcom/luck/picture/lib/widget/longimage/SubsamplingScaleImageView;", "callback", "Lcom/luck/picture/lib/listener/OnImageCompleteCallback;", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public static final class ImgEngine implements ImageEngine {
        private Context context;
        private HImageConfig imgLoader;

        public ImgEngine(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.imgLoader = new HImageConfig(context);
        }

        @Override // com.luck.picture.lib.engine.ImageEngine
        public void loadImage(@NotNull Context context, @NotNull String url, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadImg(imageView, url);
        }

        @Override // com.luck.picture.lib.engine.ImageEngine
        public void loadImage(@NotNull Context context, @NotNull String url, @NotNull ImageView imageView, @Nullable SubsamplingScaleImageView subsamplingScaleImageView, @Nullable OnImageCompleteCallback onImageCompleteCallback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadImg(imageView, url);
        }

        @Override // com.luck.picture.lib.engine.ImageEngine
        public void loadImage(@NotNull Context context, @NotNull String url, @NotNull ImageView imageView, @Nullable SubsamplingScaleImageView subsamplingScaleImageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadImg(imageView, url);
        }

        @Override // com.luck.picture.lib.engine.ImageEngine
        public void loadFolderImage(@NotNull Context context, @NotNull String url, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadImg(imageView, url);
        }

        @Override // com.luck.picture.lib.engine.ImageEngine
        public void loadAsGifImage(@NotNull Context context, @NotNull String url, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadGifImg(imageView, url);
        }

        @Override // com.luck.picture.lib.engine.ImageEngine
        public void loadGridImage(@NotNull Context context, @NotNull String url, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadImgForSize(imageView, url, 200, 200);
        }
    }
}
