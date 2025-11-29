package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LockFreeLinkedList.kt */
/* loaded from: classes2.dex */
public class i extends k {
    public final /* synthetic */ <T extends k> void c(@NotNull Function1<? super T, Unit> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        Object h = h();
        if (h != null) {
            for (k kVar = (k) h; !Intrinsics.areEqual(kVar, this); kVar = kVar.i()) {
                Intrinsics.reifiedOperationMarker(3, ExifInterface.d5);
                if (kVar instanceof k) {
                    block.invoke(kVar);
                }
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    @Override // kotlinx.coroutines.internal.k
    public final boolean o() {
        throw new UnsupportedOperationException();
    }

    public final boolean r() {
        return h() == this;
    }

    public final void s() {
        Object h = h();
        if (h != null) {
            k kVar = (k) h;
            k kVar2 = this;
            while (!Intrinsics.areEqual(kVar, this)) {
                k i = kVar.i();
                kVar.b(kVar2, i);
                kVar2 = kVar;
                kVar = i;
            }
            Object h2 = h();
            if (h2 != null) {
                b(kVar2, (k) h2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }
}
