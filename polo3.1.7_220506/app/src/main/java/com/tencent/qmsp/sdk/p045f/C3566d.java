package com.tencent.qmsp.sdk.p045f;

import java.io.File;

/* renamed from: com.tencent.qmsp.sdk.f.d */
/* loaded from: classes2.dex */
public class C3566d {
    /* renamed from: a */
    public static void m12127a(String str, boolean z) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                if (file.isFile()) {
                    file.delete();
                    return;
                }
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File file2 : listFiles) {
                        m12127a(file2.getAbsolutePath(), z);
                    }
                    if (!z) {
                        file.delete();
                    }
                }
            }
        }
    }
}
