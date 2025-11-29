package com;

import arm.k7;
import arm.qa;
import arm.wa;
import arm.xa;
import java.io.InputStream;

/* compiled from: ۢۢۖۢۖۢۖۢۢۖۖۖۢۖۖۢۖۖۖۢۖۖۖۖۖۢۖۢۖۖ */
/* renamed from: com.gw */
/* loaded from: classes6.dex */
public class C7494gw implements xa<qa, InputStream> {

    /* renamed from: b */
    public static final k7<Integer> f24993b = C7568hT.m44557a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: a */
    public final wa<qa, qa> f24994a;

    public C7494gw(wa<qa, qa> waVar) {
        this.f24994a = waVar;
    }

    /* renamed from: a */
    public C11437rQ m45063a(Object obj, int i, int i2, C7637iC iCVar) {
        C8504mr mrVar = (C8504mr) obj;
        wa<qa, qa> waVar = this.f24994a;
        if (waVar != null) {
            C11460rn a = C11460rn.m33481a(mrVar, 0, 0);
            Object a2 = waVar.f39213a.m55366a(a);
            a.m33482a();
            C8504mr mrVar2 = (C8504mr) a2;
            if (mrVar2 == null) {
                wa<qa, qa> waVar2 = this.f24994a;
                if (waVar2 != null) {
                    waVar2.f39213a.m55363b(C11460rn.m33481a(mrVar, 0, 0), mrVar);
                } else {
                    throw null;
                }
            } else {
                mrVar = mrVar2;
            }
        }
        return new C11437rQ(mrVar, new C15953tw(mrVar, ((Integer) iCVar.m44261a(f24993b)).intValue()));
    }

    /* renamed from: a */
    public boolean m45064a(Object obj) {
        C8504mr mrVar = (C8504mr) obj;
        return true;
    }
}
