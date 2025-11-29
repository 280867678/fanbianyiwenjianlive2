package tencent.p699vo;

import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoCategory;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoSecondCategoryAndVideos;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoTag;
import java.util.ArrayList;
import java.util.List;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.Tuples;
import tencent.p702vr.BiFunction;
import tencent.p703vs.C5964j;

/* compiled from: YaBoVideosFragment.kt */
/* renamed from: tencent.vo.n */
/* loaded from: classes.dex */
public final class C5952n implements BiFunction<YaBoResponse<List<? extends YaBoTag>>, YaBoResponse<List<? extends YaBoSecondCategoryAndVideos>>, Tuples<? extends List<? extends YaBoCategory>, ? extends List<? extends YaBoCategory>>> {
    @Override // tencent.p702vr.BiFunction
    /* renamed from: a */
    public Tuples<? extends List<? extends YaBoCategory>, ? extends List<? extends YaBoCategory>> mo2164a(YaBoResponse<List<? extends YaBoTag>> yaBoResponse, YaBoResponse<List<? extends YaBoSecondCategoryAndVideos>> yaBoResponse2) {
        YaBoResponse<List<? extends YaBoTag>> yaBoResponse3 = yaBoResponse;
        YaBoResponse<List<? extends YaBoSecondCategoryAndVideos>> yaBoResponse4 = yaBoResponse2;
        C5964j.m2153e(yaBoResponse3, "firstCategoryResponse");
        C5964j.m2153e(yaBoResponse4, "secondCategoryResponse");
        List<? extends YaBoTag> result = yaBoResponse3.getResult();
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(result, 10));
        for (YaBoTag yaBoTag : result) {
            arrayList.add(new YaBoCategory(yaBoTag.getTitle(), String.valueOf(yaBoTag.getId())));
        }
        List<? extends YaBoSecondCategoryAndVideos> result2 = yaBoResponse4.getResult();
        ArrayList arrayList2 = new ArrayList(RxJavaPlugins.m7689b(result2, 10));
        for (YaBoSecondCategoryAndVideos yaBoSecondCategoryAndVideos : result2) {
            arrayList2.add(new YaBoCategory(yaBoSecondCategoryAndVideos.getName(), String.valueOf(yaBoSecondCategoryAndVideos.getId())));
        }
        return new Tuples<>(arrayList, arrayList2);
    }
}
