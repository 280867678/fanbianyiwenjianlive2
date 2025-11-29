package com.liulishuo.filedownloader.services;

import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;

/* renamed from: com.liulishuo.filedownloader.services.b */
/* loaded from: classes2.dex */
public class DefaultIdGenerator implements FileDownloadHelper.AbstractC4429d {
    @Override // com.liulishuo.filedownloader.p250g.FileDownloadHelper.AbstractC4429d
    /* renamed from: a */
    public int mo11090a(int i, String str, String str2, boolean z) {
        return mo11089a(str, str2, z);
    }

    @Override // com.liulishuo.filedownloader.p250g.FileDownloadHelper.AbstractC4429d
    /* renamed from: a */
    public int mo11089a(String str, String str2, boolean z) {
        return z ? FileDownloadUtils.m11280f(FileDownloadUtils.m11304a("%sp%s@dir", str, str2)).hashCode() : FileDownloadUtils.m11280f(FileDownloadUtils.m11304a("%sp%s", str, str2)).hashCode();
    }
}
