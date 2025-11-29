package kotlin;

import kotlin.internal.AbstractC19477f;
import kotlin.jvm.p509a.AbstractC19517a;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0087\b\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0087\b¨\u0006\u0007"}, m10020e = {"assert", "", "value", "", "lazyMessage", "Lkotlin/Function0;", "", "kotlin-stdlib"}, m10019f = "kotlin/PreconditionsKt", m10017h = 1)
/* renamed from: kotlin.ac */
/* loaded from: classes.dex */
class C19143ac {
    @AbstractC19477f
    /* renamed from: a */
    private static final void m14511a(boolean z) {
        if (C19198bn.f59811a && !z) {
            throw new AssertionError("Assertion failed");
        }
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m14510a(boolean z, AbstractC19517a<? extends Object> aVar) {
        if (C19198bn.f59811a && !z) {
            throw new AssertionError(aVar.invoke());
        }
    }
}
