package com.seven.movie.player.mvp.uitls;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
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
import timber.log.Timber;

/* loaded from: classes2.dex */
public class PreviewUtils {
    public static String endName = ".pre";
    private static PreviewBean previewBean;
    public static String folder = PathUtils.getExternalStoragePath() + File.separator + "previewImg";
    public static String firstStr = "noodle_";
    public static String Large = firstStr + "l_";
    private static int lastDuration = 0;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void startDownload(com.seven.movie.player.mvp.model.PreviewSmallEntity r3, android.widget.ImageView r4, java.lang.String r5, java.lang.Integer r6) {
        /*
            java.lang.String r0 = "previewUtil"
            timber.log.Timber$Tree r0 = timber.log.Timber.tag(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "downd=="
            r1.append(r2)
            java.lang.String r2 = r3.getUrl()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0.i(r1, r2)
            android.content.Context r0 = r4.getContext()     // Catch: InterruptedException -> 0x0040, ExecutionException -> 0x0045
            com.bumptech.glide.RequestManager r0 = com.bumptech.glide.Glide.with(r0)     // Catch: InterruptedException -> 0x0040, ExecutionException -> 0x0045
            com.bumptech.glide.RequestBuilder r0 = r0.asBitmap()     // Catch: InterruptedException -> 0x0040, ExecutionException -> 0x0045
            java.lang.String r1 = r3.getUrl()     // Catch: InterruptedException -> 0x0040, ExecutionException -> 0x0045
            com.bumptech.glide.RequestBuilder r0 = r0.load(r1)     // Catch: InterruptedException -> 0x0040, ExecutionException -> 0x0045
            com.bumptech.glide.request.FutureTarget r0 = r0.submit()     // Catch: InterruptedException -> 0x0040, ExecutionException -> 0x0045
            java.lang.Object r0 = r0.get()     // Catch: InterruptedException -> 0x0040, ExecutionException -> 0x0045
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: InterruptedException -> 0x0040, ExecutionException -> 0x0045
            goto L_0x004a
        L_0x0040:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x0049
        L_0x0045:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0049:
            r0 = 0
        L_0x004a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            java.lang.String r5 = java.io.File.separator
            r1.append(r5)
            java.lang.String r3 = r3.getKey()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            saveBitmap(r0, r3)
            if (r6 == 0) goto L_0x007d
            int r3 = com.seven.movie.player.mvp.uitls.PreviewUtils.lastDuration
            int r3 = r3 / 1000
            int r5 = r6.intValue()
            int r5 = r5 / 1000
            if (r3 != r5) goto L_0x007d
            com.seven.movie.player.mvp.model.PreviewBean r3 = com.seven.movie.player.mvp.uitls.PreviewUtils.previewBean
            int r5 = r6.intValue()
            r6 = 1
            startPrview(r3, r5, r4, r6)
        L_0x007d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.player.mvp.uitls.PreviewUtils.startDownload(com.seven.movie.player.mvp.model.PreviewSmallEntity, android.widget.ImageView, java.lang.String, java.lang.Integer):void");
    }

    public static void startPrview(final PreviewBean previewBean2, final int i, final ImageView imageView, boolean z) {
        String str;
        String[] split;
        try {
            if (previewBean2.getpVideoAddr() != null && previewBean2.getpVideoAddr().getThumbnail() != null) {
                if (z || lastDuration / 1000 != i / 1000) {
                    File file = new File(folder);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    String str2 = folder + File.separator + firstStr + previewBean2.getVideoId();
                    File file2 = new File(str2);
                    if (!file2.exists()) {
                        file2.mkdir();
                    }
                    previewBean = previewBean2;
                    lastDuration = i;
                    final int[] realPosition = getRealPosition(previewBean2, i, true);
                    boolean exists = new File(str2 + File.separator + Large + realPosition[0] + endName).exists();
                    if (!PermissionUtil.hasPermission(AppManager.getAppManager().getTopActivity(), Permission.WRITE_EXTERNAL_STORAGE)) {
                        String imgUrlOutside = HImageConfig.getImgUrlOutside(previewBean2.getpVideoAddr().getThumbnail().getPath());
                        if (imgUrlOutside.contains("?")) {
                            if (imgUrlOutside.split("\\?").length == 2) {
                                imgUrlOutside = split[0] + previewBean2.getpVideoAddr().getThumbnail().getLarge() + "?" + split[1];
                            }
                        } else {
                            imgUrlOutside = imgUrlOutside + previewBean2.getpVideoAddr().getThumbnail().getLarge();
                        }
                        final String format = String.format(imgUrlOutside, Integer.valueOf(realPosition[0]));
                        try {
                            AppManager.getAppManager().getTopActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.player.mvp.uitls.PreviewUtils.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Glide.with(imageView.getContext()).asBitmap().load(format).into((RequestBuilder<Bitmap>) new SimpleTarget() { // from class: com.seven.movie.player.mvp.uitls.PreviewUtils.1.1
                                        @Override // com.bumptech.glide.request.target.Target
                                        public void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                                            int i2 = PreviewUtils.lastDuration / 1000;
                                            AnonymousClass1 r0 = AnonymousClass1.this;
                                            if (i2 == i / 1000) {
                                                PreviewUtils.showImage(true, realPosition, (Bitmap) obj, imageView);
                                            }
                                        }
                                    });
                                }
                            });
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else {
                        if (!exists) {
                            int[] realPosition2 = getRealPosition(previewBean2, i, false);
                            str = str2 + File.separator + firstStr + realPosition2[0] + endName;
                            File file3 = new File(str);
                            Timber.tag("previewUtil").i("check path==" + str + ConstantUtils.PLACEHOLDER_STR_ONE + file3.exists(), new Object[0]);
                            if (!file3.exists() || file3.length() <= 10) {
                                final int[] realPosition3 = getRealPosition(previewBean2, i, false);
                                new Thread() { // from class: com.seven.movie.player.mvp.uitls.PreviewUtils.3
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        String[] split2;
                                        super.run();
                                        String imgUrlOutside2 = HImageConfig.getImgUrlOutside(PreviewBean.this.getpVideoAddr().getThumbnail().getPath());
                                        if (imgUrlOutside2.contains("?")) {
                                            if (imgUrlOutside2.split("\\?").length == 2) {
                                                imgUrlOutside2 = split2[0] + PreviewBean.this.getpVideoAddr().getThumbnail().getSmall() + "?" + split2[1];
                                            }
                                        } else {
                                            imgUrlOutside2 = imgUrlOutside2 + PreviewBean.this.getpVideoAddr().getThumbnail().getSmall();
                                        }
                                        PreviewUtils.startDownload(new PreviewSmallEntity(PreviewUtils.firstStr + realPosition3[0] + PreviewUtils.endName, String.format(imgUrlOutside2, Integer.valueOf(realPosition3[0]))), imageView, PreviewUtils.folder + File.separator + PreviewUtils.firstStr + PreviewBean.this.getVideoId(), Integer.valueOf(i));
                                    }
                                }.start();
                                return;
                            }
                            new Thread() { // from class: com.seven.movie.player.mvp.uitls.PreviewUtils.2
                                @Override // java.lang.Thread, java.lang.Runnable
                                public void run() {
                                    String[] split2;
                                    super.run();
                                    String imgUrlOutside2 = HImageConfig.getImgUrlOutside(PreviewBean.this.getpVideoAddr().getThumbnail().getPath());
                                    if (imgUrlOutside2.contains("?")) {
                                        if (imgUrlOutside2.split("\\?").length == 2) {
                                            imgUrlOutside2 = split2[0] + PreviewBean.this.getpVideoAddr().getThumbnail().getLarge() + "?" + split2[1];
                                        }
                                    } else {
                                        imgUrlOutside2 = imgUrlOutside2 + PreviewBean.this.getpVideoAddr().getThumbnail().getLarge();
                                    }
                                    PreviewUtils.startDownload(new PreviewSmallEntity(PreviewUtils.Large + realPosition[0] + PreviewUtils.endName, String.format(imgUrlOutside2, Integer.valueOf(realPosition[0]))), imageView, PreviewUtils.folder + File.separator + PreviewUtils.firstStr + PreviewBean.this.getVideoId(), Integer.valueOf(i));
                                }
                            }.start();
                            realPosition = realPosition2;
                        } else {
                            str = str2 + File.separator + Large + realPosition[0] + endName;
                        }
                        Timber.tag("previewUtil").i("startPrview path==" + str + ConstantUtils.PLACEHOLDER_STR_ONE + exists, new Object[0]);
                        showImage(exists, realPosition, Glide.with(imageView.getContext()).asBitmap().load(new File(str)).apply((BaseRequestOptions<?>) new RequestOptions().diskCacheStrategy(DiskCacheStrategy.NONE).skipMemoryCache(true)).submit().get(), imageView);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showImage(boolean z, int[] iArr, Bitmap bitmap, final ImageView imageView) {
        int i = z ? 5 : 10;
        int width = bitmap.getWidth() / i;
        int i2 = 450 / i;
        final Bitmap createBitmap = Bitmap.createBitmap(bitmap, ((iArr[1] - 1) % i) * width, ((iArr[1] - 1) / i) * i2, width, i2);
        imageView.post(new Runnable() { // from class: com.seven.movie.player.mvp.uitls.-$$Lambda$PreviewUtils$9uSRmOnxVOLb8zgiavrgcHk9Gmg
            @Override // java.lang.Runnable
            public final void run() {
                imageView.setImageBitmap(createBitmap);
            }
        });
    }

    public static int[] getRealPosition(PreviewBean previewBean2, int i, boolean z) {
        float f = i / 1000;
        if (f <= 0.0f) {
            f = 1.0f;
        }
        int i2 = z ? 25 : 100;
        int[] iArr = new int[2];
        iArr[0] = (int) Math.ceil(f / (previewBean2.getpVideoAddr().getThumbnail().getDuration() * i2));
        int ceil = (int) Math.ceil((f % (previewBean2.getpVideoAddr().getThumbnail().getDuration() * i2)) / previewBean2.getpVideoAddr().getThumbnail().getDuration());
        if (ceil == 0) {
            ceil = 1;
        }
        iArr[1] = ceil;
        Timber.tag("previewUtil").i("getRealPosition:" + z + ConstantUtils.PLACEHOLDER_STR_ONE + f + "_" + iArr[0] + "_" + iArr[1], new Object[0]);
        return iArr;
    }

    public static String[] getParentSmallKey(PreviewBean previewBean2, int i) {
        float duration = ((i / 1000) / previewBean2.getpVideoAddr().getThumbnail().getDuration()) / 100.0f;
        int i2 = duration % 1.0f == 0.0f ? (int) duration : ((int) duration) + 1;
        String[] strArr = new String[i2];
        int i3 = 0;
        while (i3 < i2) {
            StringBuilder sb = new StringBuilder();
            int i4 = i3 + 1;
            sb.append(i4);
            sb.append("");
            strArr[i3] = sb.toString();
            i3 = i4;
        }
        return strArr;
    }

    public static void saveBitmap(Bitmap bitmap, String str) {
        Timber.Tree tag = Timber.tag("previewUtil");
        tag.i("save path==" + str, new Object[0]);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        try {
            File file = new File(str);
            file.createNewFile();
            bitmap.compress(compressFormat, 100, new FileOutputStream(file, false));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
