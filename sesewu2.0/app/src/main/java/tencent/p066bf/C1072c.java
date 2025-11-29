package tencent.p066bf;

import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGCollection;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGPDD;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGPDDType;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGVideo;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.bf.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1072c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1072c f6038a = new C1072c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        FGEncryptResponse fGEncryptResponse = (FGEncryptResponse) obj;
        int i = FGVideosListFragment.f6053p0;
        C5964j.m2153e(fGEncryptResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (FGCollection fGCollection : ((FGPDD) ((FGDecryptResponse) fGEncryptResponse.deserialization(new FGPDDType())).getData()).getList()) {
            for (FGVideo fGVideo : fGCollection.getList()) {
                arrayList.add(fGVideo);
            }
        }
        return arrayList;
    }
}
