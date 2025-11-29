package com.liulishuo.filedownloader;

import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.model.FileDownloadHeader;

/* compiled from: IFileDownloadServiceProxy.java */
/* loaded from: classes2.dex */
public interface y {
    byte a(int i);

    void a(int i, Notification notification);

    void a(Context context);

    void a(Context context, Runnable runnable);

    void a(boolean z);

    boolean a(String str, String str2);

    boolean a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3);

    void b();

    void b(Context context);

    boolean b(int i);

    boolean c(int i);

    boolean d();

    boolean d(int i);

    long e(int i);

    void e();

    long f(int i);

    boolean f();

    boolean isConnected();
}
