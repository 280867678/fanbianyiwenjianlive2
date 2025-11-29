package com.flurry.sdk;

import com.flurry.sdk.C1222ex;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.flurry.sdk.jv */
/* loaded from: classes.dex */
public final class C1402jv extends C1232f implements AbstractC1401ju {

    /* renamed from: a */
    public FileObserverC1405jw f3158a = null;

    /* renamed from: b */
    public AbstractC1398jr f3159b;

    public C1402jv(AbstractC1398jr jrVar) {
        super("VNodeFileProcessor", C1222ex.m19477a(C1222ex.EnumC1224a.DATA_PROCESSOR));
        this.f3159b = jrVar;
    }

    /* renamed from: a */
    public final void m19308a(final List<File> list) {
        if (list != null && list.size() != 0) {
            runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.jv.2
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() throws Exception {
                    C1150cy.m19609a(2, "VNodeFileProcessor", "Number of files already pending: in VNodeListener " + list.size());
                    ArrayList arrayList = new ArrayList();
                    for (File file : list) {
                        if (file.exists()) {
                            arrayList.add(file.getAbsolutePath());
                        }
                    }
                    if (C1402jv.this.f3159b != null) {
                        C1402jv.this.f3159b.mo19317a(arrayList);
                    }
                }
            });
        }
    }

    @Override // com.flurry.sdk.AbstractC1401ju
    /* renamed from: a */
    public final void mo19309a(String str) {
        String b = C1242ff.m19446b();
        File file = new File(b + File.separator + str);
        if (file.exists()) {
            m19308a(Arrays.asList(file));
        }
    }
}
