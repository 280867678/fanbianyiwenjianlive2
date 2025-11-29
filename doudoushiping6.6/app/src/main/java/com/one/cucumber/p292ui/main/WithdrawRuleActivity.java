package com.one.cucumber.p292ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.widget.NestedScrollView;
import android.view.View;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.WithdrawRuleBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.TableView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.main.WithdrawRuleActivity */
/* loaded from: classes4.dex */
public class WithdrawRuleActivity extends BaseActivity {

    /* renamed from: a */
    private TableView f32797a;

    /* renamed from: b */
    private TextView f32798b;

    /* renamed from: c */
    private NestedScrollView f32799c;

    /* renamed from: d */
    private Gloading.Holder f32800d;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32798b.setText(C8607R.string.txt_withdraw_rule);
        this.f32798b.setVisibility(0);
        this.f32800d = Gloading.getDefault().wrap(this.f32799c);
        this.f32800d.showLoading();
        m39176a();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_back) {
            finish();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_withdraw_rule;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32797a = (TableView) findViewById(C8607R.C8610id.table);
        this.f32798b = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32799c = (NestedScrollView) findViewById(C8607R.C8610id.nestedScrollView);
    }

    /* renamed from: a */
    private void m39176a() {
        HashMap hashMap = new HashMap();
        hashMap.put(ShortVideoSecondLevelActivity.f35061e, 1);
        C9314l.m40421a(this.mContext, C8915i.f29292dB, new TypeToken<HttpResult<ArrayList<WithdrawRuleBean>>>() { // from class: com.one.cucumber.ui.main.WithdrawRuleActivity.2
        }.getType(), false, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<WithdrawRuleBean>>() { // from class: com.one.cucumber.ui.main.WithdrawRuleActivity.1
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<WithdrawRuleBean>> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<WithdrawRuleBean>> httpResult) {
                WithdrawRuleActivity.this.m39175a(httpResult);
                WithdrawRuleActivity.this.f32800d.showLoadSuccess();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                WithdrawRuleActivity.this.f32800d.showLoadSuccess();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                WithdrawRuleActivity.this.f32800d.showLoadSuccess();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39175a(HttpResult<ArrayList<WithdrawRuleBean>> httpResult) {
        ArrayList<WithdrawRuleBean> arrayList = httpResult.data;
        if (arrayList == null) {
            arrayList = new ArrayList();
        } else if (arrayList.size() > 6) {
            arrayList = arrayList.subList(0, 6);
        }
        this.f32797a.setTitle("入账额度", "稽核额度", "已稽核", "稽核状态");
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            WithdrawRuleBean withdrawRuleBean = (WithdrawRuleBean) arrayList.get(i);
            String[] strArr = new String[4];
            strArr[0] = C10724x.m35995b(withdrawRuleBean.getAmount() / 100.0f);
            strArr[1] = C10724x.m35995b(withdrawRuleBean.getAmount() / 100.0f);
            strArr[2] = C10724x.m35995b(withdrawRuleBean.getCheckedAmount() / 100.0f);
            strArr[3] = withdrawRuleBean.getIsCheck() == 1 ? "完成" : "未完成";
            arrayList2.add(strArr);
        }
        this.f32797a.setData(arrayList2);
        this.f32797a.setOnItemSelectListener(new TableView.AbstractC10984a() { // from class: com.one.cucumber.ui.main.-$$Lambda$WithdrawRuleActivity$utyZNe_2_NeqBkfSJVHJUddXpMA
            @Override // com.one.cucumber.widget.TableView.AbstractC10984a
            public final void onItemSelect() {
                WithdrawRuleActivity.this.m39172b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m39172b() {
        this.mContext.startActivity(new Intent(this, WithdrawRuleDetailActivity.class));
    }
}
