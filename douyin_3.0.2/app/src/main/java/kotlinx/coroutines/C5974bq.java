package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlinx.coroutines.internal.Symbol;

/* compiled from: EventLoop.common.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000*\u001e\b\u0002\u0010\u0012\u001a\u0004\b\u0000\u0010\u0013\"\b\u0012\u0004\u0012\u0002H\u00130\u00142\b\u0012\u0004\u0012\u0002H\u00130\u0014¨\u0006\u0015"}, m3936d2 = {"CLOSED_EMPTY", "Lkotlinx/coroutines/internal/Symbol;", "CLOSED_EMPTY$annotations", "()V", "DISPOSED_TASK", "DISPOSED_TASK$annotations", "MAX_DELAY_NS", "", "MAX_MS", "MS_TO_NS", "SCHEDULE_COMPLETED", "", "SCHEDULE_DISPOSED", "SCHEDULE_OK", "delayNanosToMillis", "timeNanos", "delayToNanos", "timeMillis", "Queue", ExifInterface.f4753er, "Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bq */
/* loaded from: classes2.dex */
public final class C5974bq {

    /* renamed from: b */
    private static final int f31970b = 0;

    /* renamed from: c */
    private static final int f31971c = 1;

    /* renamed from: d */
    private static final int f31972d = 2;

    /* renamed from: e */
    private static final long f31973e = 1000000;

    /* renamed from: f */
    private static final long f31974f = 9223372036854L;

    /* renamed from: g */
    private static final long f31975g = 4611686018427387903L;

    /* renamed from: a */
    private static final Symbol f31969a = new Symbol("REMOVED_TASK");

    /* renamed from: h */
    private static final Symbol f31976h = new Symbol("CLOSED_EMPTY");

    /* renamed from: a */
    public static final long m3710a(long j) {
        if (j <= 0) {
            return 0L;
        }
        if (j >= f31974f) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j;
    }

    /* renamed from: c */
    private static /* synthetic */ void m3707c() {
    }

    /* renamed from: d */
    private static /* synthetic */ void m3706d() {
    }

    /* renamed from: b */
    public static final long m3708b(long j) {
        return j / 1000000;
    }
}
