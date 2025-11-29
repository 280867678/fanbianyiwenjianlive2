package tencent.p731wp;

import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.api.model.MakeOrderResponse;
import com.qq.ssw.v2.recharge.RechargeActivity;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.wp.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C6286h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C6286h f23900a = new C6286h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        AppApiResponse appApiResponse = (AppApiResponse) obj;
        int i = RechargeActivity.f3101C;
        C5964j.m2153e(appApiResponse, "it");
        if (appApiResponse.getCode() == 200) {
            return (MakeOrderResponse) appApiResponse.getData();
        }
        throw new IllegalArgumentException(appApiResponse.getMsg());
    }
}
