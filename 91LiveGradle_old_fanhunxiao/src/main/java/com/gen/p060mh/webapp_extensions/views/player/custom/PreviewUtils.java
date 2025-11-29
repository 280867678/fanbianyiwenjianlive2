package com.gen.p060mh.webapp_extensions.views.player.custom;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.common.use.util.PathUtils;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.MD5Utils;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLDecoder;
import java.util.List;
import java.util.concurrent.ExecutionException;
import timber.log.Timber;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.PreviewUtils */
public class PreviewUtils {
    public static String firstStr = "hlw_";
    public static String folder = (PathUtils.getExternalStoragePath() + File.separator + "previewImg");

    static {
        String str = firstStr + "l_";
    }

    public static void startPreView(String str, List list, final ImageView imageView) {
        try {
            final String str2 = URLDecoder.decode(str + list.get(1), EncryptUtil.CHARSET).split("#")[0];
            File file = new File(folder);
            if (!file.exists()) {
                file.mkdirs();
            }
            final String str3 = folder + File.separator + firstStr + MD5Utils.to32Str(list.get(1).toString()) + ".jpg";
            Logger.m1711i(str3);
            final String[] split = URLDecoder.decode(str + list.get(1), EncryptUtil.CHARSET).split("#")[1].split(SimpleComparison.EQUAL_TO_OPERATION)[1].split(",");
            new Thread() {
                /* class com.gen.p060mh.webapp_extensions.views.player.custom.PreviewUtils.C17451 */
                Bitmap bitmap = null;
                File file = new File(str3);

                public void run() {
                    try {
                        if (this.file.exists()) {
                            Logger.m1711i(this.file.getPath());
                            this.bitmap = (Bitmap) Glide.with(imageView.getContext()).asBitmap().load(this.file).apply((BaseRequestOptions<?>) ((RequestOptions) ((RequestOptions) new RequestOptions().diskCacheStrategy(DiskCacheStrategy.NONE)).skipMemoryCache(true))).into(Integer.valueOf(split[2]).intValue() * 5, Integer.valueOf(split[3]).intValue() * 5).get();
                        } else {
                            Logger.m1711i(str2);
                            this.bitmap = (Bitmap) Glide.with(imageView.getContext()).asBitmap().load(str2).into(Integer.valueOf(split[2]).intValue() * 5, Integer.valueOf(split[3]).intValue() * 5).get();
                            PreviewUtils.saveBitmap(this.bitmap, str3);
                        }
                    } catch (ExecutionException e) {
                        e.printStackTrace();
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                    imageView.post(new Runnable() {
                        /* class com.gen.p060mh.webapp_extensions.views.player.custom.PreviewUtils.C17451.RunnableC17461 */

                        public void run() {
                            try {
                                PreviewUtils.showImage(split, C17451.this.bitmap, imageView);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                }
            }.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showImage(String[] strArr, Bitmap bitmap, final ImageView imageView) {
        final Bitmap createBitmap = Bitmap.createBitmap(bitmap, Integer.valueOf(strArr[0]).intValue(), Integer.valueOf(strArr[1]).intValue(), Integer.valueOf(strArr[2]).intValue(), Integer.valueOf(strArr[3]).intValue());
        imageView.post(new Runnable() {
            /* class com.gen.p060mh.webapp_extensions.views.player.custom.PreviewUtils.RunnableC17472 */

            public void run() {
                imageView.setImageBitmap(createBitmap);
            }
        });
    }

    public static void saveBitmap(Bitmap bitmap, String str) {
        Timber.Tree tag = Timber.tag("previewUtil");
        tag.mo60913i("save path==" + str, new Object[0]);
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
