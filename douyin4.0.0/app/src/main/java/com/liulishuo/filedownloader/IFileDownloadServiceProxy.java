package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadHeader;

/* renamed from: com.liulishuo.filedownloader.z */
/* loaded from: classes2.dex */
public interface IFileDownloadServiceProxy {
    /* renamed from: a */
    void mo13318a(int i, Notification notification);

    /* renamed from: a */
    void mo13317a(Context context);

    /* renamed from: a */
    void mo13316a(Context context, Runnable runnable);

    /* renamed from: a */
    void mo13313a(boolean z);

    /* renamed from: a */
    boolean mo13319a(int i);

    /* renamed from: a */
    boolean mo13315a(String str, String str2);

    /* renamed from: a */
    boolean mo13314a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3);

    /* renamed from: b */
    long mo13312b(int i);

    /* renamed from: b */
    void mo13311b(Context context);

    /* renamed from: c */
    long mo13309c(int i);

    /* renamed from: c */
    void mo13310c();

    /* renamed from: d */
    byte mo13307d(int i);

    /* renamed from: d */
    boolean mo13308d();

    /* renamed from: e */
    boolean mo13306e();

    /* renamed from: e */
    boolean mo13305e(int i);

    /* renamed from: f */
    void mo13304f();

    /* renamed from: f */
    boolean mo13303f(int i);

    /* renamed from: g */
    boolean mo13302g();
}
