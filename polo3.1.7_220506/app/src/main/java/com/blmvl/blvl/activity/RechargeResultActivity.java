package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p248k.p249a.ImmersionBar;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class RechargeResultActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b */
    public TextView f683b;

    /* renamed from: c */
    public TextView f684c;

    /* renamed from: a */
    public static void m20958a(Context context) {
        IntentUtil.m9081a(context, RechargeResultActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        super.mo20620B();
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5070c(true);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20959G() {
        this.f683b = (TextView) findViewById(R.id.btn_back_home);
        this.f684c = (TextView) findViewById(R.id.btn_view_record);
        this.f683b.setOnClickListener(this);
        this.f684c.setOnClickListener(this);
        LogUtil.m9410a("BL_RECHARGE_RESULT_PAGE");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_back_home) {
            finish();
            MainActivity.m21036a(this);
        } else if (view.getId() == R.id.btn_view_record) {
            finish();
            RechargeRecordActivity.m20960a(this);
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_recharge_result;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20959G();
    }
}
