package com.tencent.qmsp.sdk.p045f;

import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;

/* renamed from: com.tencent.qmsp.sdk.f.m */
/* loaded from: classes2.dex */
public class C3575m {
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014a, code lost:
        if (r10 == null) goto L_0x014f;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m12108a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C3569g.m12121b("Qp.ZU", 1, "unZipFile2 parameter error ：zipFilePath:" + str + ",folderPath:" + str2);
            return -1;
        }
        C3569g.m12123a("Qp.ZU", 2, "unZipFile2 new file:" + str + ", folderPath:" + str2);
        File file = new File(str);
        if (!file.exists()) {
            C3569g.m12123a("Qp.ZU", 2, "unZipFile2  zipFilePath doesn't exist");
            return -2;
        }
        File file2 = new File(str2);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        C3571i iVar = null;
        try {
            iVar = new C3571i(new BufferedInputStream(new FileInputStream(file)));
        } catch (Throwable th) {
            C3569g.m12121b("Qp.ZU", 1, " unZipFile2  Unzip the error：" + th);
        }
        int i = 0;
        try {
            try {
                try {
                    try {
                        try {
                            StringBuilder sb = new StringBuilder(512);
                            while (true) {
                                ZipEntry nextEntry = iVar.getNextEntry();
                                if (nextEntry == null) {
                                    break;
                                }
                                sb.delete(0, sb.length());
                                String name = nextEntry.getName();
                                if (name != null && !name.contains("../")) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("unZipFile2 folderPath:");
                                    sb2.append(str2);
                                    sb2.append(",ZipEntry name: ");
                                    sb2.append(name);
                                    C3569g.m12123a("Qp.ZU", 2, sb2.toString());
                                    sb.append(str2);
                                    sb.append(File.separator);
                                    sb.append(name);
                                    if (nextEntry.isDirectory()) {
                                        File file3 = new File(sb.toString());
                                        if (!file3.exists()) {
                                            file3.mkdirs();
                                        }
                                    } else {
                                        File file4 = new File(sb.toString());
                                        if (!file4.exists()) {
                                            File parentFile = file4.getParentFile();
                                            if (!parentFile.exists()) {
                                                parentFile.mkdirs();
                                            }
                                        }
                                        m12109a(iVar, file4);
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            if (iVar != null) {
                                try {
                                    iVar.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            throw th2;
                        }
                    } catch (Exception e2) {
                        i = -5;
                        C3569g.m12121b("Qp.ZU", 1, "unZipFile2 Unzip the error" + e2);
                        if (iVar != null) {
                            iVar.close();
                        }
                    }
                } catch (FileNotFoundException e3) {
                    i = -3;
                    C3569g.m12121b("Qp.ZU", 1, "unZipFile2 Unzip the error" + e3);
                }
            } catch (IOException e4) {
                i = -4;
                C3569g.m12121b("Qp.ZU", 1, "unZipFile2 Unzip the error" + e4);
                if (iVar != null) {
                    iVar.close();
                }
            }
            if (iVar != null) {
                iVar.close();
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
        return i;
    }

    /* renamed from: a */
    public static void m12109a(C3571i iVar, File file) {
        StringBuilder sb;
        byte[] bArr = new byte[8192];
        C3572j jVar = null;
        try {
            try {
                jVar = C3572j.m12115a(new FileOutputStream(file));
                while (true) {
                    int read = iVar.read(bArr, 0, bArr.length);
                    if (read == -1) {
                        break;
                    }
                    jVar.write(bArr, 0, read);
                }
                if (jVar != null) {
                    try {
                        jVar.close();
                    } catch (IOException e) {
                        e = e;
                        sb = new StringBuilder();
                        sb.append("unZipFile2 Unzip the error");
                        sb.append(e);
                        C3569g.m12121b("Qp.ZU", 1, sb.toString());
                    }
                }
            } catch (Exception e2) {
                C3569g.m12121b("Qp.ZU", 1, "unZipFile2 Unzip the error" + e2);
                if (jVar != null) {
                    try {
                        jVar.close();
                    } catch (IOException e3) {
                        e = e3;
                        sb = new StringBuilder();
                        sb.append("unZipFile2 Unzip the error");
                        sb.append(e);
                        C3569g.m12121b("Qp.ZU", 1, sb.toString());
                    }
                }
            }
        } catch (Throwable th) {
            if (jVar != null) {
                try {
                    jVar.close();
                } catch (IOException e4) {
                    C3569g.m12121b("Qp.ZU", 1, "unZipFile2 Unzip the error" + e4);
                }
            }
            throw th;
        }
    }
}
