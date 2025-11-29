package tencent.p699vo;

import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoVideosResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.vo.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C5950k implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5950k f22733a = new C5950k();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YaBoResponse yaBoResponse = (YaBoResponse) obj;
        int i = YaBoVideosFragment.f22735s0;
        C5964j.m2153e(yaBoResponse, "it");
        return ((YaBoVideosResponse) yaBoResponse.getResult()).getData();
    }
}
