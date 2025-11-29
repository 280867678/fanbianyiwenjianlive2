package h;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SegmentPool.java */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    static final long f12548a = 65536;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    static u f12549b;

    /* renamed from: c  reason: collision with root package name */
    static long f12550c;

    private v() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u a() {
        synchronized (v.class) {
            if (f12549b == null) {
                return new u();
            }
            u uVar = f12549b;
            f12549b = uVar.f12546f;
            uVar.f12546f = null;
            f12550c -= 8192;
            return uVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(u uVar) {
        if (uVar.f12546f != null || uVar.f12547g != null) {
            throw new IllegalArgumentException();
        } else if (!uVar.f12544d) {
            synchronized (v.class) {
                if (f12550c + 8192 <= f12548a) {
                    f12550c += 8192;
                    uVar.f12546f = f12549b;
                    uVar.f12543c = 0;
                    uVar.f12542b = 0;
                    f12549b = uVar;
                }
            }
        }
    }
}
