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
import java.io.FileReader;
import java.io.FileWriter;
import java.util.List;

public class VideoPathUtils {
    public static void deleteAllVideoAndImage() {
        FileUtils.deleteAllInDir(FileUtil.getHlwUpLoadMovieCachePath());
    }

    public static String getVideoOrImageName(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        String str2 = "";
        stringBuilder.append(str2);
        stringBuilder.append(SessionManager.getDefault().getSessionUser().getUserId());
        stringBuilder.append(str2);
        stringBuilder.append(System.currentTimeMillis());
        stringBuilder.append(str);
        return EncryptUtils.encryptMD5ToString(stringBuilder.toString());
    }

    public static String getLogName(String str) {
        str = new StringBuilder();
        str.append("hlw_");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(SessionManager.getDefault().getSessionUser().getUserId());
        stringBuilder.append("");
        stringBuilder.append(System.currentTimeMillis());
        str.append(EncryptUtils.encryptMD5ToString(stringBuilder.toString()));
        return str.toString();
    }

    public static String getNewPicFile(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(FileUtil.getHlwUpLoadMovieCachePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(getVideoOrImageName(str));
        stringBuilder.append(".jpg");
        return stringBuilder.toString();
    }

    public static String getNewLogFile(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(FileUtil.getHlwUpLoadMovieCachePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(getLogName(str));
        stringBuilder.append(".log");
        return stringBuilder.toString();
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
        str2 = getNewLogFile(str2);
        return FileUtils.copyFile(str, str2) ? str2 : str;
    }

    public static long getFilesSize(List<String> list) {
        long j = 0;
        for (int i = 0; i < list.size(); i++) {
            j += FileUtil.getFileSize((String) list.get(i));
        }
        return j;
    }

    public static void input2Path(String str, String str2, String str3, boolean z) {
        File file = new File(str);
        try {
            str = new BufferedWriter(new FileWriter(str2, z));
            str2 = new BufferedReader(new FileReader(file));
            str.write(str3);
            while (true) {
                str3 = str2.readLine();
                if (str3 != null) {
                    str.write(str3);
                    str.newLine();
                } else {
                    str2.close();
                    str.close();
                    return;
                }
            }
        } catch (String str4) {
            str4.printStackTrace();
        } catch (String str42) {
            str42.printStackTrace();
        }
    }

    public static java.lang.String getHlwLogPathFile() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.seven.movie.commonres.utils.FileUtil.getCacheDir();	 Catch:{ Exception -> 0x0028 }
        r1 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0028 }
        r1.<init>();	 Catch:{ Exception -> 0x0028 }
        r1.append(r0);	 Catch:{ Exception -> 0x0028 }
        r0 = java.io.File.separator;	 Catch:{ Exception -> 0x0028 }
        r1.append(r0);	 Catch:{ Exception -> 0x0028 }
        r2 = java.lang.System.currentTimeMillis();	 Catch:{ Exception -> 0x0028 }
        r0 = "yyyy-MM-dd";	 Catch:{ Exception -> 0x0028 }
        r0 = com.seven.movie.commonres.utils.TimesUtils.getHMSTime(r2, r0);	 Catch:{ Exception -> 0x0028 }
        r1.append(r0);	 Catch:{ Exception -> 0x0028 }
        r0 = ".txt";	 Catch:{ Exception -> 0x0028 }
        r1.append(r0);	 Catch:{ Exception -> 0x0028 }
        r0 = r1.toString();	 Catch:{ Exception -> 0x0028 }
        return r0;
    L_0x0028:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.VideoPathUtils.getHlwLogPathFile():java.lang.String");
    }

    public static java.lang.String getHlwVideoLogPathFile() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.seven.movie.commonres.utils.FileUtil.getCacheDir();	 Catch:{ Exception -> 0x0028 }
        r1 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0028 }
        r1.<init>();	 Catch:{ Exception -> 0x0028 }
        r1.append(r0);	 Catch:{ Exception -> 0x0028 }
        r0 = java.io.File.separator;	 Catch:{ Exception -> 0x0028 }
        r1.append(r0);	 Catch:{ Exception -> 0x0028 }
        r2 = java.lang.System.currentTimeMillis();	 Catch:{ Exception -> 0x0028 }
        r0 = "yyyy-MM-dd";	 Catch:{ Exception -> 0x0028 }
        r0 = com.seven.movie.commonres.utils.TimesUtils.getHMSTime(r2, r0);	 Catch:{ Exception -> 0x0028 }
        r1.append(r0);	 Catch:{ Exception -> 0x0028 }
        r0 = "_video_log.txt";	 Catch:{ Exception -> 0x0028 }
        r1.append(r0);	 Catch:{ Exception -> 0x0028 }
        r0 = r1.toString();	 Catch:{ Exception -> 0x0028 }
        return r0;
    L_0x0028:
        r0 = "";
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.VideoPathUtils.getHlwVideoLogPathFile():java.lang.String");
    }

    public static boolean isLogExists() {
        if (isLogPathExists() || isLogVideoPathExists()) {
            return true;
        }
        return false;
    }

    public static boolean isLogPathExists() {
        return new File(getHlwLogPathFile()).exists();
    }

    public static boolean isLogVideoPathExists() {
        return new File(getHlwVideoLogPathFile()).exists();
    }

    public static boolean isContent(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.startsWith("content://");
    }

    public static boolean rename(String str, String str2) {
        return rename(getFileByPath(str), str2);
    }

    public static boolean rename(File file, String str) {
        boolean z = false;
        if (file == null || !file.exists()) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file.getParent());
        stringBuilder.append(File.separator);
        stringBuilder.append(str);
        File file2 = new File(stringBuilder.toString());
        if (file2.exists() == null && file.renameTo(file2) != null) {
            z = true;
        }
        return z;
    }

    public static File getFileByPath(String str) {
        return new File(str);
    }

    public static String removeSpecialStr(String str) {
        CharSequence charSequence = "";
        return str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, charSequence).replaceAll(IOUtils.LINE_SEPARATOR_UNIX, charSequence).replace("/", charSequence);
    }

    public static String removeSpecialStr15(String str) {
        CharSequence charSequence = "";
        str = str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, charSequence).replaceAll(IOUtils.LINE_SEPARATOR_UNIX, charSequence).replace("/", charSequence);
        return str.length() > 15 ? str.substring(0, 15) : str;
    }
}
