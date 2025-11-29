package com.niming.weipa.ui.hot_video;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k0;
import com.github.rubensousa.gravitysnaphelper.d;
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.VideoPlayTimeModel;
import com.niming.weipa.ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.ui.hot_video.j;
import com.niming.weipa.ui.hot_video.widget.ScrollLinearLayoutManager;
import com.niming.weipa.utils.q;
import com.niming.weipa.utils.u;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: HotVideoV2Fragment.java */
/* loaded from: classes2.dex */
public class g extends com.niming.weipa.base.a implements com.scwang.smartrefresh.layout.c.d, com.scwang.smartrefresh.layout.c.b {
    public static final int Q0 = 0;
    public static final int R0 = 1;
    public RecyclerView C0;
    private XRefreshLayout D0;
    private TextView E0;
    private j F0;
    private List<HomeData2> G0;
    ScrollLinearLayoutManager I0;
    private C0319g J0;
    private VideoDetails K0;
    private k L0;
    private int B0 = 1;
    private int H0 = 0;
    com.niming.weipa.utils.g0.a M0 = new com.niming.weipa.utils.g0.a();
    private int N0 = 4;
    private Handler O0 = new Handler(new d());
    boolean P0 = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotVideoV2Fragment.java */
    /* loaded from: classes2.dex */
    public class a implements com.niming.weipa.ui.hot_video.dialog_fragment.d {
        a() {
        }

        @Override // com.niming.weipa.ui.hot_video.dialog_fragment.d
        public void a(HomeData2 homeData2) {
            com.niming.weipa.utils.b.a(((com.niming.framework.base.a) g.this).q0, homeData2.getAd().getLink(), false, false, homeData2.getAd().getPosition());
        }

