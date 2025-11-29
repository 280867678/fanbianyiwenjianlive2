package com.liulishuo.filedownloader.n0;

import android.annotation.SuppressLint;
import android.content.Context;
import com.liulishuo.filedownloader.c0;
import com.liulishuo.filedownloader.exception.PathConflictException;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.File;
import java.io.IOException;

/* compiled from: FileDownloadHelper.java */
/* loaded from: classes2.dex */
public class d {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static Context f7970a;

    /* compiled from: FileDownloadHelper.java */
    /* loaded from: classes2.dex */
    public interface a {
        int a(int i, String str, String str2, long j);
    }

    /* compiled from: FileDownloadHelper.java */
    /* loaded from: classes2.dex */
    public interface b {
        com.liulishuo.filedownloader.h0.b a(String str) throws IOException;
    }

    /* compiled from: FileDownloadHelper.java */
    /* loaded from: classes2.dex */
    public interface c {
        com.liulishuo.filedownloader.i0.a a();
    }

    /* compiled from: FileDownloadHelper.java */
    /* renamed from: com.liulishuo.filedownloader.n0.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0269d {
        int a(int i, String str, String str2, boolean z);

        int a(String str, String str2, boolean z);
    }

    /* compiled from: FileDownloadHelper.java */
    /* loaded from: classes2.dex */
    public interface e {
        com.liulishuo.filedownloader.m0.a a(File file) throws IOException;

        boolean a();
    }

    public static void a(Context context) {
        f7970a = context;
    }

    public static Context a() {
        return f7970a;
    }

    public static boolean a(int i, String str, boolean z, boolean z2) {
        if (!z && str != null) {
            File file = new File(str);
            if (file.exists()) {
                com.liulishuo.filedownloader.message.c.a().a(com.liulishuo.filedownloader.message.d.a(i, file, z2));
                return true;
            }
        }
        return false;
    }

    public static boolean a(int i, FileDownloadModel fileDownloadModel, c0 c0Var, boolean z) {
        if (!c0Var.a(fileDownloadModel)) {
            return false;
        }
        com.liulishuo.filedownloader.message.c.a().a(com.liulishuo.filedownloader.message.d.a(i, fileDownloadModel.j(), fileDownloadModel.n(), z));
        return true;
    }

    public static boolean a(int i, long j, String str, String str2, c0 c0Var) {
        int a2;
        if (str2 == null || str == null || (a2 = c0Var.a(str, i)) == 0) {
            return false;
        }
        com.liulishuo.filedownloader.message.c.a().a(com.liulishuo.filedownloader.message.d.a(i, j, new PathConflictException(a2, str, str2)));
        return true;
    }
}
