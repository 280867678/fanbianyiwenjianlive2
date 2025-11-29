package tencent.p045ap;

import com.qq.ssw.v2.nidongde.yaojing.api.response.YJResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ap.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C0958e implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C0958e f5622a = new C0958e();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        YJResponse yJResponse = (YJResponse) obj;
        int i = C0961i.f5625n0;
        C5964j.m2153e(yJResponse, "it");
        return (List) yJResponse.getExt();
    }
}
