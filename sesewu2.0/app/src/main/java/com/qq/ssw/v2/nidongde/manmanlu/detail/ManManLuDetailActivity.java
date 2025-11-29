package com.qq.ssw.v2.nidongde.manmanlu.detail;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p290ii.C2453p;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;

/* compiled from: ManManLuDetailActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.detail.ManManLuDetailActivity */
/* loaded from: classes.dex */
public final class ManManLuDetailActivity extends SingleFragmentActivity<C2453p> {

    /* renamed from: o */
    public int f2857o = EnumC4689a.ManManLu.type;

    /* renamed from: p */
    public int f2858p;

    public ManManLuDetailActivity() {
        new LinkedHashMap();
    }

    /* renamed from: C */
    public static final Intent m11531C(Activity activity, int i, int i2) {
        Intent w0 = outline.m3594w0(activity, "activity", activity, ManManLuDetailActivity.class);
        w0.putParcelableArrayListExtra("key_activity_param_1", new ArrayList<>(i));
        w0.putExtra("key_activity_param_2", i2);
        return w0;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2857o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.ManManLu.type);
        this.f2858p = getIntent().getIntExtra("key_activity_param_2", 0);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C2453p mo8580z() {
        int i = this.f2857o;
        int i2 = this.f2858p;
        C2453p pVar = new C2453p();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putInt("key_activity_param_2", i2);
        pVar.m936R0(bundle);
        return pVar;
    }
}
