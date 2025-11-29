package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.Logger;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.i */
/* loaded from: classes.dex */
public class WorkDatabasePathHelper {

    /* renamed from: b */
    private static final String f9856b = "androidx.work.workdb";

    /* renamed from: a */
    private static final String f9855a = Logger.m34417a("WrkDbPathHelper");

    /* renamed from: c */
    private static final String[] f9857c = {"-journal", "-shm", "-wal"};

    @NonNull
    /* renamed from: a */
    public static String m34580a() {
        return f9856b;
    }

    private WorkDatabasePathHelper() {
    }

    /* renamed from: a */
    public static void m34579a(@NonNull Context context) {
        File c = m34576c(context);
        if (Build.VERSION.SDK_INT >= 23 && c.exists()) {
            Logger.m34419a().mo34415b(f9855a, "Migrating WorkDatabase to the no-backup directory", new Throwable[0]);
            Map<File, File> b = m34577b(context);
            for (File file : b.keySet()) {
                File file2 = b.get(file);
                if (file.exists() && file2 != null) {
                    if (file2.exists()) {
                        Logger.m34419a().mo34413d(f9855a, String.format("Over-writing contents of %s", file2), new Throwable[0]);
                    }
                    Logger.m34419a().mo34415b(f9855a, file.renameTo(file2) ? String.format("Migrated %s to %s", file, file2) : String.format("Renaming %s to %s failed", file, file2), new Throwable[0]);
                }
            }
        }
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: b */
    public static Map<File, File> m34577b(@NonNull Context context) {
        File c;
        File d;
        String[] strArr;
        HashMap hashMap = new HashMap();
        if (Build.VERSION.SDK_INT >= 23) {
            hashMap.put(m34576c(context), m34575d(context));
            for (String str : f9857c) {
                hashMap.put(new File(c.getPath() + str), new File(d.getPath() + str));
            }
        }
        return hashMap;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: c */
    public static File m34576c(@NonNull Context context) {
        return context.getDatabasePath(f9856b);
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: d */
    public static File m34575d(@NonNull Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return m34576c(context);
        }
        return m34578a(context, f9856b);
    }

    @RequiresApi(23)
    /* renamed from: a */
    private static File m34578a(@NonNull Context context, @NonNull String str) {
        return new File(context.getNoBackupFilesDir(), str);
    }
}
