package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.activity.WithdrawApplySuccessActivity;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p248k.p249a.ImmersionBar;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class WithdrawApplySuccessActivity extends AbsActivity {

    /* renamed from: b */
    public TextView f1006b;

    /* renamed from: a */
    public static void m20618a(Context context) {
        context.startActivity(new Intent(context, WithdrawApplySuccessActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5070c(true);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20619G() {
        this.f1006b = (TextView) findViewById(R.id.btn_finish);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_withdraw_apply_success;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20619G();
        this.f1006b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.l2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WithdrawApplySuccessActivity.this.m20617a(view);
            }
        });
        LogUtil.m9410a("BL_WITHDRAW_APPLY_SUCCESS_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20617a(View view) {
        finish();
    }
}
