package tencent.p743x6;

import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* compiled from: Cache.java */
/* renamed from: tencent.x6.c */
/* loaded from: classes.dex */
public interface AbstractC6734c {

    /* compiled from: Cache.java */
    /* renamed from: tencent.x6.c$a */
    /* loaded from: classes.dex */
    public static class C6735a extends IOException {
        public C6735a(String str) {
            super(str);
        }

        public C6735a(Throwable th) {
            super(th);
        }

        public C6735a(String str, Throwable th) {
            super(str, th);
        }
    }

    /* compiled from: Cache.java */
    /* renamed from: tencent.x6.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC6736b {
        /* renamed from: a */
        void mo1303a(AbstractC6734c cVar, CacheSpan jVar);

        /* renamed from: b */
        void mo1302b(AbstractC6734c cVar, CacheSpan jVar, CacheSpan jVar2);

        /* renamed from: c */
        void mo1301c(AbstractC6734c cVar, CacheSpan jVar);
    }

    /* renamed from: a */
    File mo1299a(String str, long j, long j2);

    /* renamed from: b */
    void mo1298b(File file, long j);

    /* renamed from: c */
    ContentMetadata mo1297c(String str);

    /* renamed from: d */
    void mo1296d(String str, ContentMetadataMutations nVar);

    /* renamed from: e */
    void mo1295e(CacheSpan jVar);

    /* renamed from: f */
    long mo1294f();

    /* renamed from: g */
    CacheSpan mo1293g(String str, long j, long j2);

    /* renamed from: h */
    void mo1292h(CacheSpan jVar);

    /* renamed from: i */
    NavigableSet<CacheSpan> mo1291i(String str);

    /* renamed from: j */
    long mo1290j(String str, long j, long j2);

    /* renamed from: k */
    CacheSpan mo1289k(String str, long j, long j2);

    /* renamed from: l */
    Set<String> mo1288l();

    void release();
}
