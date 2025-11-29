package com.one.cucumber.agent.agencyPayment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AgentFeedbackBean;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.event.AddAgentFeedbackListEvent;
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

/* loaded from: classes4.dex */
public class AgentMyFeedbackListFragment extends BaseRecyclerViewFragment {
    private static final int REQUEST_INIT = 1;
    private BaseQuickAdapter<AgentFeedbackBean, BaseViewHolder> mAdapter;
    private Gloading.Holder mHolder;
    private List<AgentFeedbackBean> mList;
    private View mView;
    private AbstractC11536j refreshLayout;
    private int page = 1;
    private int pageSize = 20;
    private int pageCount = 0;
    private boolean isLoadMore = false;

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
        this.mView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.refreshLayout = (SmartRefreshLayout) this.mView.findViewById(C8607R.C8610id.refreshLayout);
        this.mList = new ArrayList();
        this.mAdapter = new BaseQuickAdapter<AgentFeedbackBean, BaseViewHolder>(C8607R.C8611layout.item_my_feedback_list, this.mList) { // from class: com.one.cucumber.agent.agencyPayment.AgentMyFeedbackListFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            public void convert(BaseViewHolder baseViewHolder, AgentFeedbackBean agentFeedbackBean) {
                baseViewHolder.setText(C8607R.C8610id.tv_feedback_type, agentFeedbackBean.getProxyFeedType());
                baseViewHolder.setText(C8607R.C8610id.tv_feedback_content, agentFeedbackBean.getFeedbackContent());
                baseViewHolder.setText(C8607R.C8610id.tv_feedback_time, agentFeedbackBean.getFeedbackTime());
                TextView textView = (TextView) baseViewHolder.itemView.findViewById(C8607R.C8610id.tv_feedback_state);
                textView.setText(agentFeedbackBean.getState());
                ImageView imageView = (ImageView) baseViewHolder.itemView.findViewById(C8607R.C8610id.img_state);
                if (!TextUtils.isEmpty(agentFeedbackBean.getState())) {
                    String state = agentFeedbackBean.getState();
                    char c = 65535;
                    int hashCode = state.hashCode();
                    if (hashCode != 22840043) {
                        if (hashCode != 24227234) {
                            if (hashCode == 802570435 && state.equals("无效反馈")) {
                                c = 2;
                            }
                        } else if (state.equals("已解决")) {
                            c = 0;
                        }
                    } else if (state.equals("处理中")) {
                        c = 1;
                    }
                    if (c == 0) {
                        textView.setTextColor(AgentMyFeedbackListFragment.this.getResources().getColor(C8607R.color.color_57C476));
                        imageView.setImageDrawable(AgentMyFeedbackListFragment.this.getResources().getDrawable(C8607R.C8609drawable.icon_agent_state_succeed));
                    } else if (c == 1) {
                        imageView.setImageDrawable(AgentMyFeedbackListFragment.this.getResources().getDrawable(C8607R.C8609drawable.icon_agent_state_processing));
                        textView.setTextColor(AgentMyFeedbackListFragment.this.getResources().getColor(C8607R.color.remind));
                    } else if (c != 2) {
                        imageView.setImageDrawable(AgentMyFeedbackListFragment.this.getResources().getDrawable(C8607R.C8609drawable.icon_agent_state_processing));
                        textView.setTextColor(AgentMyFeedbackListFragment.this.getResources().getColor(C8607R.color.remind));
                    } else {
                        imageView.setImageDrawable(AgentMyFeedbackListFragment.this.getResources().getDrawable(C8607R.C8609drawable.icon_agent_state_invalid));
                        textView.setTextColor(AgentMyFeedbackListFragment.this.getResources().getColor(C8607R.color.desc));
                    }
                }
            }
        };
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.agent.agencyPayment.AgentMyFeedbackListFragment.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                Intent intent = new Intent(AgentMyFeedbackListFragment.this.mContext, AgencyRechargeFeedbackDetailActivity.class);
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("feedbackDetail", (AgentFeedbackBean) AgentMyFeedbackListFragment.this.mList.get(i));
                intent.putExtras(bundle2);
                AgentMyFeedbackListFragment.this.mContext.startActivity(intent);
            }
        });
        this.recyclerView.setAdapter(this.mAdapter);
        requestData(this.page, this.pageSize);
        this.mHolder = Gloading.getDefault().wrap(this.mView).withRetry(new Runnable() { // from class: com.one.cucumber.agent.agencyPayment.AgentMyFeedbackListFragment.3
            @Override // java.lang.Runnable
            public void run() {
                AgentMyFeedbackListFragment agentMyFeedbackListFragment = AgentMyFeedbackListFragment.this;
                agentMyFeedbackListFragment.requestData(agentMyFeedbackListFragment.page, AgentMyFeedbackListFragment.this.pageSize);
            }
        });
        this.mHolder.showLoading();
        return this.mHolder.getWrapper();
    }

    public void requestData(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29194bJ);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<AgentFeedbackBean>>() { // from class: com.one.cucumber.agent.agencyPayment.AgentMyFeedbackListFragment.4
        }.getType()));
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.pageCount = baseModel.pageCount;
            responseData((ArrayList) baseModel.obj);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        hideWaitingDialog();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.refreshLayout.mo33366c();
            this.refreshLayout.mo33363d();
            this.mHolder.showEmpty();
            C10650ay.m36467a(baseModel.msg);
        }
        return super.handleResponseError(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.page = 1;
        this.isLoadMore = false;
        requestData(this.page, this.pageSize);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.page;
        if (i < this.pageCount) {
            this.page = i + 1;
            requestData(this.page, this.pageSize);
            this.isLoadMore = true;
            return;
        }
        this.refreshLayout.mo33328t(true);
    }

    public void responseData(ArrayList<AgentFeedbackBean> arrayList) {
        this.refreshLayout.mo33366c();
        this.refreshLayout.mo33363d();
        if (this.isLoadMore) {
            if (arrayList != null && !arrayList.isEmpty()) {
                this.mList.addAll(arrayList);
            }
            this.isLoadMore = false;
        } else {
            this.mList.clear();
            if (arrayList == null || arrayList.isEmpty()) {
                this.mHolder.showEmpty();
                return;
            }
            this.mList.addAll(arrayList);
        }
        this.mAdapter.notifyDataSetChanged();
        this.mHolder.showLoadSuccess();
    }

    public void onEventMainThread(AddAgentFeedbackListEvent addAgentFeedbackListEvent) {
        AgentFeedbackBean agentFeedbackBean = addAgentFeedbackListEvent.agentFeedbackBean;
        if (agentFeedbackBean != null) {
            this.mAdapter.addData(0, (int) agentFeedbackBean);
            this.mAdapter.notifyDataSetChanged();
            this.mHolder.showLoadSuccess();
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_agency_feedback_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.refreshLayout = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
    }
}
