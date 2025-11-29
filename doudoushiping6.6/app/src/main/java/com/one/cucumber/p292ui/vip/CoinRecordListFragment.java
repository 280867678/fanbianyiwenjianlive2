package com.one.cucumber.p292ui.vip;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.UserCoinRecordBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.vip.CoinRecordListFragment */
/* loaded from: classes4.dex */
public class CoinRecordListFragment extends BaseRecyclerViewFragment {

    /* renamed from: j */
    private static final int f35847j = 1;

    /* renamed from: a */
    RecyclerView f35848a;

    /* renamed from: c */
    private AbstractC11536j f35850c;

    /* renamed from: d */
    private View f35851d;

    /* renamed from: h */
    private Gloading.Holder f35855h;

    /* renamed from: i */
    private BaseQuickAdapter f35856i;

    /* renamed from: e */
    private int f35852e = 1;

    /* renamed from: f */
    private int f35853f = 0;

    /* renamed from: g */
    private boolean f35854g = false;

    /* renamed from: b */
    ArrayList<UserCoinRecordBean> f35849b = new ArrayList<>();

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
        this.f35851d = super.onCreateView(layoutInflater, viewGroup, bundle);
        m36828a();
        this.f35855h = Gloading.getDefault().wrap(this.f35851d).withRetry(new Runnable() { // from class: com.one.cucumber.ui.vip.CoinRecordListFragment.1
            @Override // java.lang.Runnable
            public void run() {
                CoinRecordListFragment.this.m36827a(1);
            }
        });
        m36827a(this.f35852e);
        this.f35855h.showLoading();
        return this.f35855h.getWrapper();
    }

    /* renamed from: a */
    public void m36828a() {
        this.f35856i = new BaseQuickAdapter<UserCoinRecordBean, BaseViewHolder>(C8607R.C8611layout.item_user_coin_record, this.f35849b) { // from class: com.one.cucumber.ui.vip.CoinRecordListFragment.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, UserCoinRecordBean userCoinRecordBean) {
                baseViewHolder.setText(C8607R.C8610id.tv_price, userCoinRecordBean.getAmountTotal());
                baseViewHolder.setText(C8607R.C8610id.tv_content, userCoinRecordBean.getDescs());
                baseViewHolder.setText(C8607R.C8610id.tv_date, userCoinRecordBean.getCreateTime());
                int i = C8607R.C8610id.tv_number;
                baseViewHolder.setText(i, "流水号：" + userCoinRecordBean.getOrderNo() + "");
                baseViewHolder.setVisible(C8607R.C8610id.line, true);
                if (userCoinRecordBean.getConsumeDetail() == null || userCoinRecordBean.getConsumeDetail().size() == 0) {
                    baseViewHolder.setGone(C8607R.C8610id.rl_total1, false);
                    baseViewHolder.setGone(C8607R.C8610id.rl_total2, false);
                    baseViewHolder.setGone(C8607R.C8610id.rl_total3, false);
                    baseViewHolder.setGone(C8607R.C8610id.rl_total4, false);
                    return;
                }
                for (int i2 = 0; i2 < userCoinRecordBean.getConsumeDetail().size(); i2++) {
                    if (i2 == 0) {
                        baseViewHolder.setVisible(C8607R.C8610id.rl_total1, true);
                        baseViewHolder.setText(C8607R.C8610id.tv_total_name1, userCoinRecordBean.getConsumeDetail().get(i2).getAccountName());
                        baseViewHolder.setText(C8607R.C8610id.tv_total1, userCoinRecordBean.getConsumeDetail().get(i2).getAmount());
                    } else if (i2 == 1) {
                        baseViewHolder.setVisible(C8607R.C8610id.rl_total2, true);
                        baseViewHolder.setText(C8607R.C8610id.tv_total_name2, userCoinRecordBean.getConsumeDetail().get(i2).getAccountName());
                        baseViewHolder.setText(C8607R.C8610id.tv_total2, userCoinRecordBean.getConsumeDetail().get(i2).getAmount());
                    } else if (i2 == 2) {
                        baseViewHolder.setVisible(C8607R.C8610id.rl_total3, true);
                        baseViewHolder.setText(C8607R.C8610id.tv_total_name3, userCoinRecordBean.getConsumeDetail().get(i2).getAccountName());
                        baseViewHolder.setText(C8607R.C8610id.tv_total3, userCoinRecordBean.getConsumeDetail().get(i2).getAmount());
                    } else if (i2 == 3) {
                        baseViewHolder.setVisible(C8607R.C8610id.rl_total4, true);
                        baseViewHolder.setText(C8607R.C8610id.tv_total_name4, userCoinRecordBean.getConsumeDetail().get(i2).getAccountName());
                        baseViewHolder.setText(C8607R.C8610id.tv_total4, userCoinRecordBean.getConsumeDetail().get(i2).getAmount());
                    }
                }
            }
        };
        this.f35848a.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.f35848a.setAdapter(this.f35856i);
    }

    /* renamed from: a */
    public void m36827a(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29284cu);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, 10);
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<UserCoinRecordBean>>() { // from class: com.one.cucumber.ui.vip.CoinRecordListFragment.3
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
            this.f35853f = baseModel.pageCount;
            m36826a((ArrayList) baseModel.obj);
        }
    }

    /* renamed from: a */
    public void m36826a(ArrayList<UserCoinRecordBean> arrayList) {
        this.f35850c.mo33366c();
        this.f35850c.mo33363d();
        if (this.f35854g) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f35849b.addAll(arrayList);
                this.f35855h.showLoadSuccess();
            }
            this.f35854g = false;
        } else {
            this.f35849b.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                this.f35855h.showEmpty();
                return;
            } else {
                this.f35849b.addAll(arrayList);
                this.f35855h.showLoadSuccess();
            }
        }
        this.f35856i.notifyDataSetChanged();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        if (!NetworkUtils.isConnected(this.mContext)) {
            this.f35855h.showNetError();
        } else {
            this.f35855h.showEmpty();
        }
        return super.handleResponseError(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f35852e = 1;
        this.f35854g = false;
        m36827a(this.f35852e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f35852e;
        if (i < this.f35853f) {
            this.f35852e = i + 1;
            m36827a(this.f35852e);
            this.f35854g = true;
            return;
        }
        this.f35850c.mo33328t(true);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_recharge_record;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35848a = (RecyclerView) findViewById(C8607R.C8610id.pay_record_recycler);
        this.f35850c = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
    }
}
