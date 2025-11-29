package com.seven.movie.search.img;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap.CompressFormat;
import android.net.Uri;
import android.os.Environment;
import android.widget.ImageView;
import android.widget.Toast;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0004\t\n\u000b\fB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/seven/movie/search/img/SelectImg;", "", "()V", "choosePicListener", "Lcom/seven/movie/search/img/SelectImg$ChoosePicListener;", "chooseImg", "", "activity", "Landroid/app/Activity;", "ChoosePicListener", "Companion", "ImgEngine", "ResultCallback", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SelectImg {
    public static final Companion Companion = new Companion();
    public static final int MAX_IMG_FILE_SIZE = 3145728;
    public static final int MAX_IMG_PX_SIZE = 4000;
    private ChoosePicListener choosePicListener;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/search/img/SelectImg$ChoosePicListener;", "", "selectImg", "", "imgPath", "", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public interface ChoosePicListener {
        void selectImg(@NotNull String str);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/search/img/SelectImg$Companion;", "", "()V", "MAX_IMG_FILE_SIZE", "", "MAX_IMG_PX_SIZE", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u000e\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u000f\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J*\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J4\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/seven/movie/search/img/SelectImg$ImgEngine;", "Lcom/luck/picture/lib/engine/ImageEngine;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "imgLoader", "Lcom/seven/movie/commonres/image/HImageConfig;", "loadAsGifImage", "", "url", "", "imageView", "Landroid/widget/ImageView;", "loadFolderImage", "loadGridImage", "loadImage", "longImageView", "Lcom/luck/picture/lib/widget/longimage/SubsamplingScaleImageView;", "callback", "Lcom/luck/picture/lib/listener/OnImageCompleteCallback;", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class ImgEngine implements ImageEngine {
        private Context context;
        private HImageConfig imgLoader;

        public ImgEngine(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            this.imgLoader = new HImageConfig(context);
        }

        public void loadImage(@NotNull Context context, @NotNull String str, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadImg(imageView, str);
        }

        public void loadImage(@NotNull Context context, @NotNull String str, @NotNull ImageView imageView, @Nullable SubsamplingScaleImageView subsamplingScaleImageView, @Nullable OnImageCompleteCallback onImageCompleteCallback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadImg(imageView, str);
        }

        public void loadImage(@NotNull Context context, @NotNull String str, @NotNull ImageView imageView, @Nullable SubsamplingScaleImageView subsamplingScaleImageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadImg(imageView, str);
        }

        public void loadFolderImage(@NotNull Context context, @NotNull String str, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadImg(imageView, str);
        }

        public void loadAsGifImage(@NotNull Context context, @NotNull String str, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadGifImg(imageView, str);
        }

        public void loadGridImage(@NotNull Context context, @NotNull String str, @NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.imgLoader.loadImgForSize(imageView, str, 200, 200);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u00020\t2\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/seven/movie/search/img/SelectImg$ResultCallback;", "Lcom/luck/picture/lib/listener/OnResultCallbackListener;", "Lcom/luck/picture/lib/entity/LocalMedia;", "choosePicListener", "Lcom/seven/movie/search/img/SelectImg$ChoosePicListener;", "context", "Landroid/content/Context;", "(Lcom/seven/movie/search/img/SelectImg$ChoosePicListener;Landroid/content/Context;)V", "onCancel", "", "onResult", "result", "", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class ResultCallback implements OnResultCallbackListener<LocalMedia> {
        private ChoosePicListener choosePicListener;
        private Context context;

        public void onCancel() {
        }

        public ResultCallback(@NotNull ChoosePicListener choosePicListener, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(choosePicListener, "choosePicListener");
            Intrinsics.checkNotNullParameter(context, "context");
            this.choosePicListener = choosePicListener;
            this.context = context;
        }

        public void onResult(@Nullable List<LocalMedia> list) {
            Boolean bool = null;
            list = list != null ? (LocalMedia) list.get(0) : null;
            list = list != null ? list.getPath() : null;
            if (list != null) {
                if (list != null) {
                    String toLowerCase = list.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(toLowerCase, "(this as java.lang.String).toLowerCase()");
                    if (toLowerCase != null) {
                        bool = Boolean.valueOf(StringsKt.startsWith$default(toLowerCase, UriUtil.LOCAL_CONTENT_SCHEME, false, 2, null));
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
            }
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                list = UriUtils.uri2File(Uri.parse(list));
            } else {
                list = new File(list);
            }
            if (list.exists()) {
                int[] size = ImageUtils.getSize(list);
                CharSequence charSequence = "图片过大，请压缩后再搜索！";
                if (size != null) {
                    if (size.length >= 2) {
                        if (size[0] <= 4000) {
                            if (size[1] <= 4000) {
                                Intrinsics.checkNotNullExpressionValue(list, "imgFile");
                                String absolutePath = list.getAbsolutePath();
                                if (list.length() > ((long) SelectImg.MAX_IMG_FILE_SIZE)) {
                                    list = ImageUtils.bitmap2Bytes(ImageUtils.compressByQuality(ImageUtils.getBitmap(list), 10), CompressFormat.JPEG);
                                    StringBuilder stringBuilder = new StringBuilder();
                                    File externalStorageDirectory = Environment.getExternalStorageDirectory();
                                    Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "Environment.getExternalStorageDirectory()");
                                    stringBuilder.append(externalStorageDirectory.getAbsolutePath());
                                    stringBuilder.append(File.separator);
                                    stringBuilder.append("temp");
                                    externalStorageDirectory = new File(stringBuilder.toString());
                                    if (!FileIOUtils.isFileExists(externalStorageDirectory)) {
                                        FileIOUtils.createOrExistsDir(externalStorageDirectory);
                                    }
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(externalStorageDirectory.getAbsolutePath());
                                    stringBuilder.append(File.separator);
                                    stringBuilder.append("imgTemp.jpg");
                                    absolutePath = stringBuilder.toString();
                                    externalStorageDirectory = new File(absolutePath);
                                    if (!FileIOUtils.isFileExists(externalStorageDirectory)) {
                                        FileIOUtils.deleteFileByPath(absolutePath);
                                    }
                                    FileIOUtils.writeFileFromBytesByChannel(externalStorageDirectory, list, true);
                                }
                                list = this.choosePicListener;
                                if (list != null) {
                                    Intrinsics.checkNotNullExpressionValue(absolutePath, "curImgPath");
                                    list.selectImg(absolutePath);
                                }
                                return;
                            }
                        }
                        Toast.makeText(this.context, charSequence, 0).show();
                        return;
                    }
                }
                Toast.makeText(this.context, charSequence, 0).show();
                return;
            }
            Toast.makeText(this.context, "选择的图片找不到了！", 0).show();
        }
    }

    public final void chooseImg(@Nullable Activity activity, @NotNull ChoosePicListener choosePicListener) {
        ImageEngine imgEngine;
        Intrinsics.checkNotNullParameter(choosePicListener, "choosePicListener");
        this.choosePicListener = choosePicListener;
        PictureSelectionModel openGallery = PictureSelector.create(activity).openGallery(PictureMimeType.ofImage());
        if (activity != null) {
            Context applicationContext = activity.getApplicationContext();
            if (applicationContext != null) {
                imgEngine = new ImgEngine(applicationContext);
                openGallery = openGallery.imageEngine(imgEngine).setPictureWindowAnimationStyle(new PictureWindowAnimationStyle()).setRecyclerAnimationMode(-1).isWithVideoImage(true).maxSelectNum(1).imageSpanCount(4).isReturnEmpty(false).closeAndroidQChangeWH(true).setRequestedOrientation(-1).isOriginalImageControl(false).isPreviewImage(false).isPreviewVideo(false).isZoomAnim(true).isCamera(false).minimumCompressSize(100);
                Intrinsics.checkNotNull(activity);
                openGallery.forResult(new ResultCallback(choosePicListener, activity));
            }
        }
        imgEngine = null;
        openGallery = openGallery.imageEngine(imgEngine).setPictureWindowAnimationStyle(new PictureWindowAnimationStyle()).setRecyclerAnimationMode(-1).isWithVideoImage(true).maxSelectNum(1).imageSpanCount(4).isReturnEmpty(false).closeAndroidQChangeWH(true).setRequestedOrientation(-1).isOriginalImageControl(false).isPreviewImage(false).isPreviewVideo(false).isZoomAnim(true).isCamera(false).minimumCompressSize(100);
        Intrinsics.checkNotNull(activity);
        openGallery.forResult(new ResultCallback(choosePicListener, activity));
    }
}
