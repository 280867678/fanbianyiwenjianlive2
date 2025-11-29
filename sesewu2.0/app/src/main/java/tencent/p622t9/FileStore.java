package tencent.p622t9;

import android.content.Context;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import tencent.p374l9.Logger;

/* renamed from: tencent.t9.f */
/* loaded from: classes.dex */
public class FileStore {

    /* renamed from: a */
    public final File f20589a;

    /* renamed from: b */
    public final File f20590b;

    /* renamed from: c */
    public final File f20591c;

    /* renamed from: d */
    public final File f20592d;

    /* renamed from: e */
    public final File f20593e;

    public FileStore(Context context) {
        File file = new File(context.getFilesDir(), ".com.google.firebase.crashlytics.files.v1");
        m3348g(file);
        this.f20589a = file;
        File file2 = new File(file, "open-sessions");
        m3348g(file2);
        this.f20590b = file2;
        File file3 = new File(file, "reports");
        m3348g(file3);
        this.f20591c = file3;
        File file4 = new File(file, "priority-reports");
        m3348g(file4);
        this.f20592d = file4;
        File file5 = new File(file, "native-reports");
        m3348g(file5);
        this.f20593e = file5;
    }

    /* renamed from: g */
    public static synchronized File m3348g(File file) {
        synchronized (FileStore.class) {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                Logger fVar = Logger.f13258a;
                fVar.m7187b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (file.mkdirs()) {
                return file;
            }
            throw new IllegalStateException("Could not create Crashlytics-specific directory: " + file);
        }
    }

    /* renamed from: h */
    public static boolean m3347h(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                m3347h(file2);
            }
        }
        return file.delete();
    }

    /* renamed from: i */
    public static <T> List<T> m3346i(T[] tArr) {
        return tArr == null ? Collections.emptyList() : Arrays.asList(tArr);
    }

    /* renamed from: a */
    public File m3354a(String str) {
        return new File(this.f20589a, str);
    }

    /* renamed from: b */
    public List<File> m3353b() {
        return m3346i(this.f20593e.listFiles());
    }

    /* renamed from: c */
    public List<File> m3352c() {
        return m3346i(this.f20592d.listFiles());
    }

    /* renamed from: d */
    public List<File> m3351d() {
        return m3346i(this.f20591c.listFiles());
    }

    /* renamed from: e */
    public final File m3350e(String str) {
        File file = new File(this.f20590b, str);
        file.mkdirs();
        return file;
    }

    /* renamed from: f */
    public File m3349f(String str, String str2) {
        return new File(m3350e(str), str2);
    }
}
