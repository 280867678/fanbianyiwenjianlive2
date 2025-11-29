package com.limit.cache.p342ui.fragment.mine.browsevideo;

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
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p336d.C5404x;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.page.shortVideo.ShortVideoFragment;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.umeng.analytics.pro.C6475am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.C3158c;
import p421f.C7142o;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseShortVideoFragment */
/* loaded from: classes.dex */
public final class BrowseShortVideoFragment extends LazyFragment implements AbstractC6204h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5708a f23662f = new C5708a(null);

    /* renamed from: g */
    private MyLikeShortAdapter f23663g;

    /* renamed from: h */
    private int f23664h = 1;

    /* renamed from: i */
    private final int f23665i = 15;

    /* renamed from: j */
    private LoadService<?> f23666j;

    /* renamed from: k */
    private boolean f23667k;

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseShortVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5708a {
        private C5708a() {
        }

        public /* synthetic */ C5708a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final BrowseShortVideoFragment m6408a() {
            BrowseShortVideoFragment browseShortVideoFragment = new BrowseShortVideoFragment();
            browseShortVideoFragment.setArguments(new Bundle());
            return browseShortVideoFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseShortVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5709b extends AbstractC3159d<List<? extends ShortVideoBean>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5709b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            BrowseShortVideoFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            LoadService loadService;
            List<ShortVideoBean> data;
            View view = BrowseShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            View view3 = BrowseShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5120r();
            }
            View view4 = BrowseShortVideoFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) view2;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.m5142I(false);
            }
            if (BrowseShortVideoFragment.this.f23664h == 1) {
                MyLikeShortAdapter myLikeShortAdapter = BrowseShortVideoFragment.this.f23663g;
                if (myLikeShortAdapter != null && (data = myLikeShortAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = BrowseShortVideoFragment.this.f23666j) == null) {
                    return;
                }
                loadService.showCallback(C5353a.class);
            }
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(List<ShortVideoBean> list) {
            List<ShortVideoBean> data;
            LoadService loadService;
            C7261l.m1863e(list, C6475am.f26140aH);
            View view = BrowseShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            View view3 = BrowseShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5120r();
            }
            LoadService loadService2 = BrowseShortVideoFragment.this.f23666j;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            boolean z = true;
            if (BrowseShortVideoFragment.this.f23664h == 1) {
                View view4 = BrowseShortVideoFragment.this.getView();
                SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh));
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.m5142I(true);
                }
                MyLikeShortAdapter myLikeShortAdapter = BrowseShortVideoFragment.this.f23663g;
                if (myLikeShortAdapter != null) {
                    myLikeShortAdapter.setNewData(list);
                }
            } else {
                MyLikeShortAdapter myLikeShortAdapter2 = BrowseShortVideoFragment.this.f23663g;
                if (myLikeShortAdapter2 != null) {
                    myLikeShortAdapter2.addData((Collection) list);
                }
                MyLikeShortAdapter myLikeShortAdapter3 = BrowseShortVideoFragment.this.f23663g;
                if (myLikeShortAdapter3 != null) {
                    myLikeShortAdapter3.notifyDataSetChanged();
                }
            }
            if (list.size() < BrowseShortVideoFragment.this.f23665i) {
                View view5 = BrowseShortVideoFragment.this.getView();
                if (view5 != null) {
                    view2 = view5.findViewById(R$id.mRefresh);
                }
                SmartRefreshLayout smartRefreshLayout4 = (SmartRefreshLayout) view2;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.m5116v();
                }
            }
            MyLikeShortAdapter myLikeShortAdapter4 = BrowseShortVideoFragment.this.f23663g;
            if (myLikeShortAdapter4 == null || (data = myLikeShortAdapter4.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = BrowseShortVideoFragment.this.f23666j) == null) {
                return;
            }
            loadService.showCallback(C5353a.class);
        }
    }

    /* renamed from: Q */
    private final void m6411Q() {
        C3158c.m14947c().m14940c(this.f23664h, this.f23665i).m2454k(C1477v.m20620g(this)).mo2376d(new C5709b(getActivity(), this.f23667k));
    }

    /* renamed from: R */
    public static final void m6410R(BrowseShortVideoFragment browseShortVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<ShortVideoBean> data;
        String avatar;
        C7261l.m1863e(browseShortVideoFragment, "this$0");
        ArrayList arrayList = new ArrayList();
        MyLikeShortAdapter myLikeShortAdapter = browseShortVideoFragment.f23663g;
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
                arrayList.add(new ShortVideoBean(0, 0, 0, video_id, user_id, str2, str3, "", video_name, video_time, video_img, video_path, 1, is_attention, clickNum, new UserAvatar(str), shortVideoBean.getAvatar(), false, false, false, false, 7, null));
            }
        }
        VideoLocalBean videoLocalBean = new VideoLocalBean(i, arrayList);
        FragmentActivity activity = browseShortVideoFragment.getActivity();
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
        MyLikeShortAdapter myLikeShortAdapter = new MyLikeShortAdapter();
        this.f23663g = myLikeShortAdapter;
        if (myLikeShortAdapter != null) {
            View view9 = getView();
            myLikeShortAdapter.bindToRecyclerView((RecyclerView) (view9 == null ? null : view9.findViewById(R$id.recyclerView)));
        }
        View view10 = getView();
        if (view10 != null) {
            view2 = view10.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view2).setItemViewCacheSize(4);
        MyLikeShortAdapter myLikeShortAdapter2 = this.f23663g;
        if (myLikeShortAdapter2 == null) {
            return;
        }
        myLikeShortAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.mine.browsevideo.a
            {
                BrowseShortVideoFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view11, int i) {
                BrowseShortVideoFragment.m6410R(BrowseShortVideoFragment.this, baseQuickAdapter, view11, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6411Q();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23664h = 1;
        m6411Q();
        this.f23667k = false;
        C7786c.m177c().m168l(new C5404x());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_browse_history_short, viewGroup, false), this);
        this.f23666j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        this.f23667k = true;
        m6411Q();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23664h++;
        this.f23667k = false;
        m6411Q();
    }
}
