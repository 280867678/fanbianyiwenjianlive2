package tencent.p204fp;

import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.fp.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C2039d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2039d f9374a = new C2039d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YTResponse yTResponse = (YTResponse) obj;
        int i = C2049p.f9385n0;
        C5964j.m2153e(yTResponse, "it");
        return (List) yTResponse.getData();
    }
}
