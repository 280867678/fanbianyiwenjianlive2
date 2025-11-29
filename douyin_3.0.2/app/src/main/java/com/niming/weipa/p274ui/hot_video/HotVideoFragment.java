package com.niming.weipa.p274ui.hot_video;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.github.rubensousa.gravitysnaphelper.GravityPagerSnapHelper;
import com.github.rubensousa.gravitysnaphelper.GravitySnapHelper;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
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
import com.niming.weipa.p274ui.hot_video.RecommendAdapter;
import com.niming.weipa.p274ui.hot_video.dialog_fragment.OnCommentListListener;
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

/* renamed from: com.niming.weipa.ui.hot_video.b */
/* loaded from: classes2.dex */
public class HotVideoFragment extends AbstractC4808a implements OnLoadMoreListener, OnRefreshListener {

    /* renamed from: A */
    public static final int f27707A = 16;

    /* renamed from: B */
    public static final int f27708B = 11;

    /* renamed from: C */
    public static final int f27709C = 12;

    /* renamed from: D */
    private static final int f27710D = 0;

    /* renamed from: m */
    public static final int f27711m = 1;

    /* renamed from: n */
    public static final int f27712n = 2;

    /* renamed from: o */
    public static final int f27713o = 3;

    /* renamed from: p */
    public static final int f27714p = 4;

    /* renamed from: q */
    public static final int f27715q = 5;

    /* renamed from: r */
    public static final int f27716r = 6;

    /* renamed from: s */
    public static final int f27717s = 7;

    /* renamed from: t */
    public static final int f27718t = 8;

    /* renamed from: u */
    public static final int f27719u = 9;

    /* renamed from: v */
    public static final int f27720v = 10;

    /* renamed from: w */
    public static final int f27721w = 12;

    /* renamed from: x */
    public static final int f27722x = 13;

    /* renamed from: y */
    public static final int f27723y = 14;

    /* renamed from: z */
    public static final int f27724z = 15;

    /* renamed from: E */
    private RecommendAdapter f27725E;

    /* renamed from: F */
    private List<VideoInfo2> f27726F;

    /* renamed from: K */
    private TextView f27731K;

    /* renamed from: L */
    private String f27732L;

    /* renamed from: M */
    private int f27733M;

    /* renamed from: N */
    private String f27734N;

    /* renamed from: Q */
    private VideoDetails f27737Q;

    /* renamed from: R */
    private GravityPagerSnapHelper f27738R;

    /* renamed from: S */
    private RecommendManager f27739S;

    /* renamed from: j */
    RecyclerView f27741j;

    /* renamed from: k */
    XRefreshLayout f27742k;

    /* renamed from: l */
    LinearLayoutManager f27743l;

    /* renamed from: G */
    private int f27727G = 0;

    /* renamed from: H */
    private boolean f27728H = true;

    /* renamed from: I */
    private boolean f27729I = true;

    /* renamed from: J */
    private int f27730J = 4;

    /* renamed from: O */
    private boolean f27735O = false;

    /* renamed from: P */
    private boolean f27736P = false;

    /* renamed from: T */
    private boolean f27740T = true;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_hot_video;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: m */
    static /* synthetic */ int m8005m(HotVideoFragment bVar) {
        int i = bVar.f26886h;
        bVar.f26886h = i + 1;
        return i;
    }

    /* renamed from: n */
    static /* synthetic */ int m8004n(HotVideoFragment bVar) {
        int i = bVar.f26886h;
        bVar.f26886h = i - 1;
        return i;
    }

