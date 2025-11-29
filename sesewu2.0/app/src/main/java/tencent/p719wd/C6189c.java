package tencent.p719wd;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangVideosResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangVideosResponseType;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wd.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C6189c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6189c f23703a = new C6189c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AVFEncryptResponse aVFEncryptResponse = (AVFEncryptResponse) obj;
        int i = AVFVideosFragment.f23719r0;
        C5964j.m2153e(aVFEncryptResponse, "it");
        return ((AVFYuanChuangVideosResponse) aVFEncryptResponse.deserialization(new AVFYuanChuangVideosResponseType())).getList();
    }
}
