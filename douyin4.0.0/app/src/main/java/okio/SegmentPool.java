package okio;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okio.u */
/* loaded from: classes2.dex */
public final class SegmentPool {

    /* renamed from: a */
    static final long f37520a = 65536;
    @Nullable

    /* renamed from: b */
    static C7606t f37521b;

    /* renamed from: c */
    static long f37522c;

    private SegmentPool() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7606t m622a() {
        synchronized (SegmentPool.class) {
            if (f37521b == null) {
                return new C7606t();
            }
            C7606t tVar = f37521b;
            f37521b = tVar.f37518h;
            tVar.f37518h = null;
            f37522c -= 8192;
            return tVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m621a(C7606t tVar) {
        if (tVar.f37518h != null || tVar.f37519i != null) {
            throw new IllegalArgumentException();
        } else if (!tVar.f37516f) {
            synchronized (SegmentPool.class) {
                if (f37522c + 8192 <= 65536) {
                    f37522c += 8192;
                    tVar.f37518h = f37521b;
                    tVar.f37515e = 0;
                    tVar.f37514d = 0;
                    f37521b = tVar;
                }
            }
        }
    }
}
