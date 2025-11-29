package kotlinx.coroutines;

import kotlinx.coroutines.internal.a0;

/* compiled from: EventLoop.common.kt */
/* loaded from: classes2.dex */
public final class q1 {

    /* renamed from: b  reason: collision with root package name */
    private static final int f10229b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final int f10230c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f10231d = 2;
    private static final long e = 1000000;
    private static final long f = 9223372036854L;
    private static final long g = 4611686018427387903L;

    /* renamed from: a  reason: collision with root package name */
    private static final a0 f10228a = new a0("REMOVED_TASK");
    private static final a0 h = new a0("CLOSED_EMPTY");

    public static final long a(long j) {
        return j / 1000000;
    }

    private static /* synthetic */ void a() {
    }

    public static final long b(long j) {
        if (j <= 0) {
            return 0L;
        }
        if (j >= f) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j;
    }

    private static /* synthetic */ void b() {
    }
}
