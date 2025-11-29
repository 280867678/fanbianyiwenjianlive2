package com.niming.weipa.ui.hot_video;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.github.rubensousa.gravitysnaphelper.d;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.VideoLoadModel2;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.ui.focus_on.activity.FindActivity;
import com.niming.weipa.ui.hot_video.b;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.j;
import com.niming.weipa.utils.v;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HotShortVideoFragment2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 r2\u00020\u0001:\u0003rstB\u0005¢\u0006\u0002\u0010\u0002J \u0010L\u001a\u00020M2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,H\u0002J\u0006\u0010N\u001a\u00020+J\b\u0010O\u001a\u00020\u0016H\u0016J\u0010\u0010P\u001a\u00020M2\u0006\u0010Q\u001a\u00020RH\u0002J\b\u0010S\u001a\u00020MH\u0002J\b\u0010T\u001a\u00020MH\u0002J\b\u0010U\u001a\u00020MH\u0002J\u0012\u0010V\u001a\u00020M2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J\b\u0010Y\u001a\u00020MH\u0002J\b\u0010Z\u001a\u00020MH\u0002J\u0010\u0010[\u001a\u00020M2\u0006\u0010\\\u001a\u00020XH\u0016J\b\u0010]\u001a\u00020MH\u0016J\u0010\u0010^\u001a\u00020M2\u0006\u0010_\u001a\u00020RH\u0016J\u0018\u0010`\u001a\u00020M2\u0006\u0010a\u001a\u00020R2\u0006\u0010b\u001a\u00020RH\u0016J@\u0010c\u001a\u00020\u00162\u0016\u0010d\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,2\u0016\u0010e\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,2\u0006\u0010f\u001a\u00020\u0016H\u0002J\u001a\u0010g\u001a\u00020M2\n\u0010h\u001a\u00060iR\u0002092\u0006\u0010C\u001a\u00020\nJ\u0015\u00106\u001a\u00020M2\u0006\u00102\u001a\u000203H\u0007¢\u0006\u0002\bjJ\u0010\u0010k\u001a\u00020M2\u0006\u0010f\u001a\u00020\u0016H\u0002J\u0010\u0010l\u001a\u00020M2\u0006\u0010f\u001a\u00020\u0016H\u0002J\u0010\u0010m\u001a\u00020M2\u0006\u0010C\u001a\u00020\nH\u0002J\b\u0010n\u001a\u00020MH\u0002J$\u0010o\u001a\u00020M2\u0006\u0010p\u001a\u00020\u00162\u0006\u0010f\u001a\u00020\u00162\n\u0010h\u001a\u00060iR\u000209H\u0002J\u0010\u0010q\u001a\u00020M2\u0006\u0010C\u001a\u00020\nH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010)\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u000209X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010C\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\f\"\u0004\bE\u0010\u000eR\u001c\u0010F\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006u"}, d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "cacheAuthError", "Lcom/niming/weipa/model/VideoDetails$AuthError;", "getCacheAuthError", "()Lcom/niming/weipa/model/VideoDetails$AuthError;", "setCacheAuthError", "(Lcom/niming/weipa/model/VideoDetails$AuthError;)V", "cacheVideoDetails", "Lcom/niming/weipa/model/VideoDetails;", "getCacheVideoDetails", "()Lcom/niming/weipa/model/VideoDetails;", "setCacheVideoDetails", "(Lcom/niming/weipa/model/VideoDetails;)V", "cacheVideoPlayer", "Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "getCacheVideoPlayer", "()Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "setCacheVideoPlayer", "(Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;)V", "cacheVideo_id", "", "getCacheVideo_id", "()Ljava/lang/Integer;", "setCacheVideo_id", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "countDownTimer", "Lcom/niming/weipa/utils/downtime/CountDownTimer;", "getCountDownTimer", "()Lcom/niming/weipa/utils/downtime/CountDownTimer;", "setCountDownTimer", "(Lcom/niming/weipa/utils/downtime/CountDownTimer;)V", "currentPosition", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "dataLoadType", "", "datas", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/VideoInfo2;", "Lkotlin/collections/ArrayList;", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "num", "onVideoTypeListener", "Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$OnVideoTypeListener;", "getOnVideoTypeListener", "()Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$OnVideoTypeListener;", "setOnVideoTypeListener", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$OnVideoTypeListener;)V", "recommendAdapter", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "getRecommendAdapter", "()Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "setRecommendAdapter", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;)V", "targetVideoId", "getTargetVideoId", "()Ljava/lang/String;", "setTargetVideoId", "(Ljava/lang/String;)V", "videoDetails", "getVideoDetails", "setVideoDetails", "videoLoadModel2", "Lcom/niming/weipa/model/VideoLoadModel2;", "getVideoLoadModel2", "()Lcom/niming/weipa/model/VideoLoadModel2;", "setVideoLoadModel2", "(Lcom/niming/weipa/model/VideoLoadModel2;)V", "filterShortVideo", "", "getCurrentVideoInfo", "getViewRes", "hideBottomLayout", "isHide", "", "initListener", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "loadData", "loadData2", "onClick", "v", "onDestroy", "onHiddenChanged", "hidden", "onVisibleToUserChanged", "isVisibleToUser", "invokeInResumeOrPause", "optionData", "itemList", "initDatas", "position", "renderVideoWidget", "holder", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;", "setOnVideoTypeListener1", "startCheck", "startPlayAd", "updateLikeUI", "uploadCacheVideoHistory", "videoInfo", "video_id", "videoLike", "Companion", "MyAbsHttpCallback", "OnVideoTypeListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class d extends com.niming.weipa.base.a {
    public static final a Q0 = new a(null);
    @NotNull
    public com.niming.weipa.ui.hot_video.b B0;
    private int E0;
    @Nullable
    private VideoLoadModel2 F0;
    private int G0;
    @Nullable
    private VideoDetails I0;
    @Nullable
    private VideoDetails J0;
    @Nullable
    private VideoDetails.AuthError K0;
    @Nullable
    private Integer M0;
    @Nullable
    private SampleCoverVideo N0;
    @Nullable
    private c O0;
    private HashMap P0;
    @NotNull
    private ArrayList<VideoInfo2> C0 = j.a(new VideoInfo2[0]);
    @NotNull
    private com.niming.weipa.utils.g0.a D0 = new com.niming.weipa.utils.g0.a();
    private String H0 = "";
    @NotNull
    private String L0 = "-1";

    /* compiled from: HotShortVideoFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        @NotNull
        public final d a(@NotNull VideoLoadModel2 videoLoadModel2) {
            Intrinsics.checkParameterIsNotNull(videoLoadModel2, "videoLoadModel2");
            Bundle bundle = new Bundle();
            bundle.putSerializable("videoLoadModel2", videoLoadModel2);
            d dVar = new d();
            dVar.setArguments(bundle);
            return dVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: HotShortVideoFragment2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$MyAbsHttpCallback;", "Lcom/niming/weipa/net/AbsHttpCallback;", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2;)V", "onFinish", "", "onSuccess", com.alipay.sdk.util.j.f3202c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public final class b extends com.niming.weipa.e.a {

        /* compiled from: HotShortVideoFragment2.kt */
        /* loaded from: classes2.dex */
        static final class a implements Runnable {
            final /* synthetic */ Result p0;

            a(Result result) {
                this.p0 = result;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.p0.isOk()) {
                    List a2 = com.niming.framework.b.g.a(this.p0.getData(), VideoInfo2.class);
                    if (a2 != null) {
                        ArrayList arrayList = (ArrayList) a2;
                        ArrayList a3 = j.a(new VideoInfo2[0]);
                        d.this.a(arrayList, a3, 0);
                        if (((com.niming.weipa.base.a) d.this).w0 == 1) {
                            if (arrayList.size() > 0) {
                                d.this.B().addAll(a3);
                                d.this.D().notifyDataSetChanged();
                            }
                        } else if (arrayList.size() > 0) {
                            int size = d.this.B().size();
                            d.this.B().addAll(a3);
                            d.this.D().notifyItemRangeInserted(size, a3.size());
                        } else {
                            d dVar = d.this;
                            ((com.niming.weipa.base.a) dVar).w0--;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.VideoInfo2> /* = java.util.ArrayList<com.niming.weipa.model.VideoInfo2> */");
                    }
                } else {
                    ToastUtils.c(this.p0.getMessage(), new Object[0]);
                }
            }
        }

        public b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) d.this.a(R.id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) d.this.a(R.id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            RecyclerView recyclerView = (RecyclerView) d.this.a(R.id.viewPager);
            if (recyclerView != null) {
                recyclerView.postDelayed(new a(result), 500L);
            }
        }
    }

    /* compiled from: HotShortVideoFragment2.kt */
    /* loaded from: classes2.dex */
    public interface c {
        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment2.kt */
    /* renamed from: com.niming.weipa.ui.hot_video.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class RunnableC0316d implements Runnable {
        final /* synthetic */ Ref.IntRef p0;

        RunnableC0316d(Ref.IntRef intRef) {
            this.p0 = intRef;
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoInfo2 videoInfo2 = d.this.B().get(this.p0.element);
            Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[scrollPosition]");
            d.this.b(String.valueOf(videoInfo2.getId()));
            d.this.c(this.p0.element);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class e implements d.a {
        e() {
        }

        @Override // com.github.rubensousa.gravitysnaphelper.d.a
        public final void a(int i) {
            LogUtils.b("===当前 页停止后" + i);
            if (d.this.z() != i) {
                d.this.b(i);
                d.this.c(i);
                LogUtils.b("===当前 datas.size  = " + d.this.B().size());
                if (i == d.this.B().size() - 2) {
                    ((com.niming.weipa.base.a) d.this).w0++;
                    d.this.K();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class f implements com.scwang.smartrefresh.layout.c.d {
        f() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) d.this).w0 = 1;
            d.this.G0 = 0;
            d.this.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class g implements com.scwang.smartrefresh.layout.c.b {
        g() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) d.this).w0++;
            d.this.K();
        }
    }

    /* compiled from: HotShortVideoFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class h extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b.c f8806b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f8807c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f8808d;

        h(b.c cVar, int i, int i2) {
            this.f8806b = cVar;
            this.f8807c = i;
            this.f8808d = i2;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            String str;
            Intrinsics.checkParameterIsNotNull(result, "result");
            VideoDetails videoDetails = (VideoDetails) com.niming.framework.b.g.b(result.getData(), VideoDetails.class);
            if (videoDetails != null) {
                d.this.b(videoDetails);
                d.this.c(videoDetails);
                d.this.a(this.f8806b, videoDetails);
                VideoDetails.AuthError auth_error = videoDetails.getAuth_error();
                if (d.this.u() == null) {
                    if (d.this.w() != null) {
                        d.this.M();
                    } else {
                        d.this.a(videoDetails);
                        d.this.a(this.f8806b.a());
                        d.this.a(Integer.valueOf(this.f8807c));
                        d.this.a(auth_error);
                    }
                }
                if (auth_error == null) {
                    VideoInfo2 videoInfo2 = d.this.B().get(this.f8808d);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[position]");
                    videoInfo2.setSmu(videoDetails.getMu());
                    str = videoDetails.getMu();
                } else {
                    VideoInfo2 videoInfo22 = d.this.B().get(this.f8808d);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "datas[position]");
                    str = videoInfo22.getSmu();
                }
                SampleCoverVideo a2 = this.f8806b.a();
                Intrinsics.checkExpressionValueIsNotNull(a2, "holder.detailVideoPlayer");
                a2.setLooping(true);
                this.f8806b.a().R0();
                SampleCoverVideo a3 = this.f8806b.a();
                Intrinsics.checkExpressionValueIsNotNull(a3, "holder.detailVideoPlayer");
                a3.setPlayPosition(videoDetails.getId());
                this.f8806b.a().setAuthResult(auth_error);
                this.f8806b.a().a(str, true, "这是title");
                this.f8806b.a().L();
            }
        }
    }

    /* compiled from: HotShortVideoFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ VideoDetails f8810b;

        i(VideoDetails videoDetails) {
            this.f8810b = videoDetails;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                int like = this.f8810b.getLike();
                if (this.f8810b.getIs_like()) {
                    this.f8810b.setIs_like(0);
                    this.f8810b.setLike(like - 1);
                } else {
                    this.f8810b.setIs_like(1);
                    this.f8810b.setLike(like + 1);
                }
                d.this.c(this.f8810b);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    private final void H() {
        ((ImageView) a(R.id.ivEarnMoney)).setOnClickListener(this);
        ((TextView) a(R.id.tvEarnMoney)).setOnClickListener(this);
        ((TextView) a(R.id.tvEarn)).setOnClickListener(this);
        ((ImageView) a(R.id.ivSearch)).setOnClickListener(this);
        ((FrameLayout) a(R.id.backButton)).setOnClickListener(this);
        ((ImageView) a(R.id.ivHeart)).setOnClickListener(this);
        ((TextView) a(R.id.tvHeartNum)).setOnClickListener(this);
        ((TextView) a(R.id.tvLike)).setOnClickListener(this);
    }

    private final void I() {
        List<VideoInfo2> videoInfo2;
        int i2 = 0;
        ArrayList<VideoInfo2> a2 = j.a(new VideoInfo2[0]);
        VideoLoadModel2 videoLoadModel2 = this.F0;
        if (!(videoLoadModel2 == null || (videoInfo2 = videoLoadModel2.getVideoInfo2()) == null)) {
            if (videoInfo2 != null) {
                a2 = (ArrayList) videoInfo2;
                if (a2.size() < 3) {
                    K();
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.VideoInfo2> /* = java.util.ArrayList<com.niming.weipa.model.VideoInfo2> */");
            }
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        ArrayList<VideoInfo2> arrayList = this.C0;
        VideoLoadModel2 videoLoadModel22 = this.F0;
        if (videoLoadModel22 != null) {
            i2 = videoLoadModel22.getPosition();
        }
        intRef.element = a(a2, arrayList, i2);
        RecyclerView viewPager = (RecyclerView) a(R.id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager, "viewPager");
        viewPager.setLayoutManager(new LinearLayoutManager(this.q0));
        this.B0 = new com.niming.weipa.ui.hot_video.b(this.C0);
        RecyclerView viewPager2 = (RecyclerView) a(R.id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager2, "viewPager");
        com.niming.weipa.ui.hot_video.b bVar = this.B0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendAdapter");
        }
        viewPager2.setAdapter(bVar);
        new com.github.rubensousa.gravitysnaphelper.c(80, true, new e()).attachToRecyclerView((RecyclerView) a(R.id.viewPager));
        int i3 = intRef.element;
        if (i3 != 0) {
            this.E0 = i3;
            ((RecyclerView) a(R.id.viewPager)).scrollToPosition(intRef.element);
        }
        ((RecyclerView) a(R.id.viewPager)).postDelayed(new RunnableC0316d(intRef), 500L);
    }

    private final void J() {
        String str;
        VideoLoadModel2 videoLoadModel2 = this.F0;
        if (videoLoadModel2 == null || (str = videoLoadModel2.getType_ids()) == null) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            ((XRefreshLayout) a(R.id.refreshLayout)).h(false);
            ((XRefreshLayout) a(R.id.refreshLayout)).s(false);
        } else {
            ((XRefreshLayout) a(R.id.refreshLayout)).h(true);
            ((XRefreshLayout) a(R.id.refreshLayout)).s(true);
        }
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new f());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K() {
        String str;
        VideoLoadModel2 videoLoadModel2 = this.F0;
        if (videoLoadModel2 == null || (str = videoLoadModel2.getType_ids()) == null) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            ((XRefreshLayout) a(R.id.refreshLayout)).s(false);
        } else {
            com.niming.weipa.e.c.b().c(this.L0, str, this.w0, new b());
        }
    }

    private final void L() {
        String protocol;
        String str;
        String str2;
        VideoLoadModel2.SearchListBean searchListBean;
        VideoLoadModel2.SearchListBean searchListBean2;
        String str3;
        VideoLoadModel2.SearchListBean searchListBean3;
        VideoLoadModel2.SearchListBean searchListBean4;
        String order_key;
        VideoLoadModel2.SearchListBean searchListBean5;
        String is_long;
        VideoLoadModel2.SearchListBean searchListBean6;
        String tag_id;
        String protocol2;
        String str4;
        VideoLoadModel2.SearchListBean searchListBean7;
        String paytype;
        VideoLoadModel2.SearchListBean searchListBean8;
        String order_key2;
        VideoLoadModel2.SearchListBean searchListBean9;
        VideoLoadModel2.SearchListBean searchListBean10;
        String is_long2;
        VideoLoadModel2.SearchListBean searchListBean11;
        String order_key3;
        VideoLoadModel2.SearchListBean searchListBean12;
        String is_long3;
        VideoLoadModel2.SearchListBean searchListBean13;
        String keyword;
        String str5;
        VideoLoadModel2.SearchListBean searchListBean14;
        VideoLoadModel2.SearchListBean searchListBean15;
        String order_key4;
        VideoLoadModel2.SearchListBean searchListBean16;
        String is_long4;
        VideoLoadModel2.SearchListBean searchListBean17;
        String type_id;
        String str6 = this.H0;
        switch (str6.hashCode()) {
            case -1939532015:
                if (str6.equals(VideoLoadModel2.DATA_TYPE_WATER_FALL_VIP)) {
                    VideoLoadModel2 videoLoadModel2 = this.F0;
                    int page_size = videoLoadModel2 != null ? videoLoadModel2.getPage_size() : 10;
                    VideoLoadModel2 videoLoadModel22 = this.F0;
                    int module_id = videoLoadModel22 != null ? videoLoadModel22.getModule_id() : 0;
                    VideoLoadModel2 videoLoadModel23 = this.F0;
                    com.niming.weipa.e.c.b().b((videoLoadModel23 == null || (protocol = videoLoadModel23.getProtocol()) == null) ? "" : protocol, module_id, this.w0, page_size, new b());
                    return;
                }
                return;
            case -1322826567:
                if (str6.equals(VideoLoadModel2.DATA_TYPE_USER_PERSON)) {
                    VideoLoadModel2 videoLoadModel24 = this.F0;
                    if (videoLoadModel24 == null || (searchListBean2 = videoLoadModel24.getSearchListBean()) == null || (str = searchListBean2.getCode()) == null) {
                        str = "";
                    }
                    VideoLoadModel2 videoLoadModel25 = this.F0;
                    if (videoLoadModel25 == null || (searchListBean = videoLoadModel25.getSearchListBean()) == null || (str2 = searchListBean.getIs_long()) == null) {
                        str2 = "";
                    }
                    com.niming.weipa.e.c.b().b(str, str2, this.w0, new b());
                    return;
                }
                return;
            case -207243564:
                if (str6.equals(VideoLoadModel2.DATA_TYPE_UNLOCK)) {
                    VideoLoadModel2 videoLoadModel26 = this.F0;
                    if (videoLoadModel26 == null || (searchListBean3 = videoLoadModel26.getSearchListBean()) == null || (str3 = searchListBean3.getIs_long()) == null) {
                        str3 = "";
                    }
                    com.niming.weipa.e.c.b().f(str3, this.w0, new b());
                    return;
                }
                return;
            case -99773942:
                if (str6.equals(VideoLoadModel2.DATA_TYPE_TAG)) {
                    VideoLoadModel2 videoLoadModel27 = this.F0;
                    String str7 = (videoLoadModel27 == null || (searchListBean6 = videoLoadModel27.getSearchListBean()) == null || (tag_id = searchListBean6.getTag_id()) == null) ? "" : tag_id;
                    VideoLoadModel2 videoLoadModel28 = this.F0;
                    String str8 = (videoLoadModel28 == null || (searchListBean5 = videoLoadModel28.getSearchListBean()) == null || (is_long = searchListBean5.getIs_long()) == null) ? "" : is_long;
                    VideoLoadModel2 videoLoadModel29 = this.F0;
                    com.niming.weipa.e.c.b().b(str7, str8, this.w0, (videoLoadModel29 == null || (searchListBean4 = videoLoadModel29.getSearchListBean()) == null || (order_key = searchListBean4.getOrder_key()) == null) ? "" : order_key, new b());
                    return;
                }
                return;
            case 113674950:
                if (str6.equals(VideoLoadModel2.DATA_TYPE_WATER_FALL_INDEX)) {
                    VideoLoadModel2 videoLoadModel210 = this.F0;
                    int page_size2 = videoLoadModel210 != null ? videoLoadModel210.getPage_size() : 10;
                    VideoLoadModel2 videoLoadModel211 = this.F0;
                    int module_id2 = videoLoadModel211 != null ? videoLoadModel211.getModule_id() : 0;
                    VideoLoadModel2 videoLoadModel212 = this.F0;
                    com.niming.weipa.e.c.b().a((videoLoadModel212 == null || (protocol2 = videoLoadModel212.getProtocol()) == null) ? "" : protocol2, module_id2, this.w0, page_size2, new b());
                    return;
                }
                return;
            case 267460438:
                if (str6.equals(VideoLoadModel2.DATA_TYPE_SEARCH_LIST_CATEGORIES)) {
                    VideoLoadModel2 videoLoadModel213 = this.F0;
                    String str9 = (videoLoadModel213 == null || (searchListBean10 = videoLoadModel213.getSearchListBean()) == null || (is_long2 = searchListBean10.getIs_long()) == null) ? "" : is_long2;
                    VideoLoadModel2 videoLoadModel214 = this.F0;
                    if (videoLoadModel214 == null || (searchListBean9 = videoLoadModel214.getSearchListBean()) == null || (str4 = searchListBean9.getType_id()) == null) {
                        str4 = "";
                    }
                    VideoLoadModel2 videoLoadModel215 = this.F0;
                    String str10 = (videoLoadModel215 == null || (searchListBean8 = videoLoadModel215.getSearchListBean()) == null || (order_key2 = searchListBean8.getOrder_key()) == null) ? "" : order_key2;
                    VideoLoadModel2 videoLoadModel216 = this.F0;
                    com.niming.weipa.e.c.b().a(this.w0, str9, Integer.parseInt(str4), str10, (videoLoadModel216 == null || (searchListBean7 = videoLoadModel216.getSearchListBean()) == null || (paytype = searchListBean7.getPaytype()) == null) ? "" : paytype, new b());
                    return;
                }
                return;
            case 1006156036:
                if (str6.equals(VideoLoadModel2.DATA_TYPE_SEARCH_RESULT)) {
                    VideoLoadModel2 videoLoadModel217 = this.F0;
                    String str11 = (videoLoadModel217 == null || (searchListBean13 = videoLoadModel217.getSearchListBean()) == null || (keyword = searchListBean13.getKeyword()) == null) ? "" : keyword;
                    VideoLoadModel2 videoLoadModel218 = this.F0;
                    String str12 = (videoLoadModel218 == null || (searchListBean12 = videoLoadModel218.getSearchListBean()) == null || (is_long3 = searchListBean12.getIs_long()) == null) ? "" : is_long3;
                    VideoLoadModel2 videoLoadModel219 = this.F0;
                    com.niming.weipa.e.c.b().a(str11, str12, this.w0, (videoLoadModel219 == null || (searchListBean11 = videoLoadModel219.getSearchListBean()) == null || (order_key3 = searchListBean11.getOrder_key()) == null) ? "" : order_key3, new b());
                    return;
                }
                return;
            case 1201744679:
                if (str6.equals(VideoLoadModel2.DATA_TYPE_LIKE)) {
                    VideoLoadModel2 videoLoadModel220 = this.F0;
                    if (videoLoadModel220 == null || (searchListBean14 = videoLoadModel220.getSearchListBean()) == null || (str5 = searchListBean14.getIs_long()) == null) {
                        str5 = "";
                    }
                    com.niming.weipa.e.c.b().h(str5, this.w0, new b());
                    return;
                }
                return;
            case 1201998538:
                if (str6.equals(VideoLoadModel2.DATA_TYPE_TYPE)) {
                    VideoLoadModel2 videoLoadModel221 = this.F0;
                    String str13 = (videoLoadModel221 == null || (searchListBean17 = videoLoadModel221.getSearchListBean()) == null || (type_id = searchListBean17.getType_id()) == null) ? "" : type_id;
                    VideoLoadModel2 videoLoadModel222 = this.F0;
                    String str14 = (videoLoadModel222 == null || (searchListBean16 = videoLoadModel222.getSearchListBean()) == null || (is_long4 = searchListBean16.getIs_long()) == null) ? "" : is_long4;
                    VideoLoadModel2 videoLoadModel223 = this.F0;
                    com.niming.weipa.e.c.b().c(str13, str14, this.w0, (videoLoadModel223 == null || (searchListBean15 = videoLoadModel223.getSearchListBean()) == null || (order_key4 = searchListBean15.getOrder_key()) == null) ? "" : order_key4, new b());
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        VideoDetails videoDetails;
        List<VideoInfo2.CategoryBean> category;
        List<VideoInfo2.CategoryBean> category2;
        VideoInfo2.CategoryBean categoryBean;
        SampleCoverVideo sampleCoverVideo = this.N0;
        if (sampleCoverVideo != null) {
            List<VideoInfo2.CategoryBean> list = null;
            Integer valueOf = sampleCoverVideo != null ? Integer.valueOf(sampleCoverVideo.getCurrentPositionWhenPlaying()) : null;
            SampleCoverVideo sampleCoverVideo2 = this.N0;
            Integer valueOf2 = sampleCoverVideo2 != null ? Integer.valueOf(sampleCoverVideo2.getDuration()) : null;
            LogUtils.b("uploadCacheVideoHistory = " + valueOf + " duration = " + valueOf2);
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                int intValue2 = valueOf.intValue();
                if (valueOf2 == null) {
                    Intrinsics.throwNpe();
                }
                if (intValue2 > valueOf2.intValue() / 3) {
                    LogUtils.b("uploadCacheVideoHistory");
                    Integer num = this.M0;
                    if (num != null) {
                        int intValue3 = num.intValue();
                        StringBuilder sb = new StringBuilder();
                        VideoDetails videoDetails2 = this.J0;
                        if (videoDetails2 != null) {
                            list = videoDetails2.getCategory();
                        }
                        if (!(list == null || (videoDetails = this.J0) == null || (category = videoDetails.getCategory()) == null)) {
                            for (VideoInfo2.CategoryBean it : category) {
                                VideoDetails videoDetails3 = this.J0;
                                if (!(videoDetails3 == null || (category2 = videoDetails3.getCategory()) == null || (categoryBean = (VideoInfo2.CategoryBean) CollectionsKt.last((List<? extends Object>) category2)) == null)) {
                                    int type_id = categoryBean.getType_id();
                                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                    if (type_id == it.getType_id()) {
                                        sb.append(it.getType_id());
                                    }
                                }
                                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                sb.append(it.getType_id());
                                sb.append(",");
                            }
                        }
                        v vVar = v.f9338a;
                        String sb2 = sb.toString();
                        Intrinsics.checkExpressionValueIsNotNull(sb2, "type_ids_builder.toString()");
                        vVar.a(intValue3, intValue, 0, sb2);
                    }
                }
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final d b(@NotNull VideoLoadModel2 videoLoadModel2) {
        return Q0.a(videoLoadModel2);
    }

    @NotNull
    public final VideoInfo2 A() {
        VideoInfo2 videoInfo2 = this.C0.get(this.E0);
        Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[currentPosition]");
        return videoInfo2;
    }

    @NotNull
    public final ArrayList<VideoInfo2> B() {
        return this.C0;
    }

    @Nullable
    public final c C() {
        return this.O0;
    }

    @NotNull
    public final com.niming.weipa.ui.hot_video.b D() {
        com.niming.weipa.ui.hot_video.b bVar = this.B0;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendAdapter");
        }
        return bVar;
    }

    @NotNull
    public final String E() {
        return this.L0;
    }

    @Nullable
    public final VideoDetails F() {
        return this.I0;
    }

    @Nullable
    public final VideoLoadModel2 G() {
        return this.F0;
    }

    public View a(int i2) {
        if (this.P0 == null) {
            this.P0 = new HashMap();
        }
        View view = (View) this.P0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.P0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_hot_short_video;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case com.wechat.zeroone_twenty_five_0125.R.id.backButton /* 2131296377 */:
                this.q0.finish();
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivEarnMoney /* 2131296722 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvEarn /* 2131297252 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvEarnMoney /* 2131297253 */:
                ShareActivity.newInstance(this.q0, new ShareViewModel.ShareText(l()));
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivHeart /* 2131296734 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvHeartNum /* 2131297274 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvLike /* 2131297295 */:
                VideoDetails videoDetails = this.I0;
                if (videoDetails == null) {
                    ToastUtils.c("再试一次呢", new Object[0]);
                    return;
                }
                if (videoDetails == null) {
                    Intrinsics.throwNpe();
                }
                d(videoDetails);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivSearch /* 2131296760 */:
                FindActivity.a aVar = FindActivity.r0;
                Activity activity = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity);
                return;
            default:
                return;
        }
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.N0 != null) {
            M();
        }
        super.onDestroy();
        com.shuyu.gsyvideoplayer.d.C();
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        activity.getWindow().clearFlags(128);
        this.D0.a();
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
        HashMap hashMap = this.P0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final VideoDetails.AuthError u() {
        return this.K0;
    }

    @Nullable
    public final VideoDetails v() {
        return this.J0;
    }

    @Nullable
    public final SampleCoverVideo w() {
        return this.N0;
    }

    @Nullable
    public final Integer x() {
        return this.M0;
    }

    @NotNull
    public final com.niming.weipa.utils.g0.a y() {
        return this.D0;
    }

    public final int z() {
        return this.E0;
    }

    private final void d(int i2) {
        VideoInfo2 videoInfo2 = this.C0.get(i2);
        Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[position]");
        VideoInfo2 videoInfo22 = videoInfo2;
        c(true);
        RecyclerView.a0 findViewHolderForAdapterPosition = ((RecyclerView) a(R.id.viewPager)).findViewHolderForAdapterPosition(i2);
        if (findViewHolderForAdapterPosition == null) {
            return;
        }
        if (findViewHolderForAdapterPosition != null) {
            b.C0313b bVar = (b.C0313b) findViewHolderForAdapterPosition;
            SampleCoverVideo a2 = bVar.a();
            Intrinsics.checkExpressionValueIsNotNull(a2, "holder.detailVideoPlayer");
            a2.setLooping(true);
            bVar.a().R0();
            SampleCoverVideo a3 = bVar.a();
            Intrinsics.checkExpressionValueIsNotNull(a3, "holder.detailVideoPlayer");
            Ad2 ad2 = videoInfo22.getAd2();
            Intrinsics.checkExpressionValueIsNotNull(ad2, "data.ad2");
            a3.setPlayPosition(ad2.getId());
            bVar.a().setAuthResult(null);
            SampleCoverVideo a4 = bVar.a();
            Ad2 ad22 = videoInfo22.getAd2();
            Intrinsics.checkExpressionValueIsNotNull(ad22, "data.ad2");
            a4.a(ad22.getPlay(), true, "这是title");
            bVar.a().L();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.hot_video.HotShortVideoAdapter2.HotShortAdItemView");
    }

    private final void c(boolean z) {
        if (z) {
            View a2 = a(R.id.viewBottom);
            if (a2 != null) {
                a2.setVisibility(8);
            }
            View a3 = a(R.id.viewBottomLine);
            if (a3 != null) {
                a3.setVisibility(8);
            }
            ImageView imageView = (ImageView) a(R.id.ivHeart);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = (TextView) a(R.id.tvHeartNum);
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) a(R.id.tvLike);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            ImageView imageView2 = (ImageView) a(R.id.ivEarnMoney);
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            TextView textView3 = (TextView) a(R.id.tvEarnMoney);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = (TextView) a(R.id.tvEarn);
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            }
            return;
        }
        View a4 = a(R.id.viewBottom);
        if (a4 != null) {
            a4.setVisibility(0);
        }
        View a5 = a(R.id.viewBottomLine);
        if (a5 != null) {
            a5.setVisibility(0);
        }
        ImageView imageView3 = (ImageView) a(R.id.ivHeart);
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        TextView textView5 = (TextView) a(R.id.tvHeartNum);
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        TextView textView6 = (TextView) a(R.id.tvLike);
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        ImageView imageView4 = (ImageView) a(R.id.ivEarnMoney);
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        TextView textView7 = (TextView) a(R.id.tvEarnMoney);
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
        TextView textView8 = (TextView) a(R.id.tvEarn);
        if (textView8 != null) {
            textView8.setVisibility(0);
        }
    }

    public final void b(int i2) {
        this.E0 = i2;
    }

    public final void b(@Nullable VideoDetails videoDetails) {
        this.I0 = videoDetails;
    }

    public final void a(@NotNull com.niming.weipa.ui.hot_video.b bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.B0 = bVar;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.L0 = str;
    }

    public final void a(@NotNull ArrayList<VideoInfo2> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.C0 = arrayList;
    }

    @JvmName(name = "setOnVideoTypeListener1")
    public final void b(@NotNull c onVideoTypeListener) {
        Intrinsics.checkParameterIsNotNull(onVideoTypeListener, "onVideoTypeListener");
        this.O0 = onVideoTypeListener;
    }

    private final void b(ArrayList<VideoInfo2> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            VideoInfo2 videoInfo2 = arrayList.get(size);
            Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[index]");
            if (videoInfo2.getIs_long() == 1) {
                arrayList.remove(size);
            }
        }
    }

    public final void a(@NotNull com.niming.weipa.utils.g0.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.D0 = aVar;
    }

    public final void a(@Nullable VideoLoadModel2 videoLoadModel2) {
        this.F0 = videoLoadModel2;
    }

    public final void a(@Nullable VideoDetails videoDetails) {
        this.J0 = videoDetails;
    }

    public final void a(@Nullable VideoDetails.AuthError authError) {
        this.K0 = authError;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        String str;
        super.a(view);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("videoLoadModel2") : null;
        if (serializable != null) {
            this.F0 = (VideoLoadModel2) serializable;
            VideoLoadModel2 videoLoadModel2 = this.F0;
            if (videoLoadModel2 == null || (str = videoLoadModel2.getDataLoadType()) == null) {
                str = "";
            }
            this.H0 = str;
            VideoLoadModel2 videoLoadModel22 = this.F0;
            this.w0 = videoLoadModel22 != null ? videoLoadModel22.getCurrentPage() : 1;
        }
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        activity.getWindow().addFlags(128);
        J();
        I();
        H();
    }

    private final void d(VideoDetails videoDetails) {
        com.niming.weipa.e.c.b().a(videoDetails.getId(), false, (com.niming.weipa.e.a) new i(videoDetails));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(int i2) {
        VideoInfo2 videoInfo2 = this.C0.get(i2);
        Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[position]");
        VideoInfo2 videoInfo22 = videoInfo2;
        c cVar = this.O0;
        if (cVar != null) {
            cVar.a(!videoInfo22.isAd());
        }
        if (videoInfo22.isAd()) {
            d(i2);
            return;
        }
        c(false);
        RecyclerView.a0 findViewHolderForAdapterPosition = ((RecyclerView) a(R.id.viewPager)).findViewHolderForAdapterPosition(i2);
        if (findViewHolderForAdapterPosition == null) {
            return;
        }
        if (findViewHolderForAdapterPosition != null) {
            a(videoInfo22.getId(), i2, (b.c) findViewHolderForAdapterPosition);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.hot_video.HotShortVideoAdapter2.HotShortVideoItemView");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a(ArrayList<VideoInfo2> arrayList, ArrayList<VideoInfo2> arrayList2, int i2) {
        List<Ad2> c2 = v.f9338a.c();
        if (c2 == null || c2.isEmpty()) {
            arrayList2.addAll(arrayList);
            return i2;
        }
        VideoInfo2 videoInfo2 = null;
        if (i2 != 0) {
            videoInfo2 = arrayList.get(i2);
        }
        int d2 = v.f9338a.d();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 != 0 && this.G0 % d2 == 0) {
                VideoInfo2 videoInfo22 = new VideoInfo2();
                videoInfo22.setAd(true);
                if (d2 == c2.size()) {
                    videoInfo22.setAd2(c2.get((this.G0 / c2.size()) % c2.size()));
                } else {
                    videoInfo22.setAd2(c2.get(this.G0 % c2.size()));
                }
                videoInfo22.setType(VideoInfo2.AD_MODEL);
                arrayList2.add(i3, videoInfo22);
            }
            arrayList2.add(arrayList.get(i3));
            this.G0++;
        }
        return videoInfo2 != null ? arrayList2.indexOf(videoInfo2) : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(VideoDetails videoDetails) {
        int like = videoDetails.getLike();
        if (videoDetails.getIs_like()) {
            ImageView imageView = (ImageView) a(R.id.ivHeart);
            if (imageView != null) {
                imageView.setImageResource(com.wechat.zeroone_twenty_five_0125.R.drawable.red_heart);
            }
        } else {
            ImageView imageView2 = (ImageView) a(R.id.ivHeart);
            if (imageView2 != null) {
                imageView2.setImageResource(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_video_detail_heart);
            }
        }
        TextView textView = (TextView) a(R.id.tvHeartNum);
        if (textView != null) {
            textView.setText(NumericFormatUtils.a(String.valueOf(like)));
        }
    }

    public final void a(@Nullable Integer num) {
        this.M0 = num;
    }

    public final void a(@Nullable SampleCoverVideo sampleCoverVideo) {
        this.N0 = sampleCoverVideo;
    }

    private final void a(int i2, int i3, b.c cVar) {
        com.niming.weipa.e.c.b().G(i2, new h(cVar, i2, i3));
    }

    public final void a(@NotNull b.c holder, @NotNull VideoDetails videoDetails) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(videoDetails, "videoDetails");
        Activity activity = this.q0;
        if (activity != null) {
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            new com.niming.weipa.ui.hot_video.e(activity, videoDetails, this.D0, holder);
        }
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

    public final void a(@Nullable c cVar) {
        this.O0 = cVar;
    }
}
