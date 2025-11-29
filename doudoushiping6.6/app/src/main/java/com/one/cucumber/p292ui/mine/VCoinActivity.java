package com.one.cucumber.p292ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.VExchangeListBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.widget.C11019c;
import com.one.cucumber.widget.GridItemDecoration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.one.cucumber.ui.mine.VCoinActivity */
/* loaded from: classes4.dex */
public class VCoinActivity extends BackBaseActivity implements BaseQuickAdapter.OnItemClickListener {

    /* renamed from: d */
    private TextView f33553d;

    /* renamed from: e */
    private RecyclerView f33554e;

    /* renamed from: f */
    private TextView f33555f;

    /* renamed from: g */
    private BaseQuickAdapter<C9975a, BaseViewHolder> f33556g;

    /* renamed from: h */
    private Gloading.Holder f33557h;

    /* renamed from: i */
    private int f33558i;

    /* renamed from: j */
    private boolean f33559j;

    /* renamed from: a */
    public static void m38572a(Context context, int i, boolean z) {
        Intent intent = new Intent(context, VCoinActivity.class);
        intent.putExtra("v_coin", i);
        intent.putExtra("isTaskIn", z);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f33557h = Gloading.inject(findViewById(C8607R.C8610id.rl_content));
        this.f28754c.setText(C8607R.string.record);
        m41543a(true);
        this.f33558i = getIntent().getIntExtra("v_coin", 0);
        this.f33559j = getIntent().getBooleanExtra("isTaskIn", true);
        this.f33553d.setText(String.valueOf(this.f33558i));
        m38564c();
        this.f33556g = new BaseQuickAdapter<C9975a, BaseViewHolder>(C8607R.C8611layout.item_v_exchange) { // from class: com.one.cucumber.ui.mine.VCoinActivity.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, C9975a aVar) {
                int i = C8607R.C8610id.tv_v_coin;
                baseViewHolder.setText(i, aVar.f33564a.getExchangeVcoin() + "V币");
                baseViewHolder.setText(C8607R.C8610id.tv_desc, aVar.f33564a.getPackageName());
                baseViewHolder.setVisible(C8607R.C8610id.iv_select, aVar.f33565b);
                baseViewHolder.setVisible(C8607R.C8610id.tv_mask, aVar.f33565b);
            }
        };
        this.f33556g.setOnItemClickListener(this);
        GridItemDecoration a = new GridItemDecoration.C10933a(this).m35328d(C8607R.dimen.dp_12).m35329c(C8607R.dimen.dp_12).m35333a(C8607R.color.layer_background).m35335a();
        this.f33554e.setLayoutManager(new GridLayoutManager(this, 2));
        this.f33554e.setAdapter(this.f33556g);
        this.f33554e.addItemDecoration(a);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.tv_change);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.tv_change) {
            C9975a d = m38562d();
            if (!(d == null || d.f33564a == null)) {
                C8932e.m41311a("V币兑换", "V币兑换", "V币兑换", d.f33564a.getPackageName());
            }
            m38566b(m38562d());
        }
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.v_coin_exchange;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_v_coin;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: a */
    public void mo38571a(View view) {
        super.mo38571a(view);
        C8932e.m41311a("V币兑换记录", "V币兑换记录", "V币兑换记录");
        VCoinRecordActivity.m38549a(this);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33553d = (TextView) findViewById(C8607R.C8610id.tv_v_coin_count);
        this.f33554e = (RecyclerView) findViewById(C8607R.C8610id.recycler_view);
        this.f33555f = (TextView) findViewById(C8607R.C8610id.tv_change);
    }

    /* renamed from: c */
    private void m38564c() {
        C8940b.m41306a(C8915i.f29285cv, VExchangeListBean.class).m41253a(new RequestCallback<VExchangeListBean>() { // from class: com.one.cucumber.ui.mine.VCoinActivity.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                VCoinActivity.this.f33557h.showLoading();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<VExchangeListBean> baseModel2, boolean z) {
                if (baseModel2.dataList.size() <= 0) {
                    VCoinActivity.this.f33557h.showEmpty();
                } else {
                    VCoinActivity.this.f33557h.showLoadSuccess();
                }
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < baseModel2.dataList.size()) {
                    arrayList.add(new C9975a(baseModel2.dataList.get(i), i == 0));
                    if (i == 0 && VCoinActivity.this.f33558i < baseModel2.dataList.get(0).getExchangeVcoin()) {
                        VCoinActivity.this.f33555f.setText(C8607R.string.v_not_enough);
                    }
                    i++;
                }
                VCoinActivity.this.f33556g.addData((Collection) arrayList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<VExchangeListBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                VCoinActivity.this.f33557h.showLoadFailed();
            }
        });
    }

    /* renamed from: a */
    private void m38570a(final C9975a aVar) {
        C8940b.m41306a(C8915i.f29286cw, String.class).m41245c(2).m41250a("id", Integer.valueOf(aVar.f33564a.getId())).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.mine.VCoinActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void before() {
                super.before();
                VCoinActivity.this.showWaitingDialog();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                C10650ay.m36467a(baseModel2.msg);
                VCoinActivity.this.f33558i -= aVar.f33564a.getExchangeVcoin();
                if (VCoinActivity.this.f33558i >= 0) {
                    VCoinActivity.this.f33553d.setText(String.valueOf(VCoinActivity.this.f33558i));
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36467a(baseModel2.msg);
                C8932e.m41311a("V币兑换", "V币兑换", C9025c.C9042al.f29818e);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                VCoinActivity.this.hideWaitingDialog();
                List data = VCoinActivity.this.f33556g.getData();
                for (int i = 0; i < data.size(); i++) {
                    ((C9975a) data.get(i)).f33565b = false;
                }
                VCoinActivity.this.f33556g.notifyDataSetChanged();
            }
        });
    }

    /* renamed from: b */
    private void m38566b(final C9975a aVar) {
        if (aVar == null || aVar.f33564a == null) {
            C10650ay.m36467a("请选中一个套餐");
        } else if (aVar.f33564a.getExchangeVcoin() > this.f33558i) {
            if (!this.f33559j) {
                TaskActivity.m38852a(this);
            }
            finish();
        } else {
            final C11019c cVar = new C11019c(this);
            cVar.m35009a(C8607R.C8611layout.dialog_exchange_v_coin);
            int i = C8607R.C8610id.tv_title;
            cVar.m35007a(i, "兑换" + aVar.f33564a.getPackageName());
            int i2 = C8607R.C8610id.tv_desc;
            cVar.m35007a(i2, "需要" + aVar.f33564a.getExchangeVcoin() + "V币");
            cVar.m35005a(new View.OnClickListener() { // from class: com.one.cucumber.ui.mine.-$$Lambda$VCoinActivity$zDYqy_3m6NH3uDNTRnm8lPfotd8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VCoinActivity.this.m38569a(aVar, cVar, view);
                }
            }, C8607R.C8610id.tv_sure, C8607R.C8610id.tv_cancel);
            cVar.showAtLocation(getWindow().getDecorView(), 17, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38569a(C9975a aVar, C11019c cVar, View view) {
        if (view.getId() == C8607R.C8610id.tv_sure) {
            C8932e.m41311a("V币兑换", "V币兑换", C9025c.C9042al.f29816c);
            m38570a(aVar);
        } else {
            C8932e.m41311a("V币兑换", "V币兑换", C9025c.C9042al.f29817d);
        }
        cVar.dismiss();
    }

    @AbstractC0209ag
    /* renamed from: d */
    private C9975a m38562d() {
        try {
            List<C9975a> data = this.f33556g.getData();
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).f33565b) {
                    return data.get(i);
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        try {
            List data = baseQuickAdapter.getData();
            boolean z = false;
            for (int i2 = 0; i2 < data.size(); i2++) {
                if (i2 != i) {
                    ((C9975a) data.get(i2)).f33565b = false;
                }
            }
            C9975a aVar = (C9975a) data.get(i);
            if (!((C9975a) data.get(i)).f33565b) {
                z = true;
            }
            aVar.f33565b = z;
            if (!((C9975a) data.get(i)).f33565b || this.f33558i >= ((C9975a) data.get(i)).f33564a.getExchangeVcoin()) {
                this.f33555f.setText(C8607R.string.immediate_exchange);
            } else {
                this.f33555f.setText(C8607R.string.v_not_enough);
            }
            baseQuickAdapter.notifyDataSetChanged();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.mine.VCoinActivity$a */
    /* loaded from: classes4.dex */
    public static class C9975a {

        /* renamed from: a */
        VExchangeListBean f33564a;

        /* renamed from: b */
        boolean f33565b;

        C9975a(VExchangeListBean vExchangeListBean, boolean z) {
            this.f33564a = vExchangeListBean;
            this.f33565b = z;
        }
    }
}
