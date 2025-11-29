package tencent.p662ui;

import com.qq.ssw.v2.nidongde.maomi.model.MMResponse;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPResponse;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ui.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C5607d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5607d f21472a = new C5607d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        MMResponse mMResponse = (MMResponse) obj;
        int i = MaoMiDSPVideoListFragment.f21478r0;
        C5964j.m2153e(mMResponse, "it");
        return ((MaoMiDSPResponse) mMResponse.getData()).getData();
    }
}
