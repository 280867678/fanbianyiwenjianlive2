package com.one.cucumber.p292ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.JcOrderInfo;
import com.one.cucumber.entity.ParamBean;
import com.one.cucumber.entity.VipPayrecordBean;
import com.one.cucumber.entity.event.RefreshAgentFeedbackDataEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewActivity;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.p298a.C10611a;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.vip.AgentUnpaidAccountChooseOrderActivity */
/* loaded from: classes4.dex */
public class AgentUnpaidAccountChooseOrderActivity extends BaseRecyclerViewActivity {

    /* renamed from: m */
    public static final long f35825m = 1000;

    /* renamed from: n */
    public static final String f35826n = "type";

    /* renamed from: u */
    private static long f35827u;

    /* renamed from: h */
    RecyclerView f35828h;

    /* renamed from: i */
    ImageView f35829i;

    /* renamed from: j */
    RelativeLayout f35830j;

    /* renamed from: l */
    ParamBean f35832l;

    /* renamed from: o */
    private Gloading.Holder f35833o;

    /* renamed from: p */
    private AbstractC11536j f35834p;

    /* renamed from: v */
    private int f35839v;

    /* renamed from: w */
    private BaseQuickAdapter f35840w;

    /* renamed from: k */
    ArrayList<JcOrderInfo> f35831k = new ArrayList<>();

    /* renamed from: q */
    private int f35835q = 1;

    /* renamed from: r */
    private int f35836r = 10;

    /* renamed from: s */
    private int f35837s = 0;

    /* renamed from: t */
    private boolean f35838t = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m36845a(int i) {
        switch (i) {
            case 1:
            default:
                return "进行中";
            case 2:
                return "已完成";
            case 3:
                return "取消";
            case 4:
                return "关闭";
            case 5:
                return "超时";
            case 6:
                return "待审核";
            case 7:
                return "审核未通过";
            case 8:
                return "已充值";
        }
    }

