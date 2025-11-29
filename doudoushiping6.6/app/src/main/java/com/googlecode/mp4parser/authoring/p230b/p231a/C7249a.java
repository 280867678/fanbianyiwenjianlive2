package com.googlecode.mp4parser.authoring.p230b.p231a;

import com.google.android.exoplayer2.C6011c;
import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7315b;
import com.googlecode.mp4parser.C7482g;
import com.googlecode.mp4parser.authoring.C7247b;
import com.googlecode.mp4parser.authoring.C7255d;
import com.googlecode.mp4parser.authoring.C7256e;
import com.googlecode.mp4parser.p254f.C7478m;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.p119a.C3839ax;
import com.p117c.p118a.p119a.C3853bf;
import java.io.File;
import java.io.IOException;

/* renamed from: com.googlecode.mp4parser.authoring.b.a.a */
/* loaded from: classes4.dex */
public class C7249a {
    /* renamed from: a */
    public static C7255d m45892a(String str) throws IOException {
        return m45893a(new C7482g(new File(str)));
    }

    /* renamed from: a */
    public static C7255d m45893a(AbstractC7461e eVar) throws IOException {
        C3927f fVar = new C3927f(eVar);
        C7255d dVar = new C7255d();
        for (C3853bf bfVar : fVar.m57284b().mo45090a(C3853bf.class)) {
            C3839ax axVar = (C3839ax) C7478m.m45101a((C7315b) bfVar, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schm[0]");
            if (axVar == null || (!axVar.m57699c().equals(C6011c.f17752bd) && !axVar.m57699c().equals(C6011c.f17753be))) {
                dVar.m45879a(new C7256e(eVar.toString() + "[" + bfVar.m57654a().m57635j() + "]", bfVar, new C3927f[0]));
            } else {
                dVar.m45879a(new C7247b(eVar.toString() + "[" + bfVar.m57654a().m57635j() + "]", bfVar, new C3927f[0]));
            }
        }
        dVar.m45878a(fVar.m57284b().m57793d().m57772n());
        return dVar;
    }
}
