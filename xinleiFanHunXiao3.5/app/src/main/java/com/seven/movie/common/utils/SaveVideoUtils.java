package com.seven.movie.common.utils;

import android.content.ContentValues;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.common.use.util.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class SaveVideoUtils {
    private static final String rootPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) + "/video";
    private static final String oldRootPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) + "/hlw";

    public static boolean saveFileToAlbum(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        createDirIfNotExist();
        File file2 = new File(rootPath + "/" + file.getName());
        boolean copyFile = copyFile(file, file2);
        MediaScannerConnection.scanFile(context, new String[]{file2.getPath()}, null, null);
        return copyFile;
    }

    public static String getRootPath() {
        FileUtils.createOrExistsDir(rootPath);
        return rootPath;
    }

    public static Map<String, String> getAlbumMp4File() {
        HashMap hashMap = new HashMap();
        File[] listFiles = new File(rootPath).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                hashMap.put(file.getName(), "");
            }
        }
        File[] listFiles2 = new File(oldRootPath).listFiles();
        if (listFiles2 == null) {
            return hashMap;
        }
        for (File file2 : listFiles2) {
            hashMap.put(file2.getName(), "");
        }
        return hashMap;
    }

    public static boolean isExistAlbumMp4File(String str) {
        return getAlbumMp4File().containsKey(str);
    }

    public static boolean isExistFile(String str) {
        return getAlbumMp4File().containsKey(str);
    }

    private static void createDirIfNotExist() {
        File file = new File(rootPath);
        if (!file.exists()) {
            try {
                file.mkdirs();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static boolean copyFile(File file, File file2) {
        if (!file.getAbsolutePath().equals(file2.getAbsolutePath())) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read >= 0) {
                        fileOutputStream.write(bArr, 0, read);
                    } else {
                        fileInputStream.close();
                        fileOutputStream.close();
                        return true;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public static void insertVideoToMediaStore(Context context, String str, long j, int i, int i2, long j2) {
        if (checkFile(str)) {
            long timeWrap = getTimeWrap(j);
            ContentValues initCommonContentValues = initCommonContentValues(str, timeWrap);
            initCommonContentValues.put("datetaken", Long.valueOf(timeWrap));
            if (j2 > 0) {
                initCommonContentValues.put("duration", Long.valueOf(j2));
            }
            if (Build.VERSION.SDK_INT > 16) {
                if (i > 0) {
                    initCommonContentValues.put("width", Integer.valueOf(i));
                }
                if (i2 > 0) {
                    initCommonContentValues.put("height", Integer.valueOf(i2));
                }
            }
            initCommonContentValues.put("mime_type", getVideoMimeType(str));
            context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, initCommonContentValues);
            MediaScannerConnection.scanFile(context, new String[]{str}, null, null);
        }
    }

    public static void scanMediaFile(Context context, String str) {
        MediaScannerConnection.scanFile(context, new String[]{str}, null, null);
    }

    private static ContentValues initCommonContentValues(String str, long j) {
        ContentValues contentValues = new ContentValues();
        File file = new File(str);
        long timeWrap = getTimeWrap(j);
        contentValues.put("title", file.getName());
        contentValues.put("_display_name", file.getName());
        contentValues.put("date_modified", Long.valueOf(timeWrap));
        contentValues.put("date_added", Long.valueOf(timeWrap));
        contentValues.put("_data", file.getAbsolutePath());
        contentValues.put("_size", Long.valueOf(file.length()));
        return contentValues;
    }

    private static String getVideoMimeType(String str) {
        String lowerCase = str.toLowerCase();
        return (lowerCase.endsWith("mp4") || lowerCase.endsWith("mpeg4") || !lowerCase.endsWith("3gp")) ? "video/mp4" : "video/3gp";
    }

    private static long getTimeWrap(long j) {
        return j <= 0 ? System.currentTimeMillis() : j;
    }

    private static boolean checkFile(String str) {
        return new File(str).exists();
    }
}
