package com.one.cucumber.p292ui.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.danikula.videocache.p155g.C4450b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8614a;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.CommunityHomeAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ChannelBean;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10680c;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.CommunitySecondLevelGifFragment */
/* loaded from: classes4.dex */
public class CommunitySecondLevelGifFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private static final int f32284a = 1001;

    /* renamed from: b */
    private static final int f32285b = 1002;

    /* renamed from: c */
    private ArrayList<CommunityBean> f32286c;

    /* renamed from: d */
    private CommunityHomeAdapter f32287d;

    /* renamed from: e */
    private RecyclerView f32288e;

    /* renamed from: f */
    private SmartRefreshLayout f32289f;

    /* renamed from: g */
    private Gloading.Holder f32290g;

    /* renamed from: h */
    private int f32291h;

    /* renamed from: i */
    private ImageView f32292i;

    /* renamed from: j */
    private ChannelBean f32293j;

    /* renamed from: k */
    private int f32294k;

    /* renamed from: l */
    private ImageView f32295l;

    /* renamed from: m */
    private int f32296m = -1;

    /* renamed from: n */
    private int f32297n = -1;

    /* renamed from: o */
    private List<Integer> f32298o = new ArrayList();

    /* renamed from: p */
    private boolean f32299p = false;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_community_home;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32288e = (RecyclerView) findViewById(C8607R.C8610id.recycler_community_home);
        this.f32289f = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_close, C8607R.C8610id.ll_upload);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_close) {
            C8614a.f27781a = false;
        } else if (view.getId() == C8607R.C8610id.ll_upload) {
            C8932e.m41311a("发现", C9025c.C9066f.C9068b.f29926a, C9025c.C9066f.C9068b.f29936k);
            C10680c.m36343a((Activity) getActivity(), (Fragment) this);
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(getContext(), intent, i, i2);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f32290g = Gloading.getDefault().wrap(super.onCreateView(layoutInflater, viewGroup, bundle)).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$CommunitySecondLevelGifFragment$Dha49-e8T42LOvGje4WpLHDTVkM
            @Override // java.lang.Runnable
            public final void run() {
                CommunitySecondLevelGifFragment.this.m39590b();
            }
        });
        this.f32289f.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.-$$Lambda$CommunitySecondLevelGifFragment$9sIecEQSvf3cVLrO0qFoyqfQ-3I
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                CommunitySecondLevelGifFragment.this.m39591a(jVar);
            }
        });
        this.f32290g.showLoading();
        m39596a();
        refresh();
        return this.f32290g.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m39590b() {
        this.f32290g.showLoading();
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39591a(AbstractC11536j jVar) {
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        this.f32291h++;
        this.f32299p = true;
        m39595a(this.f32291h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f32299p = false;
        this.f32286c.clear();
        this.f32298o.clear();
        this.f32291h = 1;
        this.f32289f.mo33368b(true);
        m39595a(this.f32291h);
    }

    /* renamed from: a */
    private void m39596a() {
        this.f32286c = new ArrayList<>();
        this.f32288e.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.f32287d = new CommunityHomeAdapter(getActivity());
        this.f32288e.setAdapter(this.f32287d);
    }

    /* renamed from: a */
    private void m39595a(int i) {
        C8940b.m41306a(C8915i.f29339dw, CommunityBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41250a("squareType", (Object) 1).m41245c(2).m41253a(new RequestCallback<CommunityBean>() { // from class: com.one.cucumber.ui.main.CommunitySecondLevelGifFragment.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommunityBean> baseModel2, boolean z) {
                CommunitySecondLevelGifFragment.this.hideWaitingDialog();
                CommunitySecondLevelGifFragment.this.f32290g.showLoadSuccess();
                CommunitySecondLevelGifFragment.this.m39594a(baseModel2);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (CommunitySecondLevelGifFragment.this.f32291h != 1) {
                    return;
                }
                if (!C4450b.m55742c(CommunitySecondLevelGifFragment.this.mContext)) {
                    CommunitySecondLevelGifFragment.this.f32290g.showNetError();
                } else {
                    CommunitySecondLevelGifFragment.this.f32290g.showEmpty(C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.network_not_work, C8607R.string.txt_restart_player);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                CommunitySecondLevelGifFragment.this.refreshLayout.mo33363d();
                CommunitySecondLevelGifFragment.this.refreshLayout.mo33366c();
                CommunitySecondLevelGifFragment.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39594a(BaseModel2<CommunityBean> baseModel2) {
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
        this.f32290g.showLoadSuccess();
        if (arrayList == null || arrayList.size() == 0) {
            if (this.f32291h == 1) {
                this.f32290g.showEmpty();
            }
            this.f32289f.mo33355f();
            return;
        }
        new ArrayList();
        if (this.f32299p) {
            ArrayList b = this.f32287d.m41962b();
            if (b != null) {
                b.addAll(arrayList);
            }
            this.f32299p = false;
            arrayList = b;
        }
        this.f32286c = arrayList;
        this.f32287d.m41959b(this.f32286c);
        this.f32287d.notifyDataSetChanged();
    }
}
