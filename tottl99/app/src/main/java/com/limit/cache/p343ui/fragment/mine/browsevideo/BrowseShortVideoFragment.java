package com.limit.cache.p343ui.fragment.mine.browsevideo;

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
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p337d.C5379x;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.page.shortVideo.ShortVideoFragment;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.C3140c;
import p423f.C7115o;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseShortVideoFragment */
/* loaded from: classes.dex */
public final class BrowseShortVideoFragment extends LazyFragment implements AbstractC6177h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5682a f21510f = new C5682a(null);

    /* renamed from: g */
    private MyLikeShortAdapter f21511g;

    /* renamed from: h */
    private int f21512h = 1;

    /* renamed from: i */
    private final int f21513i = 15;

    /* renamed from: j */
    private LoadService<?> f21514j;

    /* renamed from: k */
    private boolean f21515k;

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseShortVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5682a {
        private C5682a() {
        }

        public /* synthetic */ C5682a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final BrowseShortVideoFragment mo21382a() {
            BrowseShortVideoFragment browseShortVideoFragment = new BrowseShortVideoFragment();
            browseShortVideoFragment.setArguments(new Bundle());
            return browseShortVideoFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseShortVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5683b extends AbstractC3141d<List<? extends ShortVideoBean>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5683b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            BrowseShortVideoFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            LoadService loadService;
            List<ShortVideoBean> data;
            View view = BrowseShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            View view3 = BrowseShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.mo22382r();
            }
            View view4 = BrowseShortVideoFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) view2;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.mo22350I(false);
            }
            if (BrowseShortVideoFragment.this.f21512h == 1) {
                MyLikeShortAdapter myLikeShortAdapter = BrowseShortVideoFragment.this.f21511g;
                if (myLikeShortAdapter != null && (data = myLikeShortAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = BrowseShortVideoFragment.this.f21514j) == null) {
                    return;
                }
                loadService.showCallback(C5328a.class);
            }
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(List<ShortVideoBean> list) {
            List<ShortVideoBean> data;
            LoadService loadService;
            C7234l.m30617e(list, C6448am.f23979aH);
            View view = BrowseShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            View view3 = BrowseShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.mo22382r();
            }
            LoadService loadService2 = BrowseShortVideoFragment.this.f21514j;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            boolean z = true;
            if (BrowseShortVideoFragment.this.f21512h == 1) {
                View view4 = BrowseShortVideoFragment.this.getView();
                SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh));
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.mo22350I(true);
                }
                MyLikeShortAdapter myLikeShortAdapter = BrowseShortVideoFragment.this.f21511g;
                if (myLikeShortAdapter != null) {
                    myLikeShortAdapter.setNewData(list);
                }
            } else {
                MyLikeShortAdapter myLikeShortAdapter2 = BrowseShortVideoFragment.this.f21511g;
                if (myLikeShortAdapter2 != null) {
                    myLikeShortAdapter2.addData((Collection) list);
                }
                MyLikeShortAdapter myLikeShortAdapter3 = BrowseShortVideoFragment.this.f21511g;
                if (myLikeShortAdapter3 != null) {
                    myLikeShortAdapter3.notifyDataSetChanged();
                }
            }
            if (list.size() < BrowseShortVideoFragment.this.f21513i) {
                View view5 = BrowseShortVideoFragment.this.getView();
                if (view5 != null) {
                    view2 = view5.findViewById(R$id.mRefresh);
                }
                SmartRefreshLayout smartRefreshLayout4 = (SmartRefreshLayout) view2;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.mo22392v();
                }
            }
            MyLikeShortAdapter myLikeShortAdapter4 = BrowseShortVideoFragment.this.f21511g;
            if (myLikeShortAdapter4 == null || (data = myLikeShortAdapter4.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = BrowseShortVideoFragment.this.f21514j) == null) {
                return;
            }
            loadService.showCallback(C5328a.class);
        }
    }

    /* renamed from: Q */
    private final void m25247Q() {
        C3140c.m14823c().mo10582c(this.f21512h, this.f21513i).mo24599k(C1459v.m7425g(this)).mo24598d(new C5683b(getActivity(), this.f21515k));
    }

    /* renamed from: R */
    public static final void m25248R(BrowseShortVideoFragment browseShortVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<ShortVideoBean> data;
        String avatar;
        C7234l.m30617e(browseShortVideoFragment, "this$0");
        ArrayList arrayList = new ArrayList();
        MyLikeShortAdapter myLikeShortAdapter = browseShortVideoFragment.f21511g;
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
        C5508k.m24464n(activity, new ShortVideoFragment(), 0, C7115o.m30394a("data", videoLocalBean), view, 2, null);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22351J(true);
        View view3 = getView();
        ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).mo22350I(true);
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).mo22356O(this);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).mo22349H(true);
        View view6 = getView();
        ((RecyclerView) (view6 == null ? null : view6.findViewById(R$id.recyclerView))).setNestedScrollingEnabled(false);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 3);
        View view7 = getView();
        ((RecyclerView) (view7 == null ? null : view7.findViewById(R$id.recyclerView))).setLayoutManager(gridLayoutManager);
        View view8 = getView();
        ((RecyclerView) (view8 == null ? null : view8.findViewById(R$id.recyclerView))).setHasFixedSize(true);
        MyLikeShortAdapter myLikeShortAdapter = new MyLikeShortAdapter();
        this.f21511g = myLikeShortAdapter;
        if (myLikeShortAdapter != null) {
            View view9 = getView();
            myLikeShortAdapter.bindToRecyclerView((RecyclerView) (view9 == null ? null : view9.findViewById(R$id.recyclerView)));
        }
        View view10 = getView();
        if (view10 != null) {
            view2 = view10.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view2).setItemViewCacheSize(4);
        MyLikeShortAdapter myLikeShortAdapter2 = this.f21511g;
        if (myLikeShortAdapter2 == null) {
            return;
        }
        myLikeShortAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.mine.browsevideo.a
            {
                BrowseShortVideoFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view11, int i) {
                BrowseShortVideoFragment.m25248R(BrowseShortVideoFragment.this, baseQuickAdapter, view11, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m25247Q();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21512h = 1;
        m25247Q();
        this.f21515k = false;
        C7759c.m32683c().mo26425l(new C5379x());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_browse_history_short, viewGroup, false), this);
        this.f21514j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        this.f21515k = true;
        m25247Q();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21512h++;
        this.f21515k = false;
        m25247Q();
    }
}
