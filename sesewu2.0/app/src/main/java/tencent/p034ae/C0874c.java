package tencent.p034ae;

import com.qq.ssw.v2.nidongde.bale.api.model.BLFirstCategoryContent;
import com.qq.ssw.v2.nidongde.bale.api.model.BLResponse;
import java.util.ArrayList;
import java.util.Iterator;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ae.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C0874c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C0874c f5470a = new C0874c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        BLResponse bLResponse = (BLResponse) obj;
        int i = BLMainTabContentFragment.f5479q0;
        C5964j.m2153e(bLResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) bLResponse.getResult()) {
            if (!((BLFirstCategoryContent) obj2).isAd()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!((BLFirstCategoryContent) next).getList().isEmpty()) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }
}
