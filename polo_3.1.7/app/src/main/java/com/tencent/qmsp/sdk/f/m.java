package com.tencent.qmsp.sdk.f;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes2.dex */
public class m {
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014a, code lost:
        if (r10 == null) goto L_0x014f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.f.m.a(java.lang.String, java.lang.String):int");
    }

    public static void a(i iVar, File file) {
        StringBuilder sb;
        byte[] bArr = new byte[8192];
        j jVar = null;
        try {
            try {
                jVar = j.a(new FileOutputStream(file));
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
                    } catch (IOException e2) {
                        e = e2;
                        sb = new StringBuilder();
                        sb.append("unZipFile2 Unzip the error");
                        sb.append(e);
                        g.b("Qp.ZU", 1, sb.toString());
                    }
                }
            } catch (Exception e3) {
                g.b("Qp.ZU", 1, "unZipFile2 Unzip the error" + e3);
                if (jVar != null) {
                    try {
                        jVar.close();
                    } catch (IOException e4) {
                        e = e4;
                        sb = new StringBuilder();
                        sb.append("unZipFile2 Unzip the error");
                        sb.append(e);
                        g.b("Qp.ZU", 1, sb.toString());
                    }
                }
            }
        } catch (Throwable th) {
            if (jVar != null) {
                try {
                    jVar.close();
                } catch (IOException e5) {
                    g.b("Qp.ZU", 1, "unZipFile2 Unzip the error" + e5);
                }
            }
            throw th;
        }
    }
}
