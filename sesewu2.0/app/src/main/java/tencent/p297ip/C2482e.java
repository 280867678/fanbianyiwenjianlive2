package tencent.p297ip;

import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTag;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTuiJian;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTuiJianTagsBlock;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ip.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C2482e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2482e f10957a = new C2482e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YouShouResponse youShouResponse = (YouShouResponse) obj;
        int i = YouShouCategoryFragment.f10961o0;
        C5964j.m2153e(youShouResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (YouShouTuiJianTagsBlock youShouTuiJianTagsBlock : ((YouShouTuiJian) youShouResponse.getData()).getTags()) {
            for (YouShouTag youShouTag : youShouTuiJianTagsBlock.getTagsValue()) {
                arrayList.add(youShouTag);
            }
        }
        return arrayList;
    }
}
