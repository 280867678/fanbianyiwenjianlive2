package tencent.p204fp;

import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.fp.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C2041f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2041f f9376a = new C2041f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YTResponse yTResponse = (YTResponse) obj;
        int i = C2049p.f9385n0;
        C5964j.m2153e(yTResponse, "it");
        return (List) yTResponse.getData();
    }
}