        @Override // com.niming.weipa.ui.hot_video.dialog_fragment.d
        public void a(VideoInfo2.CategoryBean categoryBean) {
            DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
            q b2 = q.b();
            b2.c("首页视频-点击标签 category = " + categoryBean.getTitle() + "；id = " + categoryBean.getType_id());
            dataBean.setKeys_title(categoryBean.getTitle());
            dataBean.setKey_id(categoryBean.getType_id());
            DiscoveredDetailActivity2.u0.a(((com.niming.framework.base.a) g.this).q0, dataBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotVideoV2Fragment.java */
    /* loaded from: classes2.dex */
    public class b implements d.a {
        b() {
        }

        @Override // com.github.rubensousa.gravitysnaphelper.d.a
        public void a(int i) {
            u.a("hothothothot", "===当前 页停止后" + i + "currentPlayPosition:" + g.this.H0);
            if (g.this.H0 != i) {
                g.this.H0 = i;
                g.this.a((HomeData2) g.this.G0.get(i));
                VideoPlayTimeModel videoPlayTimeModel = (VideoPlayTimeModel) h.a().a(com.niming.weipa.b.a.B, (Class<Object>) VideoPlayTimeModel.class);
                if (videoPlayTimeModel != null) {
                    q.b().a(videoPlayTimeModel);
                }
                if (((HomeData2) g.this.G0.get(i)).getType().equals("v")) {
                    g.this.I0.b(true);
                    g.this.D0.h(true);
                    g.this.D0.s(true);
                    com.niming.framework.b.d.b(new RefreshEvent(3, ((HomeData2) g.this.G0.get(g.this.H0)).getVideo()));
                } else {
                    g.this.I0.b(false);
                    g.this.D0.h(false);
                    g.this.D0.s(false);
                    g.this.O0.sendEmptyMessage(1);
                }
                g.this.b(i);
                if (g.this.G0.size() - 3 == g.this.H0) {
                    g.p(g.this);
                    g.this.e(false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotVideoV2Fragment.java */
    /* loaded from: classes2.dex */
    public class c extends com.niming.weipa.ui.hot_video.widget.b {
        c(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // com.niming.weipa.ui.hot_video.widget.b
        public void a() {
            u.a("hothothothot", "onFlinged");
            if (k0.b((Collection) g.this.G0)) {
                HomeData2 homeData2 = (HomeData2) g.this.G0.get(g.this.H0);
                if (homeData2.getType().equals("a") && !g.this.I0.canScrollVertically()) {
                    com.niming.weipa.utils.b.a(((com.niming.framework.base.a) g.this).q0, homeData2.getAd().getLink(), false, false, homeData2.getAd().getPosition());
                }
            }
        }

        @Override // com.niming.weipa.ui.hot_video.widget.b
        public void b() {
            u.a("hothothothot", "onSingleTapUped");
            if (k0.b((Collection) g.this.G0)) {
                HomeData2 homeData2 = (HomeData2) g.this.G0.get(g.this.H0);
                if (homeData2.getType().equals("a") && !g.this.I0.canScrollVertically()) {
                    com.niming.weipa.utils.b.a(((com.niming.framework.base.a) g.this).q0, homeData2.getAd().getLink(), false, false, homeData2.getAd().getPosition());
                }
            }
        }
    }

    /* compiled from: HotVideoV2Fragment.java */
    /* loaded from: classes2.dex */
    class d implements Handler.Callback {
        d() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                g.this.v();
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotVideoV2Fragment.java */
    /* loaded from: classes2.dex */
    public class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.niming.weipa.e.c.b().z(g.this.J0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotVideoV2Fragment.java */
    /* loaded from: classes2.dex */
    public class f extends com.niming.weipa.e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j.e f8832a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ HomeData2 f8833b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f8834c;

        f(j.e eVar, HomeData2 homeData2, int i) {
            this.f8832a = eVar;
            this.f8833b = homeData2;
            this.f8834c = i;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onError(com.lzy.okgo.model.b<String> bVar) {
            super.onError(bVar);
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            String str;
            VideoDetails videoDetails = (VideoDetails) com.niming.framework.b.g.b(result.getData(), VideoDetails.class);
            if (videoDetails != null) {
                g.this.K0 = videoDetails;
                g.this.a(this.f8832a, videoDetails);
                VideoDetails.AuthError auth_error = videoDetails.getAuth_error();
                if (auth_error == null) {
                    this.f8833b.getVideo().setSmu(videoDetails.getMu());
                    g.this.G0.set(this.f8834c, this.f8833b);
                    str = videoDetails.getMu();
                } else {
                    str = this.f8833b.getVideo().getSmu();
                }
                this.f8832a.f8866a.setLooping(true);
                this.f8832a.f8866a.R0();
                HashMap hashMap = new HashMap();
                hashMap.put("Video-id", videoDetails.getId() + "");
                this.f8832a.f8866a.setPlayPosition(videoDetails.getId());
                this.f8832a.f8866a.setAuthResult(auth_error);
                this.f8832a.f8866a.a(str, true, "这是title");
                this.f8832a.f8866a.a(((HomeData2) g.this.G0.get(this.f8834c)).getVideo());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotVideoV2Fragment.java */
    /* renamed from: com.niming.weipa.ui.hot_video.g$g  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0319g extends com.niming.weipa.e.a {

        /* renamed from: a  reason: collision with root package name */
        boolean f8836a;

        /* compiled from: HotVideoV2Fragment.java */
        /* renamed from: com.niming.weipa.ui.hot_video.g$g$a */
        /* loaded from: classes2.dex */
        class a implements Runnable {
            final /* synthetic */ Result o0;

            /* compiled from: HotVideoV2Fragment.java */
            /* renamed from: com.niming.weipa.ui.hot_video.g$g$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            class RunnableC0320a implements Runnable {
                RunnableC0320a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    g.this.b(0);
                }
            }

            a(Result result) {
                this.o0 = result;
            }

            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView;
                if (this.o0.isOk()) {
                    List a2 = com.niming.framework.b.g.a(this.o0.getData(), HomeData2.class);
                    if (((com.niming.weipa.base.a) g.this).w0 == 1) {
                        g.this.G0.clear();
                    }
                    if (k0.b((Collection) a2)) {
                        g.this.G0.addAll(a2);
                        if (((com.niming.weipa.base.a) g.this).w0 == 1) {
                            g gVar = g.this;
                            gVar.a((HomeData2) gVar.G0.get(0));
                            if (((HomeData2) g.this.G0.get(0)).getType().equals("v")) {
                                g.this.I0.b(true);
                                g.this.D0.h(true);
                                g.this.D0.s(true);
                                com.niming.framework.b.d.b(new RefreshEvent(3, ((HomeData2) g.this.G0.get(0)).getVideo()));
                            } else {
                                g.this.I0.b(false);
                                g.this.D0.h(false);
                                g.this.D0.s(false);
                                g.this.O0.sendEmptyMessage(1);
                            }
                            g.this.F0.notifyDataSetChanged();
                            g.this.C0.scrollToPosition(0);
                            C0319g gVar2 = C0319g.this;
                            if ((gVar2.f8836a || g.this.B0 == 1) && (recyclerView = g.this.C0) != null) {
                                recyclerView.postDelayed(new RunnableC0320a(), 500L);
                                return;
                            }
                            return;
                        }
                        g.this.F0.notifyItemInserted(g.this.H0 + 1);
                        g.this.F0.notifyItemRangeChanged(g.this.H0 + 1, g.this.G0.size() - g.this.H0);
                        return;
                    }
                    g.this.F0.notifyDataSetChanged();
                    g.k(g.this);
                } else if (this.o0.getCode() == 500) {
                    ToastUtils.d(this.o0.getMessage());
                    g.this.setStatusError();
                }
            }
        }

        public C0319g(boolean z) {
            this.f8836a = z;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            g.this.setStatusComplete();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            g.this.setStatusComplete();
            if (g.this.D0 != null) {
                g.this.D0.g();
                g.this.D0.b();
            }
            RecyclerView recyclerView = g.this.C0;
            if (recyclerView != null) {
                recyclerView.postDelayed(new a(result), 500L);
            }
        }
    }

    static /* synthetic */ int k(g gVar) {
        int i = gVar.w0;
        gVar.w0 = i - 1;
        return i;
    }

    static /* synthetic */ int p(g gVar) {
        int i = gVar.w0;
        gVar.w0 = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        this.N0--;
        z();
        if (this.N0 <= 0) {
            this.I0.b(true);
            this.D0.h(true);
            this.D0.s(true);
            this.E0.setVisibility(8);
            this.N0 = 4;
            return;
        }
        this.E0.setVisibility(0);
        this.O0.sendEmptyMessageDelayed(1, 1000L);
    }

    private void w() {
        x();
        this.I0 = new ScrollLinearLayoutManager(this.q0);
        this.C0.setLayoutManager(this.I0);
        this.F0 = new j(this.q0, this.G0);
        this.C0.setAdapter(this.F0);
        this.F0.a(new a());
        new com.github.rubensousa.gravitysnaphelper.c(80, true, new b()).attachToRecyclerView(this.C0);
        RecyclerView recyclerView = this.C0;
        recyclerView.addOnItemTouchListener(new c(recyclerView));
    }

    private void x() {
        this.D0.a((com.scwang.smartrefresh.layout.b.f) new BallPulseFooter(this.q0).a(SpinnerStyle.Scale).a(-16725347));
        this.D0.a((com.scwang.smartrefresh.layout.c.d) this);
        this.D0.a((com.scwang.smartrefresh.layout.c.b) this);
        this.D0.h(true);
        this.D0.s(true);
    }

    private void y() {
        this.C0 = (RecyclerView) this.r0.findViewById(R.id.view_pager);
        this.D0 = (XRefreshLayout) this.r0.findViewById(R.id.refresh_layout);
        this.E0 = (TextView) this.r0.findViewById(R.id.tv_skip);
        this.E0.setVisibility(8);
        setStatusLoading(this.D0);
    }

    private void z() {
        this.E0.setText(String.format("%1$d秒后可滑动", Integer.valueOf(this.N0)));
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_index_video;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        this.B0 = getArguments().getInt("type", 0);
        this.H0 = getArguments().getInt("position");
        if (k0.a((Collection) this.G0)) {
            this.G0 = new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.a
    public void j() {
    }

    @Override // com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        e(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.shuyu.gsyvideoplayer.d.C();
        this.q0.getWindow().clearFlags(128);
        this.O0.removeMessages(1);
        com.niming.weipa.utils.g0.a aVar = this.M0;
        if (aVar != null) {
            aVar.a();
            this.M0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
    }

    @Override // com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        init();
        a(view);
    }

    public int t() {
        return this.B0;
    }

    public void u() {
        a((com.scwang.smartrefresh.layout.b.j) this.D0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(boolean z) {
        if (this.J0 == null) {
            this.J0 = new C0319g(z);
        }
        this.J0.f8836a = z;
        int i = this.B0;
        if (i == 0) {
            if (this.P0) {
                this.P0 = false;
                this.O0.postDelayed(new e(), 500L);
                return;
            }
            com.niming.weipa.e.c.b().z(this.J0);
        } else if (i == 1) {
            com.niming.weipa.e.c.b().A(this.J0);
        }
    }

    private void f(boolean z) {
        if (this.K0 != null) {
            j.e eVar = (j.e) this.C0.findViewHolderForAdapterPosition(this.H0);
            this.K0.setIs_attention(z ? 1 : 0);
            k kVar = this.L0;
            if (kVar != null) {
                kVar.a(this.K0);
            }
        }
    }

    public void c(boolean z) {
        j.e eVar;
        LogUtils.b("HotVideoV2Fragmentttt", "isPlay = " + z + " ;VIDEO_TYPE= " + this.B0);
        RecyclerView recyclerView = this.C0;
        if (recyclerView != null && (eVar = (j.e) recyclerView.findViewHolderForAdapterPosition(this.H0)) != null) {
            if (!z) {
                eVar.f8866a.U0();
            } else if (this.H0 == 0 && this.B0 == 0) {
                b(0);
            } else {
                eVar.f8866a.L();
            }
        }
    }

    public void d(boolean z) {
        j.e eVar;
        RecyclerView recyclerView = this.C0;
        if (recyclerView != null && (eVar = (j.e) recyclerView.findViewHolderForAdapterPosition(this.H0)) != null) {
            int currentState = eVar.f8866a.getCurrentState();
            if (!z || currentState == 2) {
                if (!z && currentState != 5) {
                    eVar.f8866a.b();
                }
            } else if (this.H0 == 0 && this.B0 == 0) {
                b(0);
            } else {
                eVar.f8866a.f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        com.shuyu.gsyvideoplayer.d.C();
        if (!isHidden()) {
            if (this.C0.findViewHolderForAdapterPosition(i) != null) {
                j.e eVar = (j.e) this.C0.findViewHolderForAdapterPosition(i);
                if (this.G0.size() != 0) {
                    HomeData2 homeData2 = this.G0.get(i);
                    if (homeData2.getType().equals("v")) {
                        a(eVar, homeData2, i);
                    } else {
                        eVar.f8866a.L();
                    }
                }
            } else {
                LogUtils.b("=====temp is null");
            }
        }
    }

    public static g a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putInt("position", 0);
        g gVar = new g();
        gVar.setArguments(bundle);
        return gVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        this.q0.getWindow().addFlags(128);
        y();
        w();
    }

    @Override // com.scwang.smartrefresh.layout.c.b
    public void b(@NonNull com.scwang.smartrefresh.layout.b.j jVar) {
        this.w0++;
        e(false);
    }

    @Override // com.niming.framework.base.a, com.niming.framework.base.d.b
    public void a(boolean z, boolean z2) {
        super.a(z, z2);
        LogUtils.b("===isVisibleToUser:" + z + "  invokeInResumeOrPause:" + z2 + "  isHidden():" + isHidden());
        StringBuilder sb = new StringBuilder();
        sb.append("===isVisible():");
        sb.append(isVisible());
        LogUtils.b(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(HomeData2 homeData2) {
        int i = this.B0;
        if (i == 0) {
            h.a().a(com.niming.weipa.b.a.D, homeData2);
        } else if (i == 1) {
            h.a().a(com.niming.weipa.b.a.C, homeData2);
        }
    }

    private void a(j.e eVar, HomeData2 homeData2, int i) {
        com.niming.weipa.e.c.b().G(homeData2.getVideo().getId(), new f(eVar, homeData2, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(j.e eVar, VideoDetails videoDetails) {
        this.L0 = new k(this, getContext(), (j.d) eVar, videoDetails, this.G0.get(this.H0), this.M0);
    }

    @Override // com.scwang.smartrefresh.layout.c.d
    public void a(@NonNull com.scwang.smartrefresh.layout.b.j jVar) {
        this.H0 = 0;
        this.w0 = 1;
        e(true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void a(HomePageAttentionStatusBus homePageAttentionStatusBus) {
        if (homePageAttentionStatusBus != null) {
            f(homePageAttentionStatusBus.getFollowed());
        }
    }
}
