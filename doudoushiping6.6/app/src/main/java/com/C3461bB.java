package com;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* compiled from: ۢۖۢۖۖۢۖۢۖۖۖۢۖۢۖۖۖۖۢۖۖۢۢۢۢۢۢۢۖۢ */
/* renamed from: com.bB */
/* loaded from: classes6.dex */
public class C3461bB implements AbstractC3460bA {

    /* renamed from: b */
    public final File f10352b;

    /* renamed from: c */
    public final long f10353c;

    /* renamed from: e */
    public C11456rj f10355e;

    /* renamed from: d */
    public final C2016D f10354d = new C2016D();

    /* renamed from: a */
    public final C7492gu f10351a = new C7492gu();

    @Deprecated
    public C3461bB(File file, long j) {
        this.f10352b = file;
        this.f10353c = j;
    }

    /* renamed from: a */
    public final synchronized C11456rj m60366a() {
        if (this.f10355e == null) {
            this.f10355e = C11456rj.m33527a(this.f10352b, 1, 1, this.f10353c);
        }
        return this.f10355e;
    }

    @Override // com.AbstractC3460bA
    /* renamed from: a */
    public File mo24758a(AbstractC4545dz dzVar) {
        String a = this.f10351a.m45066a(dzVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            String str = "Get: Obtained: " + a + " for for Key: " + dzVar;
        }
        try {
            C11455ri b = m60366a().m33522b(a);
            if (b != null) {
                return b.f39185a[0];
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    @Override // com.AbstractC3460bA
    /* renamed from: a */
    public void mo24757a(AbstractC4545dz dzVar, AbstractC7987kJ kJVar) {
        String a = this.f10351a.m45066a(dzVar);
        this.f10354d.m68470a(a);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                String str = "Put: Obtained: " + a + " for for Key: " + dzVar;
            }
            try {
                C11456rj a2 = m60366a();
                if (a2.m33522b(a) == null) {
                    C11453rg a3 = a2.m33524a(a, -1L);
                    if (a3 != null) {
                        try {
                            C7988kK kKVar = (C7988kK) kJVar;
                            if (kKVar.f26090a.m57223a(kKVar.f26091b, a3.m33532a(0), kKVar.f26092c)) {
                                a3.f39176d.m33529a(a3, true);
                                a3.f39175c = true;
                            }
                        } finally {
                            if (!a3.f39175c) {
                                try {
                                    a3.m33533a();
                                } catch (IOException unused) {
                                }
                            }
                        }
                    } else {
                        throw new IllegalStateException("Had two simultaneous puts for: " + a);
                    }
                }
            } catch (IOException unused2) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
        } finally {
            this.f10354d.m68469b(a);
        }
    }
}
