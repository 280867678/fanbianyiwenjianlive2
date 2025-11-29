package com.one.cucumber.p292ui.vip;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.VipOrderBean;
import com.one.cucumber.entity.VipPayrecordBean;
import com.one.cucumber.entity.event.RefreshAgentFeedbackDataEvent;
import com.one.cucumber.entity.event.VipChooseOrderEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.p298a.C10611a;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.vip.VipChooseOrderFragment */
/* loaded from: classes4.dex */
public class VipChooseOrderFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private static final int f35920a = 1;

    /* renamed from: b */
    private AbstractC11536j f35921b;

    /* renamed from: c */
    private View f35922c;

    /* renamed from: d */
    private List<VipPayrecordBean> f35923d;

    /* renamed from: e */
    private BaseQuickAdapter<VipPayrecordBean, BaseViewHolder> f35924e;

    /* renamed from: f */
    private int f35925f = 1;

    /* renamed from: g */
    private int f35926g = 20;

    /* renamed from: h */
    private int f35927h = 0;

    /* renamed from: i */
    private boolean f35928i = false;

    /* renamed from: j */
    private Gloading.Holder f35929j;

    /* renamed from: k */
    private boolean f35930k;

    /* renamed from: l */
    private int f35931l;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        getActivity().getWindow().setSoftInputMode(32);
        Bundle arguments = getArguments();
        this.f35930k = arguments.getBoolean(VipChooseOrderActivity.f35913a);
        this.f35931l = arguments.getInt("feedback_type");
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f35922c = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f35921b = (SmartRefreshLayout) this.f35922c.findViewById(C8607R.C8610id.refreshLayout);
        this.f35923d = new ArrayList();
        this.f35924e = new BaseQuickAdapter<VipPayrecordBean, BaseViewHolder>(C8607R.C8611layout.item_choose_order, this.f35923d) { // from class: com.one.cucumber.ui.vip.VipChooseOrderFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, VipPayrecordBean vipPayrecordBean) {
                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                int i = C8607R.C8610id.tv_price;
                baseViewHolder.setText(i, "¥" + decimalFormat.format(vipPayrecordBean.getOrderAmount() / 100) + "元");
                baseViewHolder.setText(C8607R.C8610id.tv_content, vipPayrecordBean.getPackage_name());
                baseViewHolder.setText(C8607R.C8610id.tv_date, vipPayrecordBean.getGmt_create());
                baseViewHolder.setText(C8607R.C8610id.tv_status, vipPayrecordBean.getState());
                int i2 = C8607R.C8610id.tv_number;
                baseViewHolder.setText(i2, "订单号：" + vipPayrecordBean.getOrder_id() + "");
                baseViewHolder.setImageDrawable(C8607R.C8610id.iv_img, VipChooseOrderFragment.this.getResources().getDrawable(C10611a.m36708a(vipPayrecordBean.getPay_name(), vipPayrecordBean.getPackage_name())));
                baseViewHolder.setTextColor(C8607R.C8610id.tv_status, VipChooseOrderFragment.this.getResources().getColor(C10611a.m36709a(vipPayrecordBean.getState())));
            }
        };
        this.f35924e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.vip.VipChooseOrderFragment.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (VipChooseOrderFragment.this.f35930k) {
                    EventBus.getDefault().post(new RefreshAgentFeedbackDataEvent((VipPayrecordBean) VipChooseOrderFragment.this.f35923d.get(i)));
                    VipChooseOrderFragment.this.getActivity().finish();
                    return;
                }
                VipPayrecordBean vipPayrecordBean = (VipPayrecordBean) VipChooseOrderFragment.this.f35923d.get(i);
                VipOrderBean vipOrderBean = new VipOrderBean();
                vipOrderBean.setPackage_name(vipPayrecordBean.getPackage_name());
                vipOrderBean.setOrder_id(vipPayrecordBean.getOrder_id());
                vipOrderBean.setGmt_create(vipPayrecordBean.getGmt_create());
                EventBus.getDefault().post(new VipChooseOrderEvent(vipOrderBean));
                VipChooseOrderFragment.this.getActivity().finish();
            }
        });
        this.recyclerView.setAdapter(this.f35924e);
        m36808a(this.f35925f, this.f35926g, this.f35930k, this.f35931l);
        this.f35929j = Gloading.getDefault().wrap(this.view).withRetry(new Runnable() { // from class: com.one.cucumber.ui.vip.VipChooseOrderFragment.3
            @Override // java.lang.Runnable
            public void run() {
                VipChooseOrderFragment.this.refresh();
            }
        });
        this.f35929j.showLoading();
        return this.f35929j.getWrapper();
    }

    /* renamed from: a */
    public void m36808a(int i, int i2, boolean z, int i3) {
        CucumberParams cucumberParams;
        if (z) {
            cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29191bG);
            cucumberParams.addParameter("type", 2);
        } else {
            cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29191bG);
            cucumberParams.addParameter("type", 3);
        }
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.addParameter("packageType", Integer.valueOf(i3));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<VipPayrecordBean>>() { // from class: com.one.cucumber.ui.vip.VipChooseOrderFragment.4
        }.getType()));
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f35927h = baseModel.pageCount;
            m36806a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            C10650ay.m36467a(baseModel.msg);
            this.f35921b.mo33366c();
            this.f35921b.mo33363d();
            if (!NetworkUtils.isConnected(this.mContext)) {
                this.f35929j.showNetError();
            } else {
                this.f35929j.showEmpty();
            }
        }
        return super.handleResponseError(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f35925f = 1;
        this.f35928i = false;
        m36808a(this.f35925f, this.f35926g, this.f35930k, this.f35931l);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f35925f;
        if (i < this.f35927h) {
            this.f35925f = i + 1;
            m36808a(this.f35925f, this.f35926g, this.f35930k, this.f35931l);
            this.f35928i = true;
            return;
        }
        this.f35921b.mo33328t(true);
    }

    /* renamed from: a */
    public void m36806a(ArrayList<VipPayrecordBean> arrayList) {
        this.f35921b.mo33366c();
        this.f35921b.mo33363d();
        if (this.f35928i) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f35923d.addAll(arrayList);
            }
            this.f35928i = false;
        } else {
            this.f35923d.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                this.f35929j.showEmpty();
                return;
            } else {
                this.f35923d.addAll(arrayList);
                this.f35929j.showLoadSuccess();
            }
        }
        this.f35924e.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_feedback_qa;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35921b = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
    }
}
