package com.qq.ssw.v2.nidongde.qiyou.main;

import android.os.Bundle;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouNavInfo;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p354kk.C2956r;
import tencent.p703vs.C5964j;

/* compiled from: QiYouMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.qiyou.main.QiYouMainActivity */
/* loaded from: classes.dex */
public final class QiYouMainActivity extends SingleFragmentActivity<C2956r> {

    /* renamed from: o */
    public ArrayList<QiYouNavInfo> f2921o;

    public QiYouMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        ArrayList<QiYouNavInfo> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        C5964j.m2155c(parcelableArrayListExtra);
        this.f2921o = parcelableArrayListExtra;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.qiyou_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C2956r mo8580z() {
        ArrayList<QiYouNavInfo> arrayList = this.f2921o;
        if (arrayList != null) {
            C5964j.m2153e(arrayList, "navInfoData");
            C2956r rVar = new C2956r();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", arrayList);
            rVar.m936R0(bundle);
            return rVar;
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }
}
