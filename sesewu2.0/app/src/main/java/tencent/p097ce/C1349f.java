package tencent.p097ce;

import com.qq.ssw.v2.nidongde.bale.api.model.BLResponse;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideo;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideoListResponse;
import java.util.ArrayList;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ce.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C1349f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1349f f6807a = new C1349f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        BLResponse bLResponse = (BLResponse) obj;
        int i = BLTuiJianVideosFragment.f6813p0;
        C5964j.m2153e(bLResponse, "it");
        List<BLVideo> data = ((BLVideoListResponse) bLResponse.getResult()).getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : data) {
            if (!((BLVideo) obj2).isAd()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
