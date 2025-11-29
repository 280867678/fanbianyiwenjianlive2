package tencent.p638tp;

import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCommonResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.tp.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C5535h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5535h f20869a = new C5535h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ZYDResponse zYDResponse = (ZYDResponse) obj;
        int i = ZYDVideosFragment.f20871o0;
        C5964j.m2153e(zYDResponse, "it");
        return ((ZYDCommonResponse) zYDResponse.getData()).getVideoList();
    }
}
