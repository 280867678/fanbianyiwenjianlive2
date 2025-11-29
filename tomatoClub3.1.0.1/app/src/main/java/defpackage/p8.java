package defpackage;

import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;

/* renamed from: p8  reason: default package */
/* loaded from: classes.dex */
public class p8 {
    public static File a(String str) throws IOException {
        File file = new File(str);
        if (Environment.getExternalStorageState().equals("mounted")) {
            PrintStream printStream = System.out;
            printStream.println("createDir:" + file.getAbsolutePath());
        }
        if (!file.exists() && !file.mkdirs()) {
            Log.e("FileUtils", "创建文件夹" + file.getAbsolutePath() + "失败");
        }
        return file;
    }

    public static File b(String str) throws IOException {
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            a(parentFile.getAbsolutePath());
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
