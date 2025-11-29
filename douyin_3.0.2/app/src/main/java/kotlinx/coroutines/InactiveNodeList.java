package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m3936d2 = {"Lkotlinx/coroutines/InactiveNodeList;", "Lkotlinx/coroutines/Incomplete;", "list", "Lkotlinx/coroutines/NodeList;", "(Lkotlinx/coroutines/NodeList;)V", "isActive", "", "()Z", "getList", "()Lkotlinx/coroutines/NodeList;", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bx  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class InactiveNodeList implements Incomplete {
    @NotNull

    /* renamed from: a */
    private final NodeList f31980a;

    @Override // kotlinx.coroutines.Incomplete
    public boolean aa_() {
        return false;
    }

    public InactiveNodeList(@NotNull NodeList list) {
        Intrinsics.checkParameterIsNotNull(list, "list");
        this.f31980a = list;
    }

    @Override // kotlinx.coroutines.Incomplete
    @NotNull
    public NodeList ab_() {
        return this.f31980a;
    }

    @NotNull
    public String toString() {
        return Debug.m3837b() ? ab_().m3006a("New") : super.toString();
    }
}
