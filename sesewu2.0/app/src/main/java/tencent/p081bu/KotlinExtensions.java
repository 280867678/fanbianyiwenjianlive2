package tencent.p081bu;

import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.Lambda;

/* renamed from: tencent.bu.m */
/* loaded from: classes.dex */
public final class KotlinExtensions extends Lambda implements AbstractC5675l<Throwable, Unit> {
    public final /* synthetic */ Call $this_await$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinExtensions(Call dVar) {
        super(1);
        this.$this_await$inlined = dVar;
    }

    @Override // tencent.p672us.AbstractC5675l
    /* renamed from: a */
    public Unit mo49a(Throwable th) {
        this.$this_await$inlined.cancel();
        return Unit.f15028a;
    }
}
