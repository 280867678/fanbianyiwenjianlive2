package okio;

/* loaded from: classes3.dex */
public final class SegmentPool {

    /* renamed from: a */
    public static Segment f42250a;

    /* renamed from: b */
    public static long f42251b;

    /* renamed from: a */
    public static Segment m2448a() {
        synchronized (SegmentPool.class) {
            if (f42250a == null) {
                return new Segment();
            }
            Segment segment = f42250a;
            f42250a = segment.f42248f;
            segment.f42248f = null;
            f42251b -= 8192;
            return segment;
        }
    }

    /* renamed from: a */
    public static void m2447a(Segment segment) {
        if (segment.f42248f != null || segment.f42249g != null) {
            throw new IllegalArgumentException();
        } else if (!segment.f42246d) {
            synchronized (SegmentPool.class) {
                if (f42251b + 8192 <= 65536) {
                    f42251b += 8192;
                    segment.f42248f = f42250a;
                    segment.f42245c = 0;
                    segment.f42244b = 0;
                    f42250a = segment;
                }
            }
        }
    }
}
