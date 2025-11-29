package com.ss.android.socialbase.appdownloader.f.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PackageInfoUtils.java */
/* loaded from: classes6.dex */
public class e {
    private static String a(int i) {
        return (i >>> 24) == 1 ? "android:" : "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x006a, code lost:
        r13 = r1.getInputStream(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x006e, code lost:
        r4 = r1;
        r5 = r2;
        r1 = null;
        r13 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PackageInfo a(File file) {
        ZipInputStream zipInputStream;
        FileInputStream fileInputStream;
        ZipFile zipFile;
        ZipInputStream zipInputStream2;
        ZipFile zipFile2;
        ZipEntry zipEntry;
        FileInputStream fileInputStream2;
        ZipInputStream zipInputStream3;
        ZipFile zipFile3;
        ZipInputStream zipInputStream4;
        int b2;
        long j;
        a aVar = null;
        aVar = null;
        String str = null;
        aVar = null;
        aVar = null;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                FileInputStream fileInputStream3 = new FileInputStream(file);
                try {
                    ZipInputStream zipInputStream5 = new ZipInputStream(fileInputStream3);
                    while (true) {
                        ZipEntry nextEntry = zipInputStream5.getNextEntry();
                        if (nextEntry == null) {
                            zipFile3 = null;
                            zipEntry = nextEntry;
                            fileInputStream = fileInputStream3;
                            zipInputStream4 = zipInputStream5;
                            zipInputStream3 = null;
                            break;
                        } else if (nextEntry.isDirectory()) {
                            try {
                                zipInputStream5.closeEntry();
                            } catch (Throwable unused) {
                            }
                        } else if ("AndroidManifest.xml".equals(nextEntry.getName())) {
                            zipFile3 = null;
                            zipEntry = nextEntry;
                            fileInputStream = fileInputStream3;
                            zipInputStream4 = zipInputStream5;
                            zipInputStream3 = zipInputStream5;
                            break;
                        } else {
                            zipInputStream5.closeEntry();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    zipFile = null;
                    fileInputStream = fileInputStream3;
                    zipInputStream = null;
                    try {
                        throw new c("throwable: " + th.getMessage() + th.toString());
                    } catch (Throwable th2) {
                        if (aVar != null) {
                            try {
                                aVar.a();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (zipInputStream != null) {
                            try {
                                zipInputStream.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused5) {
                            }
                        }
                        throw th2;
                    }
                }
            } else {
                ZipFile zipFile4 = new ZipFile(file);
                try {
                    Enumeration<? extends ZipEntry> entries = zipFile4.entries();
                    ZipEntry zipEntry2 = null;
                    while (true) {
                        if (!entries.hasMoreElements()) {
                            zipInputStream2 = null;
                            zipFile2 = zipFile4;
                            zipEntry = zipEntry2;
                            fileInputStream2 = null;
                            break;
                        }
                        zipEntry2 = entries.nextElement();
                        if (!zipEntry2.isDirectory() && "AndroidManifest.xml".equals(zipEntry2.getName())) {
                            break;
                        }
                    }
                    fileInputStream = fileInputStream2;
                    zipInputStream4 = fileInputStream2;
                    zipFile3 = zipFile2;
                    zipInputStream3 = zipInputStream2;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = null;
                    zipFile = zipFile4;
                    zipInputStream = null;
                    throw new c("throwable: " + th.getMessage() + th.toString());
                }
            }
            if (zipEntry != null) {
                try {
                    if ("AndroidManifest.xml".equals(zipEntry.getName())) {
                        a aVar2 = new a();
                        try {
                            aVar2.a(zipInputStream3);
                            do {
                                b2 = aVar2.b();
                                if (b2 == 1) {
                                    throw new c("已达到END_DOCUMENT");
                                }
                            } while (b2 != 2);
                            int e = aVar2.e();
                            String str2 = null;
                            String str3 = null;
                            for (int i = 0; i != e; i++) {
                                if ("versionName".equals(aVar2.a(i))) {
                                    str2 = a(aVar2, i);
                                } else if ("versionCode".equals(aVar2.a(i))) {
                                    str = a(aVar2, i);
                                } else if ("package".equals(aVar2.a(i))) {
                                    str3 = a(aVar2, i);
                                }
                            }
                            try {
                                j = Long.parseLong(str);
                            } catch (c unused6) {
                                j = -1;
                            }
                            if (j == -1) {
                                throw new c("versionCode获取失败: " + str);
                            }
                            PackageInfo packageInfo = new PackageInfo();
                            packageInfo.versionName = str2;
                            packageInfo.versionCode = (int) j;
                            packageInfo.packageName = str3;
                            if (zipInputStream4 != null) {
                                try {
                                    zipInputStream4.closeEntry();
                                } catch (Throwable unused7) {
                                }
                            }
                            try {
                                aVar2.a();
                            } catch (Throwable unused8) {
                            }
                            if (zipInputStream3 != null) {
                                try {
                                    zipInputStream3.close();
                                } catch (Throwable unused9) {
                                }
                            }
                            if (zipFile3 != null) {
                                try {
                                    zipFile3.close();
                                } catch (Throwable unused10) {
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable unused11) {
                                }
                            }
                            return packageInfo;
                        } catch (Throwable th4) {
                            zipInputStream = zipInputStream3;
                            th = th4;
                            aVar = aVar2;
                            zipFile = zipFile3;
                            throw new c("throwable: " + th.getMessage() + th.toString());
                        }
                    }
                } catch (Throwable th5) {
                    zipInputStream = zipInputStream3;
                    th = th5;
                    zipFile = zipFile3;
                }
            }
            throw new c("没有找到AndroidManifest.xml entry");
        } catch (Throwable th6) {
            th = th6;
            zipInputStream = aVar;
            fileInputStream = zipInputStream;
            zipFile = fileInputStream;
        }
    }

    public static PackageInfo a(Context context, File file, int i) {
        if (com.ss.android.socialbase.downloader.i.a.a(268435456) && Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT < 26) {
            try {
                return a(file);
            } catch (Throwable th) {
                a("getPackageInfo::unzip_getpackagearchiveinfo", th.getMessage());
                return b(context, file, i);
            }
        }
        return b(context, file, i);
    }

    private static PackageInfo b(Context context, File file, int i) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            a("unzip_getpackagearchiveinfo", "packageManager == null");
            return null;
        }
        try {
            return packageManager.getPackageArchiveInfo(file.getPath(), i);
        } catch (Throwable th) {
            a("unzip_getpackagearchiveinfo", "pm.getPackageArchiveInfo failed: " + th.getMessage());
            return null;
        }
    }

    private static void a(String str, String str2) {
        com.ss.android.socialbase.downloader.d.b g = com.ss.android.socialbase.downloader.downloader.c.g();
        if (g == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("message", str2);
        } catch (JSONException unused) {
        }
        g.a(str, jSONObject, null, null);
    }

    private static String a(a aVar, int i) {
        int b2 = aVar.b(i);
        int c = aVar.c(i);
        if (b2 == 3) {
            return aVar.d(i);
        }
        return b2 == 2 ? String.format("?%s%08X", a(c), Integer.valueOf(c)) : (b2 < 16 || b2 > 31) ? String.format("<0x%X, type 0x%02X>", Integer.valueOf(c), Integer.valueOf(b2)) : String.valueOf(c);
    }

    public static String a(Context context, PackageInfo packageInfo, String str) {
        if (packageInfo == null || packageInfo.applicationInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        try {
            return applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (OutOfMemoryError e) {
            a("getPackageInfo::fail_load_label", e.getMessage());
            return null;
        }
    }
}
