package jaygoo.library.m3u8downloader;

import java.io.IOException;
import jaygoo.library.m3u8downloader.bean.M3U8;
import jaygoo.library.m3u8downloader.p476b.C18690d;

/* renamed from: jaygoo.library.m3u8downloader.h */
/* loaded from: classes.dex */
public class C18709h {

    /* renamed from: a */
    private static C18709h f59516a;

    /* renamed from: b */
    private AbstractC18713k f59517b;

    private C18709h() {
    }

    /* renamed from: a */
    public static C18709h m14755a() {
        synchronized (C18709h.class) {
            if (f59516a == null) {
                f59516a = new C18709h();
            }
        }
        return f59516a;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [jaygoo.library.m3u8downloader.h$1] */
    /* renamed from: a */
    public synchronized void m14754a(final String str, final long j, AbstractC18713k kVar) {
        this.f59517b = kVar;
        kVar.mo14739a();
        new Thread() { // from class: jaygoo.library.m3u8downloader.h.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    C18709h.this.m14752a(C18690d.m14870a(str, j));
                } catch (IOException e) {
                    C18709h.this.m14753a(e);
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14753a(Throwable th) {
        this.f59517b.mo14735a(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14752a(M3U8 m3u8) {
        this.f59517b.mo14740a(m3u8);
    }
}
