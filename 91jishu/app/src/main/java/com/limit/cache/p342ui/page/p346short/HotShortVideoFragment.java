package com.limit.cache.p342ui.page.p346short;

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
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.page.shortVideo.ShortVideoFragment;
import com.limit.shortvideo.p347dc.HotShortVideoData;
import com.limit.shortvideo.p347dc.HotShortVideoItem;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.umeng.analytics.pro.C6475am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.C3158c;
import p421f.C7142o;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.short.HotShortVideoFragment */
/* loaded from: classes.dex */
public final class HotShortVideoFragment extends LazyFragment implements AbstractC6204h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C6049a f24298f = new C6049a(null);

    /* renamed from: g */
    private HotShortAdapter f24299g;

    /* renamed from: h */
    private int f24300h = 1;

    /* renamed from: i */
    private final int f24301i = 20;

    /* renamed from: j */
    private LoadService<?> f24302j;

    /* renamed from: k */
    private boolean f24303k;

    /* renamed from: com.limit.cache.ui.page.short.HotShortVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C6049a {
        private C6049a() {
        }

        public /* synthetic */ C6049a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final HotShortVideoFragment m5543a() {
            HotShortVideoFragment hotShortVideoFragment = new HotShortVideoFragment();
            hotShortVideoFragment.setArguments(new Bundle());
            return hotShortVideoFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.short.HotShortVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C6050b extends AbstractC3159d<HotShortVideoData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6050b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            HotShortVideoFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            LoadService loadService;
            List<HotShortVideoItem> data;
            View view = HotShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            View view3 = HotShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5120r();
            }
            View view4 = HotShortVideoFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) view2;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.m5142I(false);
            }
            if (HotShortVideoFragment.this.f24300h == 1) {
                HotShortAdapter hotShortAdapter = HotShortVideoFragment.this.f24299g;
                if (hotShortAdapter != null && (data = hotShortAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = HotShortVideoFragment.this.f24302j) == null) {
                    return;
                }
                loadService.showCallback(C5353a.class);
            }
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(HotShortVideoData hotShortVideoData) {
            List<HotShortVideoItem> data;
            LoadService loadService;
            C7261l.m1863e(hotShortVideoData, C6475am.f26140aH);
            List<HotShortVideoItem> data2 = hotShortVideoData.getData();
            View view = HotShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            View view3 = HotShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5120r();
            }
            LoadService loadService2 = HotShortVideoFragment.this.f24302j;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            boolean z = true;
            if (HotShortVideoFragment.this.f24300h == 1) {
                View view4 = HotShortVideoFragment.this.getView();
                SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh));
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.m5142I(true);
                }
                HotShortAdapter hotShortAdapter = HotShortVideoFragment.this.f24299g;
                if (hotShortAdapter != null) {
                    hotShortAdapter.setNewData(data2);
                }
            } else {
                HotShortAdapter hotShortAdapter2 = HotShortVideoFragment.this.f24299g;
                if (hotShortAdapter2 != null) {
                    hotShortAdapter2.addData((Collection) data2);
                }
                HotShortAdapter hotShortAdapter3 = HotShortVideoFragment.this.f24299g;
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
                    smartRefreshLayout4.m5116v();
                }
            }
            HotShortAdapter hotShortAdapter4 = HotShortVideoFragment.this.f24299g;
            if (hotShortAdapter4 == null || (data = hotShortAdapter4.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = HotShortVideoFragment.this.f24302j) == null) {
                return;
            }
            loadService.showCallback(C5353a.class);
        }
    }

    /* renamed from: P */
    private final void m5546P() {
        C3158c.m14947c().m14935h(this.f24300h, this.f24301i).m2454k(C1477v.m20620g(this)).mo2376d(new C6050b(getActivity(), this.f24303k));
    }

    /* renamed from: Q */
    public static final void m5545Q(HotShortVideoFragment hotShortVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<HotShortVideoItem> data;
        int intValue;
        C7261l.m1863e(hotShortVideoFragment, "this$0");
        ArrayList arrayList = new ArrayList();
        HotShortAdapter hotShortAdapter = hotShortVideoFragment.f24299g;
        if (hotShortAdapter != null && (data = hotShortAdapter.getData()) != null) {
            for (HotShortVideoItem hotShortVideoItem : data) {
                if (hotShortVideoItem.getVideo_play_count() == null) {
                    intValue = 0;
                } else {
                    Integer video_play_count = hotShortVideoItem.getVideo_play_count();
                    C7261l.m1865c(video_play_count);
                    intValue = video_play_count.intValue();
                }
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
                ClickNum clickNum = new ClickNum(hotShortVideoItem.getLike(), hotShortVideoItem.getComment(), intValue);
                String avatar = hotShortVideoItem.getAvatar();
                arrayList.add(new ShortVideoBean(0, 0, 0, valueOf, valueOf2, str, video_path, "", video_name, "", video_img, video_path2, is_like, is_attention, clickNum, avatar == null ? null : new UserAvatar(avatar), hotShortVideoItem.getAvatar(), false, false, false, false, 7, null));
            }
        }
        VideoLocalBean videoLocalBean = new VideoLocalBean(i, arrayList);
        FragmentActivity activity = hotShortVideoFragment.getActivity();
        if (activity == null) {
            return;
        }
        C5534k.m6977n(activity, new ShortVideoFragment(), 0, C7142o.m2069a("data", videoLocalBean), view, 2, null);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5141J(true);
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5142I(true);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5136O(this);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).m5143H(true);
        View view6 = getView();
        ((RecyclerView) (view6 == null ? null : view6.findViewById(R$id.recyclerView))).setNestedScrollingEnabled(false);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 3);
        View view7 = getView();
        ((RecyclerView) (view7 == null ? null : view7.findViewById(R$id.recyclerView))).setLayoutManager(gridLayoutManager);
        View view8 = getView();
        ((RecyclerView) (view8 == null ? null : view8.findViewById(R$id.recyclerView))).setHasFixedSize(true);
        HotShortAdapter hotShortAdapter = new HotShortAdapter();
        this.f24299g = hotShortAdapter;
        if (hotShortAdapter != null) {
            View view9 = getView();
            hotShortAdapter.bindToRecyclerView((RecyclerView) (view9 == null ? null : view9.findViewById(R$id.recyclerView)));
        }
        View view10 = getView();
        if (view10 != null) {
            view2 = view10.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view2).setItemViewCacheSize(4);
        HotShortAdapter hotShortAdapter2 = this.f24299g;
        if (hotShortAdapter2 == null) {
            return;
        }
        hotShortAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.short.a
            {
                HotShortVideoFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view11, int i) {
                HotShortVideoFragment.m5545Q(HotShortVideoFragment.this, baseQuickAdapter, view11, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m5546P();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f24300h = 1;
        m5546P();
        this.f24303k = false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_hot_history_short, viewGroup, false), this);
        this.f24302j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        this.f24303k = true;
        m5546P();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f24300h++;
        this.f24303k = false;
        m5546P();
    }
}
