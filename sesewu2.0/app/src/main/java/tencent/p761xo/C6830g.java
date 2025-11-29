package tencent.p761xo;

import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWordsResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.xo.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C6830g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6830g f25557a = new C6830g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YaBoResponse yaBoResponse = (YaBoResponse) obj;
        int i = YaBoSearchFragment.f25563p0;
        C5964j.m2153e(yaBoResponse, "it");
        return ((YaBoHotWordsResponse) yaBoResponse.getResult()).getHot();
    }
}
