package com.one.tomato.utils;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.one.tomato.mvp.base.BaseApplication;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class FileUtil {

    /* renamed from: GB */
    private static float f1772GB = (f1774MB * 1024.0f);

    /* renamed from: KB */
    private static float f1773KB = 1024.0f;

    /* renamed from: MB */
    private static float f1774MB = (f1773KB * 1024.0f);

    public static boolean hasSD() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static File getSDDir() {
        if (!hasSD()) {
            return BaseApplication.getApplication().getCacheDir();
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return BaseApplication.getApplication().getCacheDir();
        }
        return externalStorageDirectory;
    }

    public static File getSDDCIMDir() {
        File file = new File(getSDDir().getPath() + File.separator + "DCIM" + File.separator + "totlive" + File.separator);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File getSDAppDir() {
        File file = new File(getSDDir(), "totlive");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File getCacheDir() {
        File file = null;
        if (hasSD()) {
            file = BaseApplication.getApplication().getExternalFilesDir(null);
        }
        return file == null ? BaseApplication.getApplication().getCacheDir() : file;
    }

    private static File getDir(String str, boolean z) {
        String str2;
        if (z) {
            str2 = getCacheDir().getPath();
        } else {
            str2 = getSDAppDir().getPath();
        }
        File file = new File(str2 + File.separator + str + File.separator);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File getApkCacheDir() {
        return getDir("apk", true);
    }

    public static File getImageCacheDir() {
        return getDir("image", true);
    }

    public static File getVideoDownDir(boolean z) {
        if (z) {
            return getDir("video", false);
        }
        return getDir("video", true);
    }

    public static File getVideoBeanDownDir() {
        return getDir("videoBean", false);
    }

    public static File getCrashCacheDir() {
        return getDir("crash", true);
    }

    public static File getTextCacheDir() {
        return getDir("text", false);
    }

    public static File getDomainDir(String str) {
        return getDir(str, true);
    }

    public static void deleteFolderFile(String str) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    if (listFiles.length == 0) {
                        file.delete();
                        return;
                    }
                    for (int i = 0; i < listFiles.length; i++) {
                        if (listFiles[i].isDirectory()) {
                            deleteFolderFile(listFiles[i].getAbsolutePath());
                        } else {
                            listFiles[i].delete();
                        }
                    }
                    file.delete();
                    return;
                }
                return;
            }
            file.delete();
        }
    }

    public static long getFolderSize(File file) {
        long j;
        File[] listFiles = file.listFiles();
        long j2 = 0;
        if (listFiles == null) {
            return 0;
        }
        for (int i = 0; i < listFiles.length; i++) {
            if (listFiles[i].isDirectory()) {
                j = getFolderSize(listFiles[i]);
            } else {
                j = listFiles[i].length();
            }
            j2 += j;
        }
        return j2;
    }

    public static long getFileOrDirSize(File file) {
        long j = 0;
        if (!file.exists()) {
            return 0;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                j += getFileOrDirSize(file2);
            }
        }
        return j;
    }

    public static long getFreeSpaceOfExternalStorage() {
        return getFreeSpaceOfPath(Environment.getExternalStorageDirectory());
    }

    public static long getFreeSpaceOfPath(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    public static String readAssetFile(String str) {
        InputStream inputStream = null;
        try {
            inputStream = BaseApplication.getApplication().getAssets().open(str);
            byte[] bArr = new byte[inputStream.available()];
            inputStream.read(bArr);
            inputStream.close();
            String str2 = new String(bArr);
            if (inputStream == null) {
                return str2;
            }
            try {
                inputStream.close();
                return str2;
            } catch (IOException e) {
                e.printStackTrace();
                return str2;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            return "";
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0059 A[SYNTHETIC, Splitter:B:29:0x0059] */
    public static String readSDCardData(String str) {
        Throwable th;
        IOException e;
        StringBuilder sb = new StringBuilder("");
        File file = new File(str);
        BufferedReader bufferedReader = null;
        try {
            if (file.exists()) {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    new String();
                    while (true) {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    }
                    bufferedReader = bufferedReader2;
                } catch (IOException e2) {
                    e = e2;
                    bufferedReader = bufferedReader2;
                    try {
                        e.printStackTrace();
                        if (bufferedReader != null) {
                        }
                        return sb.toString();
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                    }
                    throw th;
                }
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        } catch (IOException e5) {
            e = e5;
            e.printStackTrace();
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            return sb.toString();
        }
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    public static void writeSDCardData(String str, String str2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        File file = new File(str);
        try {
            if (file.exists()) {
                file.delete();
            }
            if (str2 == null) {
                return;
            }
            if (str2.length() != 0) {
                file.createNewFile();
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(str2.getBytes());
                        fileOutputStream.flush();
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                        } finally {
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    fileOutputStream = null;
                    th = th3;
                    th.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String formatFileSize(long j) {
        float f = (float) j;
        float f2 = f1772GB;
        if (f >= f2) {
            return String.format("%.1f GB", Float.valueOf(f / f2));
        }
        float f3 = f1774MB;
        if (f >= f3) {
            float f4 = f / f3;
            return String.format(f4 > 100.0f ? "%.0f MB" : "%.1f MB", Float.valueOf(f4));
        }
        float f5 = f1773KB;
        if (f >= f5) {
            float f6 = f / f5;
            return String.format(f6 > 100.0f ? "%.0f KB" : "%.1f KB", Float.valueOf(f6));
        }
        return String.format("%d B", Long.valueOf(j));
    }
}
