package tencent.p162ef;

import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGSingleStyle;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGStyle;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord;
import java.util.ArrayList;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ef.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C1745j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1745j f8479a = new C1745j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        FGEncryptResponse fGEncryptResponse = (FGEncryptResponse) obj;
        int i = C1747n.f8481n0;
        C5964j.m2153e(fGEncryptResponse, "it");
        Iterable<FGStyle> iterable = (Iterable) ((FGDecryptResponse) fGEncryptResponse.deserialization(new FGSingleStyle())).getData();
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(iterable, 10));
        for (FGStyle fGStyle : iterable) {
            arrayList.add(new YaBoHotWord(fGStyle.getName()));
        }
        return arrayList;
    }
}
