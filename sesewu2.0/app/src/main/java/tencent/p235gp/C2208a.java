package tencent.p235gp;

import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.gp.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C2208a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2208a f9985a = new C2208a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YTResponse yTResponse = (YTResponse) obj;
        int i = YTVideosFragment.f9992o0;
        C5964j.m2153e(yTResponse, "it");
        return (List) yTResponse.getData();
    }
}
