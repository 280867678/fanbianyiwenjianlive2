package kotlinx.coroutines;

/* loaded from: classes2.dex */
public final /* synthetic */ class r0 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f10233a = new int[CoroutineStart.values().length];

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int[] f10234b = new int[CoroutineStart.values().length];

    static {
        f10233a[CoroutineStart.DEFAULT.ordinal()] = 1;
        f10233a[CoroutineStart.ATOMIC.ordinal()] = 2;
        f10233a[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
        f10233a[CoroutineStart.LAZY.ordinal()] = 4;
        f10234b[CoroutineStart.DEFAULT.ordinal()] = 1;
        f10234b[CoroutineStart.ATOMIC.ordinal()] = 2;
        f10234b[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
        f10234b[CoroutineStart.LAZY.ordinal()] = 4;
    }
}
