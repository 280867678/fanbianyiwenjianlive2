package com.flurry.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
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
    */
    public static String m19514c(File file) {
        StringBuilder sb;
        Throwable th;
        FileInputStream fileInputStream;
        if (file == null || !file.exists()) {
            C1150cy.m19609a(4, f2752a, "Persistent file doesn't exist.");
            return null;
        }
        C1150cy.m19609a(4, f2752a, "Loading persistent data: " + file.getAbsolutePath());
        try {
            fileInputStream = new FileInputStream(file);
            try {
                sb = new StringBuilder();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    sb.append(new String(bArr, 0, read));
                }
                C1200dz.m19510a(fileInputStream);
            } catch (Throwable th2) {
                th = th2;
                try {
                    C1150cy.m19608a(6, f2752a, "Error when loading persistent file", th);
                    C1200dz.m19510a(fileInputStream);
                    sb = null;
                    if (sb == null) {
                    }
                } catch (Throwable th3) {
                    C1200dz.m19510a(fileInputStream);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
        if (sb == null) {
            return sb.toString();
        }
        return null;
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
