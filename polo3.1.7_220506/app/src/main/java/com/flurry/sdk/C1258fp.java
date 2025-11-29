package com.flurry.sdk;

import com.flurry.sdk.AbstractC1254fm;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.flurry.sdk.fp */
/* loaded from: classes.dex */
public final class C1258fp extends AbstractC1264fr {

    /* renamed from: b */
    public AbstractC1277fx f2845b = new AbstractC1277fx() { // from class: com.flurry.sdk.fp.2
        @Override // com.flurry.sdk.AbstractC1277fx
        /* renamed from: a */
        public final void mo19401a(AbstractC1397jq jqVar) {
            C1258fp.this.mo19409c(jqVar);
        }

        @Override // com.flurry.sdk.AbstractC1277fx
        /* renamed from: b */
        public final void mo19399b(AbstractC1397jq jqVar) {
            C1258fp.this.m19407d(jqVar);
        }

        @Override // com.flurry.sdk.AbstractC1277fx
        /* renamed from: a */
        public final void mo19400a(Runnable runnable) {
            C1258fp.this.runAsync(runnable);
        }
    };

    /* renamed from: a */
    public List<AbstractC1278fy> f2844a = new ArrayList();

    public C1258fp(AbstractC1254fm fmVar) {
        super("PolicyModule", fmVar);
        this.f2844a.add(new C1280fz(this.f2845b));
    }

    @Override // com.flurry.sdk.AbstractC1264fr, com.flurry.sdk.AbstractC1254fm
    /* renamed from: b */
    public final AbstractC1254fm.EnumC1255a mo19411b(final AbstractC1397jq jqVar) {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.fp.3
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                C1258fp.m19422a(C1258fp.this, jqVar);
            }
        });
        return super.mo19411b(jqVar);
    }

    @Override // com.flurry.sdk.AbstractC1264fr
    /* renamed from: c */
    public final void mo19410c() {
        for (AbstractC1278fy fyVar : this.f2844a) {
            fyVar.mo19398a();
        }
    }

    @Override // com.flurry.sdk.AbstractC1264fr
    /* renamed from: a */
    public final void mo19415a(final AbstractC1397jq jqVar) {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.fp.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                C1258fp.m19422a(C1258fp.this, jqVar);
                C1258fp.this.m19407d(jqVar);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m19422a(C1258fp fpVar, AbstractC1397jq jqVar) {
        for (AbstractC1278fy fyVar : fpVar.f2844a) {
            fyVar.mo19393a(jqVar);
        }
    }
}
