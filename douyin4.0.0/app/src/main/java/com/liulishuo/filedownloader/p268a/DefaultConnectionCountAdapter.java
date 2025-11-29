package com.liulishuo.filedownloader.p268a;

import com.liulishuo.filedownloader.p274g.FileDownloadHelper;

/* renamed from: com.liulishuo.filedownloader.a.a */
/* loaded from: classes2.dex */
public class DefaultConnectionCountAdapter implements FileDownloadHelper.AbstractC4815a {

    /* renamed from: a */
    private static final long f27131a = 1048576;

    /* renamed from: b */
    private static final long f27132b = 5242880;

    /* renamed from: c */
    private static final long f27133c = 52428800;

    /* renamed from: d */
    private static final long f27134d = 104857600;

    @Override // com.liulishuo.filedownloader.p274g.FileDownloadHelper.AbstractC4815a
    /* renamed from: a */
    public int mo13747a(int i, String str, String str2, long j) {
        if (j < 1048576) {
            return 1;
        }
        if (j < f27132b) {
            return 2;
        }
        if (j < f27133c) {
            return 3;
        }
        return j < f27134d ? 4 : 5;
    }
}
