package com.qq.ssw.v2.nidongde.lutube.category;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p444nh.LSJUtil;
import tencent.p583s1.outline;
import tencent.p599sh.C5331y;
import tencent.p703vs.C5964j;

/* compiled from: LTCategoryDetailMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.category.LTCategoryDetailMainActivity */
/* loaded from: classes.dex */
public final class LTCategoryDetailMainActivity extends SingleFragmentActivity<C5331y> {

    /* renamed from: o */
    public String f2842o;

    /* renamed from: p */
    public String f2843p;

    /* renamed from: q */
    public int f2844q;

    /* renamed from: r */
    public boolean f2845r = true;

    public LTCategoryDetailMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2842o = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_title");
        C5964j.m2155c(stringExtra2);
        this.f2843p = stringExtra2;
        int intExtra = getIntent().getIntExtra("key_activity_param_platform", 0);
        this.f2844q = intExtra;
        this.f2845r = LSJUtil.m6734z(intExtra);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(this.f2845r ? R.color.white : R.color.nana_action_bar_bg));
        if (this.f2845r) {
            getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
        }
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C5331y mo8580z() {
        String str = this.f2842o;
        if (str != null) {
            String str2 = this.f2843p;
            if (str2 != null) {
                int i = this.f2844q;
                C5964j.m2153e(str, "categoryId");
                C5964j.m2153e(str2, "title");
                C5331y yVar = new C5331y();
                Bundle f = outline.m3629f("key_activity_param_1", str, "key_activity_param_title", str2);
                f.putInt("key_activity_param_platform", i);
                yVar.m936R0(f);
                return yVar;
            }
            C5964j.m2147k("title");
            throw null;
        }
        C5964j.m2147k("id");
        throw null;
    }
}
