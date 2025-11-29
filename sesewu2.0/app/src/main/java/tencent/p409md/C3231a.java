package tencent.p409md;

import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuHomeCategoryModel;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.md.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C3231a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3231a f13733a = new C3231a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AiQuResponse aiQuResponse = (AiQuResponse) obj;
        int i = AiQuCollectionFragment.f13741q0;
        C5964j.m2153e(aiQuResponse, "it");
        return (AiQuHomeCategoryModel) aiQuResponse.getData();
    }
}
