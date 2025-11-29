package com.one.cucumber.p292ui.income;

import android.content.res.Resources;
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
import com.one.cucumber.entity.CashWithdrawRecordBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10724x;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.income.CashWithdrawalListFragment */
/* loaded from: classes4.dex */
public class CashWithdrawalListFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private static final int f31832a = 1;

    /* renamed from: b */
    private AbstractC11536j f31833b;

    /* renamed from: c */
    private View f31834c;

    /* renamed from: d */
    private List<CashWithdrawRecordBean> f31835d;

    /* renamed from: e */
    private BaseQuickAdapter<CashWithdrawRecordBean, BaseViewHolder> f31836e;

    /* renamed from: f */
    private int f31837f = 1;

    /* renamed from: g */
    private int f31838g = 10;

    /* renamed from: h */
    private int f31839h = 0;

    /* renamed from: i */
    private boolean f31840i = false;

    /* renamed from: j */
    private Gloading.Holder f31841j;

    /* renamed from: k */
    private AbstractC9536a f31842k;

    /* renamed from: com.one.cucumber.ui.income.CashWithdrawalListFragment$a */
    /* loaded from: classes4.dex */
    public interface AbstractC9536a {
        /* renamed from: a */
        void mo39438a(CashWithdrawRecordBean cashWithdrawRecordBean);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        getActivity().getWindow().setSoftInputMode(32);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f31834c = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f31833b = (SmartRefreshLayout) this.f31834c.findViewById(C8607R.C8610id.refreshLayout);
        this.f31835d = new ArrayList();
        this.f31836e = new BaseQuickAdapter<CashWithdrawRecordBean, BaseViewHolder>(C8607R.C8611layout.item_cash_withdrawal_list, this.f31835d) { // from class: com.one.cucumber.ui.income.CashWithdrawalListFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, CashWithdrawRecordBean cashWithdrawRecordBean) {
                int i;
                Resources resources;
                baseViewHolder.setText(C8607R.C8610id.withdraw_type, cashWithdrawRecordBean.getDescs());
                int i2 = C8607R.C8610id.img_withdrawal_type;
                if (cashWithdrawRecordBean.getWithdraw_type() == 1) {
                    resources = CashWithdrawalListFragment.this.getResources();
                    i = C8607R.C8609drawable.list_ailpay;
                } else {
                    resources = CashWithdrawalListFragment.this.getResources();
                    i = C8607R.C8609drawable.list_bank;
                }
                baseViewHolder.setImageDrawable(i2, resources.getDrawable(i));
                int i3 = C8607R.C8610id.tv_name;
                baseViewHolder.setText(i3, C10724x.m35991b(cashWithdrawRecordBean.getWithdraw_account()) + cashWithdrawRecordBean.getWithdraw_account_name());
                baseViewHolder.setText(C8607R.C8610id.tv_time, cashWithdrawRecordBean.getCreate_time());
                int i4 = C8607R.C8610id.tv_coin_number;
                baseViewHolder.setText(i4, C10724x.m35998a(Double.valueOf(cashWithdrawRecordBean.getOrder_money())) + "元");
                int withdraw_status = cashWithdrawRecordBean.getWithdraw_status();
                if (withdraw_status == -3 || withdraw_status == -2) {
                    baseViewHolder.setText(C8607R.C8610id.tv_order_state, CashWithdrawalListFragment.this.getResources().getString(C8607R.string.cash_withdrawal_failure));
                    baseViewHolder.setTextColor(C8607R.C8610id.tv_order_state, CashWithdrawalListFragment.this.getResources().getColor(C8607R.color.remind));
                } else if (withdraw_status == -1) {
                    baseViewHolder.setText(C8607R.C8610id.tv_order_state, "审核失败");
                    baseViewHolder.setTextColor(C8607R.C8610id.tv_order_state, CashWithdrawalListFragment.this.getResources().getColor(C8607R.color.remind));
                } else if (withdraw_status == 1 || withdraw_status == 2) {
                    baseViewHolder.setText(C8607R.C8610id.tv_order_state, CashWithdrawalListFragment.this.getResources().getString(C8607R.string.order_under_review));
                    baseViewHolder.setTextColor(C8607R.C8610id.tv_order_state, CashWithdrawalListFragment.this.getResources().getColor(C8607R.color.blue));
                } else if (withdraw_status == 3) {
                    baseViewHolder.setText(C8607R.C8610id.tv_order_state, CashWithdrawalListFragment.this.getResources().getString(C8607R.string.payment_processing));
                    baseViewHolder.setTextColor(C8607R.C8610id.tv_order_state, CashWithdrawalListFragment.this.getResources().getColor(C8607R.color.blue));
                } else if (withdraw_status == 4) {
                    baseViewHolder.setTextColor(C8607R.C8610id.tv_order_state, CashWithdrawalListFragment.this.getResources().getColor(C8607R.color.green));
                    baseViewHolder.setText(C8607R.C8610id.tv_order_state, CashWithdrawalListFragment.this.getResources().getString(C8607R.string.successful_withdrawals));
                }
            }
        };
        this.f31836e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.income.CashWithdrawalListFragment.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (CashWithdrawalListFragment.this.f31842k != null) {
                    CashWithdrawalListFragment.this.f31842k.mo39438a((CashWithdrawRecordBean) CashWithdrawalListFragment.this.f31835d.get(i));
                } else {
                    CashWithdrawalDetailActivity.m39872a(CashWithdrawalListFragment.this.mContext, ((CashWithdrawRecordBean) CashWithdrawalListFragment.this.f31835d.get(i)).getId(), false);
                }
            }
        });
        this.recyclerView.setAdapter(this.f31836e);
        this.f31841j = Gloading.getDefault().wrap(this.f31834c).withRetry(new Runnable() { // from class: com.one.cucumber.ui.income.CashWithdrawalListFragment.3
            @Override // java.lang.Runnable
            public void run() {
                CashWithdrawalListFragment cashWithdrawalListFragment = CashWithdrawalListFragment.this;
                cashWithdrawalListFragment.m39867a(cashWithdrawalListFragment.f31837f, CashWithdrawalListFragment.this.f31838g);
            }
        });
        this.f31841j.showLoading();
        m39867a(this.f31837f, this.f31838g);
        return this.f31841j.getWrapper();
    }

    /* renamed from: a */
    public void m39867a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29273cj);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<CashWithdrawRecordBean>>() { // from class: com.one.cucumber.ui.income.CashWithdrawalListFragment.4
        }.getType()));
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f31839h = baseModel.pageCount;
            m39865a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f31833b.mo33366c();
            this.f31833b.mo33363d();
            this.f31841j.showEmpty();
            C10650ay.m36467a(baseModel.msg);
        }
        return super.handleResponseError(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f31837f = 1;
        this.f31840i = false;
        m39867a(this.f31837f, this.f31838g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f31837f;
        if (i < this.f31839h) {
            this.f31837f = i + 1;
            m39867a(this.f31837f, this.f31838g);
            this.f31840i = true;
            return;
        }
        this.f31833b.mo33328t(true);
    }

    /* renamed from: a */
    public void m39865a(ArrayList<CashWithdrawRecordBean> arrayList) {
        this.f31833b.mo33366c();
        this.f31833b.mo33363d();
        if (this.f31840i) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f31835d.addAll(arrayList);
            }
            this.f31840i = false;
        } else {
            this.f31835d.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                this.f31841j.showEmpty();
                return;
            }
            this.f31835d.addAll(arrayList);
        }
        this.f31836e.notifyDataSetChanged();
        this.f31841j.showLoadSuccess();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_income_record_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31833b = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
    }

    public void setOnItemClickListener(AbstractC9536a aVar) {
        this.f31842k = aVar;
    }
}