    /* renamed from: a */
    public static HotVideoFragment m8028a(VideoLoadModel videoLoadModel) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("videoLoadModel", videoLoadModel);
        HotVideoFragment bVar = new HotVideoFragment();
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        VideoLoadModel videoLoadModel = (VideoLoadModel) getArguments().getSerializable("videoLoadModel");
        this.f27733M = videoLoadModel.getKeysId();
        this.f27734N = videoLoadModel.getKeyWord();
        this.f27729I = videoLoadModel.isAllowLoadMore();
        this.f27740T = videoLoadModel.isAuth();
        this.f27726F = videoLoadModel.getVideoInfos();
        this.f27730J = videoLoadModel.getLoadDataType();
        this.f26886h = videoLoadModel.getCurrentPage();
        List<VideoInfo2> list = this.f27726F;
        if (list != null && list.size() > 0) {
            VideoInfo2 videoInfo2 = this.f27726F.get(0);
            if (videoInfo2 != null && videoInfo2.getUser() != null) {
                this.f27732L = this.f27726F.get(0).getUser().getCode();
            } else {
                return;
            }
        }
        this.f27727G = videoLoadModel.getPosition();
        if (ObjectUtils.m27083a((Collection) this.f27726F)) {
            this.f27726F = new ArrayList();
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        if (BarUtils.m26407d()) {
            BarUtils.m26420b(getActivity(), getResources().getColor(R.color.main_tab_bg_color));
        }
        BarUtils.m26418b((Activity) getActivity(), false);
        this.f26512c.getWindow().addFlags(128);
        this.f27741j = (RecyclerView) view.findViewById(R.id.view_pager);
        this.f27742k = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        this.f27742k.mo5953E(true);
        this.f27742k.mo5948J(true);
        this.f27731K = (TextView) view.findViewById(R.id.tv_skip);
        this.f27731K.setVisibility(8);
        this.f27742k.mo5935b((RefreshFooter) new BallPulseFooter(this.f26512c).m5865a(SpinnerStyle.Scale).m5864b(-16725347));
        if (this.f27729I) {
            this.f27742k.mo5928b((OnRefreshListener) this);
            this.f27742k.mo5930b((OnLoadMoreListener) this);
        } else {
            this.f27742k.mo5943O(false);
            this.f27742k.mo5944N(false);
        }
        this.f27743l = new LinearLayoutManager(this.f26512c);
        this.f27741j.setLayoutManager(this.f27743l);
        this.f27725E = new RecommendAdapter(this.f26512c, this.f27726F);
        this.f27741j.setAdapter(this.f27725E);
        this.f27725E.m7961a(new OnCommentListListener() { // from class: com.niming.weipa.ui.hot_video.b.1
            @Override // com.niming.weipa.p274ui.hot_video.dialog_fragment.OnCommentListListener
            /* renamed from: a */
            public void mo7909a(VideoInfo2.CategoryBean categoryBean) {
                DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
                FireBaseUtil a = FireBaseUtil.m6407a();
                a.m6404a("次级视频-点击标签 category = " + categoryBean.getTitle() + "；id = " + categoryBean.getType_id());
                dataBean.setKeys_title(categoryBean.getTitle());
                dataBean.setKey_id(categoryBean.getType_id());
                DiscoveredDetailActivity2.f27116c.m8751a(HotVideoFragment.this.f26512c, dataBean);
            }
        });
        this.f27738R = new GravityPagerSnapHelper(80, true, new GravitySnapHelper.AbstractC2060a() { // from class: com.niming.weipa.ui.hot_video.b.2
            @Override // com.github.rubensousa.gravitysnaphelper.GravitySnapHelper.AbstractC2060a
            /* renamed from: a */
            public void mo7965a(final int i) {
                LogUtils.m27671b("===当前 页停止后" + i);
                if (HotVideoFragment.this.f27727G != i) {
                    VideoPlayTimeModel videoPlayTimeModel = (VideoPlayTimeModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26841A, (Class<Object>) VideoPlayTimeModel.class);
                    if (videoPlayTimeModel != null) {
                        FireBaseUtil.m6407a().m6405a(videoPlayTimeModel);
                    }
                    HotVideoFragment.this.f27727G = i;
                    if (HotVideoFragment.this.f27727G < HotVideoFragment.this.f27726F.size()) {
                        EventUtils.m9790c(new RefreshEvent(3, HotVideoFragment.this.f27726F.get(HotVideoFragment.this.f27727G)));
                    }
                    HotVideoFragment.this.f27741j.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.b.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            HotVideoFragment.this.m8020b(i);
                        }
                    }, 500L);
                    if (HotVideoFragment.this.f27729I) {
                        LogUtils.m27672b("GravityPagerSnapHelper", "datas size = " + HotVideoFragment.this.f27726F.size() + "  ;currentPage = " + HotVideoFragment.this.f26886h + "  ;currentPlayPosition = " + HotVideoFragment.this.f27727G);
                        if (HotVideoFragment.this.f27726F.size() - 3 == HotVideoFragment.this.f27727G && HotVideoFragment.this.f26886h != 1) {
                            HotVideoFragment bVar = HotVideoFragment.this;
                            bVar.m8030a(bVar.f26886h);
                        }
                    }
                }
            }
        });
        this.f27738R.mo23810a(this.f27741j);
        this.f27741j.m32926e(this.f27727G);
        this.f27741j.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.b.3
            @Override // java.lang.Runnable
            public void run() {
                HotVideoFragment bVar = HotVideoFragment.this;
                bVar.m8020b(bVar.f27727G);
            }
        }, 500L);
    }

    /* renamed from: a */
    private void m8021a(final RecommendAdapter.C5097a aVar, final VideoInfo2 videoInfo2, final int i) {
        if (this.f27735O) {
            m9132q();
        }
        HttpHelper2.m8877a().m8843d(videoInfo2.getId(), new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.b.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback, com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
            public void onFinish() {
                super.onFinish();
                HotVideoFragment.this.m9131r();
                HotVideoFragment.this.f27735O = false;
            }

            @Override // com.niming.weipa.p272d.AbsHttpCallback
            public void onSuccess(Result result) {
                String str;
                HotVideoFragment.this.f27737Q = (VideoDetails) JSONUtil.m9779a(result.getData(), VideoDetails.class);
                if (HotVideoFragment.this.f27737Q != null) {
                    HotVideoFragment bVar = HotVideoFragment.this;
                    bVar.m8022a(aVar, bVar.f27737Q);
                    VideoDetails.AuthError auth_error = HotVideoFragment.this.f27737Q.getAuth_error();
                    if (auth_error == null) {
                        videoInfo2.setSmu(HotVideoFragment.this.f27737Q.getMu());
                        HotVideoFragment.this.f27726F.set(i, videoInfo2);
                        str = HotVideoFragment.this.f27737Q.getMu();
                    } else {
                        str = videoInfo2.getSmu();
                    }
                    aVar.f27792F.setLooping(true);
                    aVar.f27792F.m8052h();
                    HashMap hashMap = new HashMap();
                    hashMap.put("Video-id", HotVideoFragment.this.f27737Q.getId() + "");
                    aVar.f27792F.setPlayPosition(HotVideoFragment.this.f27737Q.getId());
                    aVar.f27792F.setAuthResult(auth_error);
                    aVar.f27792F.mo5114a(str, true, "这是title");
                    aVar.f27792F.m8062a((VideoInfo2) HotVideoFragment.this.f27726F.get(i));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8022a(RecommendAdapter.C5097a aVar, VideoDetails videoDetails) {
        this.f27739S = new RecommendManager(this, getContext(), aVar, videoDetails, this.f27726F.get(this.f27727G), this.f27730J);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            GSYVideoManager.m5658d();
        } else {
            GSYVideoManager.m5660c();
        }
    }

    @Override // com.niming.framework.base.BaseFragment, com.niming.framework.base.FragmentUserVisibleController.AbstractC4747b
    /* renamed from: a */
    public void mo7586a(boolean z, boolean z2) {
        super.mo7586a(z, z2);
        if (z) {
            GSYVideoManager.m5658d();
        } else {
            GSYVideoManager.m5660c();
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        GSYVideoManager.m5661b();
        this.f26512c.getWindow().clearFlags(128);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotVideoFragment.java */
    /* renamed from: com.niming.weipa.ui.hot_video.b$a */
    /* loaded from: classes2.dex */
    public class C5085a extends AbsHttpCallback {
        C5085a() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        @RequiresApi(api = 23)
        protected void onSuccess(final Result result) {
            if (HotVideoFragment.this.f27742k != null) {
                HotVideoFragment.this.f27742k.mo5905q();
                HotVideoFragment.this.f27742k.mo5907p();
            }
            if (HotVideoFragment.this.f27741j != null) {
                HotVideoFragment.this.f27741j.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.b.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        List list;
                        if (result.isOk()) {
                            if (HotVideoFragment.this.f27730J == 4 || HotVideoFragment.this.f27730J == 9) {
                                list = JSONUtil.m9778b(result.getDataStr("data"), VideoInfo2.class);
                            } else {
                                list = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                            }
                            if (HotVideoFragment.this.f26886h == 1) {
                                HotVideoFragment.this.f27726F.clear();
                            }
                            if (ObjectUtils.m27070b((Collection) list)) {
                                HotVideoFragment.this.f27726F.addAll(list);
                                if (HotVideoFragment.this.f26886h == 1) {
                                    EventUtils.m9790c(new RefreshEvent(3, HotVideoFragment.this.f27726F.get(0)));
                                    HotVideoFragment.this.f27725E.notifyDataSetChanged();
                                    HotVideoFragment.this.f27741j.m32926e(HotVideoFragment.this.f27727G);
                                    if (HotVideoFragment.this.f27741j != null) {
                                        HotVideoFragment.this.f27741j.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.b.a.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                HotVideoFragment.this.m8020b(HotVideoFragment.this.f27727G);
                                            }
                                        }, 500L);
                                    }
                                } else {
                                    HotVideoFragment.this.f27725E.notifyItemInserted(HotVideoFragment.this.f27727G + 1);
                                    HotVideoFragment.this.f27725E.notifyItemRangeChanged(HotVideoFragment.this.f27727G + 1, HotVideoFragment.this.f27726F.size() - HotVideoFragment.this.f27727G);
                                }
                                HotVideoFragment.m8005m(HotVideoFragment.this);
                                return;
                            }
                            HotVideoFragment.m8004n(HotVideoFragment.this);
                        }
                    }
                }, 500L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8030a(int i) {
        switch (this.f27730J) {
            case 1:
            case 3:
            case 6:
            case 7:
            case 11:
            default:
                return;
            case 2:
                HttpHelper2.m8877a().m8876a(this.f26886h, this.f27733M, new C5085a());
                return;
            case 4:
                HttpHelper2.m8877a().m8838e(this.f26886h, this.f27732L, new C5085a());
                return;
            case 5:
                HttpHelper2.m8877a().m8819j(new C5085a());
                return;
            case 8:
                HttpHelper2.m8877a().m8839e(this.f26886h, new C5085a());
                return;
            case 9:
                HttpHelper2.m8877a().m8849c(this.f26886h, this.f27732L, new C5085a());
                return;
            case 10:
                HttpHelper2.m8877a().m8851c(this.f26886h, this.f27733M, new C5085a());
                return;
            case 12:
                HttpHelper2.m8877a().m8827h(this.f26886h, new C5085a());
                return;
            case 13:
                HttpHelper2.m8877a().m8835f(this.f26886h, new C5085a());
                return;
            case 14:
                HttpHelper2.m8877a().m8876a(this.f26886h, this.f27733M, new C5085a());
                return;
            case 15:
                HttpHelper2.m8877a().m8830g(this.f26886h, this.f27734N, new C5085a());
                return;
            case 16:
                HttpHelper2.m8877a().m8817k(this.f26886h, new C5085a());
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8020b(int i) {
        if (!isHidden()) {
            if (this.f27741j.m32906j(i) != null) {
                GSYVideoManager.m5661b();
                LogUtils.m27671b("===== startPlay");
                m8021a((RecommendAdapter.C5097a) this.f27741j.m32906j(i), this.f27726F.get(i), i);
                return;
            }
            LogUtils.m27671b("=====temp is null");
        }
    }

    @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
    /* renamed from: a_ */
    public void mo5888a_(@NonNull RefreshLayout jVar) {
        this.f26886h = 1;
        L.m6387a("sssssasa", "onRefresh page = " + this.f26886h);
        m8030a(this.f26886h);
    }

    @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
    /* renamed from: a */
    public void mo5889a(@NonNull RefreshLayout jVar) {
        L.m6387a("sssssasa", "onloadMore page = " + this.f26886h);
        m8030a(this.f26886h);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m8029a(HomePageAttentionStatusBus homePageAttentionStatusBus) {
        if (homePageAttentionStatusBus != null) {
            m8015c(homePageAttentionStatusBus.getFollowed());
        }
    }

    /* renamed from: c */
    private void m8015c(boolean z) {
        RecommendAdapter.C5097a aVar = (RecommendAdapter.C5097a) this.f27741j.m32906j(this.f27727G);
        this.f27737Q.setIs_attention(z ? 1 : 0);
        RecommendManager eVar = this.f27739S;
        if (eVar != null) {
            eVar.m7898a(this.f27737Q);
        }
    }
}
