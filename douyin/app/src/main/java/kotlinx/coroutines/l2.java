package kotlinx.coroutines;

import kotlinx.coroutines.internal.a0;
import org.jetbrains.annotations.Nullable;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final class l2 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f10219a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static final int f10220b = 1;

    /* renamed from: c  reason: collision with root package name */
    private static final int f10221c = 2;

    /* renamed from: d  reason: collision with root package name */
    private static final int f10222d = 3;
    private static final int e = -1;
    private static final int f = 0;
    private static final int g = 1;
    private static final a0 h = new a0("SEALED");
    private static final l1 i = new l1(false);
    private static final l1 j = new l1(true);

    @Nullable
    public static final Object a(@Nullable Object obj) {
        return obj instanceof y1 ? new z1((y1) obj) : obj;
    }

    private static /* synthetic */ void a() {
    }

    @Nullable
    public static final Object b(@Nullable Object obj) {
        y1 y1Var;
        z1 z1Var = (z1) (!(obj instanceof z1) ? null : obj);
        return (z1Var == null || (y1Var = z1Var.f10280a) == null) ? obj : y1Var;
    }

    private static /* synthetic */ void b() {
    }

    private static /* synthetic */ void c() {
    }
}
