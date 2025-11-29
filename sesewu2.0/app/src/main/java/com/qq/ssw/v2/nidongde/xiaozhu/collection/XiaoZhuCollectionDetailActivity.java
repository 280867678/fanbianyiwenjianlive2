package com.qq.ssw.v2.nidongde.xiaozhu.collection;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p265ho.XiaoZhuCollectionContentFragment;
import tencent.p703vs.C5964j;

/* compiled from: XiaoZhuCollectionDetailActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaozhu.collection.XiaoZhuCollectionDetailActivity */
/* loaded from: classes.dex */
public final class XiaoZhuCollectionDetailActivity extends SingleFragmentActivity<XiaoZhuCollectionContentFragment> {

    /* renamed from: o */
    public String f3056o;

    /* renamed from: p */
    public String f3057p;

    public XiaoZhuCollectionDetailActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f3056o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_toolbar_title");
        C5964j.m2155c(stringExtra2);
        this.f3057p = stringExtra2;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.xz_toolbar));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public XiaoZhuCollectionContentFragment mo8580z() {
        String str = this.f3056o;
        if (str != null) {
            String str2 = this.f3057p;
            if (str2 != null) {
                C5964j.m2153e(str, "collectionId");
                C5964j.m2153e(str2, "title");
                XiaoZhuCollectionContentFragment iVar = new XiaoZhuCollectionContentFragment();
                Bundle bundle = new Bundle();
                bundle.putString("key_activity_param_1", str);
                bundle.putString("key_toolbar_title", str2);
                iVar.m936R0(bundle);
                return iVar;
            }
            C5964j.m2147k("title");
            throw null;
        }
        C5964j.m2147k("collectionId");
        throw null;
    }
}
