package com.google.android.exoplayer2.util;

import android.annotation.TargetApi;
import android.content.Context;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.util.pb */
/* loaded from: classes6.dex */
public final class C1744pb {
    public static String OooO00o = "FileUtil";

    /* renamed from: com.google.android.exoplayer2.util.pb$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o implements FilenameFilter {
        public final /* synthetic */ Pattern OooO00o;

        public OooO00o(Pattern pattern) {
            this.OooO00o = pattern;
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return this.OooO00o.matcher(str).matches();
        }
    }

    public static File OooO00o() {
        return C1742p9.OooO00o().getFilesDir();
    }

    public static boolean OooO0O0(File file) {
        if (file == null || file.getAbsoluteFile() == null) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.mkdirs() || parentFile.isDirectory()) {
            return true;
        }
        C1779qa.OooO0OO(6, OooO00o, "Unable to create persistent dir: ".concat(String.valueOf(parentFile)));
        return false;
    }

    public static String[] OooO0OO(File file, Pattern pattern) {
        if (!file.exists()) {
            return new String[0];
        }
        String[] list = file.list(new OooO00o(pattern));
        return list == null ? new String[0] : list;
    }

    @TargetApi(21)
    public static File OooO0Oo() {
        File file;
        Context OooO00o2 = C1742p9.OooO00o();
        if (C1780qb.OooO0oO(21)) {
            file = OooO00o2.getNoBackupFilesDir();
        } else {
            file = new File(OooO00o2.getFilesDir().getPath() + File.separator + "no_backup");
        }
        return new File(file.getPath() + File.separator + ".flurryNoBackup");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String OooO0o(java.io.File r6) {
        /*
            r0 = 4
            r1 = 0
            if (r6 == 0) goto L61
            boolean r2 = r6.exists()
            if (r2 != 0) goto Lb
            goto L61
        Lb:
            java.lang.String r2 = com.google.android.exoplayer2.util.C1744pb.OooO00o
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Loading persistent data: "
            r3.<init>(r4)
            java.lang.String r4 = r6.getAbsolutePath()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.google.android.exoplayer2.util.C1779qa.OooO0OO(r0, r2, r3)
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L46
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L46
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L44
            r6.<init>()     // Catch: java.lang.Throwable -> L44
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L44
        L30:
            int r3 = r0.read(r2)     // Catch: java.lang.Throwable -> L44
            if (r3 <= 0) goto L40
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> L44
            r5 = 0
            r4.<init>(r2, r5, r3)     // Catch: java.lang.Throwable -> L44
            r6.append(r4)     // Catch: java.lang.Throwable -> L44
            goto L30
        L40:
            com.google.android.exoplayer2.util.C1780qb.OooO0o(r0)
            goto L54
        L44:
            r6 = move-exception
            goto L48
        L46:
            r6 = move-exception
            r0 = r1
        L48:
            r2 = 6
            java.lang.String r3 = com.google.android.exoplayer2.util.C1744pb.OooO00o     // Catch: java.lang.Throwable -> L5c
            java.lang.String r4 = "Error when loading persistent file"
            com.google.android.exoplayer2.util.C1779qa.OooO0Oo(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L5c
            com.google.android.exoplayer2.util.C1780qb.OooO0o(r0)
            r6 = r1
        L54:
            if (r6 == 0) goto L5b
            java.lang.String r6 = r6.toString()
            return r6
        L5b:
            return r1
        L5c:
            r6 = move-exception
            com.google.android.exoplayer2.util.C1780qb.OooO0o(r0)
            throw r6
        L61:
            java.lang.String r6 = com.google.android.exoplayer2.util.C1744pb.OooO00o
            java.lang.String r2 = "Persistent file doesn't exist."
            com.google.android.exoplayer2.util.C1779qa.OooO0OO(r0, r6, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1744pb.OooO0o(java.io.File):java.lang.String");
    }

    public static boolean OooO0o0(File file) {
        if (file == null || !file.isDirectory()) {
            return false;
        }
        for (String str : file.list()) {
            if (!OooO0o0(new File(file, str))) {
                return false;
            }
        }
        return file.delete();
    }
}
