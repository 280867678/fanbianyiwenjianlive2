package com.liulishuo.filedownloader;

/* renamed from: com.liulishuo.filedownloader.o */
/* loaded from: classes2.dex */
public class FileDownloadMonitor {

    /* renamed from: a */
    private static AbstractC4457a f25411a;

    /* compiled from: FileDownloadMonitor.java */
    /* renamed from: com.liulishuo.filedownloader.o$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4457a {
        /* renamed from: a */
        void m11121a(int i, boolean z, FileDownloadListener lVar);

        /* renamed from: a */
        void m11120a(BaseDownloadTask aVar);

        /* renamed from: b */
        void m11119b(BaseDownloadTask aVar);

        /* renamed from: c */
        void m11118c(BaseDownloadTask aVar);

        /* renamed from: d */
        void m11117d(BaseDownloadTask aVar);
    }

    /* renamed from: a */
    public static void m11124a(AbstractC4457a aVar) {
        f25411a = aVar;
    }

    /* renamed from: a */
    public static void m11125a() {
        f25411a = null;
    }

    /* renamed from: b */
    public static AbstractC4457a m11123b() {
        return f25411a;
    }

    /* renamed from: c */
    public static boolean m11122c() {
        return m11123b() != null;
    }
}
