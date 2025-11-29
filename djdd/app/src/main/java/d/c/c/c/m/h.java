package d.c.c.c.m;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.content.Context;
import java.io.File;

/* compiled from: LogPath.java */
/* loaded from: classes.dex */
public class h {
    public static File a(@g0 Context context) {
        return new File(c(context), "CrashLogJava");
    }

    public static File b(@g0 Context context) {
        return new File(c(context), "crash_history");
    }

    @SuppressLint({"SdCardPath"})
    private static String c(@g0 Context context) {
        String str;
        try {
            if (context.getFilesDir() != null) {
                str = context.getFilesDir().getPath();
            } else {
                File dir = context.getDir("/data/data/" + context.getPackageName() + "/files/", 0);
                str = dir != null ? dir.getPath() : null;
            }
            return str != null ? str : "/sdcard/";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "/sdcard/";
        }
    }

    public static String a() {
        return String.format("java_%s.npth", String.valueOf(System.nanoTime()));
    }

    public static String b() {
        return String.format("anr_%s.npth", String.valueOf(System.nanoTime()));
    }
}
