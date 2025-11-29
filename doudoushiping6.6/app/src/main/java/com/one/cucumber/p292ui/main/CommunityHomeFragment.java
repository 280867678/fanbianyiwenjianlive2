package com.one.cucumber.p292ui.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.danikula.videocache.p155g.C4450b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8614a;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.CommunityHomeAdapter;
import com.one.cucumber.adapter.CommunityTitleTopListAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.entity.TopicBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.CommunitySecondLevelStartMovActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.MarqueeView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.http.RequestParams;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.CommunityHomeFragment */
/* loaded from: classes4.dex */
public class CommunityHomeFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private ArrayList<CommunityBean> f32247a;

    /* renamed from: b */
    private CommunityHomeAdapter f32248b;

    /* renamed from: c */
    private RecyclerView f32249c;

    /* renamed from: d */
    private SmartRefreshLayout f32250d;

    /* renamed from: e */
    private Gloading.Holder f32251e;

    /* renamed from: f */
    private List<ShortVideoBean> f32252f;

    /* renamed from: l */
    private ImageView f32258l;

    /* renamed from: m */
    private ImageView f32259m;

    /* renamed from: n */
    private ImageView f32260n;

    /* renamed from: o */
    private ImageView f32261o;

    /* renamed from: p */
    private ImageView f32262p;

    /* renamed from: q */
    private MarqueeView f32263q;

    /* renamed from: r */
    private ImageView f32264r;

    /* renamed from: s */
    private RelativeLayout f32265s;

    /* renamed from: t */
    private boolean f32266t;

    /* renamed from: u */
    private RecyclerView f32267u;

    /* renamed from: v */
    private CommunityTitleTopListAdapter f32268v;

    /* renamed from: w */
    private RelativeLayout f32269w;

    /* renamed from: g */
    private boolean f32253g = false;

    /* renamed from: h */
    private int f32254h = 1;

    /* renamed from: i */
    private int f32255i = -1;

    /* renamed from: j */
    private int f32256j = -1;

    /* renamed from: k */
    private List<Integer> f32257k = new ArrayList();

    /* renamed from: x */
    private boolean f32270x = false;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_community_home;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32269w = (RelativeLayout) findViewById(C8607R.C8610id.rl_topic);
        this.f32267u = (RecyclerView) findViewById(C8607R.C8610id.rv_topic_list);
        this.f32265s = (RelativeLayout) findViewById(C8607R.C8610id.rl_bottom_marquee);
        this.f32264r = (ImageView) findViewById(C8607R.C8610id.img_close_marquee);
        this.f32263q = (MarqueeView) findViewById(C8607R.C8610id.marqueeView);
        this.f32249c = (RecyclerView) findViewById(C8607R.C8610id.recycler_community_home);
        this.f32250d = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f32250d.mo33330r(true);
        this.f32258l = (ImageView) findViewById(C8607R.C8610id.img_title_graphic);
        this.f32259m = (ImageView) findViewById(C8607R.C8610id.img_title_gif);
        this.f32260n = (ImageView) findViewById(C8607R.C8610id.img_title_start);
        this.f32261o = (ImageView) findViewById(C8607R.C8610id.img_title_beg_number);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_close, C8607R.C8610id.ll_upload, C8607R.C8610id.img_title_graphic, C8607R.C8610id.img_title_gif, C8607R.C8610id.img_title_start, C8607R.C8610id.img_title_beg_number, C8607R.C8610id.img_close_marquee, C8607R.C8610id.img_title_short_essay);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_close) {
            C8614a.f27781a = false;
        } else if (view.getId() == C8607R.C8610id.ll_upload) {
            C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29936k);
            C10680c.m36343a((Activity) getActivity(), (Fragment) this);
        } else if (view.getId() == C8607R.C8610id.img_title_start) {
            CommunitySecondLevelStartMovActivity.m37556a(getActivity(), 4);
        } else if (view.getId() == C8607R.C8610id.img_title_graphic) {
            CommunitySecondLevelStartMovActivity.m37556a(getActivity(), 2);
        } else if (view.getId() == C8607R.C8610id.img_title_gif) {
            CommunitySecondLevelStartMovActivity.m37556a(getActivity(), 3);
        } else if (view.getId() == C8607R.C8610id.img_title_beg_number) {
            CommunitySecondLevelStartMovActivity.m37556a(getActivity(), 5);
        } else if (view.getId() == C8607R.C8610id.img_close_marquee) {
            this.f32263q.m35266b();
            this.f32265s.setVisibility(8);
        } else if (view.getId() == C8607R.C8610id.img_title_short_essay) {
            CommunitySecondLevelStartMovActivity.m37556a(getActivity(), 6);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(getContext(), intent, i, i2);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f32251e = Gloading.getDefault().wrap(super.onCreateView(layoutInflater, viewGroup, bundle)).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$CommunityHomeFragment$ajUu4UQ4MMl5MMDwgU4__podfeg
            @Override // java.lang.Runnable
            public final void run() {
                CommunityHomeFragment.this.m39606e();
            }
        });
        this.f32250d.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.-$$Lambda$CommunityHomeFragment$yycbkllwRj-BpFZU77-AAN1LG4Y
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                CommunityHomeFragment.this.m39615a(jVar);
            }
        });
        this.f32251e.showLoading();
        m39624a();
        m39616a(this.f32263q);
        refresh();
        return this.f32251e.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m39606e() {
        this.f32251e.showLoading();
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39615a(AbstractC11536j jVar) {
        refresh();
    }

    /* renamed from: a */
    private void m39616a(MarqueeView marqueeView) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("社区是福利集合地，所有内容观看不需要扣次数，下载不需要VIP特权哟～");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        marqueeView.setLayoutManager(linearLayoutManager);
        MarqueeView.InnerAdapter innerAdapter = new MarqueeView.InnerAdapter(arrayList, this.mContext);
        innerAdapter.m35264a(12, true);
        marqueeView.setAdapter(innerAdapter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        this.f32254h++;
        this.f32270x = true;
        m39623a(this.f32254h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f32270x = false;
        this.f32257k.clear();
        this.f32254h = 1;
        this.f32250d.mo33368b(true);
        m39623a(this.f32254h);
        m39608d();
    }

    /* renamed from: a */
    private void m39624a() {
        this.f32247a = new ArrayList<>();
        this.f32249c.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.f32248b = new CommunityHomeAdapter(getActivity());
        this.f32249c.setAdapter(this.f32248b);
        this.f32249c.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.ui.main.CommunityHomeFragment.1
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                CommunityHomeFragment.this.m39613b(i);
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }
        });
        this.f32267u.setLayoutManager(new GridLayoutManager(this.mContext, 2, 1, false));
        this.f32268v = new CommunityTitleTopListAdapter(getActivity());
        this.f32267u.setAdapter(this.f32268v);
    }

    /* renamed from: b */
    private void m39614b() {
        if (!this.f32253g && this.f32252f == null) {
            this.f32253g = true;
            C8940b.m41304b(C8915i.f29341dy, ShortVideoBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, (Object) 1).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41253a(new RequestCallback<ShortVideoBean>() { // from class: com.one.cucumber.ui.main.CommunityHomeFragment.2
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<ShortVideoBean> baseModel2, boolean z) {
                    if (baseModel2 != null) {
                        CommunityHomeFragment.this.f32252f = baseModel2.dataList;
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    CommunityHomeFragment.this.f32253g = false;
                    CommunityHomeFragment.this.m39611c();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m39611c() {
        ArrayList<CommunityBean> arrayList = this.f32247a;
        if (arrayList != null && arrayList.size() >= 5 && this.f32252f != null) {
            CommunityBean communityBean = new CommunityBean();
            communityBean.setTitle("精选视频");
            communityBean.setType(100);
            communityBean.setData(this.f32252f);
            this.f32247a.add(4, communityBean);
            this.f32248b.m41959b(this.f32247a);
            this.f32248b.notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    private void m39623a(int i) {
        m39614b();
        C8940b.m41306a(C8915i.f29339dw, CommunityBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41250a("squareType", (Object) 1).m41245c(2).m41253a(new RequestCallback<CommunityBean>() { // from class: com.one.cucumber.ui.main.CommunityHomeFragment.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommunityBean> baseModel2, boolean z) {
                CommunityHomeFragment.this.hideWaitingDialog();
                CommunityHomeFragment.this.f32251e.showLoadSuccess();
                CommunityHomeFragment.this.m39622a(baseModel2);
                if (CommunityHomeFragment.this.f32254h == 1) {
                    CommunityHomeFragment.this.m39611c();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (CommunityHomeFragment.this.f32254h != 1) {
                    return;
                }
                if (!C4450b.m55742c(CommunityHomeFragment.this.mContext)) {
                    CommunityHomeFragment.this.f32251e.showNetError();
                } else {
                    CommunityHomeFragment.this.f32251e.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.network_not_work, C8607R.string.txt_restart_player);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunityHomeFragment.this.refreshLayout.mo33363d();
                CommunityHomeFragment.this.refreshLayout.mo33366c();
                CommunityHomeFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39622a(BaseModel2<CommunityBean> baseModel2) {
        if (baseModel2.dataList.size() < 10) {
            C10624ag.m36660a("AAAAAA", "responseInitData1,触发没有下一页");
            this.refreshLayout.mo33355f();
            this.refreshLayout.mo33328t(true);
        } else {
            C10624ag.m36660a("AAAAAA", "responseInitData1,没有触发没下一页");
            this.refreshLayout.mo33363d();
            this.refreshLayout.mo33328t(false);
        }
        ArrayList arrayList = baseModel2.dataList;
        this.f32251e.showLoadSuccess();
        if (arrayList == null || arrayList.size() == 0) {
            if (this.f32254h == 1) {
                this.f32251e.showEmpty();
            }
            this.f32250d.mo33355f();
            return;
        }
        if (this.f32254h == 1 && !this.f32266t) {
            this.f32265s.setVisibility(0);
            this.f32263q.m35267a();
            this.f32266t = true;
        }
        new ArrayList();
        if (this.f32270x) {
            ArrayList b = this.f32248b.m41962b();
            if (b != null) {
                b.addAll(arrayList);
            }
            this.f32270x = false;
            arrayList = b;
        }
        this.f32247a = arrayList;
        this.f32248b.m41959b(this.f32247a);
        this.f32248b.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39613b(final int i) {
        this.f32249c.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$CommunityHomeFragment$zXnMWf38SjpcoROZUHm72qsiFak
            @Override // java.lang.Runnable
            public final void run() {
                CommunityHomeFragment.this.m39610c(i);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m39610c(int i) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f32249c.getLayoutManager();
        int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (findFirstCompletelyVisibleItemPosition >= 0 && findLastCompletelyVisibleItemPosition <= this.f32247a.size()) {
            try {
                CommunityBean communityBean = (CommunityBean) this.f32247a.get(findFirstCompletelyVisibleItemPosition).getData();
                if (communityBean.getType() != 2) {
                    if (communityBean.getType() != 4) {
                        return;
                    }
                }
            } catch (Exception unused) {
            }
            C10624ag.m36660a("DDDDDDDDDDDD", "setGifLogic: 1111111111,newState=" + i + C16737c.f52602r);
            if (i != 0) {
                return;
            }
            if (findFirstCompletelyVisibleItemPosition != this.f32255i || this.f32256j != findLastCompletelyVisibleItemPosition) {
                this.f32255i = findFirstCompletelyVisibleItemPosition;
                this.f32256j = findLastCompletelyVisibleItemPosition;
                int i2 = findFirstCompletelyVisibleItemPosition - 1;
                if (i2 >= 0 && this.f32247a.get(i2) != null && (this.f32247a.get(i2).getType() == 2 || this.f32247a.get(i2).getType() == 4)) {
                    this.f32247a.get(i2).setShowGif(false);
                    this.f32248b.notifyItemChanged(i2);
                }
                if (this.f32247a.size() >= 1 && this.f32247a.get(findFirstCompletelyVisibleItemPosition) != null && (this.f32247a.get(findFirstCompletelyVisibleItemPosition).getType() == 2 || this.f32247a.get(findFirstCompletelyVisibleItemPosition).getType() == 4)) {
                    this.f32247a.get(findFirstCompletelyVisibleItemPosition).setShowGif(true);
                    C10624ag.m36660a("DDDDDDDDDDDD", "firstBean.type=" + this.f32247a.get(findFirstCompletelyVisibleItemPosition).getType() + "setGifLogic: 333333,mShowGifList.size()=" + this.f32257k.size() + ",firstCompletelyVisibleItemPosition=" + findFirstCompletelyVisibleItemPosition);
                    this.f32248b.notifyItemChanged(findFirstCompletelyVisibleItemPosition);
                }
                int i3 = findFirstCompletelyVisibleItemPosition + 1;
                if (i3 < this.f32247a.size() && this.f32247a.get(i3) != null) {
                    if (this.f32247a.get(i3).getType() == 2 || this.f32247a.get(i3).getType() == 4) {
                        this.f32247a.get(i3).setShowGif(false);
                        this.f32248b.notifyItemChanged(i3);
                    }
                }
            }
        }
    }

    /* renamed from: d */
    private void m39608d() {
        C8940b.m41304b(C8915i.f29303dM, TopicBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, (Object) 1).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41253a(new RequestCallback<TopicBean>() { // from class: com.one.cucumber.ui.main.CommunityHomeFragment.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<TopicBean> baseModel2, boolean z) {
                if (baseModel2.dataList == null || baseModel2.dataList.size() <= 0) {
                    CommunityHomeFragment.this.f32269w.setVisibility(8);
                    return;
                }
                CommunityHomeFragment.this.f32269w.setVisibility(0);
                CommunityHomeFragment.this.f32268v.m41894a(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<TopicBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                CommunityHomeFragment.this.f32269w.setVisibility(8);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunityHomeFragment.this.refreshLayout.mo33366c();
                CommunityHomeFragment.this.refreshLayout.mo33363d();
            }
        });
    }
}
