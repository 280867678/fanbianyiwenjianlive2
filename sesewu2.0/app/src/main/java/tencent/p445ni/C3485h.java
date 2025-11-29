package tencent.p445ni;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuChapterContentResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ni.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C3485h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3485h f14880a = new C3485h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        ManManLuResponse manManLuResponse = (ManManLuResponse) obj;
        C5964j.m2153e(manManLuResponse, "it");
        return ((ManManLuChapterContentResponse) manManLuResponse.getSuccess()).getData();
    }
}
