package kotlinx.coroutines;

import kotlin.Metadata;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.Nullable;

/* compiled from: JobSupport.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u0012H\u0000\u001a\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u0012H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0005\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\b\"\u0016\u0010\t\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\b\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\r\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000f\u0010\b\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m3936d2 = {"COMPLETING_ALREADY_COMPLETING", "", "COMPLETING_COMPLETED", "COMPLETING_RETRY", "COMPLETING_WAITING_CHILDREN", "EMPTY_ACTIVE", "Lkotlinx/coroutines/Empty;", "EMPTY_ACTIVE$annotations", "()V", "EMPTY_NEW", "EMPTY_NEW$annotations", "FALSE", "RETRY", "SEALED", "Lkotlinx/coroutines/internal/Symbol;", "SEALED$annotations", "TRUE", "boxIncomplete", "", "unboxState", "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.cl */
/* loaded from: classes2.dex */
public final class C6077cl {

    /* renamed from: a */
    private static final int f32123a = 0;

    /* renamed from: b */
    private static final int f32124b = 1;

    /* renamed from: c */
    private static final int f32125c = 2;

    /* renamed from: d */
    private static final int f32126d = 3;

    /* renamed from: e */
    private static final int f32127e = -1;

    /* renamed from: f */
    private static final int f32128f = 0;

    /* renamed from: g */
    private static final int f32129g = 1;

    /* renamed from: h */
    private static final Symbol f32130h = new Symbol("SEALED");

    /* renamed from: i */
    private static final Empty f32131i = new Empty(false);

    /* renamed from: j */
    private static final Empty f32132j = new Empty(true);

    /* renamed from: d */
    private static /* synthetic */ void m3009d() {
    }

    /* renamed from: e */
    private static /* synthetic */ void m3008e() {
    }

    /* renamed from: f */
    private static /* synthetic */ void m3007f() {
    }

    @Nullable
    /* renamed from: a */
    public static final Object m3013a(@Nullable Object obj) {
        return obj instanceof Incomplete ? new IncompleteStateBox((Incomplete) obj) : obj;
    }

    @Nullable
    /* renamed from: b */
    public static final Object m3011b(@Nullable Object obj) {
        Incomplete byVar;
        IncompleteStateBox bzVar = (IncompleteStateBox) (!(obj instanceof IncompleteStateBox) ? null : obj);
        return (bzVar == null || (byVar = bzVar.f31981a) == null) ? obj : byVar;
    }
}
