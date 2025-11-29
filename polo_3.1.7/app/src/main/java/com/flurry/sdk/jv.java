package com.flurry.sdk;

import com.flurry.sdk.ex;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class jv extends f implements ju {

    /* renamed from: a  reason: collision with root package name */
    public jw f2298a = null;

    /* renamed from: b  reason: collision with root package name */
    public jr f2299b;

    public jv(jr jrVar) {
        super("VNodeFileProcessor", ex.a(ex.a.DATA_PROCESSOR));
        this.f2299b = jrVar;
    }

    public final void a(final List<File> list) {
        if (list != null && list.size() != 0) {
            runAsync(new eb() { // from class: com.flurry.sdk.jv.2
                @Override // com.flurry.sdk.eb
                public final void a() throws Exception {
                    cy.a(2, "VNodeFileProcessor", "Number of files already pending: in VNodeListener " + list.size());
                    ArrayList arrayList = new ArrayList();
                    for (File file : list) {
                        if (file.exists()) {
                            arrayList.add(file.getAbsolutePath());
                        }
                    }
                    if (jv.this.f2299b != null) {
                        jv.this.f2299b.a(arrayList);
                    }
                }
            });
        }
    }

    @Override // com.flurry.sdk.ju
    public final void a(String str) {
        String b2 = ff.b();
        File file = new File(b2 + File.separator + str);
        if (file.exists()) {
            a(Arrays.asList(file));
        }
    }
}
