package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.p113a.C1636c;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LockFreeLinkedList.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J-\u0010\u0006\u001a\u00020\u0007\"\u000e\b\u0000\u0010\b\u0018\u0001*\u00060\u0001j\u0002`\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0086\bJ\u0006\u0010\f\u001a\u00020\u0004J\r\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000eR\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u000f"}, m3940d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "()V", "isEmpty", "", "()Z", "forEach", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/internal/Node;", "block", "Lkotlin/Function1;", "remove", C1636c.f11138j, "validate$kotlinx_coroutines_core", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.j  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class LockFreeLinkedListHead extends LockFreeLinkedListNode {
    /* renamed from: c */
    public final boolean m2357c() {
        return m2323h() == this;
    }

    /* renamed from: a */
    public final /* synthetic */ <T extends LockFreeLinkedListNode> void m2358a(@NotNull Function1<? super T, Unit> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        Object h = m2323h();
        if (h != null) {
            for (LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h; !Intrinsics.areEqual(lVar, this); lVar = lVar.m2322i()) {
                Intrinsics.reifiedOperationMarker(3, ExifInterface.f6164ex);
                if (lVar instanceof LockFreeLinkedListNode) {
                    block.invoke(lVar);
                }
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public final boolean ar_() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: e */
    public final void m2356e() {
        LockFreeLinkedListHead jVar = this;
        Object h = m2323h();
        if (h != null) {
            LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h;
            LockFreeLinkedListHead jVar2 = jVar;
            while (!Intrinsics.areEqual(lVar, this)) {
                LockFreeLinkedListNode i = lVar.m2322i();
                lVar.m2333b(jVar2, i);
                jVar2 = lVar;
                lVar = i;
            }
            Object h2 = m2323h();
            if (h2 != null) {
                m2333b(jVar2, (LockFreeLinkedListNode) h2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }
}
