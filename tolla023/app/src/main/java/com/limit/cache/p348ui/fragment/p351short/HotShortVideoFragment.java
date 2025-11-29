package com.limit.cache.p348ui.fragment.p351short;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.UserAvatar;
import com.basics.frame.bean.VideoLocalBean;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.HotShortAdapter;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.shortVideo.ShortVideoFragment;
import com.limit.shortvideo.p352dc.HotShortVideoData;
import com.limit.shortvideo.p352dc.HotShortVideoItem;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p426f.C7484o;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.short.HotShortVideoFragment */
/* loaded from: classes.dex */
public final class HotShortVideoFragment extends LazyFragment implements AbstractC6546h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5948a f24195f = new C5948a(null);

    /* renamed from: g */
    private HotShortAdapter f24196g;

    /* renamed from: h */
    private int f24197h = 1;

    /* renamed from: i */
    private final int f24198i = 20;

    /* renamed from: j */
    private LoadService<?> f24199j;

    /* renamed from: k */
    private boolean f24200k;

    /* renamed from: com.limit.cache.ui.fragment.short.HotShortVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5948a {
        private C5948a() {
        }

        public /* synthetic */ C5948a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final HotShortVideoFragment m6847a() {
            HotShortVideoFragment hotShortVideoFragment = new HotShortVideoFragment();
            hotShortVideoFragment.setArguments(new Bundle());
            return hotShortVideoFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.short.HotShortVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5949b extends AbstractC3183d<HotShortVideoData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5949b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            HotShortVideoFragment.this = r1;
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            LoadService loadService;
            List<HotShortVideoItem> data;
            View view = HotShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            View view3 = HotShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5247r();
            }
            View view4 = HotShortVideoFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) view2;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.m5269I(false);
            }
            if (HotShortVideoFragment.this.f24197h == 1) {
                HotShortAdapter hotShortAdapter = HotShortVideoFragment.this.f24196g;
                if (hotShortAdapter != null && (data = hotShortAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = HotShortVideoFragment.this.f24199j) == null) {
                    return;
                }
                loadService.showCallback(C5446a.class);
            }
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(HotShortVideoData hotShortVideoData) {
            List<HotShortVideoItem> data;
            LoadService loadService;
            C7603l.m1980e(hotShortVideoData, C6817am.f26898aH);
            List<HotShortVideoItem> data2 = hotShortVideoData.getData();
            View view = HotShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            View view3 = HotShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5247r();
            }
            LoadService loadService2 = HotShortVideoFragment.this.f24199j;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            boolean z = true;
            if (HotShortVideoFragment.this.f24197h == 1) {
                View view4 = HotShortVideoFragment.this.getView();
                SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh));
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.m5269I(true);
                }
                HotShortAdapter hotShortAdapter = HotShortVideoFragment.this.f24196g;
                if (hotShortAdapter != null) {
                    hotShortAdapter.setNewData(data2);
                }
            } else {
                HotShortAdapter hotShortAdapter2 = HotShortVideoFragment.this.f24196g;
                if (hotShortAdapter2 != null) {
                    hotShortAdapter2.addData((Collection) data2);
                }
                HotShortAdapter hotShortAdapter3 = HotShortVideoFragment.this.f24196g;
                if (hotShortAdapter3 != null) {
                    hotShortAdapter3.notifyDataSetChanged();
                }
            }
            if (data2.size() == 0) {
                View view5 = HotShortVideoFragment.this.getView();
                if (view5 != null) {
                    view2 = view5.findViewById(R$id.mRefresh);
                }
                SmartRefreshLayout smartRefreshLayout4 = (SmartRefreshLayout) view2;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.m5243v();
                }
            }
            HotShortAdapter hotShortAdapter4 = HotShortVideoFragment.this.f24196g;
            if (hotShortAdapter4 == null || (data = hotShortAdapter4.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = HotShortVideoFragment.this.f24199j) == null) {
                return;
            }
            loadService.showCallback(C5446a.class);
        }
    }

    /* renamed from: U */
    private final void m6850U() {
        C3182c.m15947d().m15927l(this.f24197h, this.f24198i).m2583k(C1493w.m21633g(this)).mo2505d(new C5949b(getActivity(), this.f24200k));
    }

    /* renamed from: V */
    public static final void m6849V(HotShortVideoFragment hotShortVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<HotShortVideoItem> data;
        C7603l.m1980e(hotShortVideoFragment, "this$0");
        ArrayList arrayList = new ArrayList();
        HotShortAdapter hotShortAdapter = hotShortVideoFragment.f24196g;
        if (hotShortAdapter != null && (data = hotShortAdapter.getData()) != null) {
            for (HotShortVideoItem hotShortVideoItem : data) {
                String valueOf = String.valueOf(hotShortVideoItem.getPool_id());
                String valueOf2 = String.valueOf(hotShortVideoItem.getUser_id());
                String username = hotShortVideoItem.getUsername();
                if (username == null) {
                    username = "";
                }
                String str = username;
                String video_path = hotShortVideoItem.getVideo_path();
                String video_name = hotShortVideoItem.getVideo_name();
                String video_img = hotShortVideoItem.getVideo_img();
                String video_path2 = hotShortVideoItem.getVideo_path();
                int is_like = hotShortVideoItem.is_like();
                int is_attention = hotShortVideoItem.is_attention();
                ClickNum clickNum = new ClickNum(hotShortVideoItem.getLike(), hotShortVideoItem.getComment());
                String avatar = hotShortVideoItem.getAvatar();
                arrayList.add(new ShortVideoBean(0, 0, 0, valueOf, valueOf2, str, video_path, "", video_name, "", video_img, video_path2, is_like, is_attention, clickNum, avatar == null ? null : new UserAvatar(avatar), false, false, false, false, 7, null));
            }
        }
        VideoLocalBean videoLocalBean = new VideoLocalBean(i, arrayList);
        FragmentActivity activity = hotShortVideoFragment.getActivity();
        if (activity == null) {
            return;
        }
        C5677p.m7632n(activity, new ShortVideoFragment(), 0, C7484o.m2193a("data", videoLocalBean), view, 2, null);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5268J(true);
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5269I(true);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5263O(this);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).m5270H(true);
        View view6 = getView();
        ((RecyclerView) (view6 == null ? null : view6.findViewById(R$id.recyclerView))).setNestedScrollingEnabled(false);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 3);
        View view7 = getView();
        ((RecyclerView) (view7 == null ? null : view7.findViewById(R$id.recyclerView))).setLayoutManager(gridLayoutManager);
        View view8 = getView();
        ((RecyclerView) (view8 == null ? null : view8.findViewById(R$id.recyclerView))).setHasFixedSize(true);
        HotShortAdapter hotShortAdapter = new HotShortAdapter();
        this.f24196g = hotShortAdapter;
        if (hotShortAdapter != null) {
            View view9 = getView();
            hotShortAdapter.bindToRecyclerView((RecyclerView) (view9 == null ? null : view9.findViewById(R$id.recyclerView)));
        }
        View view10 = getView();
        if (view10 != null) {
            view2 = view10.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view2).setItemViewCacheSize(4);
        HotShortAdapter hotShortAdapter2 = this.f24196g;
        if (hotShortAdapter2 == null) {
            return;
        }
        hotShortAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.short.a
            {
                HotShortVideoFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view11, int i) {
                HotShortVideoFragment.m6849V(HotShortVideoFragment.this, baseQuickAdapter, view11, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m6850U();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24197h++;
        this.f24200k = false;
        m6850U();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_hot_history_short, viewGroup, false), this);
        this.f24199j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        this.f24200k = true;
        m6850U();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24197h = 1;
        m6850U();
        this.f24200k = false;
    }
}
