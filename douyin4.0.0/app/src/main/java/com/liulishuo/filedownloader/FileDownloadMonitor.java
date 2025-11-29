package com.liulishuo.filedownloader;

/* renamed from: com.liulishuo.filedownloader.o */
/* loaded from: classes2.dex */
public class FileDownloadMonitor {

    /* renamed from: a */
    private static AbstractC4846a f27595a;

    /* compiled from: FileDownloadMonitor.java */
    /* renamed from: com.liulishuo.filedownloader.o$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4846a {
        /* renamed from: a */
        void m13523a(int i, boolean z, FileDownloadListener lVar);

        /* renamed from: a */
        void m13522a(BaseDownloadTask aVar);

        /* renamed from: b */
        void m13521b(BaseDownloadTask aVar);

        /* renamed from: c */
        void m13520c(BaseDownloadTask aVar);

        /* renamed from: d */
        void m13519d(BaseDownloadTask aVar);
    }

    /* renamed from: a */
    public static void m13526a(AbstractC4846a aVar) {
        f27595a = aVar;
    }

    /* renamed from: a */
    public static void m13527a() {
        f27595a = null;
    }

    /* renamed from: b */
    public static AbstractC4846a m13525b() {
        return f27595a;
    }

    /* renamed from: c */
    public static boolean m13524c() {
        return m13525b() != null;
    }
}
