package com.one.cucumber.p292ui.main;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.event.UpdatePayBeanEvent;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.MyIncomeBean;
import com.one.cucumber.entity.main.PayBean;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.widget.C11042g;
import com.tomatolive.library.utils.ConstantUtils;
import com.yanzhenjie.recyclerview.AbstractC17291h;
import com.yanzhenjie.recyclerview.AbstractC17296l;
import com.yanzhenjie.recyclerview.C17293j;
import com.yanzhenjie.recyclerview.C17295k;
import com.yanzhenjie.recyclerview.C17297m;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import com.zhihu.matisse.internal.p455a.C17393g;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.main.WithdrawTypeActivity */
/* loaded from: classes4.dex */
public class WithdrawTypeActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f32805a = "bean";

    /* renamed from: b */
    private SwipeRecyclerView f32806b;

    /* renamed from: c */
    private ArrayList<PayBean> f32807c;

    /* renamed from: d */
    private TextView f32808d;

    /* renamed from: e */
    private BaseQuickAdapter<PayBean, BaseViewHolder> f32809e;

    /* renamed from: f */
    private ConstraintLayout f32810f;

    /* renamed from: g */
    private ConstraintLayout f32811g;

    /* renamed from: h */
    private LinearLayout f32812h;

    /* renamed from: i */
    private MyIncomeBean f32813i;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m39146a(Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f32813i = (MyIncomeBean) getIntent().getSerializableExtra("bean");
        this.f32808d.setText(getResources().getString(C8607R.string.txt_withdraw_type));
        this.f32808d.setVisibility(0);
        this.f32806b.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f32806b.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.ui.main.WithdrawTypeActivity.1

            /* renamed from: b */
            private final int f32815b;

            {
                this.f32815b = WithdrawTypeActivity.this.f32806b.getResources().getDimensionPixelOffset(C8607R.dimen.dp_10);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int i = this.f32815b;
                rect.left = i;
                rect.top = i;
                rect.right = i;
            }
        });
        this.f32806b.setSwipeMenuCreator(new AbstractC17296l() { // from class: com.one.cucumber.ui.main.-$$Lambda$WithdrawTypeActivity$-l_hHiyQeu64ezih6E1CnB_9WWE
            @Override // com.yanzhenjie.recyclerview.AbstractC17296l
            public final void onCreateMenu(C17293j jVar, C17293j jVar2, int i) {
                WithdrawTypeActivity.this.m39149a(jVar, jVar2, i);
            }
        });
        this.f32806b.setOnItemMenuClickListener(new AbstractC17291h() { // from class: com.one.cucumber.ui.main.-$$Lambda$WithdrawTypeActivity$xB9mKxcOWSTvnYIuhtJ_W-6XhrM
            @Override // com.yanzhenjie.recyclerview.AbstractC17291h
            public final void onItemClick(C17295k kVar, int i) {
                WithdrawTypeActivity.this.m39145b(kVar, i);
            }
        });
        this.f32807c = this.f32813i.getAccountList();
        this.f32809e = new BaseQuickAdapter<PayBean, BaseViewHolder>(C8607R.C8611layout.layout_withdraw_type_item, this.f32807c) { // from class: com.one.cucumber.ui.main.WithdrawTypeActivity.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, PayBean payBean) {
                int i;
                Resources resources;
                String str;
                int i2 = C8607R.C8610id.iv_logo;
                if (payBean.getPayType() == 1) {
                    resources = WithdrawTypeActivity.this.getResources();
                    i = C8607R.C8609drawable.list_ailpay;
                } else {
                    resources = WithdrawTypeActivity.this.getResources();
                    i = C8607R.C8609drawable.list_bank;
                }
                baseViewHolder.setImageDrawable(i2, resources.getDrawable(i));
                baseViewHolder.setText(C8607R.C8610id.tv_alipay_label, payBean.getPayType() == 1 ? WithdrawTypeActivity.this.getString(C8607R.string.txt_alipay) : payBean.getAccountName());
                int i3 = C8607R.C8610id.tv_alipay;
                if (payBean.getPayType() == 1) {
                    str = payBean.getAccountNo() + ConstantUtils.PLACEHOLDER_STR_TWO + payBean.getUserName();
                } else {
                    str = payBean.getAccountNo();
                }
                baseViewHolder.setText(i3, str);
                baseViewHolder.setVisible(C8607R.C8610id.iv_check, payBean.isDefaultAccount());
            }
        };
        this.f32809e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$WithdrawTypeActivity$LS_M-xeqwAsdq6dfa3gm4c94688
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WithdrawTypeActivity.this.m39152a(baseQuickAdapter, view, i);
            }
        });
        this.f32806b.setAdapter(this.f32809e);
        m39154a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39149a(C17293j jVar, C17293j jVar2, int i) {
        C17297m mVar = new C17297m(this.mContext);
        mVar.m18886k(-1);
        mVar.m18887j((int) C17393g.m18468a(this.mContext, 77.0f));
        mVar.m18901c(ContextCompat.getColor(this, C8607R.color.remind));
        mVar.m18906a(getString(C8607R.string.txt_unbind));
        mVar.m18893g(ContextCompat.getColor(this, C8607R.color.dd_title));
        jVar2.m18918a(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39147a(C17295k kVar, int i, Object obj) {
        m39148a(kVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m39145b(final C17295k kVar, final int i) {
        C11042g.m34867a((Activity) this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.main.-$$Lambda$WithdrawTypeActivity$Y8klrUC5HRu-5BTSbd_X5IRpwJI
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public final void refreshAction(Object obj) {
                WithdrawTypeActivity.this.m39147a(kVar, i, obj);
            }
        }, $$Lambda$WithdrawTypeActivity$uovb9QxYAzVXskFQtOxEWk2LRHA.INSTANCE, null, getString(C8607R.string.txt_unbind_title), getString(C8607R.string.txt_unbind_des), getString(C8607R.string.sure), getString(C8607R.string.cancel), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39152a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intent intent = new Intent();
        intent.putExtra("data", this.f32807c.get(i));
        setResult(-1, intent);
        finish();
    }

    /* renamed from: a */
    private void m39148a(C17295k kVar, final int i) {
        kVar.m18911c();
        PayBean payBean = this.f32807c.get(i);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("accountNo", payBean.getPayType() == 2 ? payBean.getAccountId() : 0);
            jSONObject.put("removeType", payBean.getPayType());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        C9314l.m40419a(this.mContext, C8915i.f29323dg, new TypeToken<HttpResult<Object>>() { // from class: com.one.cucumber.ui.main.WithdrawTypeActivity.4
        }.getType(), false, false, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<Object>() { // from class: com.one.cucumber.ui.main.WithdrawTypeActivity.3
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<Object> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<Object> httpResult) {
                WithdrawTypeActivity.this.m39153a(i);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                C10650ay.m36467a(responseThrowable.message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39153a(int i) {
        EventBus.getDefault().post(new UpdatePayBeanEvent());
        this.f32807c.remove(i);
        this.f32809e.setNewData(this.f32807c);
        m39154a();
    }

    /* renamed from: a */
    private void m39154a() {
        int i = 0;
        this.f32810f.setVisibility(0);
        this.f32811g.setVisibility(0);
        if (this.f32807c.size() != 0) {
            int i2 = 0;
            for (int i3 = 0; i3 < this.f32807c.size(); i3++) {
                if (this.f32807c.get(i3).getPayType() == 1) {
                    this.f32810f.setVisibility(8);
                } else {
                    this.f32811g.setVisibility(8);
                    i2++;
                }
            }
            LinearLayout linearLayout = this.f32812h;
            if (i2 > 4) {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_withdraw_type;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32806b = (SwipeRecyclerView) findViewById(C8607R.C8610id.rv_list);
        this.f32808d = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32810f = (ConstraintLayout) findViewById(C8607R.C8610id.cl_type_alipay);
        this.f32811g = (ConstraintLayout) findViewById(C8607R.C8610id.cl_type_bank);
        this.f32812h = (LinearLayout) findViewById(C8607R.C8610id.ll_add_bank);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back, C8607R.C8610id.tv_alipay_bind, C8607R.C8610id.tv_bank_bind, C8607R.C8610id.ll_add_bank);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == C8607R.C8610id.iv_back) {
            finish();
        } else if (id == C8607R.C8610id.tv_alipay_bind) {
            startActivity(new Intent(this, BindAlipayActivity.class));
        } else if (id == C8607R.C8610id.tv_bank_bind || id == C8607R.C8610id.ll_add_bank) {
            startActivity(new Intent(this, BindBankActivity.class));
        }
    }

    public void onEventMainThread(UpdatePayBeanEvent updatePayBeanEvent) {
        if (updatePayBeanEvent.payBean != null) {
            this.f32807c.add(updatePayBeanEvent.payBean);
            this.f32809e.setNewData(this.f32807c);
            m39154a();
        }
    }
}
