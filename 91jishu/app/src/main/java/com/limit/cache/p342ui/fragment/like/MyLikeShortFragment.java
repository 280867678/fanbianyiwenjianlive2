package com.limit.cache.p342ui.fragment.like;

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

/* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortFragment */
/* loaded from: classes.dex */
public final class MyLikeShortFragment extends LazyFragment implements AbstractC6204h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5689a f23619f = new C5689a(null);

    /* renamed from: g */
    private MyLikeShortAdapter f23620g;

    /* renamed from: h */
    private int f23621h = 1;

    /* renamed from: i */
    private final int f23622i = 15;

    /* renamed from: j */
    private LoadService<?> f23623j;

    /* renamed from: k */
    private boolean f23624k;

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortFragment$a */
    /* loaded from: classes.dex */
    public static final class C5689a {
        private C5689a() {
        }

        public /* synthetic */ C5689a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final MyLikeShortFragment m6460a() {
            MyLikeShortFragment myLikeShortFragment = new MyLikeShortFragment();
            myLikeShortFragment.setArguments(new Bundle());
            return myLikeShortFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortFragment$b */
    /* loaded from: classes.dex */
    public static final class C5690b extends AbstractC3159d<List<? extends ShortVideoBean>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5690b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            MyLikeShortFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            View view = MyLikeShortFragment.this.getView();
            View view2 = null;
            View findViewById = view == null ? null : view.findViewById(R$id.mRefresh);
            C7261l.m1865c(findViewById);
            ((SmartRefreshLayout) findViewById).m5115w();
            View view3 = MyLikeShortFragment.this.getView();
            View findViewById2 = view3 == null ? null : view3.findViewById(R$id.mRefresh);
            C7261l.m1865c(findViewById2);
            ((SmartRefreshLayout) findViewById2).m5120r();
            View view4 = MyLikeShortFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            C7261l.m1865c(view2);
            ((SmartRefreshLayout) view2).m5142I(false);
            if (MyLikeShortFragment.this.f23621h == 1) {
                MyLikeShortAdapter myLikeShortAdapter = MyLikeShortFragment.this.f23620g;
                C7261l.m1865c(myLikeShortAdapter);
                if (!myLikeShortAdapter.getData().isEmpty()) {
                    return;
                }
                LoadService loadService = MyLikeShortFragment.this.f23623j;
                C7261l.m1865c(loadService);
                loadService.showCallback(C5353a.class);
            }
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(List<ShortVideoBean> list) {
            C7261l.m1863e(list, C6475am.f26140aH);
            View view = MyLikeShortFragment.this.getView();
            View view2 = null;
            View findViewById = view == null ? null : view.findViewById(R$id.mRefresh);
            C7261l.m1865c(findViewById);
            ((SmartRefreshLayout) findViewById).m5115w();
            View view3 = MyLikeShortFragment.this.getView();
            View findViewById2 = view3 == null ? null : view3.findViewById(R$id.mRefresh);
            C7261l.m1865c(findViewById2);
            ((SmartRefreshLayout) findViewById2).m5120r();
            LoadService loadService = MyLikeShortFragment.this.f23623j;
            C7261l.m1865c(loadService);
            loadService.showSuccess();
            if (MyLikeShortFragment.this.f23621h == 1) {
                View view4 = MyLikeShortFragment.this.getView();
                View findViewById3 = view4 == null ? null : view4.findViewById(R$id.mRefresh);
                C7261l.m1865c(findViewById3);
                ((SmartRefreshLayout) findViewById3).m5142I(true);
                MyLikeShortAdapter myLikeShortAdapter = MyLikeShortFragment.this.f23620g;
                C7261l.m1865c(myLikeShortAdapter);
                myLikeShortAdapter.setNewData(list);
            } else {
                MyLikeShortAdapter myLikeShortAdapter2 = MyLikeShortFragment.this.f23620g;
                C7261l.m1865c(myLikeShortAdapter2);
                myLikeShortAdapter2.addData((Collection) list);
                MyLikeShortAdapter myLikeShortAdapter3 = MyLikeShortFragment.this.f23620g;
                C7261l.m1865c(myLikeShortAdapter3);
                myLikeShortAdapter3.notifyDataSetChanged();
            }
            if (list.size() < MyLikeShortFragment.this.f23622i) {
                View view5 = MyLikeShortFragment.this.getView();
                if (view5 != null) {
                    view2 = view5.findViewById(R$id.mRefresh);
                }
                C7261l.m1865c(view2);
                ((SmartRefreshLayout) view2).m5116v();
            }
            MyLikeShortAdapter myLikeShortAdapter4 = MyLikeShortFragment.this.f23620g;
            C7261l.m1865c(myLikeShortAdapter4);
            if (myLikeShortAdapter4.getData().isEmpty()) {
                LoadService loadService2 = MyLikeShortFragment.this.f23623j;
                C7261l.m1865c(loadService2);
                loadService2.showCallback(C5353a.class);
            }
        }
    }

    /* renamed from: Q */
    private final void m6463Q() {
        C3158c.m14947c().m14940c(this.f23621h, this.f23622i).m2454k(C1477v.m20620g(this)).mo2376d(new C5690b(getActivity(), this.f23624k));
    }

    /* renamed from: R */
    public static final void m6462R(MyLikeShortFragment myLikeShortFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<ShortVideoBean> data;
        String avatar;
        C7261l.m1863e(myLikeShortFragment, "this$0");
        ArrayList arrayList = new ArrayList();
        MyLikeShortAdapter myLikeShortAdapter = myLikeShortFragment.f23620g;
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
        FragmentActivity activity = myLikeShortFragment.getActivity();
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
        this.f23620g = myLikeShortAdapter;
        C7261l.m1865c(myLikeShortAdapter);
        View view9 = getView();
        myLikeShortAdapter.bindToRecyclerView((RecyclerView) (view9 == null ? null : view9.findViewById(R$id.recyclerView)));
        View view10 = getView();
        if (view10 != null) {
            view2 = view10.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view2).setItemViewCacheSize(4);
        MyLikeShortAdapter myLikeShortAdapter2 = this.f23620g;
        if (myLikeShortAdapter2 == null) {
            return;
        }
        myLikeShortAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.like.a
            {
                MyLikeShortFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view11, int i) {
                MyLikeShortFragment.m6462R(MyLikeShortFragment.this, baseQuickAdapter, view11, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6463Q();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23621h = 1;
        m6463Q();
        this.f23624k = false;
        C7786c.m177c().m168l(new C5404x());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false), this);
        this.f23623j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        this.f23624k = true;
        m6463Q();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23621h++;
        this.f23624k = false;
        m6463Q();
    }
}
