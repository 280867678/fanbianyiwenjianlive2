package tencent.p504pf;

import com.qq.ssw.v2.nidongde.hongxing.api.model.HXResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.pf.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C4326g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4326g f17216a = new C4326g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        HXResponse hXResponse = (HXResponse) obj;
        int i = C4340w.f17220A0;
        C5964j.m2153e(hXResponse, "it");
        return (List) hXResponse.getData();
    }
}