    /* renamed from: a */
    public static void m36843a(Context context, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35827u > 1000) {
            f35827u = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            Intent intent = new Intent();
            intent.setClass(context, AgentUnpaidAccountChooseOrderActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarFullScreen();
        this.f35839v = getIntent().getExtras().getInt("type");
        this.f35833o = Gloading.getDefault().wrap(this.f35830j).withRetry(new Runnable() { // from class: com.one.cucumber.ui.vip.AgentUnpaidAccountChooseOrderActivity.1
            @Override // java.lang.Runnable
            public void run() {
                AgentUnpaidAccountChooseOrderActivity agentUnpaidAccountChooseOrderActivity = AgentUnpaidAccountChooseOrderActivity.this;
                agentUnpaidAccountChooseOrderActivity.m36844a(agentUnpaidAccountChooseOrderActivity.f35835q, AgentUnpaidAccountChooseOrderActivity.this.f35836r, AgentUnpaidAccountChooseOrderActivity.this.f35839v);
            }
        });
        this.f35833o.showLoading();
        this.f35832l = C10633an.m36595a().m36553q();
        m36833e();
        m36844a(this.f35835q, this.f35836r, this.f35839v);
    }

    /* renamed from: e */
    public void m36833e() {
        this.f35829i.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.vip.AgentUnpaidAccountChooseOrderActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AgentUnpaidAccountChooseOrderActivity.this.finish();
            }
        });
        m36831f();
    }

    /* renamed from: f */
    public void m36831f() {
        this.f35828h.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.f35828h.setBackgroundColor(getResources().getColor(C8607R.color.color_f4f4f4));
        this.f35840w = new BaseQuickAdapter<JcOrderInfo, BaseViewHolder>(C8607R.C8611layout.item_choose_order, this.f35831k) { // from class: com.one.cucumber.ui.vip.AgentUnpaidAccountChooseOrderActivity.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, JcOrderInfo jcOrderInfo) {
                int i = C8607R.C8610id.tv_price;
                baseViewHolder.setText(i, "¥" + jcOrderInfo.getAmount() + "元");
                baseViewHolder.setText(C8607R.C8610id.tv_content, jcOrderInfo.getAgentNickname());
                baseViewHolder.setText(C8607R.C8610id.tv_date, jcOrderInfo.getCreateTime());
                baseViewHolder.setText(C8607R.C8610id.tv_status, AgentUnpaidAccountChooseOrderActivity.this.m36845a(jcOrderInfo.getStatus()));
                int i2 = C8607R.C8610id.tv_number;
                baseViewHolder.setText(i2, "订单号：" + jcOrderInfo.getId() + "");
                baseViewHolder.setImageDrawable(C8607R.C8610id.iv_img, AgentUnpaidAccountChooseOrderActivity.this.getResources().getDrawable(C10611a.m36708a((String) null, jcOrderInfo.getAgentNickname())));
                baseViewHolder.setTextColor(C8607R.C8610id.tv_status, AgentUnpaidAccountChooseOrderActivity.this.getResources().getColor(C10611a.m36709a(AgentUnpaidAccountChooseOrderActivity.this.m36845a(jcOrderInfo.getStatus()))));
            }
        };
        this.f35840w.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.vip.AgentUnpaidAccountChooseOrderActivity.4
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (AgentUnpaidAccountChooseOrderActivity.this.f35831k.get(i) != null) {
                    JcOrderInfo jcOrderInfo = AgentUnpaidAccountChooseOrderActivity.this.f35831k.get(i);
                    if (jcOrderInfo.getStatus() == 8 || jcOrderInfo.getStatus() == 2) {
                        C10650ay.m36464b("【已完成、已充值】状态的订单不能在【未到账】下进行反馈", 1);
                        return;
                    }
                    VipPayrecordBean vipPayrecordBean = new VipPayrecordBean();
                    vipPayrecordBean.setGmt_create(jcOrderInfo.getCreateTime());
                    vipPayrecordBean.setOrder_id(jcOrderInfo.getId());
                    vipPayrecordBean.setPackage_name(jcOrderInfo.getAgentNickname());
                    vipPayrecordBean.setState(AgentUnpaidAccountChooseOrderActivity.this.m36845a(jcOrderInfo.getStatus()));
                    vipPayrecordBean.setPay_name("");
                    vipPayrecordBean.setRecharge_money(Double.valueOf(jcOrderInfo.getAmount()).intValue());
                    EventBus.getDefault().post(new RefreshAgentFeedbackDataEvent(vipPayrecordBean));
                    AgentUnpaidAccountChooseOrderActivity.this.finish();
                }
            }
        });
        this.f35828h.setAdapter(this.f35840w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m36844a(final int i, int i2, int i3) {
        C8940b.m41306a(C8915i.f29260cW, JcOrderInfo.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, Integer.valueOf(i2)).m41250a("packageType", Integer.valueOf(i3 == 0 ? 1 : 2)).m41253a(new RequestCallback<JcOrderInfo>() { // from class: com.one.cucumber.ui.vip.AgentUnpaidAccountChooseOrderActivity.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<JcOrderInfo> baseModel2, boolean z) {
                AgentUnpaidAccountChooseOrderActivity.this.f35837s = baseModel2.pageCount;
                AgentUnpaidAccountChooseOrderActivity.this.f35834p.mo33363d();
                AgentUnpaidAccountChooseOrderActivity.this.f35834p.mo33366c();
                AgentUnpaidAccountChooseOrderActivity.this.m36838a(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (i == 1) {
                    if (!NetworkUtils.isConnected(AgentUnpaidAccountChooseOrderActivity.this.mContext)) {
                        AgentUnpaidAccountChooseOrderActivity.this.f35833o.showNetError();
                    } else {
                        AgentUnpaidAccountChooseOrderActivity.this.f35833o.showEmpty();
                    }
                }
                AgentUnpaidAccountChooseOrderActivity.this.f35834p.mo33363d();
                AgentUnpaidAccountChooseOrderActivity.this.f35834p.mo33366c();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m36838a(ArrayList<JcOrderInfo> arrayList) {
        if (this.f35838t) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f35831k.addAll(arrayList);
            }
            this.f35838t = false;
        } else {
            this.f35831k.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                this.f35833o.showEmpty();
                return;
            } else {
                this.f35831k.addAll(arrayList);
                this.f35833o.showLoadSuccess();
            }
        }
        this.f35840w.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_unpaid_account_choose_order;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35828h = (RecyclerView) findViewById(C8607R.C8610id.pay_record_recycler);
        this.f35829i = (ImageView) findViewById(C8607R.C8610id.back_img);
        this.f35830j = (RelativeLayout) findViewById(C8607R.C8610id.rl_content);
        this.f35834p = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: c */
    public void mo36794c() {
        super.mo36794c();
        this.f35835q = 1;
        this.f35838t = false;
        m36844a(this.f35835q, this.f35836r, this.f35839v);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewActivity
    /* renamed from: d */
    public void mo36793d() {
        super.mo36793d();
        int i = this.f35835q;
        if (i < this.f35837s) {
            this.f35835q = i + 1;
            m36844a(this.f35835q, this.f35836r, this.f35839v);
            this.f35838t = true;
            return;
        }
        this.f35834p.mo33328t(true);
    }
}
