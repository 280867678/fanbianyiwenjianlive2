package kotlin.coroutines;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineContextImpl.kt */
/* loaded from: classes.dex */
public final class CombinedContext$writeReplace$1 extends Lambda implements Function2<Unit, CoroutineContext.Element, Unit> {

    /* renamed from: b */
    public final /* synthetic */ CoroutineContext[] f40422b;

    /* renamed from: c */
    public final /* synthetic */ Ref.IntRef f40423c;

    /* renamed from: a */
    public final void m4026a(@NotNull Unit unit, @NotNull CoroutineContext.Element element) {
        Intrinsics.m3923c(unit, "<anonymous parameter 0>");
        Intrinsics.m3923c(element, "element");
        CoroutineContext[] coroutineContextArr = this.f40422b;
        Ref.IntRef intRef = this.f40423c;
        int i = intRef.f40579a;
        intRef.f40579a = i + 1;
        coroutineContextArr[i] = element;
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Unit mo3665b(Unit unit, CoroutineContext.Element element) {
        m4026a(unit, element);
        return Unit.f40224a;
    }
}
