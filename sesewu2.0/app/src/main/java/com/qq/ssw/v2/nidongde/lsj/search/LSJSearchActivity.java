package com.qq.ssw.v2.nidongde.lsj.search;

import android.os.Bundle;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p413mh.C3259s;
import tencent.p542qm.EnumC4689a;

/* compiled from: LSJSearchActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.search.LSJSearchActivity */
/* loaded from: classes.dex */
public final class LSJSearchActivity extends SingleFragmentActivity<C3259s> {

    /* renamed from: o */
    public int f2833o = EnumC4689a.LSJ.type;

    public LSJSearchActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2833o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.LSJ.type);
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C3259s mo8580z() {
        int i = this.f2833o;
        C3259s sVar = new C3259s();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        sVar.m936R0(bundle);
        return sVar;
    }
}
