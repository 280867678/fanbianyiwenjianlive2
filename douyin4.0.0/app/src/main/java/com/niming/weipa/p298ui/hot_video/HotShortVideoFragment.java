package com.niming.weipa.p298ui.hot_video;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.github.rubensousa.gravitysnaphelper.GravityPagerSnapHelper;
import com.github.rubensousa.gravitysnaphelper.GravitySnapHelper;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.VideoPlayTimeModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.hot_video.RecommendAdapter;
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
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HotShortVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002EFB\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0006H\u0002J\b\u0010%\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020#H\u0016J\b\u0010'\u001a\u00020#H\u0002J\u0010\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020*H\u0016J\b\u0010-\u001a\u00020#H\u0016J\u0010\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\rH\u0016J\u0010\u00100\u001a\u00020#2\u0006\u00101\u001a\u000202H\u0016J\u0012\u00103\u001a\u00020#2\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u0010\u00106\u001a\u00020#2\u0006\u00101\u001a\u000202H\u0016J\u0018\u00107\u001a\u00020#2\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\rH\u0016J\u001e\u0010:\u001a\u00020#2\f\u0010;\u001a\b\u0018\u00010<R\u00020=2\u0006\u0010>\u001a\u00020\bH\u0002J\u0010\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020\u0006H\u0002J\u0010\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020\rH\u0002J(\u0010C\u001a\u00020#2\f\u0010;\u001a\b\u0018\u00010<R\u00020=2\b\u0010D\u001a\u0004\u0018\u00010\u000b2\u0006\u0010@\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment;", "Lcom/niming/weipa/base/BaseFragment;", "Lcom/scwang/smartrefresh/layout/listener/OnRefreshListener;", "Lcom/scwang/smartrefresh/layout/listener/OnLoadMoreListener;", "()V", "currentPlayPosition", "", "currentVideoDetails", "Lcom/niming/weipa/model/VideoDetails;", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "isAllowLoadMore", "", "isAuth", "isFinishLikeOperation", "isNeedShowLoading", "keyWord", "", "keysId", "loadDataType", "mCountDownTimer", "Lcom/niming/weipa/utils/downtime/CountDownTimer;", "getMCountDownTimer", "()Lcom/niming/weipa/utils/downtime/CountDownTimer;", "setMCountDownTimer", "(Lcom/niming/weipa/utils/downtime/CountDownTimer;)V", "recommendAdapter", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "recommendManager", "Lcom/niming/weipa/ui/hot_video/RecommendManager;", "snapHelper", "Lcom/github/rubensousa/gravitysnaphelper/GravityPagerSnapHelper;", "targetId", "fetch", "", "page", "getViewRes", "init", "initRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onDestroy", "onHiddenChanged", "hidden", "onLoadMore", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/HomePageAttentionStatusBus;", C1721d.f11583g, "onVisibleToUserChanged", "isVisibleToUser", "invokeInResumeOrPause", "renderVideoWidget", "viewHolder", "Lcom/niming/weipa/ui/hot_video/RecommendAdapter$ViewHolder;", "Lcom/niming/weipa/ui/hot_video/RecommendAdapter;", "videoDetails", "startPlay", "position", "updateAttentionState", "state", "videoViewAuth", "videoInfo", "Companion", "VideoLoadHttpCallBack", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.hot_video.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class HotShortVideoFragment extends AbstractC5212a implements AbstractC6691b, OnRefreshListener {

    /* renamed from: A */
    public static final int f30696A = 19;

    /* renamed from: B */
    public static final int f30697B = 11;

    /* renamed from: C */
    public static final int f30698C = 12;

    /* renamed from: D */
    public static final C5824a f30699D = new C5824a(null);

    /* renamed from: T */
    private static final int f30700T = 0;

    /* renamed from: j */
    public static final int f30701j = 1;

    /* renamed from: k */
    public static final int f30702k = 2;

    /* renamed from: l */
    public static final int f30703l = 3;

    /* renamed from: m */
    public static final int f30704m = 4;

    /* renamed from: n */
    public static final int f30705n = 5;

    /* renamed from: o */
    public static final int f30706o = 6;

    /* renamed from: p */
    public static final int f30707p = 7;

    /* renamed from: q */
    public static final int f30708q = 8;

    /* renamed from: r */
    public static final int f30709r = 9;

    /* renamed from: s */
    public static final int f30710s = 10;

    /* renamed from: t */
    public static final int f30711t = 12;

    /* renamed from: u */
    public static final int f30712u = 13;

    /* renamed from: v */
    public static final int f30713v = 14;

    /* renamed from: w */
    public static final int f30714w = 17;

    /* renamed from: x */
    public static final int f30715x = 18;

    /* renamed from: y */
    public static final int f30716y = 15;

    /* renamed from: z */
    public static final int f30717z = 16;

    /* renamed from: E */
    private HotShortVideoAdapter2 f30718E;

    /* renamed from: F */
    private List<VideoInfo2> f30719F;

    /* renamed from: G */
    private int f30720G;

    /* renamed from: K */
    private String f30724K;

    /* renamed from: L */
    private int f30725L;

    /* renamed from: M */
    private String f30726M;

    /* renamed from: N */
    private boolean f30727N;

    /* renamed from: O */
    private VideoDetails f30728O;

    /* renamed from: P */
    private GravityPagerSnapHelper f30729P;

    /* renamed from: Q */
    private RecommendManager f30730Q;

    /* renamed from: U */
    private HashMap f30733U;

    /* renamed from: H */
    private final boolean f30721H = true;

    /* renamed from: I */
    private boolean f30722I = true;

    /* renamed from: J */
    private int f30723J = 4;
    @Nullable

    /* renamed from: R */
    private CountDownTimer f30731R = new CountDownTimer();

    /* renamed from: S */
    private boolean f30732S = true;

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final HotShortVideoFragment m9102a(@Nullable VideoLoadModel videoLoadModel) {
        return f30699D.m9073a(videoLoadModel);
    }

    /* renamed from: a */
    public View m9104a(int i) {
        if (this.f30733U == null) {
            this.f30733U = new HashMap();
        }
        View view = (View) this.f30733U.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30733U.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_hot_short_video;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9075s();
    }

    /* renamed from: s */
    public void m9075s() {
        HashMap hashMap = this.f30733U;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: d */
    public static final /* synthetic */ HotShortVideoAdapter2 m9083d(HotShortVideoFragment cVar) {
        HotShortVideoAdapter2 bVar = cVar.f30718E;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendAdapter");
        }
        return bVar;
    }

    /* renamed from: a */
    public final void m9092a(@Nullable CountDownTimer aVar) {
        this.f30731R = aVar;
    }

    @Nullable
    /* renamed from: r */
    public final CountDownTimer m9076r() {
        return this.f30731R;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        Bundle arguments = getArguments();
        if (arguments == null) {
            Intrinsics.throwNpe();
        }
        Serializable serializable = arguments.getSerializable("videoLoadModel");
        if (serializable != null) {
            VideoLoadModel videoLoadModel = (VideoLoadModel) serializable;
            this.f30725L = videoLoadModel.getKeysId();
            this.f30726M = videoLoadModel.getKeyWord();
            this.f30722I = videoLoadModel.isAllowLoadMore();
            this.f30732S = videoLoadModel.isAuth();
            this.f30719F = videoLoadModel.getVideoInfos();
            this.f30723J = videoLoadModel.getLoadDataType();
            this.f29122h = videoLoadModel.getCurrentPage();
            List<VideoInfo2> list = this.f30719F;
            if (list != null) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                if (list.size() > 0) {
                    List<VideoInfo2> list2 = this.f30719F;
                    if (list2 == null) {
                        Intrinsics.throwNpe();
                    }
                    VideoInfo2 videoInfo2 = list2.get(0);
                    if (videoInfo2 != null && videoInfo2.getUser() != null) {
                        List<VideoInfo2> list3 = this.f30719F;
                        if (list3 == null) {
                            Intrinsics.throwNpe();
                        }
                        VideoInfo2 videoInfo22 = list3.get(0);
                        if (videoInfo22 == null) {
                            Intrinsics.throwNpe();
                        }
                        VideoInfo2.UserBean user = videoInfo22.getUser();
                        Intrinsics.checkExpressionValueIsNotNull(user, "datas!![0]!!.user");
                        this.f30724K = user.getCode();
                    } else {
                        return;
                    }
                }
            }
            this.f30720G = videoLoadModel.getPosition();
            if (ObjectUtils.m30709a((Collection) this.f30719F)) {
                this.f30719F = new ArrayList();
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.hot_video.VideoLoadModel");
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        if (BarUtils.m29517d()) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                Intrinsics.throwNpe();
            }
            BarUtils.m29531b(activity, getResources().getColor(R.color.main_tab_bg_color));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            Intrinsics.throwNpe();
        }
        BarUtils.m29529b((Activity) activity2, false);
        Activity activity3 = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
        activity3.getWindow().addFlags(128);
        ((XRefreshLayout) m9104a(C5205R.C5207id.refreshLayout)).mo5874E(true);
        ((XRefreshLayout) m9104a(C5205R.C5207id.refreshLayout)).mo5869J(true);
        ((XRefreshLayout) m9104a(C5205R.C5207id.refreshLayout)).mo5856b((RefreshFooter) new BallPulseFooter(this.f28719c).m5786a(SpinnerStyle.Scale).m5785b(-16725347));
        if (this.f30722I) {
            ((XRefreshLayout) m9104a(C5205R.C5207id.refreshLayout)).mo5849b((OnRefreshListener) this);
            ((XRefreshLayout) m9104a(C5205R.C5207id.refreshLayout)).mo5851b((AbstractC6691b) this);
        } else {
            ((XRefreshLayout) m9104a(C5205R.C5207id.refreshLayout)).mo5864O(false);
            ((XRefreshLayout) m9104a(C5205R.C5207id.refreshLayout)).mo5865N(false);
        }
        m9074t();
    }

    /* renamed from: t */
    private final void m9074t() {
        RecyclerView viewPager = (RecyclerView) m9104a(C5205R.C5207id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager, "viewPager");
        viewPager.setLayoutManager(new LinearLayoutManager(this.f28719c));
        List<VideoInfo2> list = this.f30719F;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        this.f30718E = new HotShortVideoAdapter2(list);
        RecyclerView viewPager2 = (RecyclerView) m9104a(C5205R.C5207id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager2, "viewPager");
        HotShortVideoAdapter2 bVar = this.f30718E;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendAdapter");
        }
        viewPager2.setAdapter(bVar);
        this.f30729P = new GravityPagerSnapHelper(80, true, new C5828c());
        GravityPagerSnapHelper cVar = this.f30729P;
        if (cVar == null) {
            Intrinsics.throwNpe();
        }
        cVar.attachToRecyclerView((RecyclerView) m9104a(C5205R.C5207id.viewPager));
        ((RecyclerView) m9104a(C5205R.C5207id.viewPager)).scrollToPosition(this.f30720G);
        ((RecyclerView) m9104a(C5205R.C5207id.viewPager)).postDelayed(new RunnableC5830d(), 500L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "position", "", "onSnap"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.c$c */
    /* loaded from: classes2.dex */
    public static final class C5828c implements GravitySnapHelper.AbstractC2422a {
        C5828c() {
        }

        @Override // com.github.rubensousa.gravitysnaphelper.GravitySnapHelper.AbstractC2422a
        /* renamed from: a */
        public final void mo8910a(final int i) {
            LogUtils.m31413b("===当前 页停止后" + i);
            if (HotShortVideoFragment.this.f30720G != i) {
                VideoPlayTimeModel videoPlayTimeModel = (VideoPlayTimeModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29077B, (Class<Object>) VideoPlayTimeModel.class);
                if (videoPlayTimeModel != null) {
                    FireBaseUtil.m6459a().m6457a(videoPlayTimeModel);
                }
                HotShortVideoFragment.this.f30720G = i;
                int i2 = HotShortVideoFragment.this.f30720G;
                List list = HotShortVideoFragment.this.f30719F;
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                if (i2 < list.size()) {
                    List list2 = HotShortVideoFragment.this.f30719F;
                    if (list2 == null) {
                        Intrinsics.throwNpe();
                    }
                    EventUtils.m12180c(new RefreshEvent(3, list2.get(HotShortVideoFragment.this.f30720G)));
                }
                ((RecyclerView) HotShortVideoFragment.this.m9104a(C5205R.C5207id.viewPager)).postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.c.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        HotShortVideoFragment.this.m9087c(i);
                    }
                }, 500L);
                if (HotShortVideoFragment.this.f30722I) {
                    List list3 = HotShortVideoFragment.this.f30719F;
                    if (list3 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (list3.size() - 3 == HotShortVideoFragment.this.f30720G && HotShortVideoFragment.this.f29122h != 1) {
                        HotShortVideoFragment cVar = HotShortVideoFragment.this;
                        cVar.m9091b(cVar.f29122h);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.c$d */
    /* loaded from: classes2.dex */
    public static final class RunnableC5830d implements Runnable {
        RunnableC5830d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            HotShortVideoFragment cVar = HotShortVideoFragment.this;
            cVar.m9087c(cVar.f30720G);
        }
    }

    /* compiled from: HotShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotShortVideoFragment$videoViewAuth$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.c$e */
    /* loaded from: classes2.dex */
    public static final class C5831e extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ RecommendAdapter.C5878a f30743b;

        /* renamed from: c */
        final /* synthetic */ VideoInfo2 f30744c;

        /* renamed from: d */
        final /* synthetic */ int f30745d;

        C5831e(RecommendAdapter.C5878a aVar, VideoInfo2 videoInfo2, int i) {
            this.f30743b = aVar;
            this.f30744c = videoInfo2;
            this.f30745d = i;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            HotShortVideoFragment.this.m11483q();
            HotShortVideoFragment.this.f30727N = false;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        public void onSuccess(@NotNull Result result) {
            String str;
            Intrinsics.checkParameterIsNotNull(result, "result");
            HotShortVideoFragment.this.f30728O = (VideoDetails) JSONUtil.m12169a(result.getData(), VideoDetails.class);
            if (HotShortVideoFragment.this.f30728O != null) {
                HotShortVideoFragment cVar = HotShortVideoFragment.this;
                RecommendAdapter.C5878a aVar = this.f30743b;
                VideoDetails videoDetails = cVar.f30728O;
                if (videoDetails == null) {
                    Intrinsics.throwNpe();
                }
                cVar.m9094a(aVar, videoDetails);
                VideoDetails videoDetails2 = HotShortVideoFragment.this.f30728O;
                if (videoDetails2 == null) {
                    Intrinsics.throwNpe();
                }
                VideoDetails.AuthError auth_error = videoDetails2.getAuth_error();
                if (auth_error == null) {
                    VideoInfo2 videoInfo2 = this.f30744c;
                    VideoDetails videoDetails3 = HotShortVideoFragment.this.f30728O;
                    if (videoDetails3 == null) {
                        Intrinsics.throwNpe();
                    }
                    videoInfo2.setSmu(videoDetails3.getMu());
                    List list = HotShortVideoFragment.this.f30719F;
                    if (list == null) {
                        Intrinsics.throwNpe();
                    }
                    list.set(this.f30745d, this.f30744c);
                    VideoDetails videoDetails4 = HotShortVideoFragment.this.f30728O;
                    if (videoDetails4 == null) {
                        Intrinsics.throwNpe();
                    }
                    str = videoDetails4.getMu();
                } else {
                    str = this.f30744c.getSmu();
                }
                RecommendAdapter.C5878a aVar2 = this.f30743b;
                if (aVar2 == null) {
                    Intrinsics.throwNpe();
                }
                SampleCoverVideo sampleCoverVideo = aVar2.f30863a;
                Intrinsics.checkExpressionValueIsNotNull(sampleCoverVideo, "viewHolder!!.gsyVideoPlayer");
                sampleCoverVideo.setLooping(true);
                this.f30743b.f30863a.m9186S_();
                HashMap hashMap = new HashMap();
                StringBuilder sb = new StringBuilder();
                VideoDetails videoDetails5 = HotShortVideoFragment.this.f30728O;
                if (videoDetails5 == null) {
                    Intrinsics.throwNpe();
                }
                sb.append(String.valueOf(videoDetails5.getId()));
                sb.append("");
                hashMap.put("Video-id", sb.toString());
                SampleCoverVideo sampleCoverVideo2 = this.f30743b.f30863a;
                Intrinsics.checkExpressionValueIsNotNull(sampleCoverVideo2, "viewHolder.gsyVideoPlayer");
                VideoDetails videoDetails6 = HotShortVideoFragment.this.f30728O;
                if (videoDetails6 == null) {
                    Intrinsics.throwNpe();
                }
                sampleCoverVideo2.setPlayPosition(videoDetails6.getId());
                this.f30743b.f30863a.setAuthResult(auth_error);
                this.f30743b.f30863a.mo5029a(str, true, "这是title");
                SampleCoverVideo sampleCoverVideo3 = this.f30743b.f30863a;
                List list2 = HotShortVideoFragment.this.f30719F;
                if (list2 == null) {
                    Intrinsics.throwNpe();
                }
                sampleCoverVideo3.m9183a((VideoInfo2) list2.get(this.f30745d));
            }
        }
    }

    /* renamed from: a */
    private final void m9093a(RecommendAdapter.C5878a aVar, VideoInfo2 videoInfo2, int i) {
        if (this.f30727N) {
            m11484p();
        }
        HttpHelper2 a = HttpHelper2.m11293a();
        if (videoInfo2 == null) {
            Intrinsics.throwNpe();
        }
        a.m11195i(videoInfo2.getId(), new C5831e(aVar, videoInfo2, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9094a(RecommendAdapter.C5878a aVar, VideoDetails videoDetails) {
        Context context = getContext();
        List<VideoInfo2> list = this.f30719F;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        this.f30730Q = new RecommendManager(this, context, aVar, videoDetails, list.get(this.f30720G), this.f30723J, this.f30731R);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            GSYVideoManager.m5579d();
        } else {
            GSYVideoManager.m5581c();
        }
    }

    @Override // com.niming.framework.base.BaseFragment, com.niming.framework.base.FragmentUserVisibleController.AbstractC5145b
    /* renamed from: a */
    public void mo8941a(boolean z, boolean z2) {
        super.mo8941a(z, z2);
        if (z) {
            GSYVideoManager.m5579d();
        } else {
            GSYVideoManager.m5581c();
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        GSYVideoManager.m5582b();
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        activity.getWindow().clearFlags(128);
        CountDownTimer aVar = this.f30731R;
        if (aVar != null) {
            if (aVar == null) {
                Intrinsics.throwNpe();
            }
            aVar.m6652b();
            this.f30731R = null;
        }
    }

    /* compiled from: HotShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0015¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment$VideoLoadHttpCallBack;", "Lcom/niming/weipa/net/AbsHttpCallback;", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment;)V", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.c$b */
    /* loaded from: classes2.dex */
    public final class C5825b extends AbsHttpCallback {
        public C5825b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        @RequiresApi(api = 23)
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (((XRefreshLayout) HotShortVideoFragment.this.m9104a(C5205R.C5207id.refreshLayout)) != null) {
                XRefreshLayout xRefreshLayout = (XRefreshLayout) HotShortVideoFragment.this.m9104a(C5205R.C5207id.refreshLayout);
                if (xRefreshLayout == null) {
                    Intrinsics.throwNpe();
                }
                xRefreshLayout.mo5826q();
                XRefreshLayout xRefreshLayout2 = (XRefreshLayout) HotShortVideoFragment.this.m9104a(C5205R.C5207id.refreshLayout);
                if (xRefreshLayout2 == null) {
                    Intrinsics.throwNpe();
                }
                xRefreshLayout2.mo5828p();
            }
            if (((RecyclerView) HotShortVideoFragment.this.m9104a(C5205R.C5207id.viewPager)) != null) {
                RecyclerView recyclerView = (RecyclerView) HotShortVideoFragment.this.m9104a(C5205R.C5207id.viewPager);
                if (recyclerView == null) {
                    Intrinsics.throwNpe();
                }
                recyclerView.postDelayed(new RunnableC5826a(result), 500L);
            }
        }

        /* compiled from: HotShortVideoFragment.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.hot_video.c$b$a */
        /* loaded from: classes2.dex */
        static final class RunnableC5826a implements Runnable {

            /* renamed from: b */
            final /* synthetic */ Result f30736b;

            RunnableC5826a(Result result) {
                this.f30736b = result;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List list;
                if (this.f30736b.isOk()) {
                    if (HotShortVideoFragment.this.f30723J == 4 || HotShortVideoFragment.this.f30723J == 9) {
                        list = JSONUtil.m12168b(this.f30736b.getDataStr("data"), VideoInfo2.class);
                        Intrinsics.checkExpressionValueIsNotNull(list, "JSONUtil.parseArray(resu…, VideoInfo2::class.java)");
                    } else {
                        list = JSONUtil.m12168b(this.f30736b.getData(), VideoInfo2.class);
                        Intrinsics.checkExpressionValueIsNotNull(list, "JSONUtil.parseArray(resu…, VideoInfo2::class.java)");
                    }
                    if (HotShortVideoFragment.this.f29122h == 1) {
                        List list2 = HotShortVideoFragment.this.f30719F;
                        if (list2 == null) {
                            Intrinsics.throwNpe();
                        }
                        list2.clear();
                    }
                    List list3 = list;
                    if (ObjectUtils.m30695b((Collection) list3)) {
                        List list4 = HotShortVideoFragment.this.f30719F;
                        if (list4 == null) {
                            Intrinsics.throwNpe();
                        }
                        list4.addAll(list3);
                        if (HotShortVideoFragment.this.f29122h == 1) {
                            List list5 = HotShortVideoFragment.this.f30719F;
                            if (list5 == null) {
                                Intrinsics.throwNpe();
                            }
                            EventUtils.m12180c(new RefreshEvent(3, list5.get(0)));
                            HotShortVideoAdapter2 d = HotShortVideoFragment.m9083d(HotShortVideoFragment.this);
                            if (d == null) {
                                Intrinsics.throwNpe();
                            }
                            d.notifyDataSetChanged();
                            RecyclerView recyclerView = (RecyclerView) HotShortVideoFragment.this.m9104a(C5205R.C5207id.viewPager);
                            if (recyclerView == null) {
                                Intrinsics.throwNpe();
                            }
                            recyclerView.scrollToPosition(HotShortVideoFragment.this.f30720G);
                            if (((RecyclerView) HotShortVideoFragment.this.m9104a(C5205R.C5207id.viewPager)) != null) {
                                RecyclerView recyclerView2 = (RecyclerView) HotShortVideoFragment.this.m9104a(C5205R.C5207id.viewPager);
                                if (recyclerView2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                recyclerView2.postDelayed(new Runnable() { // from class: com.niming.weipa.ui.hot_video.c.b.a.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        HotShortVideoFragment.this.m9087c(HotShortVideoFragment.this.f30720G);
                                    }
                                }, 500L);
                            }
                        } else {
                            HotShortVideoAdapter2 d2 = HotShortVideoFragment.m9083d(HotShortVideoFragment.this);
                            if (d2 == null) {
                                Intrinsics.throwNpe();
                            }
                            d2.notifyItemInserted(HotShortVideoFragment.this.f30720G + 1);
                            HotShortVideoAdapter2 d3 = HotShortVideoFragment.m9083d(HotShortVideoFragment.this);
                            if (d3 == null) {
                                Intrinsics.throwNpe();
                            }
                            int i = HotShortVideoFragment.this.f30720G + 1;
                            List list6 = HotShortVideoFragment.this.f30719F;
                            if (list6 == null) {
                                Intrinsics.throwNpe();
                            }
                            d3.notifyItemRangeChanged(i, list6.size() - HotShortVideoFragment.this.f30720G);
                        }
                        HotShortVideoFragment.this.f29122h++;
                        return;
                    }
                    HotShortVideoFragment cVar = HotShortVideoFragment.this;
                    cVar.f29122h--;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m9091b(int i) {
        switch (this.f30723J) {
            case 1:
            case 3:
            case 6:
            case 7:
            case 11:
            default:
                return;
            case 2:
                HttpHelper2.m11293a().m11291a(this.f29122h, this.f30725L, new C5825b());
                return;
            case 4:
                HttpHelper2.m11293a().m11220e(this.f29122h, this.f30724K, new C5825b());
                return;
            case 5:
                HttpHelper2.m11293a().m11183l(new C5825b());
                return;
            case 8:
                HttpHelper2.m11293a().m11191j(this.f29122h, new C5825b());
                return;
            case 9:
                HttpHelper2.m11293a().m11240c(this.f29122h, this.f30724K, new C5825b());
                return;
            case 10:
                HttpHelper2.m11293a().m11215f(this.f29122h, this.f30725L, new C5825b());
                return;
            case 12:
                HttpHelper2.m11293a().m11181m(this.f29122h, new C5825b());
                return;
            case 13:
                HttpHelper2.m11293a().m11187k(this.f29122h, new C5825b());
                return;
            case 14:
                HttpHelper2.m11293a().m11242c(this.f29122h, this.f30725L, new C5825b());
                return;
            case 15:
                HttpHelper2.m11293a().m11206g(this.f29122h, this.f30726M, new C5825b());
                return;
            case 16:
                HttpHelper2.m11293a().m11289a(this.f29122h, 0, "", "like", new C5825b());
                return;
            case 17:
                HttpHelper2.m11293a().m11291a(this.f29122h, this.f30725L, new C5825b());
                return;
            case 18:
                HttpHelper2.m11293a().m11256b(this.f29122h, this.f30725L, new C5825b());
                return;
            case 19:
                HttpHelper2.m11293a().m11296N(this.f29122h, new C5825b());
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m9087c(int i) {
        if (!isHidden()) {
            RecyclerView recyclerView = (RecyclerView) m9104a(C5205R.C5207id.viewPager);
            if (recyclerView == null) {
                Intrinsics.throwNpe();
            }
            if (recyclerView.findViewHolderForAdapterPosition(i) != null) {
                GSYVideoManager.m5582b();
                LogUtils.m31413b("===== startPlay");
                RecyclerView recyclerView2 = (RecyclerView) m9104a(C5205R.C5207id.viewPager);
                if (recyclerView2 == null) {
                    Intrinsics.throwNpe();
                }
                RecommendAdapter.C5878a aVar = (RecommendAdapter.C5878a) recyclerView2.findViewHolderForAdapterPosition(i);
                List<VideoInfo2> list = this.f30719F;
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                m9093a(aVar, list.get(i), i);
                return;
            }
            LogUtils.m31413b("=====temp is null");
        }
    }

    @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
    /* renamed from: a_ */
    public void mo5809a_(@NotNull RefreshLayout refreshLayout) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        this.f29122h = 1;
        L.m6439a("sssssasa", "onRefresh page = " + this.f29122h);
        m9091b(this.f29122h);
    }

    @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
    /* renamed from: a */
    public void mo5810a(@NotNull RefreshLayout refreshLayout) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        L.m6439a("sssssasa", "onloadMore page = " + this.f29122h);
        m9091b(this.f29122h);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m9103a(@Nullable HomePageAttentionStatusBus homePageAttentionStatusBus) {
        if (homePageAttentionStatusBus != null) {
            m9084c(homePageAttentionStatusBus.getFollowed());
        }
    }

    /* renamed from: c */
    private final void m9084c(boolean z) {
        RecyclerView recyclerView = (RecyclerView) m9104a(C5205R.C5207id.viewPager);
        if (recyclerView == null) {
            Intrinsics.throwNpe();
        }
        RecommendAdapter.C5878a aVar = (RecommendAdapter.C5878a) recyclerView.findViewHolderForAdapterPosition(this.f30720G);
        VideoDetails videoDetails = this.f30728O;
        if (videoDetails == null) {
            Intrinsics.throwNpe();
        }
        videoDetails.setIs_attention(z ? 1 : 0);
        RecommendManager iVar = this.f30730Q;
        if (iVar != null) {
            if (iVar == null) {
                Intrinsics.throwNpe();
            }
            iVar.m8899a(this.f30728O);
        }
    }

    /* compiled from: HotShortVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment$Companion;", "", "()V", "REQUEST_CODE", "", "VIDEO_LOAD_BY_BUY", "VIDEO_LOAD_BY_COINS", "VIDEO_LOAD_BY_HOTTEST", "VIDEO_LOAD_BY_KEYS_ID", "VIDEO_LOAD_BY_LATEST", "VIDEO_LOAD_BY_LIKE_LONG", "VIDEO_LOAD_BY_LIKE_SHORT", "VIDEO_LOAD_BY_USER_UPLOAD", "VIDEO_LOAD_SHORT_VIDEO_BY_ATTENTION", "VIDEO_LOAD_SHORT_VIDEO_BY_FOCUS_ON", "VIDEO_LOAD_SHORT_VIDEO_BY_KEYID", "VIDEO_LOAD_SHORT_VIDEO_BY_KEYWORD", "VIDEO_LOAD_SHORT_VIDEO_HOT_BY_KEYID", "VIDEO_LOAD_SHORT_VIDEO_LATEST_BY_KEYID", "VIDEO_MODULE_SHORT_VIDEO", "VIDEO_PERSON_SHORT_VIDEO", "VIDEO_SEARCH_RECOMMOND_SHORT_VIDEO", "VIDEO_USER_BUY_SHORT_VIDEO", "VISIT_BACK", "VISIT_USER_INFO", "newInstance", "Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment;", "videoLoadModel", "Lcom/niming/weipa/ui/hot_video/VideoLoadModel;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.c$a */
    /* loaded from: classes2.dex */
    public static final class C5824a {
        private C5824a() {
        }

        public /* synthetic */ C5824a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final HotShortVideoFragment m9073a(@Nullable VideoLoadModel videoLoadModel) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("videoLoadModel", videoLoadModel);
            HotShortVideoFragment cVar = new HotShortVideoFragment();
            cVar.setArguments(bundle);
            return cVar;
        }
    }
}
