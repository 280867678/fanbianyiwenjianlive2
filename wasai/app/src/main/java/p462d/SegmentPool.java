package p462d;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.p */
/* loaded from: classes2.dex */
public final class SegmentPool {
    @Nullable

    /* renamed from: a */
    static Segment f26265a;

    /* renamed from: b */
    static long f26266b;

    private SegmentPool() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Segment m201a() {
        synchronized (SegmentPool.class) {
            if (f26265a == null) {
                return new Segment();
            }
            Segment oVar = f26265a;
            f26265a = oVar.f26263f;
            oVar.f26263f = null;
            f26266b -= 8192;
            return oVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m200a(Segment oVar) {
        if (oVar.f26263f != null || oVar.f26264g != null) {
            throw new IllegalArgumentException();
        } else if (!oVar.f26261d) {
            synchronized (SegmentPool.class) {
                if (f26266b + 8192 <= 65536) {
                    f26266b += 8192;
                    oVar.f26263f = f26265a;
                    oVar.f26260c = 0;
                    oVar.f26259b = 0;
                    f26265a = oVar;
                }
            }
        }
    }
}
