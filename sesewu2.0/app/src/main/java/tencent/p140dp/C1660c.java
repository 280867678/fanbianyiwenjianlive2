package tencent.p140dp;

import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.dp.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1660c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1660c f8044a = new C1660c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YTResponse yTResponse = (YTResponse) obj;
        int i = YTLaunchFragment.f8048g0;
        C5964j.m2153e(yTResponse, "it");
        return (List) yTResponse.getData();
    }
}
