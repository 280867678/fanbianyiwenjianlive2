package com.tencent.qmsp.sdk.p045f;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.tencent.qmsp.sdk.f.m */
/* loaded from: classes2.dex */
public class C3575m {
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014a, code lost:
        if (r10 == null) goto L_0x014f;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m12108a(java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p045f.C3575m.m12108a(java.lang.String, java.lang.String):int");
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
