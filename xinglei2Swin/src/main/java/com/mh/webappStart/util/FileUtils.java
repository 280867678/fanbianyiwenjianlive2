package com.mh.webappStart.util;

import android.os.Environment;
import com.gen.mh.webapps.utils.Logger;
import java.io.File;
import java.io.IOException;

public class FileUtils {
    public static File createDir(String str) throws IOException {
        File file = new File(str);
        if (Environment.getExternalStorageState().equals("mounted") != null) {
            str = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("createDir:");
            stringBuilder.append(file.getAbsolutePath());
            str.println(stringBuilder.toString());
        }
        if (file.exists() == null && file.mkdirs() == null) {
            str = new StringBuilder();
            str.append("创建文件夹");
            str.append(file.getAbsolutePath());
            str.append("失败");
            Logger.i("FileUtils", str.toString());
        }
        return file;
    }

    public static File createFile(String str) throws IOException {
        File file = new File(str);
        str = file.getParentFile();
        if (!str.exists()) {
            createDir(str.getAbsolutePath());
        }
        if (Environment.getExternalStorageState().equals("mounted") != null) {
            str = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("createFile:");
            stringBuilder.append(file.getAbsolutePath());
            str.println(stringBuilder.toString());
        }
        if (file.exists() == null) {
            file.createNewFile();
        }
        return file;
    }
}
