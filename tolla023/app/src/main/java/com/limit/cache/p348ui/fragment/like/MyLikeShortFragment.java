package com.limit.cache.p348ui.fragment.like;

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

/* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortFragment */
/* loaded from: classes.dex */
public final class MyLikeShortFragment extends LazyFragment implements AbstractC6546h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5895a f24101f = new C5895a(null);

    /* renamed from: g */
    private MyLikeShortAdapter f24102g;

    /* renamed from: h */
    private int f24103h = 1;

    /* renamed from: i */
    private final int f24104i = 15;

    /* renamed from: j */
    private LoadService<?> f24105j;

    /* renamed from: k */
    private boolean f24106k;

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortFragment$a */
    /* loaded from: classes.dex */
    public static final class C5895a {
        private C5895a() {
        }

        public /* synthetic */ C5895a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortFragment$b */
    /* loaded from: classes.dex */
    public static final class C5896b extends AbstractC3183d<List<? extends ShortVideoBean>> {
        C5896b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            View view = MyLikeShortFragment.this.getView();
            View view2 = null;
            View findViewById = view == null ? null : view.findViewById(R$id.mRefresh);
            C7603l.m1982c(findViewById);
            ((SmartRefreshLayout) findViewById).m5242w();
            View view3 = MyLikeShortFragment.this.getView();
            View findViewById2 = view3 == null ? null : view3.findViewById(R$id.mRefresh);
            C7603l.m1982c(findViewById2);
            ((SmartRefreshLayout) findViewById2).m5247r();
            View view4 = MyLikeShortFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            C7603l.m1982c(view2);
            ((SmartRefreshLayout) view2).m5269I(false);
            if (MyLikeShortFragment.this.f24103h == 1) {
                MyLikeShortAdapter myLikeShortAdapter = MyLikeShortFragment.this.f24102g;
                C7603l.m1982c(myLikeShortAdapter);
                if (!myLikeShortAdapter.getData().isEmpty()) {
                    return;
                }
                LoadService loadService = MyLikeShortFragment.this.f24105j;
                C7603l.m1982c(loadService);
                loadService.showCallback(C5446a.class);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(List<ShortVideoBean> list) {
            C7603l.m1980e(list, C6817am.f26898aH);
            View view = MyLikeShortFragment.this.getView();
            View view2 = null;
            View findViewById = view == null ? null : view.findViewById(R$id.mRefresh);
            C7603l.m1982c(findViewById);
            ((SmartRefreshLayout) findViewById).m5242w();
            View view3 = MyLikeShortFragment.this.getView();
            View findViewById2 = view3 == null ? null : view3.findViewById(R$id.mRefresh);
            C7603l.m1982c(findViewById2);
            ((SmartRefreshLayout) findViewById2).m5247r();
            LoadService loadService = MyLikeShortFragment.this.f24105j;
            C7603l.m1982c(loadService);
            loadService.showSuccess();
            if (MyLikeShortFragment.this.f24103h == 1) {
                View view4 = MyLikeShortFragment.this.getView();
                View findViewById3 = view4 == null ? null : view4.findViewById(R$id.mRefresh);
                C7603l.m1982c(findViewById3);
                ((SmartRefreshLayout) findViewById3).m5269I(true);
                MyLikeShortAdapter myLikeShortAdapter = MyLikeShortFragment.this.f24102g;
                C7603l.m1982c(myLikeShortAdapter);
                myLikeShortAdapter.setNewData(list);
            } else {
                MyLikeShortAdapter myLikeShortAdapter2 = MyLikeShortFragment.this.f24102g;
                C7603l.m1982c(myLikeShortAdapter2);
                myLikeShortAdapter2.addData((Collection) list);
                MyLikeShortAdapter myLikeShortAdapter3 = MyLikeShortFragment.this.f24102g;
                C7603l.m1982c(myLikeShortAdapter3);
                myLikeShortAdapter3.notifyDataSetChanged();
            }
            if (list.size() < MyLikeShortFragment.this.f24104i) {
                View view5 = MyLikeShortFragment.this.getView();
                if (view5 != null) {
                    view2 = view5.findViewById(R$id.mRefresh);
                }
                C7603l.m1982c(view2);
                ((SmartRefreshLayout) view2).m5243v();
            }
            MyLikeShortAdapter myLikeShortAdapter4 = MyLikeShortFragment.this.f24102g;
            C7603l.m1982c(myLikeShortAdapter4);
            if (myLikeShortAdapter4.getData().isEmpty()) {
                LoadService loadService2 = MyLikeShortFragment.this.f24105j;
                C7603l.m1982c(loadService2);
                loadService2.showCallback(C5446a.class);
            }
        }
    }

    /* renamed from: V */
    private final void m6950V() {
        C3182c.m15947d().m15935d(this.f24103h, this.f24104i).m2583k(C1493w.m21633g(this)).mo2505d(new C5896b(getActivity(), this.f24106k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public static final void m6949W(MyLikeShortFragment myLikeShortFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<ShortVideoBean> data;
        String avatar;
        C7603l.m1980e(myLikeShortFragment, "this$0");
        ArrayList arrayList = new ArrayList();
        MyLikeShortAdapter myLikeShortAdapter = myLikeShortFragment.f24102g;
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
        FragmentActivity activity = myLikeShortFragment.getActivity();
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
        this.f24102g = myLikeShortAdapter;
        C7603l.m1982c(myLikeShortAdapter);
        View view9 = getView();
        myLikeShortAdapter.bindToRecyclerView((RecyclerView) (view9 == null ? null : view9.findViewById(R$id.recyclerView)));
        View view10 = getView();
        if (view10 != null) {
            view2 = view10.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view2).setItemViewCacheSize(4);
        MyLikeShortAdapter myLikeShortAdapter2 = this.f24102g;
        if (myLikeShortAdapter2 == null) {
            return;
        }
        myLikeShortAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.like.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view11, int i) {
                MyLikeShortFragment.m6949W(MyLikeShortFragment.this, baseQuickAdapter, view11, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m6950V();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24103h++;
        this.f24106k = false;
        m6950V();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false), this);
        this.f24105j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        this.f24106k = true;
        m6950V();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24103h = 1;
        m6950V();
        this.f24106k = false;
        C8162c.m177c().m168l(new C5466c0());
    }
}
