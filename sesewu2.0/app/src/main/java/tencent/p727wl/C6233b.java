package tencent.p727wl;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTHotWordItem;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTHotWordResponse;
import java.util.ArrayList;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wl.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C6233b implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6233b f23801a = new C6233b();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = C6244n.f23812o0;
        C5964j.m2153e(kSResponse, "it");
        ArrayList arrayList = new ArrayList();
        for (SMTHotWordItem sMTHotWordItem : ((SMTHotWordResponse) kSResponse.getData()).getList()) {
            for (String str : sMTHotWordItem.getData()) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
