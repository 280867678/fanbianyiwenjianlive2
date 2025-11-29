package com.bytedance.pangle.util.a;

import android.text.TextUtils;
import com.bytedance.pangle.util.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes7.dex */
public final class a {
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] a(File file) {
        String str;
        String str2;
        String str3 = "";
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(file);
            try {
                Enumeration<? extends ZipEntry> entries = zipFile2.entries();
                ArrayList<Long> arrayList = new ArrayList();
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                while (entries.hasMoreElements()) {
                    ZipEntry nextElement = entries.nextElement();
                    if (nextElement.getName().startsWith("META-INF/")) {
                        if (nextElement.getName().endsWith("MANIFEST.MF")) {
                            z3 = true;
                        } else if (nextElement.getName().endsWith(".SF")) {
                            z = true;
                        } else if (nextElement.getName().endsWith(".RSA")) {
                            z2 = true;
                        }
                        arrayList.add(Long.valueOf(nextElement.getCrc()));
                    }
                }
                Collections.sort(arrayList, Collections.reverseOrder());
                StringBuilder sb = new StringBuilder();
                for (Long l : arrayList) {
                    sb.append(l);
                }
                if (!z3 || !z || !z2) {
                    str2 = "without v1 signature.";
                    str = str3;
                } else {
                    str = e.a(sb.toString());
                    str2 = str3;
                }
                c.a(zipFile2);
            } catch (Exception unused) {
                zipFile = zipFile2;
                c.a(zipFile);
                str = str3;
                str2 = str;
                String[] strArr = new String[3];
                strArr[0] = str;
                if (!TextUtils.isEmpty(str)) {
                }
                strArr[1] = str3;
                strArr[2] = str2;
                return strArr;
            } catch (Throwable th) {
                th = th;
                zipFile = zipFile2;
                c.a(zipFile);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        String[] strArr2 = new String[3];
        strArr2[0] = str;
        if (!TextUtils.isEmpty(str)) {
            str3 = "V1";
        }
        strArr2[1] = str3;
        strArr2[2] = str2;
        return strArr2;
    }
}
