package com.niming.weipa.ui.hot_video;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.k0;
import com.github.rubensousa.gravitysnaphelper.d;
import com.niming.framework.b.g;
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.VideoPlayTimeModel;
import com.niming.weipa.ui.hot_video.h;
import com.niming.weipa.utils.q;
import com.niming.weipa.utils.u;
import com.scwang.smartrefresh.layout.b.f;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002EFB\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0006H\u0002J\b\u0010%\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020#H\u0016J\b\u0010'\u001a\u00020#H\u0002J\u0010\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020*H\u0016J\b\u0010-\u001a\u00020#H\u0016J\u0010\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\rH\u0016J\u0010\u00100\u001a\u00020#2\u0006\u00101\u001a\u000202H\u0016J\u0012\u00103\u001a\u00020#2\b\u00104\u001a\u0004\u0018\u000105H\u0007J\u0010\u00106\u001a\u00020#2\u0006\u00101\u001a\u000202H\u0016J\u0018\u00107\u001a\u00020#2\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\rH\u0016J\u001e\u0010:\u001a\u00020#2\f\u0010;\u001a\b\u0018\u00010<R\u00020=2\u0006\u0010>\u001a\u00020\bH\u0002J\u0010\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020\u0006H\u0002J\u0010\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020\rH\u0002J(\u0010C\u001a\u00020#2\f\u0010;\u001a\b\u0018\u00010<R\u00020=2\b\u0010D\u001a\u0004\u0018\u00010\u000b2\u0006\u0010@\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment;", "Lcom/niming/weipa/base/BaseFragment;", "Lcom/scwang/smartrefresh/layout/listener/OnRefreshListener;", "Lcom/scwang/smartrefresh/layout/listener/OnLoadMoreListener;", "()V", "currentPlayPosition", "", "currentVideoDetails", "Lcom/niming/weipa/model/VideoDetails;", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "isAllowLoadMore", "", "isAuth", "isFinishLikeOperation", "isNeedShowLoading", "keyWord", "", "keysId", "loadDataType", "mCountDownTimer", "Lcom/niming/weipa/utils/downtime/CountDownTimer;", "getMCountDownTimer", "()Lcom/niming/weipa/utils/downtime/CountDownTimer;", "setMCountDownTimer", "(Lcom/niming/weipa/utils/downtime/CountDownTimer;)V", "recommendAdapter", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "recommendManager", "Lcom/niming/weipa/ui/hot_video/RecommendManager;", "snapHelper", "Lcom/github/rubensousa/gravitysnaphelper/GravityPagerSnapHelper;", "targetId", "fetch", "", "page", "getViewRes", "init", "initRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onDestroy", "onHiddenChanged", "hidden", "onLoadMore", "refreshLayout", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onMessageEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/HomePageAttentionStatusBus;", com.alipay.sdk.widget.d.D0, "onVisibleToUserChanged", "isVisibleToUser", "invokeInResumeOrPause", "renderVideoWidget", "viewHolder", "Lcom/niming/weipa/ui/hot_video/RecommendAdapter$ViewHolder;", "Lcom/niming/weipa/ui/hot_video/RecommendAdapter;", "videoDetails", "startPlay", "position", "updateAttentionState", "state", "videoViewAuth", "videoInfo", "Companion", "VideoLoadHttpCallBack", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class c extends com.niming.weipa.base.a implements com.scwang.smartrefresh.layout.c.d, com.scwang.smartrefresh.layout.c.b {
    private static final int R0 = 0;
    public static final int S0 = 1;
    public static final int T0 = 2;
    public static final int U0 = 3;
    public static final int V0 = 4;
    public static final int W0 = 5;
    public static final int X0 = 6;
    public static final int Y0 = 7;
    public static final int Z0 = 8;
    public static final int a1 = 9;
    public static final int b1 = 10;
    public static final int c1 = 12;
    public static final int d1 = 13;
    public static final int e1 = 14;
    public static final int f1 = 17;
    public static final int g1 = 18;
    public static final int h1 = 15;
    public static final int i1 = 16;
    public static final int j1 = 19;
    public static final int k1 = 11;
    public static final int l1 = 12;
    public static final a m1 = new a(null);
    private com.niming.weipa.ui.hot_video.b B0;
    private List<VideoInfo2> C0;
    private int D0;
    private String H0;
    private int I0;
    private String J0;
    private boolean K0;
    private VideoDetails L0;
    private com.github.rubensousa.gravitysnaphelper.c M0;
    private i N0;
    private HashMap Q0;
    private final boolean E0 = true;
    private boolean F0 = true;
    private int G0 = 4;
    @Nullable
    private com.niming.weipa.utils.g0.a O0 = new com.niming.weipa.utils.g0.a();
    private boolean P0 = true;

    /* compiled from: HotShortVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        @NotNull
        public final c a(@Nullable VideoLoadModel videoLoadModel) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("videoLoadModel", videoLoadModel);
            c cVar = new c();
            cVar.setArguments(bundle);
            return cVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: HotShortVideoFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0015¨\u0006\u0007"}, d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment$VideoLoadHttpCallBack;", "Lcom/niming/weipa/net/AbsHttpCallback;", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment;)V", "onSuccess", "", j.f3202c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public final class b extends com.niming.weipa.e.a {

        /* compiled from: HotShortVideoFragment.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
        /* loaded from: classes2.dex */
        static final class a implements Runnable {
            final /* synthetic */ Result p0;

            /* compiled from: HotShortVideoFragment.kt */
            /* renamed from: com.niming.weipa.ui.hot_video.c$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            static final class RunnableC0314a implements Runnable {
                RunnableC0314a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = c.this;
                    cVar.c(cVar.D0);
                }
            }

            a(Result result) {
                this.p0 = result;
            }

            @Override // java.lang.Runnable
            public final void run() {
                List list;
                if (this.p0.isOk()) {
                    if (c.this.G0 == 4 || c.this.G0 == 9) {
                        list = g.a(this.p0.getDataStr("data"), VideoInfo2.class);
                        Intrinsics.checkExpressionValueIsNotNull(list, "JSONUtil.parseArray(resu…, VideoInfo2::class.java)");
                    } else {
                        list = g.a(this.p0.getData(), VideoInfo2.class);
                        Intrinsics.checkExpressionValueIsNotNull(list, "JSONUtil.parseArray(resu…, VideoInfo2::class.java)");
                    }
                    if (((com.niming.weipa.base.a) c.this).w0 == 1) {
                        List list2 = c.this.C0;
                        if (list2 == null) {
                            Intrinsics.throwNpe();
                        }
                        list2.clear();
                    }
                    if (k0.b((Collection) list)) {
                        List list3 = c.this.C0;
                        if (list3 == null) {
                            Intrinsics.throwNpe();
                        }
                        list3.addAll(list);
                        if (((com.niming.weipa.base.a) c.this).w0 == 1) {
                            List list4 = c.this.C0;
                            if (list4 == null) {
                                Intrinsics.throwNpe();
                            }
                            com.niming.framework.b.d.b(new RefreshEvent(3, list4.get(0)));
                            com.niming.weipa.ui.hot_video.b f = c.f(c.this);
                            if (f == null) {
                                Intrinsics.throwNpe();
                            }
                            f.notifyDataSetChanged();
                            RecyclerView recyclerView = (RecyclerView) c.this.a(R.id.viewPager);
                            if (recyclerView == null) {
                                Intrinsics.throwNpe();
                            }
                            recyclerView.scrollToPosition(c.this.D0);
                            if (((RecyclerView) c.this.a(R.id.viewPager)) != null) {
                                RecyclerView recyclerView2 = (RecyclerView) c.this.a(R.id.viewPager);
                                if (recyclerView2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                recyclerView2.postDelayed(new RunnableC0314a(), 500L);
                            }
                        } else {
                            com.niming.weipa.ui.hot_video.b f2 = c.f(c.this);
                            if (f2 == null) {
                                Intrinsics.throwNpe();
                            }
                            f2.notifyItemInserted(c.this.D0 + 1);
                            com.niming.weipa.ui.hot_video.b f3 = c.f(c.this);
                            if (f3 == null) {
                                Intrinsics.throwNpe();
                            }
                            int i = c.this.D0 + 1;
                            List list5 = c.this.C0;
                            if (list5 == null) {
                                Intrinsics.throwNpe();
                            }
                            f3.notifyItemRangeChanged(i, list5.size() - c.this.D0);
                        }
                        ((com.niming.weipa.base.a) c.this).w0++;
                        return;
                    }
                    c cVar = c.this;
                    ((com.niming.weipa.base.a) cVar).w0--;
                }
            }
        }

        public b() {
        }

        @Override // com.niming.weipa.e.a
        @RequiresApi(api = 23)
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (((XRefreshLayout) c.this.a(R.id.refreshLayout)) != null) {
                XRefreshLayout xRefreshLayout = (XRefreshLayout) c.this.a(R.id.refreshLayout);
                if (xRefreshLayout == null) {
                    Intrinsics.throwNpe();
                }
                xRefreshLayout.g();
                XRefreshLayout xRefreshLayout2 = (XRefreshLayout) c.this.a(R.id.refreshLayout);
                if (xRefreshLayout2 == null) {
                    Intrinsics.throwNpe();
                }
                xRefreshLayout2.b();
            }
            if (((RecyclerView) c.this.a(R.id.viewPager)) != null) {
                RecyclerView recyclerView = (RecyclerView) c.this.a(R.id.viewPager);
                if (recyclerView == null) {
                    Intrinsics.throwNpe();
                }
                recyclerView.postDelayed(new a(result), 500L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "position", "", "onSnap"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.niming.weipa.ui.hot_video.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0315c implements d.a {

        /* compiled from: HotShortVideoFragment.kt */
        /* renamed from: com.niming.weipa.ui.hot_video.c$c$a */
        /* loaded from: classes2.dex */
        static final class a implements Runnable {
            final /* synthetic */ int p0;

            a(int i) {
                this.p0 = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c.this.c(this.p0);
            }
        }

        C0315c() {
        }

        @Override // com.github.rubensousa.gravitysnaphelper.d.a
        public final void a(int i) {
            LogUtils.b("===当前 页停止后" + i);
            if (c.this.D0 != i) {
                VideoPlayTimeModel videoPlayTimeModel = (VideoPlayTimeModel) h.a().a(com.niming.weipa.b.a.B, (Class<Object>) VideoPlayTimeModel.class);
                if (videoPlayTimeModel != null) {
                    q.b().a(videoPlayTimeModel);
                }
                c.this.D0 = i;
                int i2 = c.this.D0;
                List list = c.this.C0;
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                if (i2 < list.size()) {
                    List list2 = c.this.C0;
                    if (list2 == null) {
                        Intrinsics.throwNpe();
                    }
                    com.niming.framework.b.d.b(new RefreshEvent(3, list2.get(c.this.D0)));
                }
                ((RecyclerView) c.this.a(R.id.viewPager)).postDelayed(new a(i), 500L);
                if (c.this.F0) {
                    List list3 = c.this.C0;
                    if (list3 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (list3.size() - 3 == c.this.D0 && ((com.niming.weipa.base.a) c.this).w0 != 1) {
                        c cVar = c.this;
                        cVar.b(((com.niming.weipa.base.a) cVar).w0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            cVar.c(cVar.D0);
        }
    }

    /* compiled from: HotShortVideoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h.b f8800b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ VideoInfo2 f8801c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f8802d;

        e(h.b bVar, VideoInfo2 videoInfo2, int i) {
            this.f8800b = bVar;
            this.f8801c = videoInfo2;
            this.f8802d = i;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            c.this.o();
            c.this.K0 = false;
        }

        @Override // com.niming.weipa.e.a
        public void onSuccess(@NotNull Result result) {
            String str;
            Intrinsics.checkParameterIsNotNull(result, "result");
            c.this.L0 = (VideoDetails) g.b(result.getData(), VideoDetails.class);
            if (c.this.L0 != null) {
                c cVar = c.this;
                h.b bVar = this.f8800b;
                VideoDetails videoDetails = cVar.L0;
                if (videoDetails == null) {
                    Intrinsics.throwNpe();
                }
                cVar.a(bVar, videoDetails);
                VideoDetails videoDetails2 = c.this.L0;
                if (videoDetails2 == null) {
                    Intrinsics.throwNpe();
                }
                VideoDetails.AuthError auth_error = videoDetails2.getAuth_error();
                if (auth_error == null) {
                    VideoInfo2 videoInfo2 = this.f8801c;
                    VideoDetails videoDetails3 = c.this.L0;
                    if (videoDetails3 == null) {
                        Intrinsics.throwNpe();
                    }
                    videoInfo2.setSmu(videoDetails3.getMu());
                    List list = c.this.C0;
                    if (list == null) {
                        Intrinsics.throwNpe();
                    }
                    list.set(this.f8802d, this.f8801c);
                    VideoDetails videoDetails4 = c.this.L0;
                    if (videoDetails4 == null) {
                        Intrinsics.throwNpe();
                    }
                    str = videoDetails4.getMu();
                } else {
                    str = this.f8801c.getSmu();
                }
                h.b bVar2 = this.f8800b;
                if (bVar2 == null) {
                    Intrinsics.throwNpe();
                }
                SampleCoverVideo sampleCoverVideo = bVar2.f8842a;
                Intrinsics.checkExpressionValueIsNotNull(sampleCoverVideo, "viewHolder!!.gsyVideoPlayer");
                sampleCoverVideo.setLooping(true);
                this.f8800b.f8842a.R0();
                HashMap hashMap = new HashMap();
                StringBuilder sb = new StringBuilder();
                VideoDetails videoDetails5 = c.this.L0;
                if (videoDetails5 == null) {
                    Intrinsics.throwNpe();
                }
                sb.append(String.valueOf(videoDetails5.getId()));
                sb.append("");
                hashMap.put("Video-id", sb.toString());
                SampleCoverVideo sampleCoverVideo2 = this.f8800b.f8842a;
                Intrinsics.checkExpressionValueIsNotNull(sampleCoverVideo2, "viewHolder.gsyVideoPlayer");
                VideoDetails videoDetails6 = c.this.L0;
                if (videoDetails6 == null) {
                    Intrinsics.throwNpe();
                }
                sampleCoverVideo2.setPlayPosition(videoDetails6.getId());
                this.f8800b.f8842a.setAuthResult(auth_error);
                this.f8800b.f8842a.a(str, true, "这是title");
                SampleCoverVideo sampleCoverVideo3 = this.f8800b.f8842a;
                List list2 = c.this.C0;
                if (list2 == null) {
                    Intrinsics.throwNpe();
                }
                sampleCoverVideo3.a((VideoInfo2) list2.get(this.f8802d));
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final c a(@Nullable VideoLoadModel videoLoadModel) {
        return m1.a(videoLoadModel);
    }

    public static final /* synthetic */ com.niming.weipa.ui.hot_video.b f(c cVar) {
        com.niming.weipa.ui.hot_video.b bVar = cVar.B0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendAdapter");
        }
        return bVar;
    }

    private final void v() {
        RecyclerView viewPager = (RecyclerView) a(R.id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager, "viewPager");
        viewPager.setLayoutManager(new LinearLayoutManager(this.q0));
        List<VideoInfo2> list = this.C0;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        this.B0 = new com.niming.weipa.ui.hot_video.b(list);
        RecyclerView viewPager2 = (RecyclerView) a(R.id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager2, "viewPager");
        com.niming.weipa.ui.hot_video.b bVar = this.B0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendAdapter");
        }
        viewPager2.setAdapter(bVar);
        this.M0 = new com.github.rubensousa.gravitysnaphelper.c(80, true, new C0315c());
        com.github.rubensousa.gravitysnaphelper.c cVar = this.M0;
        if (cVar == null) {
            Intrinsics.throwNpe();
        }
        cVar.attachToRecyclerView((RecyclerView) a(R.id.viewPager));
        ((RecyclerView) a(R.id.viewPager)).scrollToPosition(this.D0);
        ((RecyclerView) a(R.id.viewPager)).postDelayed(new d(), 500L);
    }

    public View a(int i) {
        if (this.Q0 == null) {
            this.Q0 = new HashMap();
        }
        View view = (View) this.Q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.Q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_hot_short_video;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        Bundle arguments = getArguments();
        if (arguments == null) {
            Intrinsics.throwNpe();
        }
        Serializable serializable = arguments.getSerializable("videoLoadModel");
        if (serializable != null) {
            VideoLoadModel videoLoadModel = (VideoLoadModel) serializable;
            this.I0 = videoLoadModel.getKeysId();
            this.J0 = videoLoadModel.getKeyWord();
            this.F0 = videoLoadModel.isAllowLoadMore();
            this.P0 = videoLoadModel.isAuth();
            this.C0 = videoLoadModel.getVideoInfos();
            this.G0 = videoLoadModel.getLoadDataType();
            this.w0 = videoLoadModel.getCurrentPage();
            List<VideoInfo2> list = this.C0;
            if (list != null) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                if (list.size() > 0) {
                    List<VideoInfo2> list2 = this.C0;
                    if (list2 == null) {
                        Intrinsics.throwNpe();
                    }
                    VideoInfo2 videoInfo2 = list2.get(0);
                    if (videoInfo2 != null && videoInfo2.getUser() != null) {
                        List<VideoInfo2> list3 = this.C0;
                        if (list3 == null) {
                            Intrinsics.throwNpe();
                        }
                        VideoInfo2 videoInfo22 = list3.get(0);
                        if (videoInfo22 == null) {
                            Intrinsics.throwNpe();
                        }
                        VideoInfo2.UserBean user = videoInfo22.getUser();
                        Intrinsics.checkExpressionValueIsNotNull(user, "datas!![0]!!.user");
                        this.H0 = user.getCode();
                    } else {
                        return;
                    }
                }
            }
            this.D0 = videoLoadModel.getPosition();
            if (k0.a((Collection) this.C0)) {
                this.C0 = new ArrayList();
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.hot_video.VideoLoadModel");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.shuyu.gsyvideoplayer.d.C();
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        activity.getWindow().clearFlags(128);
        com.niming.weipa.utils.g0.a aVar = this.O0;
        if (aVar != null) {
            if (aVar == null) {
                Intrinsics.throwNpe();
            }
            aVar.a();
            this.O0 = null;
        }
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            com.shuyu.gsyvideoplayer.d.B();
        } else {
            com.shuyu.gsyvideoplayer.d.A();
        }
    }

    public void t() {
        HashMap hashMap = this.Q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final com.niming.weipa.utils.g0.a u() {
        return this.O0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(int i) {
        if (!isHidden()) {
            RecyclerView recyclerView = (RecyclerView) a(R.id.viewPager);
            if (recyclerView == null) {
                Intrinsics.throwNpe();
            }
            if (recyclerView.findViewHolderForAdapterPosition(i) != null) {
                com.shuyu.gsyvideoplayer.d.C();
                LogUtils.b("===== startPlay");
                RecyclerView recyclerView2 = (RecyclerView) a(R.id.viewPager);
                if (recyclerView2 == null) {
                    Intrinsics.throwNpe();
                }
                h.b bVar = (h.b) recyclerView2.findViewHolderForAdapterPosition(i);
                List<VideoInfo2> list = this.C0;
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                a(bVar, list.get(i), i);
                return;
            }
            LogUtils.b("=====temp is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i) {
        switch (this.G0) {
            case 1:
            case 3:
            case 6:
            case 7:
            case 11:
            default:
                return;
            case 2:
                com.niming.weipa.e.c.b().f(this.w0, this.I0, new b());
                return;
            case 4:
                com.niming.weipa.e.c.b().h(this.w0, this.H0, new b());
                return;
            case 5:
                com.niming.weipa.e.c.b().r(new b());
                return;
            case 8:
                com.niming.weipa.e.c.b().I(this.w0, new b());
                return;
            case 9:
                com.niming.weipa.e.c.b().j(this.w0, this.H0, new b());
                return;
            case 10:
                com.niming.weipa.e.c.b().h(this.w0, this.I0, new b());
                return;
            case 12:
                com.niming.weipa.e.c.b().E(this.w0, new b());
                return;
            case 13:
                com.niming.weipa.e.c.b().H(this.w0, new b());
                return;
            case 14:
                com.niming.weipa.e.c.b().e(this.w0, this.I0, new b());
                return;
            case 15:
                com.niming.weipa.e.c.b().i(this.w0, this.J0, new b());
                return;
            case 16:
                com.niming.weipa.e.c.b().a(this.w0, 0, "", "like", new b());
                return;
            case 17:
                com.niming.weipa.e.c.b().f(this.w0, this.I0, new b());
                return;
            case 18:
                com.niming.weipa.e.c.b().g(this.w0, this.I0, new b());
                return;
            case 19:
                com.niming.weipa.e.c.b().B(this.w0, new b());
                return;
        }
    }

    public final void a(@Nullable com.niming.weipa.utils.g0.a aVar) {
        this.O0 = aVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        if (com.blankj.utilcode.util.e.d()) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                Intrinsics.throwNpe();
            }
            com.blankj.utilcode.util.e.a((Activity) activity, getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.main_tab_bg_color));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            Intrinsics.throwNpe();
        }
        com.blankj.utilcode.util.e.c((Activity) activity2, false);
        Activity activity3 = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
        activity3.getWindow().addFlags(128);
        ((XRefreshLayout) a(R.id.refreshLayout)).g(true);
        ((XRefreshLayout) a(R.id.refreshLayout)).c(true);
        ((XRefreshLayout) a(R.id.refreshLayout)).a((f) new BallPulseFooter(this.q0).a(SpinnerStyle.Scale).a(-16725347));
        if (this.F0) {
            ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) this);
            ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) this);
        } else {
            ((XRefreshLayout) a(R.id.refreshLayout)).h(false);
            ((XRefreshLayout) a(R.id.refreshLayout)).s(false);
        }
        v();
    }

    private final void c(boolean z) {
        RecyclerView recyclerView = (RecyclerView) a(R.id.viewPager);
        if (recyclerView == null) {
            Intrinsics.throwNpe();
        }
        h.b bVar = (h.b) recyclerView.findViewHolderForAdapterPosition(this.D0);
        VideoDetails videoDetails = this.L0;
        if (videoDetails == null) {
            Intrinsics.throwNpe();
        }
        videoDetails.setIs_attention(z ? 1 : 0);
        i iVar = this.N0;
        if (iVar != null) {
            if (iVar == null) {
                Intrinsics.throwNpe();
            }
            iVar.a(this.L0);
        }
    }

    @Override // com.scwang.smartrefresh.layout.c.b
    public void b(@NotNull com.scwang.smartrefresh.layout.b.j refreshLayout) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        u.a("sssssasa", "onloadMore page = " + this.w0);
        b(this.w0);
    }

    private final void a(h.b bVar, VideoInfo2 videoInfo2, int i) {
        if (this.K0) {
            s();
        }
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        if (videoInfo2 == null) {
            Intrinsics.throwNpe();
        }
        b2.G(videoInfo2.getId(), new e(bVar, videoInfo2, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(h.b bVar, VideoDetails videoDetails) {
        Context context = getContext();
        List<VideoInfo2> list = this.C0;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        this.N0 = new i(this, context, bVar, videoDetails, list.get(this.D0), this.G0, this.O0);
    }

    @Override // com.niming.framework.base.a, com.niming.framework.base.d.b
    public void a(boolean z, boolean z2) {
        super.a(z, z2);
        if (z) {
            com.shuyu.gsyvideoplayer.d.B();
        } else {
            com.shuyu.gsyvideoplayer.d.A();
        }
    }

    @Override // com.scwang.smartrefresh.layout.c.d
    public void a(@NotNull com.scwang.smartrefresh.layout.b.j refreshLayout) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        this.w0 = 1;
        u.a("sssssasa", "onRefresh page = " + this.w0);
        b(this.w0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@Nullable HomePageAttentionStatusBus homePageAttentionStatusBus) {
        if (homePageAttentionStatusBus != null) {
            c(homePageAttentionStatusBus.getFollowed());
        }
    }
}
