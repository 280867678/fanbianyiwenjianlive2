package com.tencent.qmsp.sdk.f;

import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes2.dex */
public class i extends ZipInputStream {
    public i(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.util.zip.ZipInputStream
    public ZipEntry getNextEntry() {
        ZipEntry nextEntry = super.getNextEntry();
        if (!h.a(nextEntry)) {
            return nextEntry;
        }
        throw new h();
    }
}
