package com.jess.arms.utils;

import android.content.Context;
import com.danikula.videocache.file.strategy.StorageCacheManager;
import java.io.File;
import java.math.BigDecimal;

/* loaded from: classes6.dex */
public class CacheUtils {
    public static String getFormatSize(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return d + "B";
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            BigDecimal bigDecimal = new BigDecimal(Double.toString(d2));
            return bigDecimal.setScale(2, 4).toPlainString() + "KB";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            BigDecimal bigDecimal2 = new BigDecimal(Double.toString(d3));
            return bigDecimal2.setScale(2, 4).toPlainString() + "MB";
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            BigDecimal bigDecimal3 = new BigDecimal(Double.toString(d4));
            return bigDecimal3.setScale(2, 4).toPlainString() + "GB";
        }
        BigDecimal bigDecimal4 = new BigDecimal(d5);
        return bigDecimal4.setScale(2, 4).toPlainString() + "TB";
    }

    public static String getCacheSize(Context context) {
        return getFormatSize(getCacheSize(new File(ArmsUtils.obtainAppComponentFromContext(context).cacheFile().getAbsolutePath() + File.separator)));
    }

    public static long getCacheSize(File file) {
        return DataHelper.getDirSize(file);
    }

    public static long getLongCacheSize(Context context) {
        return getCacheSize(new File(ArmsUtils.obtainAppComponentFromContext(context).cacheFile().getAbsolutePath() + File.separator));
    }

    public static boolean clearImageCache(Context context) {
        return DataHelper.deleteDir(new File(ArmsUtils.obtainAppComponentFromContext(context).cacheFile().getAbsolutePath() + File.separator));
    }

    public static boolean isClearCache(Context context, boolean z) {
        if (!z || getLongCacheSize(context) <= StorageCacheManager.MEM_UNIT_100_M) {
            return false;
        }
        return clearImageCache(context);
    }
}
