package tencent.p387lm;

import com.qq.ssw.v2.nidongde.tom.api.model.response.TomCategoryAndTag;
import com.qq.ssw.v2.nidongde.tom.api.model.response.TomResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tencent.p049at.C0969e;
import tencent.p418mm.TomCategoryWrapper;
import tencent.p702vr.BiFunction;
import tencent.p703vs.C5964j;

/* renamed from: tencent.lm.c */
/* loaded from: classes.dex */
public final class TomLaunchFragment implements BiFunction<TomResponse<List<? extends TomCategoryAndTag>>, TomResponse<List<? extends TomCategoryAndTag>>, List<? extends TomCategoryWrapper>> {
    @Override // tencent.p702vr.BiFunction
    /* renamed from: a */
    public List<? extends TomCategoryWrapper> mo2164a(TomResponse<List<? extends TomCategoryAndTag>> tomResponse, TomResponse<List<? extends TomCategoryAndTag>> tomResponse2) {
        TomResponse<List<? extends TomCategoryAndTag>> tomResponse3 = tomResponse;
        TomResponse<List<? extends TomCategoryAndTag>> tomResponse4 = tomResponse2;
        C5964j.m2153e(tomResponse3, "categories");
        C5964j.m2153e(tomResponse4, "tags");
        ArrayList arrayList = new ArrayList();
        for (TomCategoryAndTag tomCategoryAndTag : tomResponse3.getData()) {
            arrayList.add(new TomCategoryWrapper(tomCategoryAndTag.getId(), tomCategoryAndTag.getTitle(), true));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = tomResponse4.getData().iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            TomCategoryAndTag tomCategoryAndTag2 = (TomCategoryAndTag) next;
            if (!C0969e.m9850b(tomCategoryAndTag2.getTitle(), "美乳", false, 2) && !C0969e.m9850b(tomCategoryAndTag2.getTitle(), "美臀", false, 2) && !C0969e.m9850b(tomCategoryAndTag2.getTitle(), "美臀", false, 2) && !C0969e.m9850b(tomCategoryAndTag2.getTitle(), "呻吟", false, 2) && !C0969e.m9850b(tomCategoryAndTag2.getTitle(), "女优", false, 2) && !C0969e.m9850b(tomCategoryAndTag2.getTitle(), "荡妇", false, 2) && !C5964j.m2157a(tomCategoryAndTag2.getTitle(), "自拍")) {
                z = true;
            }
            if (z) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            TomCategoryAndTag tomCategoryAndTag3 = (TomCategoryAndTag) it2.next();
            arrayList.add(new TomCategoryWrapper(tomCategoryAndTag3.getId(), tomCategoryAndTag3.getTitle(), false));
        }
        return arrayList;
    }
}
