package com.qq.ssw.v2.nidongde.p010kh.p011pd;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p099cg.KHPDContentFragment;
import tencent.p191fc.BaseFragment;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p703vs.C5964j;
import tencent.p752xf.KHHeJiListFragment;

/* compiled from: KHPDActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.pd.KHPDActivity */
/* loaded from: classes.dex */
public final class KHPDActivity extends SingleFragmentActivity<BaseFragment> {

    /* renamed from: o */
    public String f2785o = "";

    /* renamed from: p */
    public int f2786p = 2;

    public KHPDActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11571C(Activity activity, String str, int i) {
        C5964j.m2153e(activity, "activity");
        C5964j.m2153e(str, "navTitle");
        Intent intent = new Intent(activity, KHPDActivity.class);
        intent.putExtra("key_activity_param_2", str);
        intent.putExtra("key_activity_param_3", i);
        return intent;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra);
        this.f2785o = stringExtra;
        this.f2786p = getIntent().getIntExtra("key_activity_param_3", 2);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.kh_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        int i = this.f2786p;
        if (i == 4) {
            return new KHHeJiListFragment();
        }
        String str = this.f2785o;
        C5964j.m2153e(str, "navTitle");
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putString("key_activity_param_2", str);
        KHPDContentFragment jVar = new KHPDContentFragment();
        jVar.m936R0(bundle);
        return jVar;
    }
}
