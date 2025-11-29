package tencent.p476oi;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuHotWordsResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.oi.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C4159l implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4159l f16461a = new C4159l();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuResponse manManLuResponse = (ManManLuResponse) obj;
        int i = C4163q.f16465o0;
        C5964j.m2153e(manManLuResponse, "it");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(((ManManLuHotWordsResponse) manManLuResponse.getSuccess()).getHot());
        arrayList.addAll(((ManManLuHotWordsResponse) manManLuResponse.getSuccess()).getRecommend());
        return arrayList;
    }
}
