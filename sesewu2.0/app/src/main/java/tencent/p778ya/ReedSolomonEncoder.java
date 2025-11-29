package tencent.p778ya;

import java.util.ArrayList;
import java.util.List;

/* renamed from: tencent.ya.c */
/* loaded from: classes.dex */
public final class ReedSolomonEncoder {

    /* renamed from: a */
    public final GenericGF f26444a;

    /* renamed from: b */
    public final List<GenericGFPoly> f26445b;

    public ReedSolomonEncoder(GenericGF aVar) {
        this.f26444a = aVar;
        ArrayList arrayList = new ArrayList();
        this.f26445b = arrayList;
        arrayList.add(new GenericGFPoly(aVar, new int[]{1}));
    }
}
