package com.seven.movie.player.mvp.uitls;

import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.common.use.util.PathUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.player.mvp.model.PreviewBean;
import com.seven.movie.player.mvp.model.PreviewSmallEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.yanzhenjie.permission.Permission;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.ExecutionException;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class PreviewUtils {
    public static String Large = null;
    public static String endName = ".pre";
    public static String firstStr = "noodle_";
    public static String folder;
    private static int lastDuration = 0;
    private static PreviewBean previewBean;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PathUtils.getExternalStoragePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("previewImg");
        folder = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(firstStr);
        stringBuilder.append("l_");
        Large = stringBuilder.toString();
    }

    public static void startDownload(PreviewSmallEntity previewSmallEntity, ImageView imageView, String str, Integer num) {
        Bitmap bitmap;
        Tree tag = Timber.tag("previewUtil");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("downd==");
        stringBuilder.append(previewSmallEntity.getUrl());
        tag.i(stringBuilder.toString(), new Object[0]);
        try {
            bitmap = (Bitmap) Glide.with(imageView.getContext()).asBitmap().load(previewSmallEntity.getUrl()).submit().get();
        } catch (ExecutionException e) {
            e.printStackTrace();
            bitmap = null;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(File.separator);
            stringBuilder.append(previewSmallEntity.getKey());
            saveBitmap(bitmap, stringBuilder.toString());
            if (num != null) {
                return;
            }
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            bitmap = null;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(File.separator);
            stringBuilder.append(previewSmallEntity.getKey());
            saveBitmap(bitmap, stringBuilder.toString());
            if (num != null) {
            }
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(File.separator);
        stringBuilder.append(previewSmallEntity.getKey());
        saveBitmap(bitmap, stringBuilder.toString());
        if (num != null && lastDuration / 1000 == num.intValue() / 1000) {
            startPrview(previewBean, num.intValue(), imageView, true);
        }
    }

    public static void startPrview(final PreviewBean previewBean, final int i, final ImageView imageView, boolean z) {
        Object obj = "?";
        try {
            if (!(previewBean.getpVideoAddr() == null || previewBean.getpVideoAddr().getThumbnail() == null)) {
                if (z || lastDuration / 1000 != i / 1000) {
                    z = new File(folder);
                    if (!z.exists()) {
                        z.mkdir();
                    }
                    z = new StringBuilder();
                    z.append(folder);
                    z.append(File.separator);
                    z.append(firstStr);
                    z.append(previewBean.getVideoId());
                    z = z.toString();
                    File file = new File(z);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    previewBean = previewBean;
                    lastDuration = i;
                    final int[] realPosition = getRealPosition(previewBean, i, true);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(z);
                    stringBuilder.append(File.separator);
                    stringBuilder.append(Large);
                    stringBuilder.append(realPosition[0]);
                    stringBuilder.append(endName);
                    boolean exists = new File(stringBuilder.toString()).exists();
                    if (PermissionUtil.hasPermission(AppManager.getAppManager().getTopActivity(), Permission.WRITE_EXTERNAL_STORAGE)) {
                        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
                        String str2 = "previewUtil";
                        if (exists) {
                            previewBean = new StringBuilder();
                            previewBean.append(z);
                            previewBean.append(File.separator);
                            previewBean.append(Large);
                            previewBean.append(realPosition[0]);
                            previewBean.append(endName);
                            z = previewBean.toString();
                        } else {
                            int[] realPosition2 = getRealPosition(previewBean, i, false);
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(z);
                            stringBuilder2.append(File.separator);
                            stringBuilder2.append(firstStr);
                            stringBuilder2.append(realPosition2[0]);
                            stringBuilder2.append(endName);
                            z = stringBuilder2.toString();
                            File file2 = new File(z);
                            Tree tag = Timber.tag(str2);
                            StringBuilder stringBuilder3 = new StringBuilder();
                            stringBuilder3.append("check path==");
                            stringBuilder3.append(z);
                            stringBuilder3.append(str);
                            stringBuilder3.append(file2.exists());
                            tag.i(stringBuilder3.toString(), new Object[0]);
                            if (!file2.exists() || file2.length() <= 10) {
                                z = getRealPosition(previewBean, i, false);
                                new Thread() {
                                    public void run() {
                                        super.run();
                                        String imgUrlOutside = HImageConfig.getImgUrlOutside(previewBean.getpVideoAddr().getThumbnail().getPath());
                                        Object obj = "?";
                                        if (imgUrlOutside.contains(obj)) {
                                            String[] split = imgUrlOutside.split("\\?");
                                            if (split.length == 2) {
                                                StringBuilder stringBuilder = new StringBuilder();
                                                stringBuilder.append(split[0]);
                                                stringBuilder.append(previewBean.getpVideoAddr().getThumbnail().getSmall());
                                                stringBuilder.append(obj);
                                                stringBuilder.append(split[1]);
                                                imgUrlOutside = stringBuilder.toString();
                                            }
                                        } else {
                                            StringBuilder stringBuilder2 = new StringBuilder();
                                            stringBuilder2.append(imgUrlOutside);
                                            stringBuilder2.append(previewBean.getpVideoAddr().getThumbnail().getSmall());
                                            imgUrlOutside = stringBuilder2.toString();
                                        }
                                        imgUrlOutside = String.format(imgUrlOutside, new Object[]{Integer.valueOf(z[0])});
                                        StringBuilder stringBuilder3 = new StringBuilder();
                                        stringBuilder3.append(PreviewUtils.firstStr);
                                        stringBuilder3.append(z[0]);
                                        stringBuilder3.append(PreviewUtils.endName);
                                        PreviewSmallEntity previewSmallEntity = new PreviewSmallEntity(stringBuilder3.toString(), imgUrlOutside);
                                        ImageView imageView = imageView;
                                        stringBuilder3 = new StringBuilder();
                                        stringBuilder3.append(PreviewUtils.folder);
                                        stringBuilder3.append(File.separator);
                                        stringBuilder3.append(PreviewUtils.firstStr);
                                        stringBuilder3.append(previewBean.getVideoId());
                                        PreviewUtils.startDownload(previewSmallEntity, imageView, stringBuilder3.toString(), Integer.valueOf(i));
                                    }
                                }.start();
                                return;
                            }
                            new Thread() {
                                public void run() {
                                    super.run();
                                    String imgUrlOutside = HImageConfig.getImgUrlOutside(previewBean.getpVideoAddr().getThumbnail().getPath());
                                    Object obj = "?";
                                    if (imgUrlOutside.contains(obj)) {
                                        String[] split = imgUrlOutside.split("\\?");
                                        if (split.length == 2) {
                                            StringBuilder stringBuilder = new StringBuilder();
                                            stringBuilder.append(split[0]);
                                            stringBuilder.append(previewBean.getpVideoAddr().getThumbnail().getLarge());
                                            stringBuilder.append(obj);
                                            stringBuilder.append(split[1]);
                                            imgUrlOutside = stringBuilder.toString();
                                        }
                                    } else {
                                        StringBuilder stringBuilder2 = new StringBuilder();
                                        stringBuilder2.append(imgUrlOutside);
                                        stringBuilder2.append(previewBean.getpVideoAddr().getThumbnail().getLarge());
                                        imgUrlOutside = stringBuilder2.toString();
                                    }
                                    imgUrlOutside = String.format(imgUrlOutside, new Object[]{Integer.valueOf(realPosition[0])});
                                    StringBuilder stringBuilder3 = new StringBuilder();
                                    stringBuilder3.append(PreviewUtils.Large);
                                    stringBuilder3.append(realPosition[0]);
                                    stringBuilder3.append(PreviewUtils.endName);
                                    PreviewSmallEntity previewSmallEntity = new PreviewSmallEntity(stringBuilder3.toString(), imgUrlOutside);
                                    ImageView imageView = imageView;
                                    stringBuilder3 = new StringBuilder();
                                    stringBuilder3.append(PreviewUtils.folder);
                                    stringBuilder3.append(File.separator);
                                    stringBuilder3.append(PreviewUtils.firstStr);
                                    stringBuilder3.append(previewBean.getVideoId());
                                    PreviewUtils.startDownload(previewSmallEntity, imageView, stringBuilder3.toString(), Integer.valueOf(i));
                                }
                            }.start();
                            realPosition = realPosition2;
                        }
                        previewBean = Timber.tag(str2);
                        i = new StringBuilder();
                        i.append("startPrview path==");
                        i.append(z);
                        i.append(str);
                        i.append(exists);
                        previewBean.i(i.toString(), new Object[0]);
                        RequestOptions requestOptions = (RequestOptions) ((RequestOptions) new RequestOptions().diskCacheStrategy(DiskCacheStrategy.NONE)).skipMemoryCache(true);
                        showImage(exists, realPosition, (Bitmap) Glide.with(imageView.getContext()).asBitmap().load(new File(z)).apply(requestOptions).submit().get(), imageView);
                        return;
                    }
                    z = HImageConfig.getImgUrlOutside(previewBean.getpVideoAddr().getThumbnail().getPath());
                    if (z.contains(obj)) {
                        String[] split = z.split("\\?");
                        if (split.length == 2) {
                            z = new StringBuilder();
                            z.append(split[0]);
                            z.append(previewBean.getpVideoAddr().getThumbnail().getLarge());
                            z.append(obj);
                            z.append(split[1]);
                            z = z.toString();
                        }
                    } else {
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(z);
                        stringBuilder4.append(previewBean.getpVideoAddr().getThumbnail().getLarge());
                        z = stringBuilder4.toString();
                    }
                    previewBean = String.format(z, new Object[]{Integer.valueOf(realPosition[0])});
                    try {
                        AppManager.getAppManager().getTopActivity().runOnUiThread(new Runnable() {
                            public void run() {
                                Glide.with(imageView.getContext()).asBitmap().load(previewBean).into(new SimpleTarget() {
                                    public void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                                        transition = PreviewUtils.lastDuration / 1000;
                                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                        if (transition == i / 1000) {
                                            PreviewUtils.showImage(true, realPosition, (Bitmap) obj, imageView);
                                        }
                                    }
                                });
                            }
                        });
                    } catch (PreviewBean previewBean2) {
                        previewBean2.printStackTrace();
                    }
                }
            }
        } catch (PreviewBean previewBean22) {
            previewBean22.printStackTrace();
        }
    }

    public static void showImage(boolean z, int[] iArr, Bitmap bitmap, ImageView imageView) {
        z = z ? true : true;
        int width = bitmap.getWidth() / z;
        int i = 450 / z;
        imageView.post(new -$$Lambda$PreviewUtils$9uSRmOnxVOLb8zgiavrgcHk9Gmg(imageView, Bitmap.createBitmap(bitmap, ((iArr[1] - 1) % z) * width, ((iArr[1] - 1) / z) * i, width, i)));
    }

    public static int[] getRealPosition(PreviewBean previewBean, int i, boolean z) {
        i = (float) (i / 1000);
        if (i <= 0) {
            i = 1065353216;
        }
        int i2 = z ? 25 : 100;
        int[] iArr = new int[2];
        iArr[0] = (int) Math.ceil((double) (i / ((float) (previewBean.getpVideoAddr().getThumbnail().getDuration() * i2))));
        previewBean = (int) Math.ceil((double) ((i % ((float) (previewBean.getpVideoAddr().getThumbnail().getDuration() * i2))) / ((float) previewBean.getpVideoAddr().getThumbnail().getDuration())));
        if (previewBean == null) {
            previewBean = true;
        }
        iArr[1] = previewBean;
        previewBean = Timber.tag("previewUtil");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getRealPosition:");
        stringBuilder.append(z);
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(i);
        i = "_";
        stringBuilder.append(i);
        stringBuilder.append(iArr[0]);
        stringBuilder.append(i);
        stringBuilder.append(iArr[1]);
        previewBean.i(stringBuilder.toString(), new Object[0]);
        return iArr;
    }

    public static String[] getParentSmallKey(PreviewBean previewBean, int i) {
        i = (((float) (i / 1000)) / ((float) previewBean.getpVideoAddr().getThumbnail().getDuration())) / 1120403456;
        previewBean = i % 1065353216 == 0.0f ? (int) i : ((int) i) + 1;
        i = new String[previewBean];
        int i2 = 0;
        while (i2 < previewBean) {
            StringBuilder stringBuilder = new StringBuilder();
            int i3 = i2 + 1;
            stringBuilder.append(i3);
            stringBuilder.append("");
            i[i2] = stringBuilder.toString();
            i2 = i3;
        }
        return i;
    }

    public static void saveBitmap(Bitmap bitmap, String str) {
        Tree tag = Timber.tag("previewUtil");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("save path==");
        stringBuilder.append(str);
        tag.i(stringBuilder.toString(), new Object[0]);
        CompressFormat compressFormat = CompressFormat.JPEG;
        try {
            File file = new File(str);
            file.createNewFile();
            bitmap.compress(compressFormat, 100, new FileOutputStream(file, false));
        } catch (Bitmap bitmap2) {
            bitmap2.printStackTrace();
        }
    }
}
