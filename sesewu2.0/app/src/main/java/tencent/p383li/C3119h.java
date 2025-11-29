package tencent.p383li;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuNovelListResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.li.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C3119h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3119h f13424a = new C3119h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuResponse manManLuResponse = (ManManLuResponse) obj;
        int i = ManManLuNovelListFragment.f13434o0;
        C5964j.m2153e(manManLuResponse, "it");
        return ((ManManLuNovelListResponse) manManLuResponse.getSuccess()).getData();
    }
}
