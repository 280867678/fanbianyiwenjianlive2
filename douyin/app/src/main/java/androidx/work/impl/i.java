package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.j;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: WorkDatabasePathHelper.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class i {

    /* renamed from: b  reason: collision with root package name */
    private static final String f2234b = "androidx.work.workdb";

    /* renamed from: a  reason: collision with root package name */
    private static final String f2233a = j.a("WrkDbPathHelper");

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f2235c = {"-journal", "-shm", "-wal"};

    private i() {
    }

    @NonNull
    @VisibleForTesting
    public static File a(@NonNull Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return b(context);
        }
        return a(context, f2234b);
    }

    @NonNull
    public static String a() {
        return f2234b;
    }

    @NonNull
    @VisibleForTesting
    public static File b(@NonNull Context context) {
        return context.getDatabasePath(f2234b);
    }

    public static void c(@NonNull Context context) {
        String str;
        File b2 = b(context);
        if (Build.VERSION.SDK_INT >= 23 && b2.exists()) {
            j.a().a(f2233a, "Migrating WorkDatabase to the no-backup directory", new Throwable[0]);
            Map<File, File> d2 = d(context);
            for (File file : d2.keySet()) {
                File file2 = d2.get(file);
                if (file.exists() && file2 != null) {
                    if (file2.exists()) {
                        j.a().e(f2233a, String.format("Over-writing contents of %s", file2), new Throwable[0]);
                    }
                    if (file.renameTo(file2)) {
                        str = String.format("Migrated %s to %s", file, file2);
                    } else {
                        str = String.format("Renaming %s to %s failed", file, file2);
                    }
                    j.a().a(f2233a, str, new Throwable[0]);
                }
            }
        }
    }

    @NonNull
    @VisibleForTesting
    public static Map<File, File> d(@NonNull Context context) {
        File b2;
        File a2;
        String[] strArr;
        HashMap hashMap = new HashMap();
        if (Build.VERSION.SDK_INT >= 23) {
            hashMap.put(b(context), a(context));
            for (String str : f2235c) {
                hashMap.put(new File(b2.getPath() + str), new File(a2.getPath() + str));
            }
        }
        return hashMap;
    }

    @RequiresApi(23)
    private static File a(@NonNull Context context, @NonNull String str) {
        return new File(context.getNoBackupFilesDir(), str);
    }
}
