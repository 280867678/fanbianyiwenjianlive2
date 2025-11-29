package tencent.p728wm;

import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoHomeIndexResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wm.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C6248d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6248d f23823a = new C6248d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        WoWoHomeIndexResponse woWoHomeIndexResponse = (WoWoHomeIndexResponse) obj;
        int i = WoWoIndexFragment.f23828l0;
        C5964j.m2153e(woWoHomeIndexResponse, "it");
        return woWoHomeIndexResponse.getData();
    }
}
