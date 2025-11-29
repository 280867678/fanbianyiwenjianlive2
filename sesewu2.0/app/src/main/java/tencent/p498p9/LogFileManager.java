package tencent.p498p9;

import tencent.p622t9.FileStore;

/* renamed from: tencent.p9.c */
/* loaded from: classes.dex */
public class LogFileManager {

    /* renamed from: c */
    public static final C4301b f17154c = new C4301b(null);

    /* renamed from: a */
    public final FileStore f17155a;

    /* renamed from: b */
    public FileLogStore f17156b = f17154c;

    /* compiled from: LogFileManager.java */
    /* renamed from: tencent.p9.c$b */
    /* loaded from: classes.dex */
    public static final class C4301b implements FileLogStore {
        public C4301b(C4300a aVar) {
        }

        @Override // tencent.p498p9.FileLogStore
        /* renamed from: a */
        public void mo4916a() {
        }

        @Override // tencent.p498p9.FileLogStore
        /* renamed from: b */
        public String mo4915b() {
            return null;
        }

        @Override // tencent.p498p9.FileLogStore
        /* renamed from: c */
        public void mo4914c(long j, String str) {
        }
    }

    public LogFileManager(FileStore fVar) {
        this.f17155a = fVar;
    }

    /* renamed from: a */
    public final void m4936a(String str) {
        this.f17156b.mo4916a();
        this.f17156b = f17154c;
        if (str != null) {
            this.f17156b = new C4306g(this.f17155a.m3349f(str, "userlog"), 65536);
        }
    }

    public LogFileManager(FileStore fVar, String str) {
        this.f17155a = fVar;
        m4936a(str);
    }
}
