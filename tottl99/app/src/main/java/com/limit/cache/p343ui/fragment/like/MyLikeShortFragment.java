package com.limit.cache.p343ui.fragment.like;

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

/* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortFragment */
/* loaded from: classes.dex */
public final class MyLikeShortFragment extends LazyFragment implements AbstractC6177h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5663a f21467f = new C5663a(null);

    /* renamed from: g */
    private MyLikeShortAdapter f21468g;

    /* renamed from: h */
    private int f21469h = 1;

    /* renamed from: i */
    private final int f21470i = 15;

    /* renamed from: j */
    private LoadService<?> f21471j;

    /* renamed from: k */
    private boolean f21472k;

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortFragment$a */
    /* loaded from: classes.dex */
    public static final class C5663a {
        private C5663a() {
        }

        public /* synthetic */ C5663a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final MyLikeShortFragment mo21366a() {
            MyLikeShortFragment myLikeShortFragment = new MyLikeShortFragment();
            myLikeShortFragment.setArguments(new Bundle());
            return myLikeShortFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.like.MyLikeShortFragment$b */
    /* loaded from: classes.dex */
    public static final class C5664b extends AbstractC3141d<List<? extends ShortVideoBean>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5664b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            MyLikeShortFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            View view = MyLikeShortFragment.this.getView();
            View view2 = null;
            View findViewById = view == null ? null : view.findViewById(R$id.mRefresh);
            C7234l.m30615c(findViewById);
            ((SmartRefreshLayout) findViewById).mo22393w();
            View view3 = MyLikeShortFragment.this.getView();
            View findViewById2 = view3 == null ? null : view3.findViewById(R$id.mRefresh);
            C7234l.m30615c(findViewById2);
            ((SmartRefreshLayout) findViewById2).mo22382r();
            View view4 = MyLikeShortFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            C7234l.m30615c(view2);
            ((SmartRefreshLayout) view2).mo22350I(false);
            if (MyLikeShortFragment.this.f21469h == 1) {
                MyLikeShortAdapter myLikeShortAdapter = MyLikeShortFragment.this.f21468g;
                C7234l.m30615c(myLikeShortAdapter);
                if (!myLikeShortAdapter.getData().isEmpty()) {
                    return;
                }
                LoadService loadService = MyLikeShortFragment.this.f21471j;
                C7234l.m30615c(loadService);
                loadService.showCallback(C5328a.class);
            }
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(List<ShortVideoBean> list) {
            C7234l.m30617e(list, C6448am.f23979aH);
            View view = MyLikeShortFragment.this.getView();
            View view2 = null;
            View findViewById = view == null ? null : view.findViewById(R$id.mRefresh);
            C7234l.m30615c(findViewById);
            ((SmartRefreshLayout) findViewById).mo22393w();
            View view3 = MyLikeShortFragment.this.getView();
            View findViewById2 = view3 == null ? null : view3.findViewById(R$id.mRefresh);
            C7234l.m30615c(findViewById2);
            ((SmartRefreshLayout) findViewById2).mo22382r();
            LoadService loadService = MyLikeShortFragment.this.f21471j;
            C7234l.m30615c(loadService);
            loadService.showSuccess();
            if (MyLikeShortFragment.this.f21469h == 1) {
                View view4 = MyLikeShortFragment.this.getView();
                View findViewById3 = view4 == null ? null : view4.findViewById(R$id.mRefresh);
                C7234l.m30615c(findViewById3);
                ((SmartRefreshLayout) findViewById3).mo22350I(true);
                MyLikeShortAdapter myLikeShortAdapter = MyLikeShortFragment.this.f21468g;
                C7234l.m30615c(myLikeShortAdapter);
                myLikeShortAdapter.setNewData(list);
            } else {
                MyLikeShortAdapter myLikeShortAdapter2 = MyLikeShortFragment.this.f21468g;
                C7234l.m30615c(myLikeShortAdapter2);
                myLikeShortAdapter2.addData((Collection) list);
                MyLikeShortAdapter myLikeShortAdapter3 = MyLikeShortFragment.this.f21468g;
                C7234l.m30615c(myLikeShortAdapter3);
                myLikeShortAdapter3.notifyDataSetChanged();
            }
            if (list.size() < MyLikeShortFragment.this.f21470i) {
                View view5 = MyLikeShortFragment.this.getView();
                if (view5 != null) {
                    view2 = view5.findViewById(R$id.mRefresh);
                }
                C7234l.m30615c(view2);
                ((SmartRefreshLayout) view2).mo22392v();
            }
            MyLikeShortAdapter myLikeShortAdapter4 = MyLikeShortFragment.this.f21468g;
            C7234l.m30615c(myLikeShortAdapter4);
            if (myLikeShortAdapter4.getData().isEmpty()) {
                LoadService loadService2 = MyLikeShortFragment.this.f21471j;
                C7234l.m30615c(loadService2);
                loadService2.showCallback(C5328a.class);
            }
        }
    }

    /* renamed from: Q */
    private final void m25170Q() {
        C3140c.m14823c().mo10582c(this.f21469h, this.f21470i).mo24599k(C1459v.m7425g(this)).mo24598d(new C5664b(getActivity(), this.f21472k));
    }

    /* renamed from: R */
    public static final void m25171R(MyLikeShortFragment myLikeShortFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<ShortVideoBean> data;
        String avatar;
        C7234l.m30617e(myLikeShortFragment, "this$0");
        ArrayList arrayList = new ArrayList();
        MyLikeShortAdapter myLikeShortAdapter = myLikeShortFragment.f21468g;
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
        this.f21468g = myLikeShortAdapter;
        C7234l.m30615c(myLikeShortAdapter);
        View view9 = getView();
        myLikeShortAdapter.bindToRecyclerView((RecyclerView) (view9 == null ? null : view9.findViewById(R$id.recyclerView)));
        View view10 = getView();
        if (view10 != null) {
            view2 = view10.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view2).setItemViewCacheSize(4);
        MyLikeShortAdapter myLikeShortAdapter2 = this.f21468g;
        if (myLikeShortAdapter2 == null) {
            return;
        }
        myLikeShortAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.like.a
            {
                MyLikeShortFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view11, int i) {
                MyLikeShortFragment.m25171R(MyLikeShortFragment.this, baseQuickAdapter, view11, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m25170Q();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21469h = 1;
        m25170Q();
        this.f21472k = false;
        C7759c.m32683c().mo26425l(new C5379x());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false), this);
        this.f21471j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        this.f21472k = true;
        m25170Q();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21469h++;
        this.f21472k = false;
        m25170Q();
    }
}
