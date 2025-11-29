package com.qq.ssw.v2.nidongde.xiangjiao.collection;

import android.os.Bundle;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p450nn.XJPinDaoContentFragment;
import tencent.p703vs.C5964j;

/* compiled from: XJPinDaoContentActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.collection.XJPinDaoContentActivity */
/* loaded from: classes.dex */
public final class XJPinDaoContentActivity extends SingleFragmentActivity<XJPinDaoContentFragment> {

    /* renamed from: o */
    public String f3028o = "";

    public XJPinDaoContentActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("XJ_PIN_DAO_ID_KEY");
        C5964j.m2155c(stringExtra);
        this.f3028o = stringExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public XJPinDaoContentFragment mo8580z() {
        String str = this.f3028o;
        C5964j.m2153e(str, "pdId");
        XJPinDaoContentFragment mVar = new XJPinDaoContentFragment();
        Bundle bundle = new Bundle();
        bundle.putString("XJ_PIN_DAO_ID_KEY", str);
        mVar.m936R0(bundle);
        return mVar;
    }
}
