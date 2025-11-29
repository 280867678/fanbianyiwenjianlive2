package tencent.p201fm;

import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiVideoDetailRecommendResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.fm.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C2024e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2024e f9348a = new C2024e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        TianMeiFakeResponse tianMeiFakeResponse = (TianMeiFakeResponse) obj;
        int i = C2029k.f9353n0;
        C5964j.m2153e(tianMeiFakeResponse, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (TianMeiFakeVideo tianMeiFakeVideo : ((TianMeiVideoDetailRecommendResponse) tianMeiFakeResponse.getData()).getVideos()) {
            linkedHashMap.put(tianMeiFakeVideo.getTitle(), tianMeiFakeVideo);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(entry.getValue());
        }
        return arrayList;
    }
}
