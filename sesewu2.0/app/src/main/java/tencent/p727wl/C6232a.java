package tencent.p727wl;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideosResponse;
import java.util.ArrayList;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wl.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C6232a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6232a f23800a = new C6232a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KSResponse kSResponse = (KSResponse) obj;
        int i = C6244n.f23812o0;
        C5964j.m2153e(kSResponse, "it");
        List<SMTVideo> list = ((SMTVideosResponse) kSResponse.getData()).getList();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((SMTVideo) obj2).getCanPlay()) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
