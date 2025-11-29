package tencent.p081bu;

import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.Lambda;

/* compiled from: KotlinExtensions.kt */
/* renamed from: tencent.bu.o */
/* loaded from: classes.dex */
public final class C1191o extends Lambda implements AbstractC5675l<Throwable, Unit> {
    public final /* synthetic */ Call $this_awaitResponse$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1191o(Call dVar) {
        super(1);
        this.$this_awaitResponse$inlined = dVar;
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(Throwable th) {
        this.$this_awaitResponse$inlined.cancel();
        return Unit.f15028a;
    }
}
