package com.one.cucumber.p292ui.vip;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.VipPayrecordBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p298a.C10611a;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.text.DecimalFormat;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.vip.RechargeRecordListFragment */
/* loaded from: classes4.dex */
public class RechargeRecordListFragment extends BaseRecyclerViewFragment {

    /* renamed from: b */
    public static final String f35887b = "type";

    /* renamed from: k */
    private static final int f35888k = 1;

    /* renamed from: a */
    RecyclerView f35889a;

    /* renamed from: d */
    private AbstractC11536j f35891d;

    /* renamed from: e */
    private View f35892e;

    /* renamed from: i */
    private Gloading.Holder f35896i;

    /* renamed from: j */
    private BaseQuickAdapter f35897j;

    /* renamed from: l */
    private int f35898l;

    /* renamed from: f */
    private int f35893f = 1;

    /* renamed from: g */
    private int f35894g = 0;

    /* renamed from: h */
    private boolean f35895h = false;

    /* renamed from: c */
    ArrayList<VipPayrecordBean> f35890c = new ArrayList<>();

    /* renamed from: a */
    public static RechargeRecordListFragment m36817a(int i) {
        RechargeRecordListFragment rechargeRecordListFragment = new RechargeRecordListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        rechargeRecordListFragment.setArguments(bundle);
        return rechargeRecordListFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        getActivity().getWindow().setSoftInputMode(32);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        if (getArguments() != null) {
            this.f35898l = getArguments().getInt("type");
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f35892e = super.onCreateView(layoutInflater, viewGroup, bundle);
        m36818a();
        this.f35896i = Gloading.getDefault().wrap(this.f35892e).withRetry(new Runnable() { // from class: com.one.cucumber.ui.vip.RechargeRecordListFragment.1
            @Override // java.lang.Runnable
            public void run() {
                RechargeRecordListFragment rechargeRecordListFragment = RechargeRecordListFragment.this;
                rechargeRecordListFragment.m36816a(1, rechargeRecordListFragment.f35898l);
            }
        });
        m36816a(this.f35893f, this.f35898l);
        this.f35896i.showLoading();
        return this.f35896i.getWrapper();
    }

    /* renamed from: a */
    public void m36818a() {
        this.f35897j = new BaseQuickAdapter<VipPayrecordBean, BaseViewHolder>(C8607R.C8611layout.item_choose_order, this.f35890c) { // from class: com.one.cucumber.ui.vip.RechargeRecordListFragment.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, VipPayrecordBean vipPayrecordBean) {
                new DecimalFormat("0.00");
                int i = C8607R.C8610id.tv_price;
                baseViewHolder.setText(i, "¥" + C10724x.m35990c(vipPayrecordBean.getRecharge_money()) + "元");
                baseViewHolder.setText(C8607R.C8610id.tv_content, vipPayrecordBean.getPackage_name());
                baseViewHolder.setText(C8607R.C8610id.tv_date, vipPayrecordBean.getGmt_create());
                baseViewHolder.setText(C8607R.C8610id.tv_status, vipPayrecordBean.getState());
                int i2 = C8607R.C8610id.tv_number;
                baseViewHolder.setText(i2, "订单号：" + vipPayrecordBean.getOrder_id() + "");
                baseViewHolder.setVisible(C8607R.C8610id.line, true);
                ((ImageView) baseViewHolder.itemView.findViewById(C8607R.C8610id.img_state)).setImageDrawable(RechargeRecordListFragment.this.getResources().getDrawable(C10611a.m36707b(vipPayrecordBean.getState())));
                baseViewHolder.setTextColor(C8607R.C8610id.tv_status, RechargeRecordListFragment.this.getResources().getColor(C10611a.m36709a(vipPayrecordBean.getState())));
                baseViewHolder.setImageDrawable(C8607R.C8610id.iv_img, RechargeRecordListFragment.this.getResources().getDrawable(C10611a.m36708a(vipPayrecordBean.getPay_name(), vipPayrecordBean.getPackage_name())));
            }
        };
        this.f35889a.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.f35889a.setAdapter(this.f35897j);
    }

    /* renamed from: a */
    public void m36816a(int i, int i2) {
        CucumberParams cucumberParams;
        if (i2 == 1) {
            cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29332dp);
        } else {
            cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29201bQ);
            cucumberParams.addParameter("packageType", 2);
        }
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, 10);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<VipPayrecordBean>>() { // from class: com.one.cucumber.ui.vip.RechargeRecordListFragment.3
        }.getType()));
        if (i != 1) {
            showWaitingDialog();
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f35894g = baseModel.pageCount;
            m36814a((ArrayList) baseModel.obj);
        }
    }

    /* renamed from: a */
    public void m36814a(ArrayList<VipPayrecordBean> arrayList) {
        this.f35891d.mo33366c();
        this.f35891d.mo33363d();
        if (this.f35895h) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f35890c.addAll(arrayList);
                this.f35896i.showLoadSuccess();
            }
            this.f35895h = false;
        } else {
            this.f35890c.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                this.f35896i.showEmpty();
                return;
            } else {
                this.f35890c.addAll(arrayList);
                this.f35896i.showLoadSuccess();
            }
        }
        this.f35897j.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        if (!NetworkUtils.isConnected(this.mContext)) {
            this.f35896i.showNetError();
        } else {
            this.f35896i.showEmpty();
        }
        return super.handleResponseError(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f35893f = 1;
        this.f35895h = false;
        m36816a(this.f35893f, this.f35898l);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f35893f;
        if (i < this.f35894g) {
            this.f35893f = i + 1;
            m36816a(this.f35893f, this.f35898l);
            this.f35895h = true;
            return;
        }
        this.f35891d.mo33328t(true);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_recharge_record;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35889a = (RecyclerView) findViewById(C8607R.C8610id.pay_record_recycler);
        this.f35891d = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
    }
}
