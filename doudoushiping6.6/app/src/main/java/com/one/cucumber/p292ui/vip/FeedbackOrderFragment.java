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
import com.one.cucumber.entity.OrderFeedbackBean;
import com.one.cucumber.entity.event.OrderFeedbackRefreshEvent;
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

/* renamed from: com.one.cucumber.ui.vip.FeedbackOrderFragment */
/* loaded from: classes4.dex */
public class FeedbackOrderFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private static final int f35867a = 1;

    /* renamed from: b */
    private AbstractC11536j f35868b;

    /* renamed from: c */
    private View f35869c;

    /* renamed from: d */
    private List<OrderFeedbackBean> f35870d;

    /* renamed from: e */
    private BaseQuickAdapter<OrderFeedbackBean, BaseViewHolder> f35871e;

    /* renamed from: j */
    private Gloading.Holder f35876j;

    /* renamed from: k */
    private int f35877k;

    /* renamed from: f */
    private int f35872f = 1;

    /* renamed from: g */
    private int f35873g = 20;

    /* renamed from: h */
    private int f35874h = 0;

    /* renamed from: i */
    private boolean f35875i = false;

    /* renamed from: l */
    private int f35878l = 1;

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        getActivity().getWindow().setSoftInputMode(32);
        Bundle arguments = getArguments();
        this.f35878l = arguments.getInt("package_type");
        this.f35877k = arguments.getInt("feedback_type");
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f35869c = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f35868b = (SmartRefreshLayout) this.f35869c.findViewById(C8607R.C8610id.refreshLayout);
        this.f35870d = new ArrayList();
        this.f35871e = new BaseQuickAdapter<OrderFeedbackBean, BaseViewHolder>(C8607R.C8611layout.item_choose_order, this.f35870d) { // from class: com.one.cucumber.ui.vip.FeedbackOrderFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, OrderFeedbackBean orderFeedbackBean) {
                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                int i = C8607R.C8610id.tv_price;
                baseViewHolder.setText(i, "¥" + decimalFormat.format(orderFeedbackBean.getRechargeMoney() / 100) + "元");
                baseViewHolder.setText(C8607R.C8610id.tv_content, orderFeedbackBean.getPackageName());
                baseViewHolder.setText(C8607R.C8610id.tv_date, orderFeedbackBean.getGmtCreate());
                baseViewHolder.setText(C8607R.C8610id.tv_status, orderFeedbackBean.getState());
                int i2 = C8607R.C8610id.tv_number;
                baseViewHolder.setText(i2, "订单号：" + orderFeedbackBean.getOrderId() + "");
                baseViewHolder.setImageDrawable(C8607R.C8610id.iv_img, FeedbackOrderFragment.this.getResources().getDrawable(C10611a.m36708a((String) null, orderFeedbackBean.getPackageName())));
                baseViewHolder.setTextColor(C8607R.C8610id.tv_status, FeedbackOrderFragment.this.getResources().getColor(C10611a.m36709a(orderFeedbackBean.getState())));
            }
        };
        this.f35871e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.vip.FeedbackOrderFragment.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                OrderFeedbackBean orderFeedbackBean = (OrderFeedbackBean) FeedbackOrderFragment.this.f35870d.get(i);
                if (orderFeedbackBean != null) {
                    if (orderFeedbackBean.getState().contains("已解决") || orderFeedbackBean.getState().contains("已充值") || orderFeedbackBean.getState().contains("已完成")) {
                        C10650ay.m36464b("【已完成、已充值】状态的订单不能在【未到账】下进行反馈", 1);
                        return;
                    }
                    EventBus.getDefault().post(new OrderFeedbackRefreshEvent(orderFeedbackBean));
                    FeedbackOrderFragment.this.getActivity().finish();
                }
            }
        });
        this.recyclerView.setAdapter(this.f35871e);
        m36823a(this.f35872f, this.f35873g, this.f35878l, this.f35877k);
        this.f35876j = Gloading.getDefault().wrap(this.view).withRetry(new Runnable() { // from class: com.one.cucumber.ui.vip.FeedbackOrderFragment.3
            @Override // java.lang.Runnable
            public void run() {
                FeedbackOrderFragment.this.refresh();
            }
        });
        this.f35876j.showLoading();
        return this.f35876j.getWrapper();
    }

    /* renamed from: a */
    public void m36823a(int i, int i2, int i3, int i4) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29301dK);
        cucumberParams.addParameter("type", Integer.valueOf(i4));
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.addParameter("packageType", Integer.valueOf(i3));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<OrderFeedbackBean>>() { // from class: com.one.cucumber.ui.vip.FeedbackOrderFragment.4
        }.getType()));
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f35874h = baseModel.pageCount;
            m36821a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            C10650ay.m36467a(baseModel.msg);
            this.f35868b.mo33366c();
            this.f35868b.mo33363d();
            if (!NetworkUtils.isConnected(this.mContext)) {
                this.f35876j.showNetError();
            } else {
                this.f35876j.showEmpty();
            }
        }
        return super.handleResponseError(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f35872f = 1;
        this.f35875i = false;
        m36823a(this.f35872f, this.f35873g, this.f35878l, this.f35877k);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f35872f;
        if (i < this.f35874h) {
            this.f35872f = i + 1;
            m36823a(this.f35872f, this.f35873g, this.f35878l, this.f35877k);
            this.f35875i = true;
            return;
        }
        this.f35868b.mo33328t(true);
    }

    /* renamed from: a */
    public void m36821a(ArrayList<OrderFeedbackBean> arrayList) {
        this.f35868b.mo33366c();
        this.f35868b.mo33363d();
        if (this.f35875i) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f35870d.addAll(arrayList);
            }
            this.f35875i = false;
        } else {
            this.f35870d.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                this.f35876j.showEmpty();
                return;
            } else {
                this.f35870d.addAll(arrayList);
                this.f35876j.showLoadSuccess();
            }
        }
        this.f35871e.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_feedback_qa;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35868b = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
    }
}
