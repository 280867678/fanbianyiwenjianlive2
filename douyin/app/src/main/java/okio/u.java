package okio;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SegmentPool.java */
/* loaded from: classes2.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    static final long f10587a = 65536;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    static t f10588b;

    /* renamed from: c  reason: collision with root package name */
    static long f10589c;

    private u() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t a() {
        synchronized (u.class) {
            if (f10588b == null) {
                return new t();
            }
            t tVar = f10588b;
            f10588b = tVar.f;
            tVar.f = null;
            f10589c -= 8192;
            return tVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(t tVar) {
        if (tVar.f != null || tVar.g != null) {
            throw new IllegalArgumentException();
        } else if (!tVar.f10586d) {
            synchronized (u.class) {
                if (f10589c + 8192 <= 65536) {
                    f10589c += 8192;
                    tVar.f = f10588b;
                    tVar.f10585c = 0;
                    tVar.f10584b = 0;
                    f10588b = tVar;
                }
            }
        }
    }
}
