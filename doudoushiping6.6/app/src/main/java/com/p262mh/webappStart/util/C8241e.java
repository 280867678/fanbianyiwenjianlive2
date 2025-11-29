package com.p262mh.webappStart.util;

import android.os.Environment;
import com.gen.p172mh.webapps.utils.Logger;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;

/* renamed from: com.mh.webappStart.util.e */
/* loaded from: classes4.dex */
public class C8241e {
    /* renamed from: a */
    public static File m43364a(String str) throws IOException {
        File file = new File(str);
        if (Environment.getExternalStorageState().equals("mounted")) {
            PrintStream printStream = System.out;
            printStream.println("createDir:" + file.getAbsolutePath());
        }
        if (!file.exists() && !file.mkdirs()) {
            Logger.m51440i("FileUtils", "创建文件夹" + file.getAbsolutePath() + "失败");
        }
        return file;
    }

    /* renamed from: b */
    public static File m43363b(String str) throws IOException {
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            m43364a(parentFile.getAbsolutePath());
        }
        if (Environment.getExternalStorageState().equals("mounted")) {
            PrintStream printStream = System.out;
            printStream.println("createFile:" + file.getAbsolutePath());
        }
        if (!file.exists()) {
            file.createNewFile();
        }
        return file;
    }
}
