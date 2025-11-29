package tencent.p354kk;

import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.kk.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C2945f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2945f f12881a = new C2945f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<QiYouVideo> list = (List) obj;
        int i = QiYouVideoWithCategoryFragment.f12896p0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (QiYouVideo qiYouVideo : list) {
            Y.add(new CommonIndexSectionModel(false, qiYouVideo));
        }
        return Y;
    }
}
