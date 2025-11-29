package com.niming.weipa.p298ui.hot_video;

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
import com.lzy.okgo.model.Response;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.VideoPlayTimeModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p298ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p298ui.hot_video.RecommendV2Adapter;
import com.niming.weipa.p298ui.hot_video.dialog_fragment.OnCommentListV2Listener;
import com.niming.weipa.p298ui.hot_video.widget.OnRecyclerItemClickListener;
import com.niming.weipa.p298ui.hot_video.widget.ScrollLinearLayoutManager;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.L;
import com.niming.weipa.utils.p315a.CountDownTimer;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.p317a.RefreshFooter;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.hot_video.g */
/* loaded from: classes2.dex */
public class HotVideoV2Fragment extends AbstractC5212a implements AbstractC6691b, OnRefreshListener {

    /* renamed from: j */
    public static final int f30825j = 0;

    /* renamed from: k */
    public static final int f30826k = 1;

    /* renamed from: l */
    public RecyclerView f30827l;

    /* renamed from: m */
    ScrollLinearLayoutManager f30828m;

    /* renamed from: q */
    private XRefreshLayout f30832q;

    /* renamed from: r */
    private TextView f30833r;

    /* renamed from: s */
    private RecommendV2Adapter f30834s;

    /* renamed from: t */
    private List<HomeData2> f30835t;

    /* renamed from: v */
    private C5874a f30837v;

    /* renamed from: w */
    private VideoDetails f30838w;

    /* renamed from: x */
    private RecommendV2Manager f30839x;

    /* renamed from: p */
    private int f30831p = 1;

    /* renamed from: u */
    private int f30836u = 0;

    /* renamed from: n */
    CountDownTimer f30829n = new CountDownTimer();

    /* renamed from: y */
    private int f30840y = 4;

