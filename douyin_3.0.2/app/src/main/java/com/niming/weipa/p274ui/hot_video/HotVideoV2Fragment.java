package com.niming.weipa.p274ui.hot_video;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.github.rubensousa.gravitysnaphelper.GravityPagerSnapHelper;
import com.github.rubensousa.gravitysnaphelper.GravitySnapHelper;
import com.lili.dwalulu.R;
import com.lzy.okgo.model.Response;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.VideoPlayTimeModel;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p274ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p274ui.hot_video.RecommendV2Adapter;
import com.niming.weipa.p274ui.hot_video.dialog_fragment.OnCommentListV2Listener;
import com.niming.weipa.p274ui.hot_video.widget.OnRecyclerItemClickListener;
import com.niming.weipa.p274ui.hot_video.widget.ScrollLinearLayoutManager;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.L;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.p288a.RefreshFooter;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.hot_video.c */
/* loaded from: classes2.dex */
public class HotVideoV2Fragment extends AbstractC4808a implements OnLoadMoreListener, OnRefreshListener {

    /* renamed from: j */
    public static final int f27757j = 0;

    /* renamed from: k */
    public static final int f27758k = 1;

    /* renamed from: l */
    public RecyclerView f27759l;

    /* renamed from: m */
    ScrollLinearLayoutManager f27760m;

    /* renamed from: o */
    private XRefreshLayout f27762o;

    /* renamed from: p */
    private TextView f27763p;

    /* renamed from: q */
    private RecommendV2Adapter f27764q;

    /* renamed from: r */
    private List<HomeData2> f27765r;

    /* renamed from: t */
    private C5093a f27767t;

    /* renamed from: u */
    private VideoDetails f27768u;

    /* renamed from: v */
    private RecommendV2Manager f27769v;

    /* renamed from: n */
    private int f27761n = 1;

    /* renamed from: s */
    private int f27766s = 0;

    /* renamed from: w */
    private int f27770w = 4;

