package com.airbnb.lottie.p048a.p049a;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.AbstractC2594a;
import com.airbnb.lottie.p048a.p050b.AbstractC2452a;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.a.s */
/* loaded from: classes2.dex */
public class C2450s implements AbstractC2431b, AbstractC2452a.AbstractC2453a {

    /* renamed from: a */
    private final String f4715a;

    /* renamed from: b */
    private final List<AbstractC2452a.AbstractC2453a> f4716b = new ArrayList();

    /* renamed from: c */
    private final ShapeTrimPath.Type f4717c;

    /* renamed from: d */
    private final AbstractC2452a<?, Float> f4718d;

    /* renamed from: e */
    private final AbstractC2452a<?, Float> f4719e;

    /* renamed from: f */
    private final AbstractC2452a<?, Float> f4720f;

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
    }

    public C2450s(AbstractC2594a aVar, ShapeTrimPath shapeTrimPath) {
        this.f4715a = shapeTrimPath.m67331a();
        this.f4717c = shapeTrimPath.m67330b();
        this.f4718d = shapeTrimPath.m67328d().mo67358a();
        this.f4719e = shapeTrimPath.m67329c().mo67358a();
        this.f4720f = shapeTrimPath.m67327e().mo67358a();
        aVar.m67233a(this.f4718d);
        aVar.m67233a(this.f4719e);
        aVar.m67233a(this.f4720f);
        this.f4718d.m67697a(this);
        this.f4719e.m67697a(this);
        this.f4720f.m67697a(this);
    }

    @Override // com.airbnb.lottie.p048a.p050b.AbstractC2452a.AbstractC2453a
    /* renamed from: a */
    public void mo67215a() {
        for (int i = 0; i < this.f4716b.size(); i++) {
            this.f4716b.get(i).mo67215a();
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4715a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m67703a(AbstractC2452a.AbstractC2453a aVar) {
        this.f4716b.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ShapeTrimPath.Type m67702c() {
        return this.f4717c;
    }

    /* renamed from: d */
    public AbstractC2452a<?, Float> m67701d() {
        return this.f4718d;
    }

    /* renamed from: e */
    public AbstractC2452a<?, Float> m67700e() {
        return this.f4719e;
    }

    /* renamed from: f */
    public AbstractC2452a<?, Float> m67699f() {
        return this.f4720f;
    }
}
