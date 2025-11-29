package tencent.p305j2;

import tencent.p212g2.Key;
import tencent.p243h2.DataFetcher;
import tencent.p305j2.DataFetcherGenerator;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.j2.a0 */
/* loaded from: classes.dex */
public class SourceGenerator implements DataFetcher.AbstractC2222a<Object> {

    /* renamed from: a */
    public final /* synthetic */ ModelLoader.C3364a f11160a;
    public final /* synthetic */ C2537b0 this$0;

    public SourceGenerator(C2537b0 b0Var, ModelLoader.C3364a aVar) {
        this.this$0 = b0Var;
        this.f11160a = aVar;
    }

    @Override // tencent.p243h2.DataFetcher.AbstractC2222a
    /* renamed from: c */
    public void mo6887c(Exception exc) {
        C2537b0 b0Var = this.this$0;
        ModelLoader.C3364a<?> aVar = this.f11160a;
        ModelLoader.C3364a<?> aVar2 = b0Var.f11166f;
        if (aVar2 != null && aVar2 == aVar) {
            C2537b0 b0Var2 = this.this$0;
            ModelLoader.C3364a aVar3 = this.f11160a;
            DataFetcherGenerator.AbstractC2538a aVar4 = b0Var2.f11162b;
            Key mVar = b0Var2.f11167g;
            DataFetcher<Data> dVar = aVar3.f14224c;
            aVar4.mo7941b(mVar, exc, dVar, dVar.getDataSource());
        }
    }

    @Override // tencent.p243h2.DataFetcher.AbstractC2222a
    /* renamed from: d */
    public void mo6886d(Object obj) {
        C2537b0 b0Var = this.this$0;
        ModelLoader.C3364a<?> aVar = this.f11160a;
        ModelLoader.C3364a<?> aVar2 = b0Var.f11166f;
        if (aVar2 != null && aVar2 == aVar) {
            C2537b0 b0Var2 = this.this$0;
            ModelLoader.C3364a aVar3 = this.f11160a;
            DiskCacheStrategy kVar = b0Var2.f11161a.f11197p;
            if (obj == null || !kVar.mo7923c(aVar3.f14224c.getDataSource())) {
                DataFetcherGenerator.AbstractC2538a aVar4 = b0Var2.f11162b;
                Key mVar = aVar3.f14222a;
                DataFetcher<Data> dVar = aVar3.f14224c;
                aVar4.mo7940f(mVar, obj, dVar, dVar.getDataSource(), b0Var2.f11167g);
                return;
            }
            b0Var2.f11165e = obj;
            b0Var2.f11162b.mo7942a();
        }
    }
}
