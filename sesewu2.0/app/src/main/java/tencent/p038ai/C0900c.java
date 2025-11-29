package tencent.p038ai;

import com.qq.ssw.v2.nidongde.madou.api.model.response.MDNavInfoResponse;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ai.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C0900c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C0900c f5518a = new C0900c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MDResponse mDResponse = (MDResponse) obj;
        int i = MDLaunchFragment.f5526i0;
        C5964j.m2153e(mDResponse, "it");
        return ((MDNavInfoResponse) mDResponse.getData()).getNav();
    }
}
