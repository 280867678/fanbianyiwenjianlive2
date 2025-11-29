package okio;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okio.u */
/* loaded from: classes2.dex */
public final class SegmentPool {

    /* renamed from: a */
    static final long f34002a = 65536;
    @Nullable

    /* renamed from: b */
    static C6538t f34003b;

    /* renamed from: c */
    static long f34004c;

    private SegmentPool() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C6538t m622a() {
        synchronized (SegmentPool.class) {
            if (f34003b == null) {
                return new C6538t();
            }
            C6538t tVar = f34003b;
            f34003b = tVar.f34000h;
            tVar.f34000h = null;
            f34004c -= 8192;
            return tVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m621a(C6538t tVar) {
        if (tVar.f34000h != null || tVar.f34001i != null) {
            throw new IllegalArgumentException();
        } else if (!tVar.f33998f) {
            synchronized (SegmentPool.class) {
                if (f34004c + 8192 <= 65536) {
                    f34004c += 8192;
                    tVar.f34000h = f34003b;
                    tVar.f33997e = 0;
                    tVar.f33996d = 0;
                    f34003b = tVar;
                }
            }
        }
    }
}
