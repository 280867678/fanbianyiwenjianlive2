package com.limit.cache.p348ui.fragment.found;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.Advertisment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.chat.FoundChatRoomAdapter;
import com.limit.cache.adapter.chat.FoundChatUserAdapter;
import com.limit.cache.bean.ChatMessageEvent;
import com.limit.cache.bean.ChatNoReadEvent;
import com.limit.cache.bean.SheetData;
import com.limit.cache.bean.chat.ChatHomeBean;
import com.limit.cache.bean.chat.ChatRoomBean;
import com.limit.cache.bean.chat.ChatUserBean;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.p344j.C5599e;
import com.limit.cache.p345g.C5608e;
import com.limit.cache.p347i.AbstractC5691a;
import com.limit.cache.p348ui.page.main.SheetDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6817am;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.found.FoundChatFragment */
/* loaded from: classes.dex */
public final class FoundChatFragment extends LazyFragment implements AbstractC5691a, Callback.OnReloadListener {

    /* renamed from: f */
    private boolean f23937f;

    /* renamed from: g */
    private View f23938g;

    /* renamed from: h */
    private C5608e f23939h;

    /* renamed from: i */
    private XBanner f23940i;

    /* renamed from: j */
    private RecyclerView f23941j;

    /* renamed from: k */
    private FoundChatRoomAdapter f23942k;

    /* renamed from: l */
    private FoundChatUserAdapter f23943l;

    /* renamed from: m */
    private SmartRefreshLayout f23944m;

    /* renamed from: n */
    private LoadService<?> f23945n;

    /* renamed from: com.limit.cache.ui.fragment.found.FoundChatFragment$a */
    /* loaded from: classes.dex */
    public static final class C5827a implements AbstractC6546h {
        C5827a() {
            FoundChatFragment.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            C7603l.m1980e(abstractC6532f, "refreshLayout");
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            C7603l.m1980e(abstractC6532f, "refreshLayout");
            C5608e c5608e = FoundChatFragment.this.f23939h;
            if (c5608e == null) {
                return;
            }
            c5608e.m7798b();
        }
    }

    /* renamed from: S */
    private final void m7072S() {
        XBanner xBanner = (XBanner) requireView().findViewById(R$id.banner);
        this.f23940i = xBanner;
        if (xBanner != null) {
            xBanner.setOnItemClickListener(new XBanner.AbstractC6656c() { // from class: com.limit.cache.ui.fragment.found.c
                {
                    FoundChatFragment.this = this;
                }

                @Override // com.stx.xhb.xbanner.XBanner.AbstractC6656c
                /* renamed from: a */
                public final void mo4977a(XBanner xBanner2, Object obj, View view, int i) {
                    FoundChatFragment.m7071T(FoundChatFragment.this, xBanner2, obj, view, i);
                }
            });
        }
        XBanner xBanner2 = this.f23940i;
        if (xBanner2 == null) {
            return;
        }
        xBanner2.m4983u(C5830a.f23962a);
    }

    /* renamed from: T */
    public static final void m7071T(FoundChatFragment foundChatFragment, XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(foundChatFragment, "this$0");
        Advertisment advertisment = (Advertisment) obj;
        C5477j.m8316a(foundChatFragment.f13691b, advertisment);
        C1498z.f6887a.m21613h("home_ad", advertisment == null ? null : advertisment.getUrl());
    }

    /* renamed from: U */
    public static final void m7070U(XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(obj, "model");
        C7603l.m1980e(view, "view");
        ImageView imageView = (ImageView) view;
        imageView.setBackgroundResource(R.drawable.default_image_oval);
        C1457d.f6844a.m21745f(imageView, ((Advertisment) obj).getPic());
    }

