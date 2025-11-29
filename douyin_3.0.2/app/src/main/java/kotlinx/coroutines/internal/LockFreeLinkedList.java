package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.p094b.p095a.p096a.p102e.p104b.C1415c;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016*\u00020\u0001H\u0001\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001c\u0010\u0006\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005\"\u0016\u0010\t\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003\"\u001c\u0010\f\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\u0005\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0010\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0003\"\u0016\u0010\u0012\u001a\u00020\n8\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u0003*\n\u0010\u0017\"\u00020\u00182\u00020\u0018*\u001c\u0010\u0019\u001a\u0004\b\u0000\u0010\u001a\"\b\u0012\u0004\u0012\u0002H\u001a0\u001b2\b\u0012\u0004\u0012\u0002H\u001a0\u001b*\f\b\u0002\u0010\u001c\"\u00020\u00152\u00020\u0015*\u001c\u0010\u001d\u001a\u0004\b\u0000\u0010\u001a\"\b\u0012\u0004\u0012\u0002H\u001a0\u001e2\b\u0012\u0004\u0012\u0002H\u001a0\u001e¨\u0006\u001f"}, m3936d2 = {"ALREADY_REMOVED", "", "ALREADY_REMOVED$annotations", "()V", "getALREADY_REMOVED", "()Ljava/lang/Object;", "CONDITION_FALSE", "CONDITION_FALSE$annotations", "getCONDITION_FALSE", "FAILURE", "", "FAILURE$annotations", "LIST_EMPTY", "LIST_EMPTY$annotations", "getLIST_EMPTY", "REMOVE_PREPARED", C1415c.f9540g, "SUCCESS$annotations", "UNDECIDED", "UNDECIDED$annotations", "unwrap", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "AbstractAtomicDesc", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "AddLastDesc", ExifInterface.f4753er, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Node", "RemoveFirstDesc", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.k */
/* loaded from: classes2.dex */
public final class LockFreeLinkedList {

    /* renamed from: a */
    public static final int f32552a = 0;

    /* renamed from: b */
    public static final int f32553b = 1;

    /* renamed from: c */
    public static final int f32554c = 2;
    @NotNull

    /* renamed from: d */
    private static final Object f32555d = new Symbol("CONDITION_FALSE");
    @NotNull

    /* renamed from: e */
    private static final Object f32556e = new Symbol("ALREADY_REMOVED");
    @NotNull

    /* renamed from: f */
    private static final Object f32557f = new Symbol("LIST_EMPTY");

    /* renamed from: g */
    private static final Object f32558g = new Symbol("REMOVE_PREPARED");

    @PublishedApi
    /* renamed from: a */
    public static /* synthetic */ void m2356a() {
    }

    @PublishedApi
    /* renamed from: b */
    public static /* synthetic */ void m2354b() {
    }

    @PublishedApi
    /* renamed from: c */
    public static /* synthetic */ void m2353c() {
    }

    @PublishedApi
    /* renamed from: d */
    public static /* synthetic */ void m2352d() {
    }

    @PublishedApi
    /* renamed from: f */
    public static /* synthetic */ void m2350f() {
    }

    @PublishedApi
    /* renamed from: h */
    public static /* synthetic */ void m2348h() {
    }

    /* renamed from: j */
    public static final /* synthetic */ Object m2346j() {
        return f32558g;
    }

    @NotNull
    /* renamed from: e */
    public static final Object m2351e() {
        return f32555d;
    }

    @NotNull
    /* renamed from: g */
    public static final Object m2349g() {
        return f32556e;
    }

    @NotNull
    /* renamed from: i */
    public static final Object m2347i() {
        return f32557f;
    }

    @PublishedApi
    @NotNull
    /* renamed from: a */
    public static final LockFreeLinkedListNode m2355a(@NotNull Object unwrap) {
        LockFreeLinkedListNode lVar;
        Intrinsics.checkParameterIsNotNull(unwrap, "$this$unwrap");
        Removed vVar = (Removed) (!(unwrap instanceof Removed) ? null : unwrap);
        return (vVar == null || (lVar = vVar.f32607a) == null) ? (LockFreeLinkedListNode) unwrap : lVar;
    }
}
