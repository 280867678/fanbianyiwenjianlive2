package com.tencent.qmsp.sdk.p045f;

import java.io.IOException;
import java.util.zip.ZipEntry;

/* renamed from: com.tencent.qmsp.sdk.f.h */
/* loaded from: classes2.dex */
public class C3570h extends IOException {
    /* renamed from: a */
    public static boolean m12118a(ZipEntry zipEntry) {
        String name;
        return (zipEntry == null || (name = zipEntry.getName()) == null || (!name.contains("../") && !name.contains("..\\"))) ? false : true;
    }
}
