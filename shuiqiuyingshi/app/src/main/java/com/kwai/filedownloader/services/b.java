package com.kwai.filedownloader.services;

import com.kwai.filedownloader.e.c;

/* loaded from: classes6.dex */
public final class b implements c.d {
    @Override // com.kwai.filedownloader.e.c.d
    public final int a(String str, String str2, boolean z) {
        return b(str, str2, z);
    }

    @Override // com.kwai.filedownloader.e.c.d
    public final int b(String str, String str2, boolean z) {
        return com.kwai.filedownloader.e.f.c(z ? com.kwai.filedownloader.e.f.a("%sp%s@dir", str, str2) : com.kwai.filedownloader.e.f.a("%sp%s", str, str2)).hashCode();
    }
}
