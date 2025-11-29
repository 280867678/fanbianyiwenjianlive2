package com.flurry.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* renamed from: com.flurry.sdk.dy */
/* loaded from: classes.dex */
public final class C1198dy {

    /* renamed from: a */
    public static String f2752a = "FileUtil";

    /* renamed from: a */
    public static File m19520a() {
        return C1038b.m19815a().getFilesDir();
    }

    @TargetApi(21)
    /* renamed from: b */
    public static File m19516b() {
        File file;
        Context a = C1038b.m19815a();
        if (C1200dz.m19512a(21)) {
            file = a.getNoBackupFilesDir();
        } else {
            file = new File(a.getFilesDir().getPath() + File.separator + "no_backup");
        }
        return new File(file.getPath() + File.separator + ".flurryNoBackup");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[RETURN] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m19514c(java.io.File r6) {
        /*
            r0 = 4
            r1 = 0
            if (r6 == 0) goto L_0x0061
            boolean r2 = r6.exists()
            if (r2 != 0) goto L_0x000b
            goto L_0x0061
        L_0x000b:
            java.lang.String r2 = com.flurry.sdk.C1198dy.f2752a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Loading persistent data: "
            r3.<init>(r4)
            java.lang.String r4 = r6.getAbsolutePath()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.flurry.sdk.C1150cy.m19609a(r0, r2, r3)
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: all -> 0x0046
            r0.<init>(r6)     // Catch: all -> 0x0046
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0044
            r6.<init>()     // Catch: all -> 0x0044
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: all -> 0x0044
        L_0x0030:
            int r3 = r0.read(r2)     // Catch: all -> 0x0044
            if (r3 <= 0) goto L_0x0040
            java.lang.String r4 = new java.lang.String     // Catch: all -> 0x0044
            r5 = 0
            r4.<init>(r2, r5, r3)     // Catch: all -> 0x0044
            r6.append(r4)     // Catch: all -> 0x0044
            goto L_0x0030
        L_0x0040:
            com.flurry.sdk.C1200dz.m19510a(r0)
            goto L_0x0054
        L_0x0044:
            r6 = move-exception
            goto L_0x0048
        L_0x0046:
            r6 = move-exception
            r0 = r1
        L_0x0048:
            r2 = 6
            java.lang.String r3 = com.flurry.sdk.C1198dy.f2752a     // Catch: all -> 0x005c
            java.lang.String r4 = "Error when loading persistent file"
            com.flurry.sdk.C1150cy.m19608a(r2, r3, r4, r6)     // Catch: all -> 0x005c
            com.flurry.sdk.C1200dz.m19510a(r0)
            r6 = r1
        L_0x0054:
            if (r6 == 0) goto L_0x005b
            java.lang.String r6 = r6.toString()
            return r6
        L_0x005b:
            return r1
        L_0x005c:
            r6 = move-exception
            com.flurry.sdk.C1200dz.m19510a(r0)
            throw r6
        L_0x0061:
            java.lang.String r6 = com.flurry.sdk.C1198dy.f2752a
            java.lang.String r2 = "Persistent file doesn't exist."
            com.flurry.sdk.C1150cy.m19609a(r0, r6, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.C1198dy.m19514c(java.io.File):java.lang.String");
    }

    /* renamed from: a */
    public static boolean m19519a(File file) {
        if (file == null || file.getAbsoluteFile() == null) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.mkdirs() || parentFile.isDirectory()) {
            return true;
        }
        C1150cy.m19609a(6, f2752a, "Unable to create persistent dir: ".concat(String.valueOf(parentFile)));
        return false;
    }

    /* renamed from: b */
    public static boolean m19515b(File file) {
        if (file == null || !file.isDirectory()) {
            return false;
        }
        for (String str : file.list()) {
            if (!m19515b(new File(file, str))) {
                return false;
            }
        }
        return file.delete();
    }

    /* renamed from: a */
    public static void m19518a(File file, String str) {
        Throwable th;
        if (file == null) {
            C1150cy.m19609a(4, f2752a, "No persistent file specified.");
        } else if (str == null) {
            String str2 = f2752a;
            C1150cy.m19609a(4, str2, "No data specified; deleting persistent file: " + file.getAbsolutePath());
            file.delete();
        } else {
            String str3 = f2752a;
            C1150cy.m19609a(4, str3, "Writing persistent data: " + file.getAbsolutePath());
            FileOutputStream fileOutputStream = null;
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(str.getBytes());
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream;
                    try {
                        C1150cy.m19608a(6, f2752a, "Error writing persistent file", th);
                    } finally {
                        C1200dz.m19510a(fileOutputStream);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: a */
    public static String[] m19517a(File file, final Pattern pattern) {
        if (!file.exists()) {
            return new String[0];
        }
        String[] list = file.list(new FilenameFilter() { // from class: com.flurry.sdk.dy.1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return pattern.matcher(str).matches();
            }
        });
        return list == null ? new String[0] : list;
    }
}
