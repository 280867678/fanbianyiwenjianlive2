package com.one.cucumber.p292ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.design.widget.CoordinatorLayout;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.danikula.videocache.p155g.C4450b;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.CommunityHomeAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p292ui.video.CommunitySecondLevelStartMovActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10680c;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.http.RequestParams;
import com.xiaomi.mipush.sdk.C16737c;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.CommunitySecondLevelStartMovFragment */
/* loaded from: classes4.dex */
public class CommunitySecondLevelStartMovFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private ArrayList<CommunityBean> f32301a;

    /* renamed from: b */
    private CommunityHomeAdapter f32302b;

    /* renamed from: c */
    private RecyclerView f32303c;

    /* renamed from: d */
    private SmartRefreshLayout f32304d;

    /* renamed from: e */
    private Gloading.Holder f32305e;

    /* renamed from: f */
    private int f32306f;

    /* renamed from: j */
    private int f32310j;

    /* renamed from: k */
    private TextView f32311k;

    /* renamed from: l */
    private ImageView f32312l;

    /* renamed from: m */
    private CoordinatorLayout f32313m;

    /* renamed from: n */
    private RelativeLayout f32314n;

    /* renamed from: o */
    private int f32315o;

    /* renamed from: g */
    private int f32307g = -1;

    /* renamed from: h */
    private int f32308h = -1;

    /* renamed from: i */
    private List<Integer> f32309i = new ArrayList();

    /* renamed from: p */
    private boolean f32316p = false;

    /* renamed from: a */
    public static CommunitySecondLevelStartMovFragment m39583a(int i, int i2) {
        CommunitySecondLevelStartMovFragment communitySecondLevelStartMovFragment = new CommunitySecondLevelStartMovFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("community_type", i);
        bundle.putInt(CommunitySecondLevelStartMovActivity.f34796c, i2);
        communitySecondLevelStartMovFragment.setArguments(bundle);
        return communitySecondLevelStartMovFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f32310j = arguments.getInt("community_type");
        this.f32315o = arguments.getInt(CommunitySecondLevelStartMovActivity.f34796c);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_community_second_level_start_mov;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32314n = (RelativeLayout) findViewById(C8607R.C8610id.rl_title);
        this.f32313m = (CoordinatorLayout) findViewById(C8607R.C8610id.coordinator_layout);
        this.f32303c = (RecyclerView) findViewById(C8607R.C8610id.recycler_community_home);
        this.f32304d = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f32304d.mo33330r(true);
        this.f32311k = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f32312l = (ImageView) findViewById(C8607R.C8610id.img_back);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.img_back && getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(getContext(), intent, i, i2);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f32305e = Gloading.getDefault().wrap(this.f32313m).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$CommunitySecondLevelStartMovFragment$ZCEMkKRTiKqMAbjquMCXt-WIBgM
            @Override // java.lang.Runnable
            public final void run() {
                CommunitySecondLevelStartMovFragment.this.m39577b();
            }
        });
        this.f32304d.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.-$$Lambda$CommunitySecondLevelStartMovFragment$tWRNBeX62ylyKbfgHSqGvKLwi9Q
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                CommunitySecondLevelStartMovFragment.this.m39578a(jVar);
            }
        });
        this.f32305e.showLoading();
        m39585a();
        refresh();
        this.f32303c.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.ui.main.CommunitySecondLevelStartMovFragment.1
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                CommunitySecondLevelStartMovFragment.this.m39576b(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m39577b() {
        this.f32305e.showLoading();
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39578a(AbstractC11536j jVar) {
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        this.f32306f++;
        this.f32316p = true;
        m39584a(this.f32306f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f32316p = false;
        this.f32309i.clear();
        this.f32306f = 1;
        this.f32304d.mo33368b(true);
        m39584a(this.f32306f);
    }

    /* renamed from: a */
    private void m39585a() {
        this.f32301a = new ArrayList<>();
        this.f32303c.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.f32302b = new CommunityHomeAdapter(getActivity());
        this.f32303c.setAdapter(this.f32302b);
        int i = this.f32310j;
        if (i == 2) {
            this.f32311k.setText("图文");
        } else if (i == 3) {
            this.f32311k.setText("GIF");
        } else if (i == 4) {
            this.f32311k.setText("网红明星");
        } else if (i == 6) {
            this.f32311k.setText("短文");
        }
        if (this.f32310j == 5) {
            this.f32314n.setVisibility(8);
        }
    }

    /* renamed from: a */
    private void m39584a(int i) {
        C8949d a = C8940b.m41306a(C8915i.f29339dw, CommunityBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41250a("squareType", Integer.valueOf(this.f32310j));
        int i2 = this.f32315o;
        a.m41250a("snState", i2 > 0 ? Integer.valueOf(i2) : "").m41245c(2).m41253a(new RequestCallback<CommunityBean>() { // from class: com.one.cucumber.ui.main.CommunitySecondLevelStartMovFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommunityBean> baseModel2, boolean z) {
                CommunitySecondLevelStartMovFragment.this.hideWaitingDialog();
                CommunitySecondLevelStartMovFragment.this.f32305e.showLoadSuccess();
                CommunitySecondLevelStartMovFragment.this.m39582a(baseModel2);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (CommunitySecondLevelStartMovFragment.this.f32306f != 1) {
                    return;
                }
                if (!C4450b.m55742c(CommunitySecondLevelStartMovFragment.this.mContext)) {
                    CommunitySecondLevelStartMovFragment.this.f32305e.showNetError();
                } else {
                    CommunitySecondLevelStartMovFragment.this.f32305e.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.network_not_work, C8607R.string.txt_restart_player);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunitySecondLevelStartMovFragment.this.refreshLayout.mo33363d();
                CommunitySecondLevelStartMovFragment.this.refreshLayout.mo33366c();
                CommunitySecondLevelStartMovFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39582a(BaseModel2<CommunityBean> baseModel2) {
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
        this.f32305e.showLoadSuccess();
        if (arrayList == null || arrayList.size() == 0) {
            if (this.f32306f == 1) {
                this.f32305e.showEmpty();
            }
            this.f32304d.mo33355f();
            return;
        }
        new ArrayList();
        if (this.f32316p) {
            ArrayList b = this.f32302b.m41962b();
            if (b != null) {
                b.addAll(arrayList);
            }
            arrayList = b;
        }
        this.f32301a = arrayList;
        this.f32302b.m41959b(this.f32301a);
        this.f32302b.notifyDataSetChanged();
        if (!this.f32316p) {
            m39576b(0);
        }
        this.f32316p = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m39576b(final int i) {
        this.f32303c.postDelayed(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$CommunitySecondLevelStartMovFragment$_43NfdCaugv-oUM1Mq7LQ30L070
            @Override // java.lang.Runnable
            public final void run() {
                CommunitySecondLevelStartMovFragment.this.m39574c(i);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m39574c(int i) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f32303c.getLayoutManager();
        int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (findFirstCompletelyVisibleItemPosition >= 0 && findLastCompletelyVisibleItemPosition <= this.f32301a.size()) {
            try {
                CommunityBean communityBean = (CommunityBean) this.f32301a.get(findFirstCompletelyVisibleItemPosition).getData();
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
            if (findFirstCompletelyVisibleItemPosition != this.f32307g || this.f32308h != findLastCompletelyVisibleItemPosition) {
                this.f32307g = findFirstCompletelyVisibleItemPosition;
                this.f32308h = findLastCompletelyVisibleItemPosition;
                int i2 = findFirstCompletelyVisibleItemPosition - 1;
                if (i2 >= 0 && this.f32301a.get(i2) != null && (this.f32301a.get(i2).getType() == 2 || this.f32301a.get(i2).getType() == 4)) {
                    this.f32301a.get(i2).setShowGif(false);
                    this.f32302b.notifyItemChanged(i2);
                }
                if (this.f32301a.size() >= 1 && this.f32301a.get(findFirstCompletelyVisibleItemPosition) != null && (this.f32301a.get(findFirstCompletelyVisibleItemPosition).getType() == 2 || this.f32301a.get(findFirstCompletelyVisibleItemPosition).getType() == 4)) {
                    this.f32301a.get(findFirstCompletelyVisibleItemPosition).setShowGif(true);
                    C10624ag.m36660a("DDDDDDDDDDDD", "firstBean.type=" + this.f32301a.get(findFirstCompletelyVisibleItemPosition).getType() + "setGifLogic: 333333,mShowGifList.size()=" + this.f32309i.size() + ",firstCompletelyVisibleItemPosition=" + findFirstCompletelyVisibleItemPosition);
                    this.f32302b.notifyItemChanged(findFirstCompletelyVisibleItemPosition);
                }
                int i3 = findFirstCompletelyVisibleItemPosition + 1;
                if (i3 < this.f32301a.size() && this.f32301a.get(i3) != null) {
                    if (this.f32301a.get(i3).getType() == 2 || this.f32301a.get(i3).getType() == 4) {
                        this.f32301a.get(i3).setShowGif(false);
                        this.f32302b.notifyItemChanged(i3);
                    }
                }
            }
        }
    }
}
