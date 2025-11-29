package tencent.p325jm;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.TJJStyle;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.TJJStyleResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.TJJStyleResponseType;
import java.util.ArrayList;
import java.util.List;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.jm.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C2752e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2752e f11974a = new C2752e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AVFEncryptResponse aVFEncryptResponse = (AVFEncryptResponse) obj;
        int i = TJJStyleFragment.f11975n0;
        C5964j.m2153e(aVFEncryptResponse, "it");
        List<TJJStyle> data = ((TJJStyleResponse) aVFEncryptResponse.deserialization(new TJJStyleResponseType())).getData();
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(data, 10));
        for (TJJStyle tJJStyle : data) {
            arrayList.add(tJJStyle.getTagsTitle());
        }
        return arrayList;
    }
}
