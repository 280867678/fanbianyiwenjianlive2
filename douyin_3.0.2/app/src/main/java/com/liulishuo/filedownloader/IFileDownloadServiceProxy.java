package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadHeader;

/* renamed from: com.liulishuo.filedownloader.z */
/* loaded from: classes2.dex */
public interface IFileDownloadServiceProxy {
    /* renamed from: a */
    void mo10916a(int i, Notification notification);

    /* renamed from: a */
    void mo10915a(Context context);

    /* renamed from: a */
    void mo10914a(Context context, Runnable runnable);

    /* renamed from: a */
    void mo10911a(boolean z);

    /* renamed from: a */
    boolean mo10917a(int i);

    /* renamed from: a */
    boolean mo10913a(String str, String str2);

    /* renamed from: a */
    boolean mo10912a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3);

    /* renamed from: b */
    long mo10910b(int i);

    /* renamed from: b */
    void mo10909b(Context context);

    /* renamed from: c */
    long mo10907c(int i);

    /* renamed from: c */
    void mo10908c();

    /* renamed from: d */
    byte mo10905d(int i);

    /* renamed from: d */
    boolean mo10906d();

    /* renamed from: e */
    boolean mo10904e();

    /* renamed from: e */
    boolean mo10903e(int i);

    /* renamed from: f */
    void mo10902f();

    /* renamed from: f */
    boolean mo10901f(int i);

    /* renamed from: g */
    boolean mo10900g();
}
