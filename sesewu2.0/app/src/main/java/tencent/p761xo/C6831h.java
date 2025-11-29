package tencent.p761xo;

import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoSearchResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.xo.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C6831h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6831h f25558a = new C6831h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YaBoResponse yaBoResponse = (YaBoResponse) obj;
        int i = YaBoSearchFragment.f25563p0;
        C5964j.m2153e(yaBoResponse, "it");
        return ((YaBoSearchResponse) yaBoResponse.getResult()).getData();
    }
}
