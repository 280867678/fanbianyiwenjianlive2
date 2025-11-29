package com.liulishuo.filedownloader;

/* compiled from: FileDownloadMonitor.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private static a f7987a;

    /* compiled from: FileDownloadMonitor.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(int i, boolean z, l lVar);

        void a(com.liulishuo.filedownloader.a aVar);

        void b(com.liulishuo.filedownloader.a aVar);

        void c(com.liulishuo.filedownloader.a aVar);

        void d(com.liulishuo.filedownloader.a aVar);
    }

    public static void a(a aVar) {
        f7987a = aVar;
    }

    public static boolean b() {
        return a() != null;
    }

    public static void c() {
        f7987a = null;
    }

    public static a a() {
        return f7987a;
    }
}
