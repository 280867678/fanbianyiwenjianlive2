package com.liulishuo.filedownloader.services;

import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;

/* renamed from: com.liulishuo.filedownloader.services.b */
/* loaded from: classes2.dex */
public class DefaultIdGenerator implements FileDownloadHelper.AbstractC4818d {
    @Override // com.liulishuo.filedownloader.p274g.FileDownloadHelper.AbstractC4818d
    /* renamed from: a */
    public int mo13492a(int i, String str, String str2, boolean z) {
        return mo13491a(str, str2, z);
    }

    @Override // com.liulishuo.filedownloader.p274g.FileDownloadHelper.AbstractC4818d
    /* renamed from: a */
    public int mo13491a(String str, String str2, boolean z) {
        return z ? FileDownloadUtils.m13682f(FileDownloadUtils.m13706a("%sp%s@dir", str, str2)).hashCode() : FileDownloadUtils.m13682f(FileDownloadUtils.m13706a("%sp%s", str, str2)).hashCode();
    }
}
