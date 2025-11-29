package com.liulishuo.filedownloader.h0;

import com.liulishuo.filedownloader.n0.d;

/* compiled from: DefaultConnectionCountAdapter.java */
/* loaded from: classes2.dex */
public class a implements d.a {

    /* renamed from: a  reason: collision with root package name */
    private static final long f7850a = 1048576;

    /* renamed from: b  reason: collision with root package name */
    private static final long f7851b = 5242880;

    /* renamed from: c  reason: collision with root package name */
    private static final long f7852c = 52428800;

    /* renamed from: d  reason: collision with root package name */
    private static final long f7853d = 104857600;

    @Override // com.liulishuo.filedownloader.n0.d.a
    public int a(int i, String str, String str2, long j) {
        if (j < 1048576) {
            return 1;
        }
        if (j < f7851b) {
            return 2;
        }
        if (j < f7852c) {
            return 3;
        }
        return j < f7853d ? 4 : 5;
    }
}
