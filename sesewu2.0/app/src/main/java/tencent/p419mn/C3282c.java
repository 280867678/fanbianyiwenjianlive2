package tencent.p419mn;

import com.qq.ssw.v2.nidongde.xiangjiao.api.XJResponse;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryModel;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.mn.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C3282c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3282c f13918a = new C3282c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XJResponse response = (XJResponse) obj;
        int i = C3302y.f13925w0;
        C5964j.m2153e(response, "it");
        return (XJCategoryModel) response.getData();
    }
}
