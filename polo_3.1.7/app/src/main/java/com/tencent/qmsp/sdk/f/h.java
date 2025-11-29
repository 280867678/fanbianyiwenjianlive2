package com.tencent.qmsp.sdk.f;

import java.io.IOException;
import java.util.zip.ZipEntry;

/* loaded from: classes2.dex */
public class h extends IOException {
    public static boolean a(ZipEntry zipEntry) {
        String name;
        return (zipEntry == null || (name = zipEntry.getName()) == null || (!name.contains("../") && !name.contains("..\\"))) ? false : true;
    }
}
