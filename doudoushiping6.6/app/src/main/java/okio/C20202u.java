package okio;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okio.u */
/* loaded from: classes3.dex */
public final class C20202u {

    /* renamed from: a */
    static final long f62469a = 65536;
    @Nullable

    /* renamed from: b */
    static C20201t f62470b;

    /* renamed from: c */
    static long f62471c;

    private C20202u() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C20201t m7316a() {
        synchronized (C20202u.class) {
            if (f62470b == null) {
                return new C20201t();
            }
            C20201t tVar = f62470b;
            f62470b = tVar.f62467h;
            tVar.f62467h = null;
            f62471c -= 8192;
            return tVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m7315a(C20201t tVar) {
        if (tVar.f62467h != null || tVar.f62468i != null) {
            throw new IllegalArgumentException();
        } else if (!tVar.f62465f) {
            synchronized (C20202u.class) {
                if (f62471c + 8192 <= 65536) {
                    f62471c += 8192;
                    tVar.f62467h = f62470b;
                    tVar.f62464e = 0;
                    tVar.f62463d = 0;
                    f62470b = tVar;
                }
            }
        }
    }
}
