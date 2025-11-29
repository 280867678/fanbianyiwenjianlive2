package tencent.p162ef;

import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGSearchResult;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGSearchResultType;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGVideo;
import java.util.ArrayList;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ef.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C1737b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1737b f8471a = new C1737b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        FGEncryptResponse fGEncryptResponse = (FGEncryptResponse) obj;
        int i = C1747n.f8481n0;
        C5964j.m2153e(fGEncryptResponse, "it");
        List<FGVideo> list = ((FGSearchResult) ((FGDecryptResponse) fGEncryptResponse.deserialization(new FGSearchResultType())).getData()).getList();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            boolean z = true;
            if (((FGVideo) obj2).getIsfree() != 1) {
                z = false;
            }
            if (z) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