    /* renamed from: z */
    private Handler f30841z = new Handler(new Handler.Callback() { // from class: com.niming.weipa.ui.hot_video.g.4
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                HotVideoV2Fragment.this.m8913x();
            }
            return true;
        }
    });

    /* renamed from: o */
    boolean f30830o = true;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo7246f() {
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_index_video;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: g */
    static /* synthetic */ int m8929g(HotVideoV2Fragment gVar) {
        int i = gVar.f29122h;
        gVar.f29122h = i + 1;
        return i;
    }

    /* renamed from: p */
    static /* synthetic */ int m8920p(HotVideoV2Fragment gVar) {
        int i = gVar.f29122h;
        gVar.f29122h = i - 1;
        return i;
    }

    /* renamed from: a */
    public static HotVideoV2Fragment m8952a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putInt("position", 0);
        HotVideoV2Fragment gVar = new HotVideoV2Fragment();
        gVar.setArguments(bundle);
        return gVar;
    }

    @Override // com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        mo7810h();
        mo6934a(view);
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        this.f30831p = getArguments().getInt("type", 0);
        this.f30836u = getArguments().getInt("position");
        if (ObjectUtils.m30709a((Collection) this.f30835t)) {
            this.f30835t = new ArrayList();
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        this.f28719c.getWindow().addFlags(128);
        m8915v();
        m8917t();
    }

    @Override // com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        m8932e(false);
    }

    /* renamed from: r */
    public int m8919r() {
        return this.f30831p;
    }

    /* renamed from: t */
    private void m8917t() {
        m8916u();
        this.f30828m = new ScrollLinearLayoutManager(this.f28719c);
        this.f30827l.setLayoutManager(this.f30828m);
        this.f30834s = new RecommendV2Adapter(this.f28719c, this.f30835t);
        this.f30827l.setAdapter(this.f30834s);
        this.f30834s.m8880a(new OnCommentListV2Listener() { // from class: com.niming.weipa.ui.hot_video.g.1
            @Override // com.niming.weipa.p298ui.hot_video.dialog_fragment.OnCommentListV2Listener
            /* renamed from: a */
            public void mo8912a(HomeData2 homeData2) {
                ActivityJumpUtil.m6612a(HotVideoV2Fragment.this.f28719c, homeData2.getAd().getLink(), false);
            }

            @Override // com.niming.weipa.p298ui.hot_video.dialog_fragment.OnCommentListV2Listener
            /* renamed from: a */
            public void mo8911a(VideoInfo2.CategoryBean categoryBean) {
                DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
                FireBaseUtil a = FireBaseUtil.m6459a();
                a.m6456a("首页视频-点击标签 category = " + categoryBean.getTitle() + "；id = " + categoryBean.getType_id());
                dataBean.setKeys_title(categoryBean.getTitle());
                dataBean.setKey_id(categoryBean.getType_id());
                DiscoveredDetailActivity2.f29447c.m10961a(HotVideoV2Fragment.this.f28719c, dataBean);
            }
        });
        new GravityPagerSnapHelper(80, true, new GravitySnapHelper.AbstractC2422a() { // from class: com.niming.weipa.ui.hot_video.g.2
            @Override // com.github.rubensousa.gravitysnaphelper.GravitySnapHelper.AbstractC2422a
            /* renamed from: a */
            public void mo8910a(int i) {
                L.m6439a("hothothothot", "===当前 页停止后" + i + "currentPlayPosition:" + HotVideoV2Fragment.this.f30836u);
                if (HotVideoV2Fragment.this.f30836u != i) {
                    HotVideoV2Fragment.this.f30836u = i;
                    HotVideoV2Fragment.this.m8951a((HomeData2) HotVideoV2Fragment.this.f30835t.get(i));
                    VideoPlayTimeModel videoPlayTimeModel = (VideoPlayTimeModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29077B, (Class<Object>) VideoPlayTimeModel.class);
                    if (videoPlayTimeModel != null) {
                        FireBaseUtil.m6459a().m6457a(videoPlayTimeModel);
                    }
                    if (((HomeData2) HotVideoV2Fragment.this.f30835t.get(i)).getType().equals("v")) {
                        HotVideoV2Fragment.this.f30828m.m8844a(true);
                        HotVideoV2Fragment.this.f30832q.mo5864O(true);
                        HotVideoV2Fragment.this.f30832q.mo5865N(true);
                        EventUtils.m12180c(new RefreshEvent(3, ((HomeData2) HotVideoV2Fragment.this.f30835t.get(HotVideoV2Fragment.this.f30836u)).getVideo()));
                    } else {
                        HotVideoV2Fragment.this.f30828m.m8844a(false);
                        HotVideoV2Fragment.this.f30832q.mo5864O(false);
                        HotVideoV2Fragment.this.f30832q.mo5865N(false);
                        HotVideoV2Fragment.this.f30841z.sendEmptyMessage(1);
                    }
                    HotVideoV2Fragment.this.m8940b(i);
                    if (HotVideoV2Fragment.this.f30835t.size() - 3 == HotVideoV2Fragment.this.f30836u) {
                        HotVideoV2Fragment.m8929g(HotVideoV2Fragment.this);
                        HotVideoV2Fragment.this.m8932e(false);
                    }
                }
            }
        }).attachToRecyclerView(this.f30827l);
        RecyclerView recyclerView = this.f30827l;
        recyclerView.addOnItemTouchListener(new OnRecyclerItemClickListener(recyclerView) { // from class: com.niming.weipa.ui.hot_video.g.3
            @Override // com.niming.weipa.p298ui.hot_video.widget.OnRecyclerItemClickListener
            /* renamed from: a */
            public void mo8833a() {
                L.m6439a("hothothothot", "onSingleTapUped");
                if (ObjectUtils.m30695b((Collection) HotVideoV2Fragment.this.f30835t)) {
                    HomeData2 homeData2 = (HomeData2) HotVideoV2Fragment.this.f30835t.get(HotVideoV2Fragment.this.f30836u);
                    if (homeData2.getType().equals("a") && !HotVideoV2Fragment.this.f30828m.canScrollVertically()) {
                        ActivityJumpUtil.m6612a(HotVideoV2Fragment.this.f28719c, homeData2.getAd().getLink(), false);
                    }
                }
            }

            @Override // com.niming.weipa.p298ui.hot_video.widget.OnRecyclerItemClickListener
            /* renamed from: b */
            public void mo8830b() {
                L.m6439a("hothothothot", "onFlinged");
                if (ObjectUtils.m30695b((Collection) HotVideoV2Fragment.this.f30835t)) {
                    HomeData2 homeData2 = (HomeData2) HotVideoV2Fragment.this.f30835t.get(HotVideoV2Fragment.this.f30836u);
                    if (homeData2.getType().equals("a") && !HotVideoV2Fragment.this.f30828m.canScrollVertically()) {
                        ActivityJumpUtil.m6612a(HotVideoV2Fragment.this.f28719c, homeData2.getAd().getLink(), false);
                    }
                }
            }
        });
    }

    /* renamed from: u */
    private void m8916u() {
        this.f30832q.mo5856b((RefreshFooter) new BallPulseFooter(this.f28719c).m5786a(SpinnerStyle.Scale).m5785b(-16725347));
        this.f30832q.mo5849b((OnRefreshListener) this);
        this.f30832q.mo5851b((AbstractC6691b) this);
        this.f30832q.mo5864O(true);
        this.f30832q.mo5865N(true);
    }

    /* renamed from: v */
    private void m8915v() {
        this.f30827l = (RecyclerView) this.f28720d.findViewById(R.id.view_pager);
        this.f30832q = (XRefreshLayout) this.f28720d.findViewById(R.id.refresh_layout);
        this.f30833r = (TextView) this.f28720d.findViewById(R.id.tv_skip);
        this.f30833r.setVisibility(8);
        setStatusLoading(this.f30832q);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
    }

    /* renamed from: c */
    public void m8936c(boolean z) {
        RecommendV2Adapter.C5896c cVar;
        LogUtils.m31413b("HotVideoV2Fragmentttt", "isPlay = " + z + " ;VIDEO_TYPE= " + this.f30831p);
        RecyclerView recyclerView = this.f30827l;
        if (recyclerView != null && (cVar = (RecommendV2Adapter.C5896c) recyclerView.findViewHolderForAdapterPosition(this.f30836u)) != null) {
            if (!z) {
                cVar.f30931m.m9173p();
            } else if (this.f30836u == 0 && this.f30831p == 0) {
                m8940b(0);
            } else {
                cVar.f30931m.mo4357U_();
            }
        }
    }

    /* renamed from: d */
    public void m8934d(boolean z) {
        RecommendV2Adapter.C5896c cVar;
        RecyclerView recyclerView = this.f30827l;
        if (recyclerView != null && (cVar = (RecommendV2Adapter.C5896c) recyclerView.findViewHolderForAdapterPosition(this.f30836u)) != null) {
            int currentState = cVar.f30931m.getCurrentState();
            if (!z || currentState == 2) {
                if (!z && currentState != 5) {
                    cVar.f30931m.mo4312y();
                }
            } else if (this.f30836u == 0 && this.f30831p == 0) {
                m8940b(0);
            } else {
                cVar.f30931m.mo4993z();
            }
        }
    }

    @Override // com.niming.framework.base.BaseFragment, com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: a */
    public void mo8941a(boolean z, boolean z2) {
        super.mo8941a(z, z2);
        LogUtils.m31413b("===isVisibleToUser:" + z + "  invokeInResumeOrPause:" + z2 + "  isHidden():" + isHidden());
        StringBuilder sb = new StringBuilder();
        sb.append("===isVisible():");
        sb.append(isVisible());
        LogUtils.m31413b(sb.toString());
    }

    /* renamed from: w */
    private void m8914w() {
        this.f30833r.setText(String.format("%1$d秒后可滑动", Integer.valueOf(this.f30840y)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m8913x() {
        this.f30840y--;
        m8914w();
        if (this.f30840y <= 0) {
            this.f30828m.m8844a(true);
            this.f30832q.mo5864O(true);
            this.f30832q.mo5865N(true);
            this.f30833r.setVisibility(8);
            this.f30840y = 4;
            return;
        }
        this.f30833r.setVisibility(0);
        this.f30841z.sendEmptyMessageDelayed(1, 1000L);
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        GSYVideoManager.m5582b();
        this.f28719c.getWindow().clearFlags(128);
        this.f30841z.removeMessages(1);
        CountDownTimer aVar = this.f30829n;
        if (aVar != null) {
            aVar.m6652b();
            this.f30829n = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m8932e(boolean z) {
        if (this.f30837v == null) {
            this.f30837v = new C5874a(z);
        }
        this.f30837v.f30851a = z;
        int i = this.f30831p;
        if (i == 0) {
            if (this.f30830o) {
                this.f30830o = false;
                this.f30841z.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.g.5
                    @Override // java.lang.Runnable
                    public void run() {
                        HttpHelper2.m11293a().m11212f(HotVideoV2Fragment.this.f30837v);
                    }
                }, 500L);
                return;
            }
            HttpHelper2.m11293a().m11212f(this.f30837v);
        } else if (i == 1) {
            HttpHelper2.m11293a().m11219e(this.f30837v);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotVideoV2Fragment.java */
    /* renamed from: com.niming.weipa.ui.hot_video.g$a */
    /* loaded from: classes2.dex */
    public class C5874a extends AbsHttpCallback {

        /* renamed from: a */
        boolean f30851a;

        public C5874a(boolean z) {
            this.f30851a = z;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(final Result result) {
            HotVideoV2Fragment.this.setStatusComplete();
            if (HotVideoV2Fragment.this.f30832q != null) {
                HotVideoV2Fragment.this.f30832q.mo5826q();
                HotVideoV2Fragment.this.f30832q.mo5828p();
            }
            if (HotVideoV2Fragment.this.f30827l != null) {
                HotVideoV2Fragment.this.f30827l.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.g.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (result.isOk()) {
                            List b = JSONUtil.m12168b(result.getData(), HomeData2.class);
                            if (HotVideoV2Fragment.this.f29122h == 1) {
                                HotVideoV2Fragment.this.f30835t.clear();
                            }
                            if (ObjectUtils.m30695b((Collection) b)) {
                                HotVideoV2Fragment.this.f30835t.addAll(b);
                                if (HotVideoV2Fragment.this.f29122h == 1) {
                                    HotVideoV2Fragment.this.m8951a((HomeData2) HotVideoV2Fragment.this.f30835t.get(0));
                                    if (((HomeData2) HotVideoV2Fragment.this.f30835t.get(0)).getType().equals("v")) {
                                        HotVideoV2Fragment.this.f30828m.m8844a(true);
                                        HotVideoV2Fragment.this.f30832q.mo5864O(true);
                                        HotVideoV2Fragment.this.f30832q.mo5865N(true);
                                        EventUtils.m12180c(new RefreshEvent(3, ((HomeData2) HotVideoV2Fragment.this.f30835t.get(0)).getVideo()));
                                    } else {
                                        HotVideoV2Fragment.this.f30828m.m8844a(false);
                                        HotVideoV2Fragment.this.f30832q.mo5864O(false);
                                        HotVideoV2Fragment.this.f30832q.mo5865N(false);
                                        HotVideoV2Fragment.this.f30841z.sendEmptyMessage(1);
                                    }
                                    HotVideoV2Fragment.this.f30834s.notifyDataSetChanged();
                                    HotVideoV2Fragment.this.f30827l.scrollToPosition(0);
                                    if ((C5874a.this.f30851a || HotVideoV2Fragment.this.f30831p == 1) && HotVideoV2Fragment.this.f30827l != null) {
                                        HotVideoV2Fragment.this.f30827l.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.g.a.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                HotVideoV2Fragment.this.m8940b(0);
                                            }
                                        }, 500L);
                                        return;
                                    }
                                    return;
                                }
                                HotVideoV2Fragment.this.f30834s.notifyItemInserted(HotVideoV2Fragment.this.f30836u + 1);
                                HotVideoV2Fragment.this.f30834s.notifyItemRangeChanged(HotVideoV2Fragment.this.f30836u + 1, HotVideoV2Fragment.this.f30835t.size() - HotVideoV2Fragment.this.f30836u);
                                return;
                            }
                            HotVideoV2Fragment.this.f30834s.notifyDataSetChanged();
                            HotVideoV2Fragment.m8920p(HotVideoV2Fragment.this);
                        } else if (result.getCode() == 500) {
                            ToastUtils.m30055a(result.getMessage());
                            HotVideoV2Fragment.this.setStatusError();
                        }
                    }
                }, 500L);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            HotVideoV2Fragment.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8951a(HomeData2 homeData2) {
        int i = this.f30831p;
        if (i == 0) {
            ConfigUtil.m12047a().m12044a(AbstractC5211a.f29079D, homeData2);
        } else if (i == 1) {
            ConfigUtil.m12047a().m12044a(AbstractC5211a.f29078C, homeData2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8940b(int i) {
        GSYVideoManager.m5582b();
        if (!isHidden()) {
            if (this.f30827l.findViewHolderForAdapterPosition(i) != null) {
                RecommendV2Adapter.C5896c cVar = (RecommendV2Adapter.C5896c) this.f30827l.findViewHolderForAdapterPosition(i);
                if (this.f30835t.size() != 0) {
                    HomeData2 homeData2 = this.f30835t.get(i);
                    if (homeData2.getType().equals("v")) {
                        m8943a(cVar, homeData2, i);
                    } else {
                        cVar.f30931m.mo4357U_();
                    }
                }
            } else {
                LogUtils.m31413b("=====temp is null");
            }
        }
    }

    /* renamed from: a */
    private void m8943a(final RecommendV2Adapter.C5896c cVar, final HomeData2 homeData2, final int i) {
        HttpHelper2.m11293a().m11195i(homeData2.getVideo().getId(), new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.g.6
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                String str;
                VideoDetails videoDetails = (VideoDetails) JSONUtil.m12169a(result.getData(), VideoDetails.class);
                if (videoDetails != null) {
                    HotVideoV2Fragment.this.f30838w = videoDetails;
                    HotVideoV2Fragment.this.m8942a(cVar, videoDetails);
                    VideoDetails.AuthError auth_error = videoDetails.getAuth_error();
                    if (auth_error == null) {
                        homeData2.getVideo().setSmu(videoDetails.getMu());
                        HotVideoV2Fragment.this.f30835t.set(i, homeData2);
                        str = videoDetails.getMu();
                    } else {
                        str = homeData2.getVideo().getSmu();
                    }
                    cVar.f30931m.setLooping(true);
                    cVar.f30931m.m9186S_();
                    HashMap hashMap = new HashMap();
                    hashMap.put("Video-id", videoDetails.getId() + "");
                    cVar.f30931m.setPlayPosition(videoDetails.getId());
                    cVar.f30931m.setAuthResult(auth_error);
                    cVar.f30931m.mo5029a(str, true, "这是title");
                    cVar.f30931m.m9183a(((HomeData2) HotVideoV2Fragment.this.f30835t.get(i)).getVideo());
                }
            }

            @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
            public void onError(Response<String> bVar) {
                super.onError(bVar);
            }

            @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8942a(RecommendV2Adapter.C5896c cVar, VideoDetails videoDetails) {
        this.f30839x = new RecommendV2Manager(this, getContext(), (RecommendV2Adapter.C5895b) cVar, videoDetails, this.f30835t.get(this.f30836u), this.f30829n);
    }

    @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
    /* renamed from: a_ */
    public void mo5809a_(@NonNull RefreshLayout jVar) {
        this.f30836u = 0;
        this.f29122h = 1;
        m8932e(true);
    }

    /* renamed from: s */
    public void m8918s() {
        mo5809a_(this.f30832q);
    }

    @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
    /* renamed from: a */
    public void mo5810a(@NonNull RefreshLayout jVar) {
        this.f29122h++;
        m8932e(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m8950a(HomePageAttentionStatusBus homePageAttentionStatusBus) {
        if (homePageAttentionStatusBus != null) {
            m8930f(homePageAttentionStatusBus.getFollowed());
        }
    }

    /* renamed from: f */
    private void m8930f(boolean z) {
        if (this.f30838w != null) {
            RecommendV2Adapter.C5896c cVar = (RecommendV2Adapter.C5896c) this.f30827l.findViewHolderForAdapterPosition(this.f30836u);
            this.f30838w.setIs_attention(z ? 1 : 0);
            RecommendV2Manager kVar = this.f30839x;
            if (kVar != null) {
                kVar.m8867a(this.f30838w);
            }
        }
    }
}
