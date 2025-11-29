package tencent.p131dg;

import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCollectionContentResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.dg.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1580c implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1580c f7907a = new C1580c();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        KHResponse kHResponse = (KHResponse) obj;
        int i = KHReDianListFragment.f7910o0;
        C5964j.m2153e(kHResponse, "it");
        return ((KHCollectionContentResponse) kHResponse.getData()).getRecords();
    }
}
