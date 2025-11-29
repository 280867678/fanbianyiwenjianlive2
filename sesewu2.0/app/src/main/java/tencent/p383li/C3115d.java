package tencent.p383li;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuNovelCategoryResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.li.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C3115d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3115d f13420a = new C3115d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuResponse manManLuResponse = (ManManLuResponse) obj;
        int i = C3124n.f13428m0;
        C5964j.m2153e(manManLuResponse, "it");
        return ((ManManLuNovelCategoryResponse) manManLuResponse.getSuccess()).getData();
    }
}
