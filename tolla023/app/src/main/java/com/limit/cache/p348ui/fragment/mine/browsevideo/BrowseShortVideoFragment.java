package com.limit.cache.p348ui.fragment.mine.browsevideo;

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
import com.limit.cache.adapter.MyLikeShortAdapter;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p341d.C5466c0;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.page.shortVideo.ShortVideoFragment;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p426f.C7484o;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseShortVideoFragment */
/* loaded from: classes.dex */
public final class BrowseShortVideoFragment extends LazyFragment implements AbstractC6546h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5922a f24162f = new C5922a(null);

    /* renamed from: g */
    private MyLikeShortAdapter f24163g;

    /* renamed from: h */
    private int f24164h = 1;

    /* renamed from: i */
    private final int f24165i = 15;

    /* renamed from: j */
    private LoadService<?> f24166j;

    /* renamed from: k */
    private boolean f24167k;

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseShortVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5922a {
        private C5922a() {
        }

        public /* synthetic */ C5922a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseShortVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5923b extends AbstractC3183d<List<? extends ShortVideoBean>> {
        C5923b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            LoadService loadService;
            List<ShortVideoBean> data;
            View view = BrowseShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            View view3 = BrowseShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5247r();
            }
            View view4 = BrowseShortVideoFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) view2;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.m5269I(false);
            }
            if (BrowseShortVideoFragment.this.f24164h == 1) {
                MyLikeShortAdapter myLikeShortAdapter = BrowseShortVideoFragment.this.f24163g;
                if (myLikeShortAdapter != null && (data = myLikeShortAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = BrowseShortVideoFragment.this.f24166j) == null) {
                    return;
                }
                loadService.showCallback(C5446a.class);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(List<ShortVideoBean> list) {
            List<ShortVideoBean> data;
            LoadService loadService;
            C7603l.m1980e(list, C6817am.f26898aH);
            View view = BrowseShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            View view3 = BrowseShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5247r();
            }
            LoadService loadService2 = BrowseShortVideoFragment.this.f24166j;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            boolean z = true;
            if (BrowseShortVideoFragment.this.f24164h == 1) {
                View view4 = BrowseShortVideoFragment.this.getView();
                SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh));
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.m5269I(true);
                }
                MyLikeShortAdapter myLikeShortAdapter = BrowseShortVideoFragment.this.f24163g;
                if (myLikeShortAdapter != null) {
                    myLikeShortAdapter.setNewData(list);
                }
            } else {
                MyLikeShortAdapter myLikeShortAdapter2 = BrowseShortVideoFragment.this.f24163g;
                if (myLikeShortAdapter2 != null) {
                    myLikeShortAdapter2.addData((Collection) list);
                }
                MyLikeShortAdapter myLikeShortAdapter3 = BrowseShortVideoFragment.this.f24163g;
                if (myLikeShortAdapter3 != null) {
                    myLikeShortAdapter3.notifyDataSetChanged();
                }
            }
            if (list.size() < BrowseShortVideoFragment.this.f24165i) {
                View view5 = BrowseShortVideoFragment.this.getView();
                if (view5 != null) {
                    view2 = view5.findViewById(R$id.mRefresh);
                }
                SmartRefreshLayout smartRefreshLayout4 = (SmartRefreshLayout) view2;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.m5243v();
                }
            }
            MyLikeShortAdapter myLikeShortAdapter4 = BrowseShortVideoFragment.this.f24163g;
            if (myLikeShortAdapter4 == null || (data = myLikeShortAdapter4.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = BrowseShortVideoFragment.this.f24166j) == null) {
                return;
            }
            loadService.showCallback(C5446a.class);
        }
    }

    /* renamed from: V */
    private final void m6857V() {
        C3182c.m15947d().m15935d(this.f24164h, this.f24165i).m2583k(C1493w.m21633g(this)).mo2505d(new C5923b(getActivity(), this.f24167k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public static final void m6856W(BrowseShortVideoFragment browseShortVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<ShortVideoBean> data;
        String avatar;
        C7603l.m1980e(browseShortVideoFragment, "this$0");
        ArrayList arrayList = new ArrayList();
        MyLikeShortAdapter myLikeShortAdapter = browseShortVideoFragment.f24163g;
        if (myLikeShortAdapter != null && (data = myLikeShortAdapter.getData()) != null) {
            for (ShortVideoBean shortVideoBean : data) {
                String video_id = shortVideoBean.getVideo_id();
                String user_id = shortVideoBean.getUser_id();
                String nick_name = shortVideoBean.getNick_name();
                String str = "";
                String str2 = nick_name == null ? str : nick_name;
                String address = shortVideoBean.getAddress();
                String str3 = address == null ? str : address;
                String video_name = shortVideoBean.getVideo_name();
                String video_time = shortVideoBean.getVideo_time();
                String video_img = shortVideoBean.getVideo_img();
                String video_path = shortVideoBean.getVideo_path();
                int is_attention = shortVideoBean.is_attention();
                ClickNum clickNum = shortVideoBean.getClickNum();
                UserAvatar userAvatar = shortVideoBean.getUserAvatar();
                if (userAvatar != null && (avatar = userAvatar.getAvatar()) != null) {
                    str = avatar;
                }
                arrayList.add(new ShortVideoBean(0, 0, 0, video_id, user_id, str2, str3, "", video_name, video_time, video_img, video_path, 1, is_attention, clickNum, new UserAvatar(str), false, false, false, false, 7, null));
            }
        }
        VideoLocalBean videoLocalBean = new VideoLocalBean(i, arrayList);
        FragmentActivity activity = browseShortVideoFragment.getActivity();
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
        MyLikeShortAdapter myLikeShortAdapter = new MyLikeShortAdapter();
        this.f24163g = myLikeShortAdapter;
        if (myLikeShortAdapter != null) {
            View view9 = getView();
            myLikeShortAdapter.bindToRecyclerView((RecyclerView) (view9 == null ? null : view9.findViewById(R$id.recyclerView)));
        }
        View view10 = getView();
        if (view10 != null) {
            view2 = view10.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view2).setItemViewCacheSize(4);
        MyLikeShortAdapter myLikeShortAdapter2 = this.f24163g;
        if (myLikeShortAdapter2 == null) {
            return;
        }
        myLikeShortAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.mine.browsevideo.i
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view11, int i) {
                BrowseShortVideoFragment.m6856W(BrowseShortVideoFragment.this, baseQuickAdapter, view11, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m6857V();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24164h++;
        this.f24167k = false;
        m6857V();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_browse_history_short, viewGroup, false), this);
        this.f24166j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        this.f24167k = true;
        m6857V();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24164h = 1;
        m6857V();
        this.f24167k = false;
        C8162c.m177c().m168l(new C5466c0());
    }
}
