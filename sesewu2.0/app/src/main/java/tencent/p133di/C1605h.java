package tencent.p133di;

import com.qq.ssw.v2.nidongde.madou.api.model.response.MDResponse;
import java.util.List;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.di.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C1605h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1605h f7943a = new C1605h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MDResponse mDResponse = (MDResponse) obj;
        int i = C1607k.f7945o0;
        C5964j.m2153e(mDResponse, "it");
        return (List) mDResponse.getData();
    }
}