    /* renamed from: x */
    private Handler f27771x = new Handler(new Handler.Callback() { // from class: com.niming.weipa.ui.hot_video.c.4
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                HotVideoV2Fragment.this.m7966y();
            }
            return true;
        }
    });

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_hot_video;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: g */
    static /* synthetic */ int m7981g(HotVideoV2Fragment cVar) {
        int i = cVar.f26886h;
        cVar.f26886h = i + 1;
        return i;
    }

    /* renamed from: o */
    static /* synthetic */ int m7973o(HotVideoV2Fragment cVar) {
        int i = cVar.f26886h;
        cVar.f26886h = i - 1;
        return i;
    }

    /* renamed from: a */
    public static HotVideoV2Fragment m8003a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putInt("position", 0);
        HotVideoV2Fragment cVar = new HotVideoV2Fragment();
        cVar.setArguments(bundle);
        return cVar;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        this.f27761n = getArguments().getInt("type", 0);
        this.f27766s = getArguments().getInt("position");
        if (ObjectUtils.m27083a((Collection) this.f27765r)) {
            this.f27765r = new ArrayList();
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        this.f26512c.getWindow().addFlags(128);
        m7968w();
        m7970u();
    }

    @Override // com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        m7984e(false);
    }

    /* renamed from: s */
    public int m7972s() {
        return this.f27761n;
    }

    /* renamed from: u */
    private void m7970u() {
        m7969v();
        this.f27760m = new ScrollLinearLayoutManager(this.f26512c);
        this.f27759l.setLayoutManager(this.f27760m);
        this.f27764q = new RecommendV2Adapter(this.f26512c, this.f27765r);
        this.f27759l.setAdapter(this.f27764q);
        this.f27764q.m7878a(new OnCommentListV2Listener() { // from class: com.niming.weipa.ui.hot_video.c.1
            @Override // com.niming.weipa.p274ui.hot_video.dialog_fragment.OnCommentListV2Listener
            /* renamed from: a */
            public void mo7908a(HomeData2 homeData2) {
                ActivityJumpUtil.m6492a(HotVideoV2Fragment.this.f26512c, homeData2.getAd().getLink(), false);
            }

            @Override // com.niming.weipa.p274ui.hot_video.dialog_fragment.OnCommentListV2Listener
            /* renamed from: a */
            public void mo7907a(VideoInfo2.CategoryBean categoryBean) {
                DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
                FireBaseUtil a = FireBaseUtil.m6407a();
                a.m6404a("首页视频-点击标签 category = " + categoryBean.getTitle() + "；id = " + categoryBean.getType_id());
                dataBean.setKeys_title(categoryBean.getTitle());
                dataBean.setKey_id(categoryBean.getType_id());
                DiscoveredDetailActivity2.f27116c.m8751a(HotVideoV2Fragment.this.f26512c, dataBean);
            }
        });
        new GravityPagerSnapHelper(80, true, new GravitySnapHelper.AbstractC2060a() { // from class: com.niming.weipa.ui.hot_video.c.2
            @Override // com.github.rubensousa.gravitysnaphelper.GravitySnapHelper.AbstractC2060a
            /* renamed from: a */
            public void mo7965a(int i) {
                L.m6387a("hothothothot", "===当前 页停止后" + i + "currentPlayPosition:" + HotVideoV2Fragment.this.f27766s);
                if (HotVideoV2Fragment.this.f27766s != i) {
                    HotVideoV2Fragment.this.f27766s = i;
                    HotVideoV2Fragment.this.m8002a((HomeData2) HotVideoV2Fragment.this.f27765r.get(i));
                    VideoPlayTimeModel videoPlayTimeModel = (VideoPlayTimeModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26841A, (Class<Object>) VideoPlayTimeModel.class);
                    if (videoPlayTimeModel != null) {
                        FireBaseUtil.m6407a().m6405a(videoPlayTimeModel);
                    }
                    if (((HomeData2) HotVideoV2Fragment.this.f27765r.get(i)).getType().equals("v")) {
                        HotVideoV2Fragment.this.f27760m.m7842h(true);
                        HotVideoV2Fragment.this.f27762o.mo5943O(true);
                        HotVideoV2Fragment.this.f27762o.mo5944N(true);
                        EventUtils.m9790c(new RefreshEvent(3, ((HomeData2) HotVideoV2Fragment.this.f27765r.get(HotVideoV2Fragment.this.f27766s)).getVideo()));
                    } else {
                        HotVideoV2Fragment.this.f27760m.m7842h(false);
                        HotVideoV2Fragment.this.f27762o.mo5943O(false);
                        HotVideoV2Fragment.this.f27762o.mo5944N(false);
                        HotVideoV2Fragment.this.f27771x.sendEmptyMessage(1);
                    }
                    HotVideoV2Fragment.this.m7992b(i);
                    if (HotVideoV2Fragment.this.f27765r.size() - 3 == HotVideoV2Fragment.this.f27766s) {
                        HotVideoV2Fragment.m7981g(HotVideoV2Fragment.this);
                        HotVideoV2Fragment.this.m7984e(false);
                    }
                }
            }
        }).mo23810a(this.f27759l);
        RecyclerView recyclerView = this.f27759l;
        recyclerView.m32967a(new OnRecyclerItemClickListener(recyclerView) { // from class: com.niming.weipa.ui.hot_video.c.3
            @Override // com.niming.weipa.p274ui.hot_video.widget.OnRecyclerItemClickListener
            /* renamed from: a */
            public void mo7830a() {
                L.m6387a("hothothothot", "onSingleTapUped");
                if (ObjectUtils.m27070b((Collection) HotVideoV2Fragment.this.f27765r)) {
                    HomeData2 homeData2 = (HomeData2) HotVideoV2Fragment.this.f27765r.get(HotVideoV2Fragment.this.f27766s);
                    if (homeData2.getType().equals("a") && !HotVideoV2Fragment.this.f27760m.mo7841i()) {
                        ActivityJumpUtil.m6492a(HotVideoV2Fragment.this.f26512c, homeData2.getAd().getLink(), false);
                    }
                }
            }

            @Override // com.niming.weipa.p274ui.hot_video.widget.OnRecyclerItemClickListener
            /* renamed from: b */
            public void mo7827b() {
                L.m6387a("hothothothot", "onFlinged");
                if (ObjectUtils.m27070b((Collection) HotVideoV2Fragment.this.f27765r)) {
                    HomeData2 homeData2 = (HomeData2) HotVideoV2Fragment.this.f27765r.get(HotVideoV2Fragment.this.f27766s);
                    if (homeData2.getType().equals("a") && !HotVideoV2Fragment.this.f27760m.mo7841i()) {
                        ActivityJumpUtil.m6492a(HotVideoV2Fragment.this.f26512c, homeData2.getAd().getLink(), false);
                    }
                }
            }
        });
    }

    /* renamed from: v */
    private void m7969v() {
        this.f27762o.mo5935b((RefreshFooter) new BallPulseFooter(this.f26512c).m5865a(SpinnerStyle.Scale).m5864b(-16725347));
        this.f27762o.mo5928b((OnRefreshListener) this);
        this.f27762o.mo5930b((OnLoadMoreListener) this);
        this.f27762o.mo5943O(true);
        this.f27762o.mo5944N(true);
    }

    /* renamed from: w */
    private void m7968w() {
        this.f27759l = (RecyclerView) this.f26513d.findViewById(R.id.view_pager);
        this.f27762o = (XRefreshLayout) this.f26513d.findViewById(R.id.refresh_layout);
        this.f27763p = (TextView) this.f26513d.findViewById(R.id.tv_skip);
        this.f27763p.setVisibility(8);
        setStatusLoading(this.f27762o);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
    }

    /* renamed from: c */
    public void m7988c(boolean z) {
        RecommendV2Adapter.C5137c cVar;
        LogUtils.m27671b("HotVideoV2Fragmentttt", "isPlay = " + z + " ;VIDEO_TYPE= " + this.f27761n);
        RecyclerView recyclerView = this.f27759l;
        if (recyclerView != null && (cVar = (RecommendV2Adapter.C5137c) recyclerView.m32906j(this.f27766s)) != null) {
            if (!z) {
                cVar.f27920R.m8063R_();
            } else if (this.f27766s == 0 && this.f27761n == 0) {
                m7992b(0);
            } else {
                cVar.f27920R.mo4441A();
            }
        }
    }

    /* renamed from: d */
    public void m7986d(boolean z) {
        RecommendV2Adapter.C5137c cVar;
        RecyclerView recyclerView = this.f27759l;
        if (recyclerView != null && (cVar = (RecommendV2Adapter.C5137c) recyclerView.m32906j(this.f27766s)) != null) {
            int currentState = cVar.f27920R.getCurrentState();
            if (!z || currentState == 2) {
                if (!z && currentState != 5) {
                    cVar.f27920R.mo4386x();
                }
            } else if (this.f27766s == 0 && this.f27761n == 0) {
                m7992b(0);
            } else {
                cVar.f27920R.mo5077y();
            }
        }
    }

    @Override // com.niming.framework.base.BaseFragment, com.niming.framework.base.FragmentUserVisibleController.AbstractC4747b
    /* renamed from: a */
    public void mo7586a(boolean z, boolean z2) {
        super.mo7586a(z, z2);
        LogUtils.m27671b("===isVisibleToUser:" + z + "  invokeInResumeOrPause:" + z2 + "  isHidden():" + isHidden());
        StringBuilder sb = new StringBuilder();
        sb.append("===isVisible():");
        sb.append(isVisible());
        LogUtils.m27671b(sb.toString());
    }

    /* renamed from: x */
    private void m7967x() {
        this.f27763p.setText(String.format("%1$d秒后可滑动", Integer.valueOf(this.f27770w)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m7966y() {
        this.f27770w--;
        m7967x();
        if (this.f27770w <= 0) {
            this.f27760m.m7842h(true);
            this.f27762o.mo5943O(true);
            this.f27762o.mo5944N(true);
            this.f27763p.setVisibility(8);
            this.f27770w = 4;
            return;
        }
        this.f27763p.setVisibility(0);
        this.f27771x.sendEmptyMessageDelayed(1, 1000L);
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        GSYVideoManager.m5661b();
        this.f26512c.getWindow().clearFlags(128);
        this.f27771x.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m7984e(boolean z) {
        if (this.f27767t == null) {
            this.f27767t = new C5093a(z);
        }
        this.f27767t.f27780a = z;
        int i = this.f27761n;
        if (i == 0) {
            HttpHelper2.m8877a().m8837e(this.f27767t);
        } else if (i == 1) {
            HttpHelper2.m8877a().m8841d(this.f27767t);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotVideoV2Fragment.java */
    /* renamed from: com.niming.weipa.ui.hot_video.c$a */
    /* loaded from: classes2.dex */
    public class C5093a extends AbsHttpCallback {

        /* renamed from: a */
        boolean f27780a;

        public C5093a(boolean z) {
            this.f27780a = z;
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(final Result result) {
            HotVideoV2Fragment.this.setStatusComplete();
            if (HotVideoV2Fragment.this.f27762o != null) {
                HotVideoV2Fragment.this.f27762o.mo5905q();
                HotVideoV2Fragment.this.f27762o.mo5907p();
            }
            if (HotVideoV2Fragment.this.f27759l != null) {
                HotVideoV2Fragment.this.f27759l.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (result.isOk()) {
                            List b = JSONUtil.m9778b(result.getData(), HomeData2.class);
                            if (HotVideoV2Fragment.this.f26886h == 1) {
                                HotVideoV2Fragment.this.f27765r.clear();
                            }
                            if (ObjectUtils.m27070b((Collection) b)) {
                                HotVideoV2Fragment.this.f27765r.addAll(b);
                                if (HotVideoV2Fragment.this.f26886h == 1) {
                                    HotVideoV2Fragment.this.m8002a((HomeData2) HotVideoV2Fragment.this.f27765r.get(0));
                                    if (((HomeData2) HotVideoV2Fragment.this.f27765r.get(0)).getType().equals("v")) {
                                        HotVideoV2Fragment.this.f27760m.m7842h(true);
                                        HotVideoV2Fragment.this.f27762o.mo5943O(true);
                                        HotVideoV2Fragment.this.f27762o.mo5944N(true);
                                        EventUtils.m9790c(new RefreshEvent(3, ((HomeData2) HotVideoV2Fragment.this.f27765r.get(0)).getVideo()));
                                    } else {
                                        HotVideoV2Fragment.this.f27760m.m7842h(false);
                                        HotVideoV2Fragment.this.f27762o.mo5943O(false);
                                        HotVideoV2Fragment.this.f27762o.mo5944N(false);
                                        HotVideoV2Fragment.this.f27771x.sendEmptyMessage(1);
                                    }
                                    HotVideoV2Fragment.this.f27764q.notifyDataSetChanged();
                                    HotVideoV2Fragment.this.f27759l.m32926e(0);
                                    if ((C5093a.this.f27780a || HotVideoV2Fragment.this.f27761n == 1) && HotVideoV2Fragment.this.f27759l != null) {
                                        HotVideoV2Fragment.this.f27759l.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.c.a.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                HotVideoV2Fragment.this.m7992b(0);
                                            }
                                        }, 500L);
                                        return;
                                    }
                                    return;
                                }
                                HotVideoV2Fragment.this.f27764q.notifyItemInserted(HotVideoV2Fragment.this.f27766s + 1);
                                HotVideoV2Fragment.this.f27764q.notifyItemRangeChanged(HotVideoV2Fragment.this.f27766s + 1, HotVideoV2Fragment.this.f27765r.size() - HotVideoV2Fragment.this.f27766s);
                                return;
                            }
                            HotVideoV2Fragment.this.f27764q.notifyDataSetChanged();
                            HotVideoV2Fragment.m7973o(HotVideoV2Fragment.this);
                        } else if (result.getCode() == 500) {
                            ToastUtils.m26597a(result.getMessage());
                            HotVideoV2Fragment.this.setStatusError();
                        }
                    }
                }, 500L);
            }
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback, com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
        public void onFinish() {
            super.onFinish();
            HotVideoV2Fragment.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8002a(HomeData2 homeData2) {
        int i = this.f27761n;
        if (i == 0) {
            ConfigUtil.m9667a().m9664a(AbstractC4806a.f26843C, homeData2);
        } else if (i == 1) {
            ConfigUtil.m9667a().m9664a(AbstractC4806a.f26842B, homeData2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7992b(int i) {
        GSYVideoManager.m5661b();
        if (!isHidden()) {
            if (this.f27759l.m32906j(i) != null) {
                RecommendV2Adapter.C5137c cVar = (RecommendV2Adapter.C5137c) this.f27759l.m32906j(i);
                if (this.f27765r.size() != 0) {
                    HomeData2 homeData2 = this.f27765r.get(i);
                    if (homeData2.getType().equals("v")) {
                        m7994a(cVar, homeData2, i);
                    } else {
                        cVar.f27920R.mo4441A();
                    }
                }
            } else {
                LogUtils.m27671b("=====temp is null");
            }
        }
    }

    /* renamed from: a */
    private void m7994a(final RecommendV2Adapter.C5137c cVar, final HomeData2 homeData2, final int i) {
        HttpHelper2.m8877a().m8843d(homeData2.getVideo().getId(), new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.c.5
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                String str;
                VideoDetails videoDetails = (VideoDetails) JSONUtil.m9779a(result.getData(), VideoDetails.class);
                if (videoDetails != null) {
                    HotVideoV2Fragment.this.f27768u = videoDetails;
                    HotVideoV2Fragment.this.m7993a(cVar, videoDetails);
                    VideoDetails.AuthError auth_error = videoDetails.getAuth_error();
                    if (auth_error == null) {
                        homeData2.getVideo().setSmu(videoDetails.getMu());
                        HotVideoV2Fragment.this.f27765r.set(i, homeData2);
                        str = videoDetails.getMu();
                    } else {
                        str = homeData2.getVideo().getSmu();
                    }
                    cVar.f27920R.setLooping(true);
                    cVar.f27920R.m8052h();
                    HashMap hashMap = new HashMap();
                    hashMap.put("Video-id", videoDetails.getId() + "");
                    cVar.f27920R.setPlayPosition(videoDetails.getId());
                    cVar.f27920R.setAuthResult(auth_error);
                    cVar.f27920R.mo5114a(str, true, "这是title");
                    cVar.f27920R.m8062a(((HomeData2) HotVideoV2Fragment.this.f27765r.get(i)).getVideo());
                }
            }

            @Override // com.niming.weipa.p272d.AbsHttpCallback, com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
            public void onError(Response<String> bVar) {
                super.onError(bVar);
            }

            @Override // com.niming.weipa.p272d.AbsHttpCallback, com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7993a(RecommendV2Adapter.C5137c cVar, VideoDetails videoDetails) {
        this.f27769v = new RecommendV2Manager(this, getContext(), (RecommendV2Adapter.C5136b) cVar, videoDetails, this.f27765r.get(this.f27766s));
    }

    @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
    /* renamed from: a_ */
    public void mo5888a_(@NonNull RefreshLayout jVar) {
        this.f27766s = 0;
        this.f26886h = 1;
        m7984e(true);
    }

    /* renamed from: t */
    public void m7971t() {
        mo5888a_(this.f27762o);
    }

    @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
    /* renamed from: a */
    public void mo5889a(@NonNull RefreshLayout jVar) {
        this.f26886h++;
        m7984e(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m8001a(HomePageAttentionStatusBus homePageAttentionStatusBus) {
        if (homePageAttentionStatusBus != null) {
            m7982f(homePageAttentionStatusBus.getFollowed());
        }
    }

    /* renamed from: f */
    private void m7982f(boolean z) {
        if (this.f27768u != null) {
            RecommendV2Adapter.C5137c cVar = (RecommendV2Adapter.C5137c) this.f27759l.m32906j(this.f27766s);
            this.f27768u.setIs_attention(z ? 1 : 0);
            RecommendV2Manager gVar = this.f27769v;
            if (gVar != null) {
                gVar.m7865a(this.f27768u);
            }
        }
    }
}
