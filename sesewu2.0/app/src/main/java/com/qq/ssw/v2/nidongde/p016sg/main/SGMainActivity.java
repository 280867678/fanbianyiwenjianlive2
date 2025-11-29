package com.qq.ssw.v2.nidongde.p016sg.main;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p355kl.C2963h;
import tencent.p417ml.SGHandler;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;

/* compiled from: SGMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.sg.main.SGMainActivity */
/* loaded from: classes.dex */
public final class SGMainActivity extends SingleFragmentActivity<C2963h> {

    /* renamed from: o */
    public int f2952o = EnumC4689a.XingFuBao_LaJiao_QiuKui.type;

    /* renamed from: p */
    public String f2953p = "";

    public SGMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        this.f2952o = getIntent().getIntExtra("key_activity_param_1", EnumC4689a.XingFuBao_LaJiao_QiuKui.type);
        String stringExtra = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra);
        this.f2953p = stringExtra;
        SGHandler iVar = SGHandler.f13909a;
        EnumC4689a b = EnumC4689a.m4489b(this.f2952o);
        C5964j.m2154d(b, "of(type)");
        C5964j.m2153e(b, "<set-?>");
        SGHandler.f13910b = b;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.wowo_toolbar));
        getWindow().getDecorView().setSystemUiVisibility(RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public C2963h mo8580z() {
        int i = this.f2952o;
        String str = this.f2953p;
        C5964j.m2153e(str, "title");
        C2963h hVar = new C2963h();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i);
        bundle.putString("key_activity_param_3", str);
        hVar.m936R0(bundle);
        return hVar;
    }
}
