package com.one.cucumber.p292ui.topic;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.danikula.videocache.p155g.C4450b;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.CommunityHomeAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.topic.TopicDetailsFragment */
/* loaded from: classes4.dex */
public class TopicDetailsFragment extends BaseRecyclerViewFragment {

    /* renamed from: b */
    private CommunityHomeAdapter f34237b;

    /* renamed from: c */
    private RecyclerView f34238c;

    /* renamed from: d */
    private Gloading.Holder f34239d;

    /* renamed from: a */
    private final ArrayList<CommunityBean> f34236a = new ArrayList<>();

    /* renamed from: e */
    private int f34240e = 1;

    /* renamed from: f */
    private int f34241f = -1;

    /* renamed from: g */
    private int f34242g = -1;

    /* renamed from: h */
    private int f34243h = 1;

    /* renamed from: i */
    private int f34244i = 1;

    /* renamed from: a */
    public static TopicDetailsFragment m37926a(int i, int i2) {
        TopicDetailsFragment topicDetailsFragment = new TopicDetailsFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("topic_id", i);
        bundle.putInt(TopicDetailsActivity.f34215d, i2);
        topicDetailsFragment.setArguments(bundle);
        return topicDetailsFragment;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_topic_detail;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34238c = (RecyclerView) findViewById(C8607R.C8610id.recycler_topic_detail);
        this.refreshLayout = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f34244i = getArguments().getInt("topic_id");
            this.f34243h = getArguments().getInt(TopicDetailsActivity.f34215d);
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f34239d = Gloading.getDefault().wrap(super.onCreateView(layoutInflater, viewGroup, bundle)).withRetry(new Runnable() { // from class: com.one.cucumber.ui.topic.-$$Lambda$TopicDetailsFragment$C7_-GTs2vOSP_sZ-ez-CCLs729g
            @Override // java.lang.Runnable
            public final void run() {
                TopicDetailsFragment.this.m37920b();
            }
        });
        this.f34239d.showLoading();
        m37928a();
        refresh();
        return this.f34239d.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m37920b() {
        this.f34239d.showLoading();
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        m37927a(this.f34240e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f34240e = 1;
        m37927a(this.f34240e);
    }

    /* renamed from: a */
    private void m37928a() {
        this.f34238c.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.f34237b = new CommunityHomeAdapter(getActivity());
        this.f34238c.setAdapter(this.f34237b);
        this.f34238c.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.ui.topic.TopicDetailsFragment.1
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                TopicDetailsFragment.this.m37919b(i);
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }
        });
    }

    /* renamed from: a */
    private void m37927a(int i) {
        C8940b.m41306a(C8915i.f29306dP, CommunityBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41250a("topicId", Integer.valueOf(this.f34244i)).m41250a("orderType", Integer.valueOf(this.f34243h)).m41245c(2).m41253a(new RequestCallback<CommunityBean>() { // from class: com.one.cucumber.ui.topic.TopicDetailsFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommunityBean> baseModel2, boolean z) {
                TopicDetailsFragment.this.hideWaitingDialog();
                TopicDetailsFragment.this.f34239d.showLoadSuccess();
                TopicDetailsFragment.this.m37925a(baseModel2);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (TopicDetailsFragment.this.f34240e != 1) {
                    return;
                }
                if (!C4450b.m55742c(TopicDetailsFragment.this.mContext)) {
                    TopicDetailsFragment.this.f34239d.showNetError();
                } else {
                    TopicDetailsFragment.this.f34239d.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.network_not_work, C8607R.string.txt_restart_player);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                TopicDetailsFragment.this.refreshLayout.mo33363d();
                TopicDetailsFragment.this.refreshLayout.mo33366c();
                TopicDetailsFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m37925a(BaseModel2<CommunityBean> baseModel2) {
        ArrayList<CommunityBean> arrayList = baseModel2.dataList;
        this.f34239d.showLoadSuccess();
        if (arrayList != null && arrayList.size() != 0) {
            if (this.f34240e == 1) {
                this.f34236a.clear();
            }
            this.f34236a.addAll(arrayList);
            if (arrayList.size() < 10) {
                this.refreshLayout.mo33328t(true);
            } else {
                this.f34240e++;
                this.refreshLayout.mo33328t(false);
            }
            this.f34237b.m41959b(this.f34236a);
            this.f34237b.notifyDataSetChanged();
        } else if (this.f34240e == 1) {
            this.f34239d.showEmpty();
        } else {
            this.refreshLayout.mo33328t(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m37919b(final int i) {
        this.f34238c.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.topic.-$$Lambda$TopicDetailsFragment$gbvGg71b4YdkJqAYqkH26iADoII
            @Override // java.lang.Runnable
            public final void run() {
                TopicDetailsFragment.this.m37917c(i);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m37917c(int i) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f34238c.getLayoutManager();
        int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (findFirstCompletelyVisibleItemPosition >= 0 && findLastCompletelyVisibleItemPosition <= this.f34236a.size()) {
            try {
                CommunityBean communityBean = (CommunityBean) this.f34236a.get(findFirstCompletelyVisibleItemPosition).getData();
                if (communityBean.getType() != 2) {
                    if (communityBean.getType() != 4) {
                        return;
                    }
                }
            } catch (Exception unused) {
            }
            if (i != 0) {
                return;
            }
            if (findFirstCompletelyVisibleItemPosition != this.f34241f || this.f34242g != findLastCompletelyVisibleItemPosition) {
                this.f34241f = findFirstCompletelyVisibleItemPosition;
                this.f34242g = findLastCompletelyVisibleItemPosition;
                int i2 = findFirstCompletelyVisibleItemPosition - 1;
                if (i2 >= 0 && this.f34236a.get(i2) != null && (this.f34236a.get(i2).getType() == 2 || this.f34236a.get(i2).getType() == 4)) {
                    this.f34236a.get(i2).setShowGif(false);
                    this.f34237b.notifyItemChanged(i2);
                }
                if (this.f34236a.size() >= 1 && this.f34236a.get(findFirstCompletelyVisibleItemPosition) != null && (this.f34236a.get(findFirstCompletelyVisibleItemPosition).getType() == 2 || this.f34236a.get(findFirstCompletelyVisibleItemPosition).getType() == 4)) {
                    this.f34236a.get(findFirstCompletelyVisibleItemPosition).setShowGif(true);
                    this.f34237b.notifyItemChanged(findFirstCompletelyVisibleItemPosition);
                }
                int i3 = findFirstCompletelyVisibleItemPosition + 1;
                if (i3 < this.f34236a.size() && this.f34236a.get(i3) != null) {
                    if (this.f34236a.get(i3).getType() == 2 || this.f34236a.get(i3).getType() == 4) {
                        this.f34236a.get(i3).setShowGif(false);
                        this.f34237b.notifyItemChanged(i3);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m37921a(boolean z) {
        if (this.refreshLayout != null) {
            this.refreshLayout.mo33364c(z);
        }
    }
}
