package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.scheduling.CoroutineScheduler;

/* loaded from: classes2.dex */
public final /* synthetic */ class a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f10243a = new int[CoroutineScheduler.WorkerState.values().length];

    static {
        f10243a[CoroutineScheduler.WorkerState.PARKING.ordinal()] = 1;
        f10243a[CoroutineScheduler.WorkerState.BLOCKING.ordinal()] = 2;
        f10243a[CoroutineScheduler.WorkerState.CPU_ACQUIRED.ordinal()] = 3;
        f10243a[CoroutineScheduler.WorkerState.RETIRING.ordinal()] = 4;
        f10243a[CoroutineScheduler.WorkerState.TERMINATED.ordinal()] = 5;
    }
}
