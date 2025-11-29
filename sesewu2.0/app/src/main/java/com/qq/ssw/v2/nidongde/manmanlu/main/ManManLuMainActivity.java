package com.qq.ssw.v2.nidongde.manmanlu.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p352ki.C2928f;
import tencent.p542qm.EnumC4689a;

/* compiled from: ManManLuMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.main.ManManLuMainActivity */
/* loaded from: classes.dex */
public final class ManManLuMainActivity extends SingleFragmentActivity<C2928f> {

    /* renamed from: o */
    public int f2861o = EnumC4689a.ManManLu.type;

    public ManManLuMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2861o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.ManManLu.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.white));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C2928f mo8580z() {
        int i = this.f2861o;
        C2928f fVar = new C2928f();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        fVar.m936R0(bundle);
        return fVar;
    }
}