    /* renamed from: V */
    private final void m7069V() {
        RecyclerView recyclerView = (RecyclerView) requireView().findViewById(R$id.rly_hot_fragment_chat_home);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        gridLayoutManager.m24895M2(0);
        this.f23942k = new FoundChatRoomAdapter();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.setNestedScrollingEnabled(false);
        }
        FoundChatRoomAdapter foundChatRoomAdapter = this.f23942k;
        if (foundChatRoomAdapter == null) {
            return;
        }
        foundChatRoomAdapter.bindToRecyclerView(recyclerView);
    }

    /* renamed from: W */
    private final void m7068W() {
        this.f23941j = (RecyclerView) requireView().findViewById(R$id.rly_user_fragment_chat_home);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.f23943l = new FoundChatUserAdapter();
        RecyclerView recyclerView = this.f23941j;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setNestedScrollingEnabled(false);
        }
        FoundChatUserAdapter foundChatUserAdapter = this.f23943l;
        if (foundChatUserAdapter == null) {
            return;
        }
        foundChatUserAdapter.bindToRecyclerView(this.f23941j);
    }

    /* renamed from: X */
    public static final void m7067X(FoundChatFragment foundChatFragment, View view) {
        C7603l.m1980e(foundChatFragment, "this$0");
        Context requireContext = foundChatFragment.requireContext();
        C7603l.m1981d(requireContext, "requireContext()");
        C5477j.m8314b(requireContext);
    }

    /* renamed from: Z */
    public static final void m7065Z(FoundChatFragment foundChatFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(foundChatFragment, "this$0");
        C7603l.m1980e(baseQuickAdapter, "adapter");
        SheetData.SheetBody.SheetList sheetList = (SheetData.SheetBody.SheetList) baseQuickAdapter.getItem(i);
        Bundle bundle = new Bundle();
        String str = null;
        bundle.putString("id", sheetList == null ? null : sheetList.getId());
        bundle.putString("title", sheetList == null ? null : sheetList.getTitle());
        if (sheetList != null) {
            str = sheetList.getCover();
        }
        bundle.putString("cover", str);
        C5477j.m8321V(foundChatFragment.f13691b, SheetDetailActivity.class, bundle);
    }

    /* renamed from: e0 */
    private final void m7059e0() {
        C5599e c5599e = C5599e.f23422a;
        int m7835a = c5599e.m7835a();
        View view = getView();
        c5599e.m7831e((TextView) (view == null ? null : view.findViewById(R$id.tv_msg_fragment_chat_home)), Integer.valueOf(m7835a));
    }

    /* renamed from: f0 */
    private final void m7058f0(ChatHomeBean chatHomeBean) {
        List<Advertisment> list = chatHomeBean.chat_banners;
        XBanner xBanner = this.f23940i;
        boolean z = false;
        if (xBanner != null) {
            xBanner.setVisibility(list.size() > 0 ? 0 : 8);
        }
        XBanner xBanner2 = this.f23940i;
        if (xBanner2 != null) {
            if (list.size() > 1) {
                z = true;
            }
            xBanner2.setAutoPlayAble(z);
        }
        XBanner xBanner3 = this.f23940i;
        if (xBanner3 == null) {
            return;
        }
        xBanner3.m4979y(R.layout.xbanner_item_image, list);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        this.f23944m = (SmartRefreshLayout) requireView().findViewById(R$id.refreshLayout);
        m7072S();
        m7069V();
        m7068W();
        View view = getView();
        ((RelativeLayout) (view == null ? null : view.findViewById(R$id.rly_msg_fragment_chat_home))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.found.d
            {
                FoundChatFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FoundChatFragment.m7067X(FoundChatFragment.this, view2);
            }
        });
        m7059e0();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        C5608e c5608e = this.f23939h;
        if (c5608e != null) {
            c5608e.m7798b();
        }
        this.f23937f = true;
    }

    /* renamed from: Y */
    public void m7066Y() {
        SmartRefreshLayout smartRefreshLayout = this.f23944m;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5269I(false);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23944m;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5263O(new C5827a());
        }
        FoundChatRoomAdapter foundChatRoomAdapter = this.f23942k;
        if (foundChatRoomAdapter == null) {
            return;
        }
        foundChatRoomAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.found.b
            {
                FoundChatFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FoundChatFragment.m7065Z(FoundChatFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.limit.cache.p347i.AbstractC5691a
    /* renamed from: a */
    public void mo7064a(String str) {
        C7603l.m1980e(str, "msg");
        SmartRefreshLayout smartRefreshLayout = this.f23944m;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5242w();
        }
        LoadService<?> loadService = this.f23945n;
        if (loadService == null) {
            return;
        }
        loadService.showCallback(C5447b.class);
    }

    /* renamed from: g0 */
    public void m7057g0(C5608e c5608e) {
        C7603l.m1980e(c5608e, "presenter");
        this.f23939h = c5608e;
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onChatMessageEvent(ChatMessageEvent chatMessageEvent) {
        m7059e0();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onChatNoReadEvent(ChatNoReadEvent chatNoReadEvent) {
        if (chatNoReadEvent != null) {
            m7059e0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f23938g = layoutInflater.inflate(R.layout.fragment_chat_home, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f23938g, this);
        this.f23945n = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        C5608e c5608e = this.f23939h;
        if (c5608e == null) {
            return;
        }
        c5608e.m7798b();
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        C5608e c5608e;
        super.onResume();
        if (!this.f23937f || (c5608e = this.f23939h) == null) {
            return;
        }
        c5608e.m7798b();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        mo5822O();
        m7066Y();
        m7057g0(new C5608e(this));
        C8162c.m177c().m164p(this);
    }

    @Override // com.limit.cache.p347i.AbstractC5691a
    /* renamed from: u */
    public void mo7056u(ChatHomeBean chatHomeBean) {
        BaseQuickAdapter baseQuickAdapter;
        FoundChatRoomAdapter foundChatRoomAdapter;
        C7603l.m1980e(chatHomeBean, "data");
        SmartRefreshLayout smartRefreshLayout = this.f23944m;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5242w();
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23944m;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5247r();
        }
        LoadService<?> loadService = this.f23945n;
        if (loadService != null) {
            loadService.showSuccess();
        }
        List<Advertisment> list = chatHomeBean.chat_banners;
        List<ChatRoomBean> list2 = chatHomeBean.all_chat_room;
        List<ChatUserBean> list3 = chatHomeBean.active;
        if (list == null && list2 == null && list3 == null) {
            baseQuickAdapter = this.f23942k;
            if (baseQuickAdapter == null) {
                return;
            }
        } else {
            m7058f0(chatHomeBean);
            FoundChatRoomAdapter foundChatRoomAdapter2 = this.f23942k;
            if (foundChatRoomAdapter2 != null) {
                foundChatRoomAdapter2.setNewData(list2);
            }
            FoundChatUserAdapter foundChatUserAdapter = this.f23943l;
            if (foundChatUserAdapter != null) {
                foundChatUserAdapter.setNewData(list3);
            }
            if (list2.isEmpty() && (foundChatRoomAdapter = this.f23942k) != null) {
                foundChatRoomAdapter.setEmptyView(C1478j.m21690d(this.f13691b, this.f23941j));
            }
            if (!list3.isEmpty() || (baseQuickAdapter = this.f23943l) == null) {
                return;
            }
        }
        baseQuickAdapter.setEmptyView(C1478j.m21690d(this.f13691b, this.f23941j));
    }
}
