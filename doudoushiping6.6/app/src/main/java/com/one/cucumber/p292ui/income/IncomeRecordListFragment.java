package com.one.cucumber.p292ui.income;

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
import com.one.cucumber.entity.IncomeRecordBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10650ay;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.income.IncomeRecordListFragment */
/* loaded from: classes4.dex */
public class IncomeRecordListFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private static final int f31861a = 1;

    /* renamed from: b */
    private AbstractC11536j f31862b;

    /* renamed from: c */
    private View f31863c;

    /* renamed from: d */
    private List<IncomeRecordBean> f31864d;

    /* renamed from: e */
    private BaseQuickAdapter<IncomeRecordBean, BaseViewHolder> f31865e;

    /* renamed from: f */
    private int f31866f = 1;

    /* renamed from: g */
    private int f31867g = 10;

    /* renamed from: h */
    private int f31868h = 0;

    /* renamed from: i */
    private boolean f31869i = false;

    /* renamed from: j */
    private Gloading.Holder f31870j;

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
        this.f31863c = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f31862b = (SmartRefreshLayout) this.f31863c.findViewById(C8607R.C8610id.refreshLayout);
        this.recyclerView.setBackgroundColor(getResources().getColor(C8607R.color.color_f4f4f4));
        this.f31864d = new ArrayList();
        this.f31865e = new BaseQuickAdapter<IncomeRecordBean, BaseViewHolder>(C8607R.C8611layout.item_income_record_list, this.f31864d) { // from class: com.one.cucumber.ui.income.IncomeRecordListFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, IncomeRecordBean incomeRecordBean) {
                baseViewHolder.setText(C8607R.C8610id.withdraw_type, incomeRecordBean.getTitle());
                baseViewHolder.setText(C8607R.C8610id.tv_order_coins, incomeRecordBean.getDetail());
                baseViewHolder.setText(C8607R.C8610id.tv_time, incomeRecordBean.getTrade_time());
                baseViewHolder.setText(C8607R.C8610id.tv_coin_number, incomeRecordBean.getCukeCoin());
            }
        };
        this.f31865e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.income.IncomeRecordListFragment.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                IncomeRecordDetailActivity.m39858a(IncomeRecordListFragment.this.mContext, ((IncomeRecordBean) IncomeRecordListFragment.this.f31864d.get(i)).getId());
            }
        });
        this.recyclerView.setAdapter(this.f31865e);
        this.f31870j = Gloading.getDefault().wrap(this.f31863c).withRetry(new Runnable() { // from class: com.one.cucumber.ui.income.IncomeRecordListFragment.3
            @Override // java.lang.Runnable
            public void run() {
                IncomeRecordListFragment incomeRecordListFragment = IncomeRecordListFragment.this;
                incomeRecordListFragment.m39854a(incomeRecordListFragment.f31866f, IncomeRecordListFragment.this.f31867g);
            }
        });
        this.f31870j.showLoading();
        m39854a(this.f31866f, this.f31867g);
        return this.f31870j.getWrapper();
    }

    /* renamed from: a */
    public void m39854a(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29272ci);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<IncomeRecordBean>>() { // from class: com.one.cucumber.ui.income.IncomeRecordListFragment.4
        }.getType()));
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f31868h = baseModel.pageCount;
            m39852a((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f31862b.mo33366c();
            this.f31862b.mo33363d();
            this.f31870j.showEmpty();
            C10650ay.m36467a(baseModel.msg);
        }
        return super.handleResponseError(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f31866f = 1;
        this.f31869i = false;
        m39854a(this.f31866f, this.f31867g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f31866f;
        if (i < this.f31868h) {
            this.f31866f = i + 1;
            m39854a(this.f31866f, this.f31867g);
            this.f31869i = true;
            return;
        }
        this.f31862b.mo33328t(true);
    }

    /* renamed from: a */
    public void m39852a(ArrayList<IncomeRecordBean> arrayList) {
        this.f31862b.mo33366c();
        this.f31862b.mo33363d();
        if (this.f31869i) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f31864d.addAll(arrayList);
            }
            this.f31869i = false;
        } else {
            this.f31864d.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                this.f31870j.showEmpty();
                return;
            }
            this.f31864d.addAll(arrayList);
        }
        this.f31865e.notifyDataSetChanged();
        this.f31870j.showLoadSuccess();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_income_record_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31862b = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
    }
}
