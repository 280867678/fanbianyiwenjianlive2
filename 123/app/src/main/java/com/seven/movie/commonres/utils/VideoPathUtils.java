package com.seven.movie.commonres.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.common.use.util.EncryptUtils;
import com.common.use.util.FileUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/* loaded from: classes10.dex */
public class VideoPathUtils {
    public static void deleteAllVideoAndImage() {
        FileUtils.deleteAllInDir(FileUtil.getHlwUpLoadMovieCachePath());
    }

    public static String getVideoOrImageName(String str) {
        return EncryptUtils.encryptMD5ToString("" + SessionManager.getDefault().getSessionUser().getUserId() + "" + System.currentTimeMillis() + str);
    }

    public static String getLogName(String str) {
        return "hlw_" + EncryptUtils.encryptMD5ToString(SessionManager.getDefault().getSessionUser().getUserId() + "" + System.currentTimeMillis());
    }

    public static String getNewPicFile(String str) {
        return FileUtil.getHlwUpLoadMovieCachePath() + File.separator + getVideoOrImageName(str) + ".jpg";
    }

    public static String getNewLogFile(String str) {
        return FileUtil.getHlwUpLoadMovieCachePath() + File.separator + getLogName(str) + ".log";
    }

    public static String getCopyNewPicPath(String str) {
        if (isContent(str)) {
            str = FileUtil.getRealPathFromURI(AppManager.getAppManager().getTopActivity(), Uri.parse(str));
        }
        String newPicFile = getNewPicFile(str);
        return FileUtils.copyFile(str, newPicFile) ? newPicFile : str;
    }

    public static String getCopyNewLogPath(String str, String str2) {
        if (isContent(str)) {
            str = FileUtil.getRealPathFromURI(AppManager.getAppManager().getTopActivity(), Uri.parse(str));
        }
        String newLogFile = getNewLogFile(str2);
        return FileUtils.copyFile(str, newLogFile) ? newLogFile : str;
    }

    public static long getFilesSize(List<String> list) {
        long j = 0;
        for (int i = 0; i < list.size(); i++) {
            j += FileUtil.getFileSize(list.get(i));
        }
        return j;
    }

    public static void input2Path(String str, String str2, String str3, boolean z) {
        File file = new File(str);
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(str2, z));
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            bufferedWriter.write(str3);
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    bufferedWriter.write(readLine);
                    bufferedWriter.newLine();
                } else {
                    bufferedReader.close();
                    bufferedWriter.close();
                    return;
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static String getHlwLogPathFile() {
        try {
            String cacheDir = FileUtil.getCacheDir();
            return cacheDir + File.separator + TimesUtils.getHMSTime(System.currentTimeMillis(), "yyyy-MM-dd") + ".txt";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getHlwVideoLogPathFile() {
        try {
            String cacheDir = FileUtil.getCacheDir();
            return cacheDir + File.separator + TimesUtils.getHMSTime(System.currentTimeMillis(), "yyyy-MM-dd") + "_video_log.txt";
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean isLogExists() {
        return isLogPathExists() || isLogVideoPathExists();
    }

    public static boolean isLogPathExists() {
        return new File(getHlwLogPathFile()).exists();
    }

    public static boolean isLogVideoPathExists() {
        return new File(getHlwVideoLogPathFile()).exists();
    }

    public static boolean isContent(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }

    public static boolean rename(String str, String str2) {
        return rename(getFileByPath(str), str2);
    }

    public static boolean rename(File file, String str) {
        if (file == null || !file.exists()) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    public static File getFileByPath(String str) {
        return new File(str);
    }

    public static String removeSpecialStr(String str) {
        return str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, "").replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "").replace("/", "");
    }

    public static String removeSpecialStr15(String str) {
        String replace = str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, "").replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "").replace("/", "");
        return replace.length() > 15 ? replace.substring(0, 15) : replace;
    }
}
