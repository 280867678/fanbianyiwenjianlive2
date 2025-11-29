package tencent.p823zo;

import com.qq.ssw.v2.nidongde.yaojing.api.response.YJDSPListResponse;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.zo.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C7280f implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C7280f f27586a = new C7280f();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YJResponse yJResponse = (YJResponse) obj;
        int i = C7284k.f27601r0;
        C5964j.m2153e(yJResponse, "it");
        return (YJDSPListResponse) yJResponse.getExt();
    }
}
