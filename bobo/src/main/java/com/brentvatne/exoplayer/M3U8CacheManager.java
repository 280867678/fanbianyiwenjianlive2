package com.brentvatne.exoplayer;

import android.text.TextUtils;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.io.File;
import java.math.BigDecimal;

public class M3U8CacheManager extends ReactContextBaseJavaModule {
    static ReactApplicationContext RCTContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "M3U8CacheManager";
    }

    public M3U8CacheManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        RCTContext = reactApplicationContext;
    }

    @ReactMethod
    public void getTotalCacheLength(Promise promise) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(getFormatSize((double) getFolderSize(new File(RCTContext.getApplicationContext().getExternalCacheDir().getAbsolutePath(), "video"))));
        } catch (Exception e) {
            e.printStackTrace();
        }
        promise.resolve(sb.toString());
    }

    @ReactMethod
    public void clearAllCache(Promise promise) {
        deleteFolderFile(RCTContext.getApplicationContext().getExternalCacheDir().getAbsolutePath(), false);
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

    private static String getFormatSize(double d) {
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
