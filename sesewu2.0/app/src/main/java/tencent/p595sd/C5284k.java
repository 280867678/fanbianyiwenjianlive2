package tencent.p595sd;

import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFNavInfo;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFNavInfoResponseType;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.sd.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C5284k implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5284k f20231a = new C5284k();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AVFEncryptResponse aVFEncryptResponse = (AVFEncryptResponse) obj;
        int i = C5294v.f20236r0;
        C5964j.m2153e(aVFEncryptResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) aVFEncryptResponse.deserialization(new AVFNavInfoResponseType())) {
            if (((AVFNavInfo) obj2).getType() == 2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
