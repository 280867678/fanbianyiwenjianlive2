package tencent.p132dh;

import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoHotWord;
import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import java.util.ArrayList;
import java.util.List;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.dh.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C1586d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1586d f7918a = new C1586d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        LaiLiaoResponse laiLiaoResponse = (LaiLiaoResponse) obj;
        int i = C1597p.f7929n0;
        C5964j.m2153e(laiLiaoResponse, "it");
        List<LaiLiaoHotWord> info = laiLiaoResponse.getData().getInfo();
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(info, 10));
        for (LaiLiaoHotWord laiLiaoHotWord : info) {
            arrayList.add(laiLiaoHotWord.getTitle());
        }
        return arrayList;
    }
}
