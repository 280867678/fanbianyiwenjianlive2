package com.liulishuo.filedownloader.p244a;

import com.liulishuo.filedownloader.p250g.FileDownloadHelper;

/* renamed from: com.liulishuo.filedownloader.a.a */
/* loaded from: classes2.dex */
public class DefaultConnectionCountAdapter implements FileDownloadHelper.AbstractC4426a {

    /* renamed from: a */
    private static final long f24947a = 1048576;

    /* renamed from: b */
    private static final long f24948b = 5242880;

    /* renamed from: c */
    private static final long f24949c = 52428800;

    /* renamed from: d */
    private static final long f24950d = 104857600;

    @Override // com.liulishuo.filedownloader.p250g.FileDownloadHelper.AbstractC4426a
    /* renamed from: a */
    public int mo11345a(int i, String str, String str2, long j) {
        if (j < 1048576) {
            return 1;
        }
        if (j < f24948b) {
            return 2;
        }
        if (j < f24949c) {
            return 3;
        }
        return j < f24950d ? 4 : 5;
    }
}
