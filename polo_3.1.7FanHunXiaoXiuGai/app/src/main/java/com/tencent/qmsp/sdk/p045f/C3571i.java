package com.tencent.qmsp.sdk.p045f;

import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: com.tencent.qmsp.sdk.f.i */
/* loaded from: classes2.dex */
public class C3571i extends ZipInputStream {
    public C3571i(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.util.zip.ZipInputStream
    public ZipEntry getNextEntry() {
        ZipEntry nextEntry = super.getNextEntry();
        if (!C3570h.m12118a(nextEntry)) {
            return nextEntry;
        }
        throw new C3570h();
    }
}
