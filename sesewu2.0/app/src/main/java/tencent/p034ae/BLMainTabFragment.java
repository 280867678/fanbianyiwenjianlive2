package tencent.p034ae;

import com.qq.ssw.v2.nidongde.bale.api.model.BLCategory;
import com.qq.ssw.v2.nidongde.bale.api.model.BLResponse;
import java.util.ArrayList;
import java.util.List;
import tencent.p455ns.Tuples;
import tencent.p702vr.BiFunction;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ae.l */
/* loaded from: classes.dex */
public final class BLMainTabFragment implements BiFunction<BLResponse<List<? extends BLCategory>>, BLResponse<List<? extends BLCategory>>, Tuples<? extends List<? extends BLCategory>, ? extends List<? extends BLCategory>>> {
    @Override // tencent.p702vr.BiFunction
    /* renamed from: a */
    public Tuples<? extends List<? extends BLCategory>, ? extends List<? extends BLCategory>> mo2164a(BLResponse<List<? extends BLCategory>> bLResponse, BLResponse<List<? extends BLCategory>> bLResponse2) {
        BLResponse<List<? extends BLCategory>> bLResponse3 = bLResponse;
        BLResponse<List<? extends BLCategory>> bLResponse4 = bLResponse2;
        C5964j.m2153e(bLResponse3, "firstCategories");
        C5964j.m2153e(bLResponse4, "secondCategories");
        ArrayList arrayList = new ArrayList();
        for (Object obj : bLResponse3.getResult()) {
            BLCategory bLCategory = (BLCategory) obj;
            if (!C5964j.m2157a(bLCategory.getTitle(), "体液") && !C5964j.m2157a(bLCategory.getTitle(), "剧情") && !C5964j.m2157a(bLCategory.getTitle(), "痉挛")) {
                arrayList.add(obj);
            }
        }
        return new Tuples<>(arrayList, bLResponse4.getResult());
    }
}
