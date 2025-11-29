package tencent.p719wd;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangModel;
import java.util.ArrayList;
import java.util.List;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p455ns.Tuples;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wd.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C6197k implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6197k f23712a = new C6197k();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        Tuples fVar = (Tuples) obj;
        int i = AVFYuanChuangFragment.f23727n0;
        C5964j.m2153e(fVar, "it");
        String str = (String) fVar.m6699d();
        ArrayList arrayList = new ArrayList();
        for (AVFYuanChuangModel aVFYuanChuangModel : (List) fVar.m6700c()) {
            aVFYuanChuangModel.setImgBaseUrl(str);
            List<AVFVideo> videoList = aVFYuanChuangModel.getVideoList();
            if (!videoList.isEmpty()) {
                arrayList.add(new CommonIndexSectionModel(true, aVFYuanChuangModel));
                for (AVFVideo aVFVideo : videoList) {
                    aVFVideo.setBaseImgUrl(str);
                    arrayList.add(new CommonIndexSectionModel(false, aVFVideo));
                }
            }
        }
        return arrayList;
    }
}
