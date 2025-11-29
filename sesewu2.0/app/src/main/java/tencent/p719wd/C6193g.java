package tencent.p719wd;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFCommonVideosResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFCommonVideosResponseType;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wd.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C6193g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6193g f23708a = new C6193g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AVFEncryptResponse aVFEncryptResponse = (AVFEncryptResponse) obj;
        int i = AVFVideosFragment.f23719r0;
        C5964j.m2153e(aVFEncryptResponse, "it");
        AVFCommonVideosResponse aVFCommonVideosResponse = (AVFCommonVideosResponse) aVFEncryptResponse.deserialization(new AVFCommonVideosResponseType());
        String domain = aVFCommonVideosResponse.getDomain();
        ArrayList arrayList = new ArrayList();
        for (AVFVideo aVFVideo : aVFCommonVideosResponse.getData()) {
            aVFVideo.setBaseImgUrl(domain);
            arrayList.add(aVFVideo);
        }
        return arrayList;
    }
}
