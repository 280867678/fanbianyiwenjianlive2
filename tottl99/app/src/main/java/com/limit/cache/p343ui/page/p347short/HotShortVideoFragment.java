package com.limit.cache.p343ui.page.p347short;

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
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.page.shortVideo.ShortVideoFragment;
import com.limit.shortvideo.p348dc.HotShortVideoData;
import com.limit.shortvideo.p348dc.HotShortVideoItem;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.C3140c;
import p423f.C7115o;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.short.HotShortVideoFragment */
/* loaded from: classes.dex */
public final class HotShortVideoFragment extends LazyFragment implements AbstractC6177h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C6022a f22146f = new C6022a(null);

    /* renamed from: g */
    private HotShortAdapter f22147g;

    /* renamed from: h */
    private int f22148h = 1;

    /* renamed from: i */
    private final int f22149i = 20;

    /* renamed from: j */
    private LoadService<?> f22150j;

    /* renamed from: k */
    private boolean f22151k;

    /* renamed from: com.limit.cache.ui.page.short.HotShortVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C6022a {
        private C6022a() {
        }

        public /* synthetic */ C6022a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final HotShortVideoFragment mo21710a() {
            HotShortVideoFragment hotShortVideoFragment = new HotShortVideoFragment();
            hotShortVideoFragment.setArguments(new Bundle());
            return hotShortVideoFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.page.short.HotShortVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C6023b extends AbstractC3141d<HotShortVideoData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6023b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            HotShortVideoFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            LoadService loadService;
            List<HotShortVideoItem> data;
            View view = HotShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            View view3 = HotShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.mo22382r();
            }
            View view4 = HotShortVideoFragment.this.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) view2;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.mo22350I(false);
            }
            if (HotShortVideoFragment.this.f22148h == 1) {
                HotShortAdapter hotShortAdapter = HotShortVideoFragment.this.f22147g;
                if (hotShortAdapter != null && (data = hotShortAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = HotShortVideoFragment.this.f22150j) == null) {
                    return;
                }
                loadService.showCallback(C5328a.class);
            }
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(HotShortVideoData hotShortVideoData) {
            List<HotShortVideoItem> data;
            LoadService loadService;
            C7234l.m30617e(hotShortVideoData, C6448am.f23979aH);
            List<HotShortVideoItem> data2 = hotShortVideoData.getData();
            View view = HotShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            View view3 = HotShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.mo22382r();
            }
            LoadService loadService2 = HotShortVideoFragment.this.f22150j;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            boolean z = true;
            if (HotShortVideoFragment.this.f22148h == 1) {
                View view4 = HotShortVideoFragment.this.getView();
                SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh));
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.mo22350I(true);
                }
                HotShortAdapter hotShortAdapter = HotShortVideoFragment.this.f22147g;
                if (hotShortAdapter != null) {
                    hotShortAdapter.setNewData(data2);
                }
            } else {
                HotShortAdapter hotShortAdapter2 = HotShortVideoFragment.this.f22147g;
                if (hotShortAdapter2 != null) {
                    hotShortAdapter2.addData((Collection) data2);
                }
                HotShortAdapter hotShortAdapter3 = HotShortVideoFragment.this.f22147g;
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
                    smartRefreshLayout4.mo22392v();
                }
            }
            HotShortAdapter hotShortAdapter4 = HotShortVideoFragment.this.f22147g;
            if (hotShortAdapter4 == null || (data = hotShortAdapter4.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = HotShortVideoFragment.this.f22150j) == null) {
                return;
            }
            loadService.showCallback(C5328a.class);
        }
    }

    /* renamed from: P */
    private final void m26339P() {
        C3140c.m14823c().mo10587h(this.f22148h, this.f22149i).mo24599k(C1459v.m7425g(this)).mo24598d(new C6023b(getActivity(), this.f22151k));
    }

    /* renamed from: Q */
    public static final void m26340Q(HotShortVideoFragment hotShortVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<HotShortVideoItem> data;
        int intValue;
        C7234l.m30617e(hotShortVideoFragment, "this$0");
        ArrayList arrayList = new ArrayList();
        HotShortAdapter hotShortAdapter = hotShortVideoFragment.f22147g;
        if (hotShortAdapter != null && (data = hotShortAdapter.getData()) != null) {
            for (HotShortVideoItem hotShortVideoItem : data) {
                if (hotShortVideoItem.getVideo_play_count() == null) {
                    intValue = 0;
                } else {
                    Integer video_play_count = hotShortVideoItem.getVideo_play_count();
                    C7234l.m30615c(video_play_count);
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
        HotShortAdapter hotShortAdapter = new HotShortAdapter();
        this.f22147g = hotShortAdapter;
        if (hotShortAdapter != null) {
            View view9 = getView();
            hotShortAdapter.bindToRecyclerView((RecyclerView) (view9 == null ? null : view9.findViewById(R$id.recyclerView)));
        }
        View view10 = getView();
        if (view10 != null) {
            view2 = view10.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view2).setItemViewCacheSize(4);
        HotShortAdapter hotShortAdapter2 = this.f22147g;
        if (hotShortAdapter2 == null) {
            return;
        }
        hotShortAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.short.a
            {
                HotShortVideoFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view11, int i) {
                HotShortVideoFragment.m26340Q(HotShortVideoFragment.this, baseQuickAdapter, view11, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m26339P();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f22148h = 1;
        m26339P();
        this.f22151k = false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_hot_history_short, viewGroup, false), this);
        this.f22150j = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        this.f22151k = true;
        m26339P();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f22148h++;
        this.f22151k = false;
        m26339P();
    }
}
