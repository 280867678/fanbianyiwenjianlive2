package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import p067e.slzhibo.library.ui.activity.mylive.View$OnClickListenerC5040n1;
import p067e.slzhibo.library.ui.activity.mylive.View$OnClickListenerC5044o1;
import p067e.slzhibo.library.ui.presenter.MyIncomePresenter;
import p067e.slzhibo.library.ui.view.iview.IMyIncomeView;

/* renamed from: com.slzhibo.library.ui.activity.mylive.MyIncomeActivity */
/* loaded from: classes2.dex */
public class MyIncomeActivity extends BaseActivity<MyIncomePresenter> implements IMyIncomeView {
    /* renamed from: a */
    public static /* synthetic */ void m17433a(View view) {
    }

    /* renamed from: b */
    public static /* synthetic */ void m17432b(View view) {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_my_income;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        findViewById(R$id.tv_convert).setOnClickListener(View$OnClickListenerC5040n1.f17921b);
        findViewById(R$id.tv_withdraw).setOnClickListener(View$OnClickListenerC5044o1.f17928b);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_my_live_my_income);
        TextView textView = (TextView) findViewById(R$id.tv_number);
        ((MyIncomePresenter) this.f4602d).m3815i();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public MyIncomePresenter mo17085z() {
        return new MyIncomePresenter(this.f4601c, this);
    }
}
