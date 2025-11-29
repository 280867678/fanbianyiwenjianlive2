package com.eg.android.AlipayGphone.a17a0c4424e01.cache;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.math.BigDecimal;

public class VideoCacheUtil {
    private static VideoCacheUtil inst;

    public static VideoCacheUtil getInstance() {
        if (inst == null) {
            inst = new VideoCacheUtil();
        }
        return inst;
    }

    public void clearVideoAllCache(Context context) {
        deleteFolderFile(context.getExternalCacheDir().getAbsolutePath() + "/video", true);
    }

    public long getCacheSize(Context context) {
        try {
            return getFolderSize(new File(context.getExternalCacheDir().getAbsolutePath(), "video"));
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    private long getFolderSize(File file) throws Exception {
        long j;
        long j2 = 0;
        try {
            File[] listFiles = file.listFiles();
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    j = getFolderSize(file2);
                } else {
                    j = file2.length();
                }
                j2 += j;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return j2;
    }

    private void deleteFolderFile(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            try {
                File file = new File(str);
                if (file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        deleteFolderFile(file2.getAbsolutePath(), true);
                    }
                }
                if (!z) {
                    return;
                }
                if (!file.isDirectory()) {
                    file.delete();
                } else if (file.listFiles().length == 0) {
                    file.delete();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public String getFormatSize(double d) {
        double d2 = d / 1024.0d;
        if (d == 0.0d) {
            return "0";
        }
        if (d2 < 1.0d) {
            return d + "Byte";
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
}
