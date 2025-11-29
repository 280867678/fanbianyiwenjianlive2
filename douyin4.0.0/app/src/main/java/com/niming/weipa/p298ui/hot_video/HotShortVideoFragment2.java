package com.niming.weipa.p298ui.hot_video;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.github.rubensousa.gravitysnaphelper.GravityPagerSnapHelper;
import com.github.rubensousa.gravitysnaphelper.GravitySnapHelper;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.VideoLoadModel2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.FindActivity;
import com.niming.weipa.p298ui.hot_video.HotShortVideoAdapter2;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.MyAppUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.p315a.CountDownTimer;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 r2\u00020\u0001:\u0003rstB\u0005¢\u0006\u0002\u0010\u0002J \u0010L\u001a\u00020M2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,H\u0002J\u0006\u0010N\u001a\u00020+J\b\u0010O\u001a\u00020\u0016H\u0016J\u0010\u0010P\u001a\u00020M2\u0006\u0010Q\u001a\u00020RH\u0002J\b\u0010S\u001a\u00020MH\u0002J\b\u0010T\u001a\u00020MH\u0002J\b\u0010U\u001a\u00020MH\u0002J\u0012\u0010V\u001a\u00020M2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J\b\u0010Y\u001a\u00020MH\u0002J\b\u0010Z\u001a\u00020MH\u0002J\u0010\u0010[\u001a\u00020M2\u0006\u0010\\\u001a\u00020XH\u0016J\b\u0010]\u001a\u00020MH\u0016J\u0010\u0010^\u001a\u00020M2\u0006\u0010_\u001a\u00020RH\u0016J\u0018\u0010`\u001a\u00020M2\u0006\u0010a\u001a\u00020R2\u0006\u0010b\u001a\u00020RH\u0016J@\u0010c\u001a\u00020\u00162\u0016\u0010d\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,2\u0016\u0010e\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,2\u0006\u0010f\u001a\u00020\u0016H\u0002J\u001a\u0010g\u001a\u00020M2\n\u0010h\u001a\u00060iR\u0002092\u0006\u0010C\u001a\u00020\nJ\u0015\u00106\u001a\u00020M2\u0006\u00102\u001a\u000203H\u0007¢\u0006\u0002\bjJ\u0010\u0010k\u001a\u00020M2\u0006\u0010f\u001a\u00020\u0016H\u0002J\u0010\u0010l\u001a\u00020M2\u0006\u0010f\u001a\u00020\u0016H\u0002J\u0010\u0010m\u001a\u00020M2\u0006\u0010C\u001a\u00020\nH\u0002J\b\u0010n\u001a\u00020MH\u0002J$\u0010o\u001a\u00020M2\u0006\u0010p\u001a\u00020\u00162\u0006\u0010f\u001a\u00020\u00162\n\u0010h\u001a\u00060iR\u000209H\u0002J\u0010\u0010q\u001a\u00020M2\u0006\u0010C\u001a\u00020\nH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010)\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u000209X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010C\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\f\"\u0004\bE\u0010\u000eR\u001c\u0010F\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006u"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "cacheAuthError", "Lcom/niming/weipa/model/VideoDetails$AuthError;", "getCacheAuthError", "()Lcom/niming/weipa/model/VideoDetails$AuthError;", "setCacheAuthError", "(Lcom/niming/weipa/model/VideoDetails$AuthError;)V", "cacheVideoDetails", "Lcom/niming/weipa/model/VideoDetails;", "getCacheVideoDetails", "()Lcom/niming/weipa/model/VideoDetails;", "setCacheVideoDetails", "(Lcom/niming/weipa/model/VideoDetails;)V", "cacheVideoPlayer", "Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "getCacheVideoPlayer", "()Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;", "setCacheVideoPlayer", "(Lcom/niming/weipa/ui/hot_video/SampleCoverVideo;)V", "cacheVideo_id", "", "getCacheVideo_id", "()Ljava/lang/Integer;", "setCacheVideo_id", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "countDownTimer", "Lcom/niming/weipa/utils/downtime/CountDownTimer;", "getCountDownTimer", "()Lcom/niming/weipa/utils/downtime/CountDownTimer;", "setCountDownTimer", "(Lcom/niming/weipa/utils/downtime/CountDownTimer;)V", "currentPosition", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "dataLoadType", "", "datas", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/VideoInfo2;", "Lkotlin/collections/ArrayList;", "getDatas", "()Ljava/util/ArrayList;", "setDatas", "(Ljava/util/ArrayList;)V", "num", "onVideoTypeListener", "Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$OnVideoTypeListener;", "getOnVideoTypeListener", "()Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$OnVideoTypeListener;", "setOnVideoTypeListener", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$OnVideoTypeListener;)V", "recommendAdapter", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "getRecommendAdapter", "()Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "setRecommendAdapter", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;)V", "targetVideoId", "getTargetVideoId", "()Ljava/lang/String;", "setTargetVideoId", "(Ljava/lang/String;)V", "videoDetails", "getVideoDetails", "setVideoDetails", "videoLoadModel2", "Lcom/niming/weipa/model/VideoLoadModel2;", "getVideoLoadModel2", "()Lcom/niming/weipa/model/VideoLoadModel2;", "setVideoLoadModel2", "(Lcom/niming/weipa/model/VideoLoadModel2;)V", "filterShortVideo", "", "getCurrentVideoInfo", "getViewRes", "hideBottomLayout", "isHide", "", "initListener", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "loadData", "loadData2", "onClick", "v", "onDestroy", "onHiddenChanged", "hidden", "onVisibleToUserChanged", "isVisibleToUser", "invokeInResumeOrPause", "optionData", "itemList", "initDatas", "position", "renderVideoWidget", "holder", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;", "setOnVideoTypeListener1", "startCheck", "startPlayAd", "updateLikeUI", "uploadCacheVideoHistory", "videoInfo", "video_id", "videoLike", "Companion", "MyAbsHttpCallback", "OnVideoTypeListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.hot_video.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class HotShortVideoFragment2 extends AbstractC5212a {

    /* renamed from: k */
    public static final C5832a f30746k = new C5832a(null);
    @NotNull

    /* renamed from: j */
    public HotShortVideoAdapter2 f30747j;

    /* renamed from: n */
    private int f30750n;
    @Nullable

    /* renamed from: o */
    private VideoLoadModel2 f30751o;

    /* renamed from: p */
    private int f30752p;
    @Nullable

    /* renamed from: r */
    private VideoDetails f30754r;
    @Nullable

    /* renamed from: s */
    private VideoDetails f30755s;
    @Nullable

    /* renamed from: t */
    private VideoDetails.AuthError f30756t;
    @Nullable

    /* renamed from: v */
    private Integer f30758v;
    @Nullable

    /* renamed from: w */
    private SampleCoverVideo f30759w;
    @Nullable

    /* renamed from: x */
    private AbstractC5835c f30760x;

    /* renamed from: y */
    private HashMap f30761y;
    @NotNull

    /* renamed from: l */
    private ArrayList<VideoInfo2> f30748l = CommonExt.m6539a(new VideoInfo2[0]);
    @NotNull

    /* renamed from: m */
    private CountDownTimer f30749m = new CountDownTimer();

    /* renamed from: q */
    private String f30753q = "";
    @NotNull

    /* renamed from: u */
    private String f30757u = "-1";

    /* compiled from: HotShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$OnVideoTypeListener;", "", "onVideoTypeListener", "", "isVideo", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.d$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5835c {
        /* renamed from: a */
        void mo8953a(boolean z);
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final HotShortVideoFragment2 m9042b(@NotNull VideoLoadModel2 videoLoadModel2) {
        return f30746k.m9019a(videoLoadModel2);
    }

    /* renamed from: E */
    public void m9068E() {
        HashMap hashMap = this.f30761y;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: b */
    public View m9044b(int i) {
        if (this.f30761y == null) {
            this.f30761y = new HashMap();
        }
        View view = (View) this.f30761y.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30761y.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_hot_short_video;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9068E();
    }

    /* renamed from: a */
    public final void m9054a(@NotNull HotShortVideoAdapter2 bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.f30747j = bVar;
    }

    @NotNull
    /* renamed from: r */
    public final HotShortVideoAdapter2 m9028r() {
        HotShortVideoAdapter2 bVar = this.f30747j;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendAdapter");
        }
        return bVar;
    }

    /* renamed from: a */
    public final void m9046a(@NotNull ArrayList<VideoInfo2> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f30748l = arrayList;
    }

    @NotNull
    /* renamed from: s */
    public final ArrayList<VideoInfo2> m9027s() {
        return this.f30748l;
    }

    /* renamed from: a */
    public final void m9048a(@NotNull CountDownTimer aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f30749m = aVar;
    }

    @NotNull
    /* renamed from: t */
    public final CountDownTimer m9026t() {
        return this.f30749m;
    }

    /* renamed from: a */
    public final void m9061a(int i) {
        this.f30750n = i;
    }

    /* renamed from: u */
    public final int m9025u() {
        return this.f30750n;
    }

    /* renamed from: a */
    public final void m9057a(@Nullable VideoLoadModel2 videoLoadModel2) {
        this.f30751o = videoLoadModel2;
    }

    @Nullable
    /* renamed from: v */
    public final VideoLoadModel2 m9024v() {
        return this.f30751o;
    }

    /* renamed from: a */
    public final void m9058a(@Nullable VideoDetails videoDetails) {
        this.f30754r = videoDetails;
    }

    @Nullable
    /* renamed from: w */
    public final VideoDetails m9023w() {
        return this.f30754r;
    }

    /* renamed from: b */
    public final void m9043b(@Nullable VideoDetails videoDetails) {
        this.f30755s = videoDetails;
    }

    @Nullable
    /* renamed from: x */
    public final VideoDetails m9022x() {
        return this.f30755s;
    }

    /* renamed from: a */
    public final void m9059a(@Nullable VideoDetails.AuthError authError) {
        this.f30756t = authError;
    }

    @Nullable
    /* renamed from: y */
    public final VideoDetails.AuthError m9021y() {
        return this.f30756t;
    }

    /* renamed from: b */
    public final void m9038b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f30757u = str;
    }

    @NotNull
    /* renamed from: z */
    public final String m9020z() {
        return this.f30757u;
    }

    /* compiled from: HotShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2;", "videoLoadModel2", "Lcom/niming/weipa/model/VideoLoadModel2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.d$a */
    /* loaded from: classes2.dex */
    public static final class C5832a {
        private C5832a() {
        }

        public /* synthetic */ C5832a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final HotShortVideoFragment2 m9019a(@NotNull VideoLoadModel2 videoLoadModel2) {
            Intrinsics.checkParameterIsNotNull(videoLoadModel2, "videoLoadModel2");
            Bundle bundle = new Bundle();
            bundle.putSerializable("videoLoadModel2", videoLoadModel2);
            HotShortVideoFragment2 dVar = new HotShortVideoFragment2();
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case R.id.backButton /* 2131296377 */:
                this.f28719c.finish();
                return;
            case R.id.ivEarnMoney /* 2131296720 */:
            case R.id.tvEarn /* 2131297244 */:
            case R.id.tvEarnMoney /* 2131297245 */:
                ShareActivity.newInstance(this.f28719c, new ShareViewModel.ShareText(m11488l()));
                return;
            case R.id.ivHeart /* 2131296731 */:
            case R.id.tvHeartNum /* 2131297267 */:
            case R.id.tvLike /* 2131297288 */:
                VideoDetails videoDetails = this.f30754r;
                if (videoDetails == null) {
                    ToastUtils.m30052a("再试一次呢", new Object[0]);
                    return;
                }
                if (videoDetails == null) {
                    Intrinsics.throwNpe();
                }
                m9030d(videoDetails);
                return;
            case R.id.ivSearch /* 2131296756 */:
                FindActivity.C5514a aVar = FindActivity.f29949c;
                Activity activity = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m10360a(activity);
                return;
            default:
                return;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        String str;
        super.mo6934a(view);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("videoLoadModel2") : null;
        if (serializable != null) {
            this.f30751o = (VideoLoadModel2) serializable;
            VideoLoadModel2 videoLoadModel2 = this.f30751o;
            if (videoLoadModel2 == null || (str = videoLoadModel2.getDataLoadType()) == null) {
                str = "";
            }
            this.f30753q = str;
            VideoLoadModel2 videoLoadModel22 = this.f30751o;
            this.f29122h = videoLoadModel22 != null ? videoLoadModel22.getCurrentPage() : 1;
        }
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        activity.getWindow().addFlags(128);
        m9066G();
        m9065H();
        m9067F();
    }

    /* renamed from: F */
    private final void m9067F() {
        HotShortVideoFragment2 dVar = this;
        ((ImageView) m9044b(C5205R.C5207id.ivEarnMoney)).setOnClickListener(dVar);
        ((TextView) m9044b(C5205R.C5207id.tvEarnMoney)).setOnClickListener(dVar);
        ((TextView) m9044b(C5205R.C5207id.tvEarn)).setOnClickListener(dVar);
        ((ImageView) m9044b(C5205R.C5207id.ivSearch)).setOnClickListener(dVar);
        ((FrameLayout) m9044b(C5205R.C5207id.backButton)).setOnClickListener(dVar);
        ((ImageView) m9044b(C5205R.C5207id.ivHeart)).setOnClickListener(dVar);
        ((TextView) m9044b(C5205R.C5207id.tvHeartNum)).setOnClickListener(dVar);
        ((TextView) m9044b(C5205R.C5207id.tvLike)).setOnClickListener(dVar);
    }

    /* renamed from: G */
    private final void m9066G() {
        String str;
        VideoLoadModel2 videoLoadModel2 = this.f30751o;
        if (videoLoadModel2 == null || (str = videoLoadModel2.getType_ids()) == null) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            ((XRefreshLayout) m9044b(C5205R.C5207id.refreshLayout)).mo5864O(false);
            ((XRefreshLayout) m9044b(C5205R.C5207id.refreshLayout)).mo5865N(false);
        } else {
            ((XRefreshLayout) m9044b(C5205R.C5207id.refreshLayout)).mo5864O(true);
            ((XRefreshLayout) m9044b(C5205R.C5207id.refreshLayout)).mo5865N(true);
        }
        ((XRefreshLayout) m9044b(C5205R.C5207id.refreshLayout)).mo5849b(new C5838f());
        ((XRefreshLayout) m9044b(C5205R.C5207id.refreshLayout)).mo5851b(new C5839g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.d$f */
    /* loaded from: classes2.dex */
    public static final class C5838f implements OnRefreshListener {
        C5838f() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            HotShortVideoFragment2.this.f29122h = 1;
            HotShortVideoFragment2.this.f30752p = 0;
            HotShortVideoFragment2.this.m9063J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.d$g */
    /* loaded from: classes2.dex */
    public static final class C5839g implements AbstractC6691b {
        C5839g() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            HotShortVideoFragment2.this.f29122h++;
            HotShortVideoFragment2.this.m9063J();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final int m9045a(ArrayList<VideoInfo2> arrayList, ArrayList<VideoInfo2> arrayList2, int i) {
        List<Ad2> e = MyAppUtil.f32702a.m6428e();
        if (e == null || e.isEmpty()) {
            arrayList2.addAll(arrayList);
            return i;
        }
        VideoInfo2 videoInfo2 = null;
        if (i != 0) {
            videoInfo2 = arrayList.get(i);
        }
        int c = MyAppUtil.f32702a.m6430c();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 != 0 && this.f30752p % c == 0) {
                VideoInfo2 videoInfo22 = new VideoInfo2();
                videoInfo22.setAd(true);
                videoInfo22.setAd2(e.get(this.f30752p % e.size()));
                videoInfo22.setType(VideoInfo2.AD_MODEL);
                arrayList2.add(i2, videoInfo22);
            }
            arrayList2.add(arrayList.get(i2));
            this.f30752p++;
        }
        return videoInfo2 != null ? arrayList2.indexOf(videoInfo2) : i;
    }

    /* renamed from: H */
    private final void m9065H() {
        List<VideoInfo2> videoInfo2;
        int i = 0;
        ArrayList<VideoInfo2> a = CommonExt.m6539a(new VideoInfo2[0]);
        VideoLoadModel2 videoLoadModel2 = this.f30751o;
        if (!(videoLoadModel2 == null || (videoInfo2 = videoLoadModel2.getVideoInfo2()) == null)) {
            if (videoInfo2 != null) {
                a = (ArrayList) videoInfo2;
                if (a.size() < 3) {
                    m9063J();
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.VideoInfo2> /* = java.util.ArrayList<com.niming.weipa.model.VideoInfo2> */");
            }
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        ArrayList<VideoInfo2> arrayList = this.f30748l;
        VideoLoadModel2 videoLoadModel22 = this.f30751o;
        if (videoLoadModel22 != null) {
            i = videoLoadModel22.getPosition();
        }
        intRef.element = m9045a(a, arrayList, i);
        RecyclerView viewPager = (RecyclerView) m9044b(C5205R.C5207id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager, "viewPager");
        viewPager.setLayoutManager(new LinearLayoutManager(this.f28719c));
        this.f30747j = new HotShortVideoAdapter2(this.f30748l);
        RecyclerView viewPager2 = (RecyclerView) m9044b(C5205R.C5207id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager2, "viewPager");
        HotShortVideoAdapter2 bVar = this.f30747j;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendAdapter");
        }
        viewPager2.setAdapter(bVar);
        new GravityPagerSnapHelper(80, true, new C5837e()).attachToRecyclerView((RecyclerView) m9044b(C5205R.C5207id.viewPager));
        if (intRef.element != 0) {
            this.f30750n = intRef.element;
            ((RecyclerView) m9044b(C5205R.C5207id.viewPager)).scrollToPosition(intRef.element);
        }
        ((RecyclerView) m9044b(C5205R.C5207id.viewPager)).postDelayed(new RunnableC5836d(intRef), 500L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "position", "", "onSnap"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.d$e */
    /* loaded from: classes2.dex */
    public static final class C5837e implements GravitySnapHelper.AbstractC2422a {
        C5837e() {
        }

        @Override // com.github.rubensousa.gravitysnaphelper.GravitySnapHelper.AbstractC2422a
        /* renamed from: a */
        public final void mo8910a(int i) {
            LogUtils.m31413b("===当前 页停止后" + i);
            if (HotShortVideoFragment2.this.m9025u() != i) {
                HotShortVideoFragment2.this.m9061a(i);
                HotShortVideoFragment2.this.m9031d(i);
                LogUtils.m31413b("===当前 datas.size  = " + HotShortVideoFragment2.this.m9027s().size());
                if (i == HotShortVideoFragment2.this.m9027s().size() - 2) {
                    HotShortVideoFragment2.this.f29122h++;
                    HotShortVideoFragment2.this.m9063J();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.d$d */
    /* loaded from: classes2.dex */
    public static final class RunnableC5836d implements Runnable {

        /* renamed from: b */
        final /* synthetic */ Ref.IntRef f30766b;

        RunnableC5836d(Ref.IntRef intRef) {
            this.f30766b = intRef;
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoInfo2 videoInfo2 = HotShortVideoFragment2.this.m9027s().get(this.f30766b.element);
            Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[scrollPosition]");
            HotShortVideoFragment2.this.m9038b(String.valueOf(videoInfo2.getId()));
            HotShortVideoFragment2.this.m9031d(this.f30766b.element);
        }
    }

    @NotNull
    /* renamed from: A */
    public final VideoInfo2 m9072A() {
        VideoInfo2 videoInfo2 = this.f30748l.get(this.f30750n);
        Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[currentPosition]");
        return videoInfo2;
    }

    /* renamed from: c */
    private final void m9032c(boolean z) {
        if (z) {
            View b = m9044b(C5205R.C5207id.viewBottom);
            if (b != null) {
                b.setVisibility(8);
            }
            View b2 = m9044b(C5205R.C5207id.viewBottomLine);
            if (b2 != null) {
                b2.setVisibility(8);
            }
            ImageView imageView = (ImageView) m9044b(C5205R.C5207id.ivHeart);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = (TextView) m9044b(C5205R.C5207id.tvHeartNum);
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) m9044b(C5205R.C5207id.tvLike);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            ImageView imageView2 = (ImageView) m9044b(C5205R.C5207id.ivEarnMoney);
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            TextView textView3 = (TextView) m9044b(C5205R.C5207id.tvEarnMoney);
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = (TextView) m9044b(C5205R.C5207id.tvEarn);
            if (textView4 != null) {
                textView4.setVisibility(8);
                return;
            }
            return;
        }
        View b3 = m9044b(C5205R.C5207id.viewBottom);
        if (b3 != null) {
            b3.setVisibility(0);
        }
        View b4 = m9044b(C5205R.C5207id.viewBottomLine);
        if (b4 != null) {
            b4.setVisibility(0);
        }
        ImageView imageView3 = (ImageView) m9044b(C5205R.C5207id.ivHeart);
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        TextView textView5 = (TextView) m9044b(C5205R.C5207id.tvHeartNum);
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        TextView textView6 = (TextView) m9044b(C5205R.C5207id.tvLike);
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        ImageView imageView4 = (ImageView) m9044b(C5205R.C5207id.ivEarnMoney);
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        TextView textView7 = (TextView) m9044b(C5205R.C5207id.tvEarnMoney);
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
        TextView textView8 = (TextView) m9044b(C5205R.C5207id.tvEarn);
        if (textView8 != null) {
            textView8.setVisibility(0);
        }
    }

    /* renamed from: c */
    private final void m9036c(int i) {
        VideoInfo2 videoInfo2 = this.f30748l.get(i);
        Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[position]");
        VideoInfo2 videoInfo22 = videoInfo2;
        m9032c(true);
        RecyclerView.AbstractC0959t findViewHolderForAdapterPosition = ((RecyclerView) m9044b(C5205R.C5207id.viewPager)).findViewHolderForAdapterPosition(i);
        if (findViewHolderForAdapterPosition == null) {
            return;
        }
        if (findViewHolderForAdapterPosition != null) {
            HotShortVideoAdapter2.C5819b bVar = (HotShortVideoAdapter2.C5819b) findViewHolderForAdapterPosition;
            SampleCoverVideo a = bVar.m9134a();
            Intrinsics.checkExpressionValueIsNotNull(a, "holder.detailVideoPlayer");
            a.setLooping(true);
            bVar.m9134a().m9186S_();
            SampleCoverVideo a2 = bVar.m9134a();
            Intrinsics.checkExpressionValueIsNotNull(a2, "holder.detailVideoPlayer");
            Ad2 ad2 = videoInfo22.getAd2();
            Intrinsics.checkExpressionValueIsNotNull(ad2, "data.ad2");
            a2.setPlayPosition(ad2.getId());
            bVar.m9134a().setAuthResult(null);
            SampleCoverVideo a3 = bVar.m9134a();
            Ad2 ad22 = videoInfo22.getAd2();
            Intrinsics.checkExpressionValueIsNotNull(ad22, "data.ad2");
            a3.mo5029a(ad22.getPlay(), true, "这是title");
            bVar.m9134a().mo4357U_();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.hot_video.HotShortVideoAdapter2.HotShortAdItemView");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m9031d(int i) {
        VideoInfo2 videoInfo2 = this.f30748l.get(i);
        Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[position]");
        VideoInfo2 videoInfo22 = videoInfo2;
        AbstractC5835c cVar = this.f30760x;
        if (cVar != null) {
            cVar.mo8953a(!videoInfo22.isAd());
        }
        if (videoInfo22.isAd()) {
            m9036c(i);
            return;
        }
        m9032c(false);
        RecyclerView.AbstractC0959t findViewHolderForAdapterPosition = ((RecyclerView) m9044b(C5205R.C5207id.viewPager)).findViewHolderForAdapterPosition(i);
        if (findViewHolderForAdapterPosition == null) {
            return;
        }
        if (findViewHolderForAdapterPosition != null) {
            m9060a(videoInfo22.getId(), i, (HotShortVideoAdapter2.C5820c) findViewHolderForAdapterPosition);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.hot_video.HotShortVideoAdapter2.HotShortVideoItemView");
    }

    @Nullable
    /* renamed from: B */
    public final Integer m9071B() {
        return this.f30758v;
    }

    /* renamed from: a */
    public final void m9047a(@Nullable Integer num) {
        this.f30758v = num;
    }

    @Nullable
    /* renamed from: C */
    public final SampleCoverVideo m9070C() {
        return this.f30759w;
    }

    /* renamed from: a */
    public final void m9056a(@Nullable SampleCoverVideo sampleCoverVideo) {
        this.f30759w = sampleCoverVideo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public final void m9064I() {
        VideoDetails videoDetails;
        List<VideoInfo2.CategoryBean> category;
        List<VideoInfo2.CategoryBean> category2;
        VideoInfo2.CategoryBean categoryBean;
        SampleCoverVideo sampleCoverVideo = this.f30759w;
        if (sampleCoverVideo != null) {
            List<VideoInfo2.CategoryBean> list = null;
            Integer valueOf = sampleCoverVideo != null ? Integer.valueOf(sampleCoverVideo.getCurrentPositionWhenPlaying()) : null;
            SampleCoverVideo sampleCoverVideo2 = this.f30759w;
            Integer valueOf2 = sampleCoverVideo2 != null ? Integer.valueOf(sampleCoverVideo2.getDuration()) : null;
            LogUtils.m31413b("uploadCacheVideoHistory = " + valueOf + " duration = " + valueOf2);
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                int intValue2 = valueOf.intValue();
                if (valueOf2 == null) {
                    Intrinsics.throwNpe();
                }
                if (intValue2 > valueOf2.intValue() / 3) {
                    LogUtils.m31413b("uploadCacheVideoHistory");
                    Integer num = this.f30758v;
                    if (num != null) {
                        int intValue3 = num.intValue();
                        StringBuilder sb = new StringBuilder();
                        VideoDetails videoDetails2 = this.f30755s;
                        if (videoDetails2 != null) {
                            list = videoDetails2.getCategory();
                        }
                        if (!(list == null || (videoDetails = this.f30755s) == null || (category = videoDetails.getCategory()) == null)) {
                            for (VideoInfo2.CategoryBean it : category) {
                                VideoDetails videoDetails3 = this.f30755s;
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
                        MyAppUtil vVar = MyAppUtil.f32702a;
                        String sb2 = sb.toString();
                        Intrinsics.checkExpressionValueIsNotNull(sb2, "type_ids_builder.toString()");
                        vVar.m6437a(intValue3, intValue, 0, sb2);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m9035c(VideoDetails videoDetails) {
        int like = videoDetails.getLike();
        if (videoDetails.getIs_like()) {
            ImageView imageView = (ImageView) m9044b(C5205R.C5207id.ivHeart);
            if (imageView != null) {
                imageView.setImageResource(R.drawable.red_heart);
            }
        } else {
            ImageView imageView2 = (ImageView) m9044b(C5205R.C5207id.ivHeart);
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.icon_video_detail_heart);
            }
        }
        TextView textView = (TextView) m9044b(C5205R.C5207id.tvHeartNum);
        if (textView != null) {
            textView.setText(NumericFormatUtils.m6673a(String.valueOf(like)));
        }
    }

    /* compiled from: HotShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotShortVideoFragment2$videoLike$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.d$i */
    /* loaded from: classes2.dex */
    public static final class C5841i extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ VideoDetails f30775b;

        C5841i(VideoDetails videoDetails) {
            this.f30775b = videoDetails;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                int like = this.f30775b.getLike();
                if (this.f30775b.getIs_like()) {
                    this.f30775b.setIs_like(0);
                    this.f30775b.setLike(like - 1);
                } else {
                    this.f30775b.setIs_like(1);
                    this.f30775b.setLike(like + 1);
                }
                HotShortVideoFragment2.this.m9035c(this.f30775b);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: d */
    private final void m9030d(VideoDetails videoDetails) {
        HttpHelper2.m11293a().m11283a(videoDetails.getId(), false, (AbsHttpCallback) new C5841i(videoDetails));
    }

    /* compiled from: HotShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotShortVideoFragment2$videoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.d$h */
    /* loaded from: classes2.dex */
    public static final class C5840h extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ HotShortVideoAdapter2.C5820c f30771b;

        /* renamed from: c */
        final /* synthetic */ int f30772c;

        /* renamed from: d */
        final /* synthetic */ int f30773d;

        C5840h(HotShortVideoAdapter2.C5820c cVar, int i, int i2) {
            this.f30771b = cVar;
            this.f30772c = i;
            this.f30773d = i2;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            String str;
            Intrinsics.checkParameterIsNotNull(result, "result");
            VideoDetails videoDetails = (VideoDetails) JSONUtil.m12169a(result.getData(), VideoDetails.class);
            if (videoDetails != null) {
                HotShortVideoFragment2.this.m9058a(videoDetails);
                HotShortVideoFragment2.this.m9035c(videoDetails);
                HotShortVideoFragment2.this.m9055a(this.f30771b, videoDetails);
                VideoDetails.AuthError auth_error = videoDetails.getAuth_error();
                if (HotShortVideoFragment2.this.m9021y() == null) {
                    if (HotShortVideoFragment2.this.m9070C() != null) {
                        HotShortVideoFragment2.this.m9064I();
                    } else {
                        HotShortVideoFragment2.this.m9043b(videoDetails);
                        HotShortVideoFragment2.this.m9056a(this.f30771b.m9126a());
                        HotShortVideoFragment2.this.m9047a(Integer.valueOf(this.f30772c));
                        HotShortVideoFragment2.this.m9059a(auth_error);
                    }
                }
                if (auth_error == null) {
                    VideoInfo2 videoInfo2 = HotShortVideoFragment2.this.m9027s().get(this.f30773d);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[position]");
                    videoInfo2.setSmu(videoDetails.getMu());
                    str = videoDetails.getMu();
                } else {
                    VideoInfo2 videoInfo22 = HotShortVideoFragment2.this.m9027s().get(this.f30773d);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "datas[position]");
                    str = videoInfo22.getSmu();
                }
                SampleCoverVideo a = this.f30771b.m9126a();
                Intrinsics.checkExpressionValueIsNotNull(a, "holder.detailVideoPlayer");
                a.setLooping(true);
                this.f30771b.m9126a().m9186S_();
                SampleCoverVideo a2 = this.f30771b.m9126a();
                Intrinsics.checkExpressionValueIsNotNull(a2, "holder.detailVideoPlayer");
                a2.setPlayPosition(videoDetails.getId());
                this.f30771b.m9126a().setAuthResult(auth_error);
                this.f30771b.m9126a().mo5029a(str, true, "这是title");
                this.f30771b.m9126a().mo4357U_();
            }
        }
    }

    /* renamed from: a */
    private final void m9060a(int i, int i2, HotShortVideoAdapter2.C5820c cVar) {
        HttpHelper2.m11293a().m11195i(i, new C5840h(cVar, i, i2));
    }

    /* renamed from: a */
    public final void m9055a(@NotNull HotShortVideoAdapter2.C5820c holder, @NotNull VideoDetails videoDetails) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(videoDetails, "videoDetails");
        if (this.f28719c != null) {
            Activity activity = this.f28719c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            new HotShortVideoManager(activity, videoDetails, this.f30749m, holder);
        }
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
        if (this.f30759w != null) {
            m9064I();
        }
        super.onDestroy();
        GSYVideoManager.m5582b();
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        activity.getWindow().clearFlags(128);
        this.f30749m.m6652b();
    }

    @Nullable
    /* renamed from: D */
    public final AbstractC5835c m9069D() {
        return this.f30760x;
    }

    /* renamed from: a */
    public final void m9053a(@Nullable AbstractC5835c cVar) {
        this.f30760x = cVar;
    }

    @JvmName(name = "setOnVideoTypeListener1")
    /* renamed from: b */
    public final void m9041b(@NotNull AbstractC5835c onVideoTypeListener) {
        Intrinsics.checkParameterIsNotNull(onVideoTypeListener, "onVideoTypeListener");
        this.f30760x = onVideoTypeListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public final void m9063J() {
        String str;
        VideoLoadModel2 videoLoadModel2 = this.f30751o;
        if (videoLoadModel2 == null || (str = videoLoadModel2.getType_ids()) == null) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            ((XRefreshLayout) m9044b(C5205R.C5207id.refreshLayout)).mo5865N(false);
        } else {
            HttpHelper2.m11293a().m11235c(this.f30757u, str, this.f29122h, new C5833b());
        }
    }

    /* renamed from: K */
    private final void m9062K() {
        String str;
        String str2;
        String str3;
        VideoLoadModel2.SearchListBean searchListBean;
        VideoLoadModel2.SearchListBean searchListBean2;
        String str4;
        VideoLoadModel2.SearchListBean searchListBean3;
        String str5;
        String str6;
        String str7;
        VideoLoadModel2.SearchListBean searchListBean4;
        VideoLoadModel2.SearchListBean searchListBean5;
        VideoLoadModel2.SearchListBean searchListBean6;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        VideoLoadModel2.SearchListBean searchListBean7;
        VideoLoadModel2.SearchListBean searchListBean8;
        VideoLoadModel2.SearchListBean searchListBean9;
        VideoLoadModel2.SearchListBean searchListBean10;
        String str13;
        String str14;
        String str15;
        VideoLoadModel2.SearchListBean searchListBean11;
        VideoLoadModel2.SearchListBean searchListBean12;
        VideoLoadModel2.SearchListBean searchListBean13;
        String str16;
        VideoLoadModel2.SearchListBean searchListBean14;
        String str17;
        String str18;
        String str19;
        VideoLoadModel2.SearchListBean searchListBean15;
        VideoLoadModel2.SearchListBean searchListBean16;
        VideoLoadModel2.SearchListBean searchListBean17;
        String str20 = this.f30753q;
        switch (str20.hashCode()) {
            case -1939532015:
                if (str20.equals(VideoLoadModel2.DATA_TYPE_WATER_FALL_VIP)) {
                    VideoLoadModel2 videoLoadModel2 = this.f30751o;
                    int page_size = videoLoadModel2 != null ? videoLoadModel2.getPage_size() : 10;
                    VideoLoadModel2 videoLoadModel22 = this.f30751o;
                    int module_id = videoLoadModel22 != null ? videoLoadModel22.getModule_id() : 0;
                    VideoLoadModel2 videoLoadModel23 = this.f30751o;
                    if (videoLoadModel23 == null || (str = videoLoadModel23.getProtocol()) == null) {
                        str = "";
                    }
                    HttpHelper2.m11293a().m11250b(str, module_id, this.f29122h, page_size, new C5833b());
                    return;
                }
                return;
            case -1322826567:
                if (str20.equals(VideoLoadModel2.DATA_TYPE_USER_PERSON)) {
                    VideoLoadModel2 videoLoadModel24 = this.f30751o;
                    if (videoLoadModel24 == null || (searchListBean2 = videoLoadModel24.getSearchListBean()) == null || (str2 = searchListBean2.getCode()) == null) {
                        str2 = "";
                    }
                    VideoLoadModel2 videoLoadModel25 = this.f30751o;
                    if (videoLoadModel25 == null || (searchListBean = videoLoadModel25.getSearchListBean()) == null || (str3 = searchListBean.getIs_long()) == null) {
                        str3 = "";
                    }
                    HttpHelper2.m11293a().m11265a(str2, str3, this.f29122h, new C5833b());
                    return;
                }
                return;
            case -207243564:
                if (str20.equals(VideoLoadModel2.DATA_TYPE_UNLOCK)) {
                    VideoLoadModel2 videoLoadModel26 = this.f30751o;
                    if (videoLoadModel26 == null || (searchListBean3 = videoLoadModel26.getSearchListBean()) == null || (str4 = searchListBean3.getIs_long()) == null) {
                        str4 = "";
                    }
                    HttpHelper2.m11293a().m11227d(str4, this.f29122h, new C5833b());
                    return;
                }
                return;
            case -99773942:
                if (str20.equals(VideoLoadModel2.DATA_TYPE_TAG)) {
                    VideoLoadModel2 videoLoadModel27 = this.f30751o;
                    if (videoLoadModel27 == null || (searchListBean6 = videoLoadModel27.getSearchListBean()) == null || (str5 = searchListBean6.getTag_id()) == null) {
                        str5 = "";
                    }
                    VideoLoadModel2 videoLoadModel28 = this.f30751o;
                    if (videoLoadModel28 == null || (searchListBean5 = videoLoadModel28.getSearchListBean()) == null || (str6 = searchListBean5.getIs_long()) == null) {
                        str6 = "";
                    }
                    VideoLoadModel2 videoLoadModel29 = this.f30751o;
                    if (videoLoadModel29 == null || (searchListBean4 = videoLoadModel29.getSearchListBean()) == null || (str7 = searchListBean4.getOrder_key()) == null) {
                        str7 = "";
                    }
                    HttpHelper2.m11293a().m11234c(str5, str6, this.f29122h, str7, new C5833b());
                    return;
                }
                return;
            case 113674950:
                if (str20.equals(VideoLoadModel2.DATA_TYPE_WATER_FALL_INDEX)) {
                    VideoLoadModel2 videoLoadModel210 = this.f30751o;
                    int page_size2 = videoLoadModel210 != null ? videoLoadModel210.getPage_size() : 10;
                    VideoLoadModel2 videoLoadModel211 = this.f30751o;
                    int module_id2 = videoLoadModel211 != null ? videoLoadModel211.getModule_id() : 0;
                    VideoLoadModel2 videoLoadModel212 = this.f30751o;
                    if (videoLoadModel212 == null || (str8 = videoLoadModel212.getProtocol()) == null) {
                        str8 = "";
                    }
                    HttpHelper2.m11293a().m11273a(str8, module_id2, this.f29122h, page_size2, new C5833b());
                    return;
                }
                return;
            case 267460438:
                if (str20.equals(VideoLoadModel2.DATA_TYPE_SEARCH_LIST_CATEGORIES)) {
                    VideoLoadModel2 videoLoadModel213 = this.f30751o;
                    if (videoLoadModel213 == null || (searchListBean10 = videoLoadModel213.getSearchListBean()) == null || (str9 = searchListBean10.getIs_long()) == null) {
                        str9 = "";
                    }
                    VideoLoadModel2 videoLoadModel214 = this.f30751o;
                    if (videoLoadModel214 == null || (searchListBean9 = videoLoadModel214.getSearchListBean()) == null || (str10 = searchListBean9.getType_id()) == null) {
                        str10 = "";
                    }
                    VideoLoadModel2 videoLoadModel215 = this.f30751o;
                    if (videoLoadModel215 == null || (searchListBean8 = videoLoadModel215.getSearchListBean()) == null || (str11 = searchListBean8.getOrder_key()) == null) {
                        str11 = "";
                    }
                    VideoLoadModel2 videoLoadModel216 = this.f30751o;
                    if (videoLoadModel216 == null || (searchListBean7 = videoLoadModel216.getSearchListBean()) == null || (str12 = searchListBean7.getPaytype()) == null) {
                        str12 = "";
                    }
                    HttpHelper2.m11293a().m11286a(this.f29122h, str9, Integer.parseInt(str10), str11, str12, new C5833b());
                    return;
                }
                return;
            case 1006156036:
                if (str20.equals(VideoLoadModel2.DATA_TYPE_SEARCH_RESULT)) {
                    VideoLoadModel2 videoLoadModel217 = this.f30751o;
                    if (videoLoadModel217 == null || (searchListBean13 = videoLoadModel217.getSearchListBean()) == null || (str13 = searchListBean13.getKeyword()) == null) {
                        str13 = "";
                    }
                    VideoLoadModel2 videoLoadModel218 = this.f30751o;
                    if (videoLoadModel218 == null || (searchListBean12 = videoLoadModel218.getSearchListBean()) == null || (str14 = searchListBean12.getIs_long()) == null) {
                        str14 = "";
                    }
                    VideoLoadModel2 videoLoadModel219 = this.f30751o;
                    if (videoLoadModel219 == null || (searchListBean11 = videoLoadModel219.getSearchListBean()) == null || (str15 = searchListBean11.getOrder_key()) == null) {
                        str15 = "";
                    }
                    HttpHelper2.m11293a().m11245b(str13, str14, this.f29122h, str15, new C5833b());
                    return;
                }
                return;
            case 1201744679:
                if (str20.equals(VideoLoadModel2.DATA_TYPE_LIKE)) {
                    VideoLoadModel2 videoLoadModel220 = this.f30751o;
                    if (videoLoadModel220 == null || (searchListBean14 = videoLoadModel220.getSearchListBean()) == null || (str16 = searchListBean14.getIs_long()) == null) {
                        str16 = "";
                    }
                    HttpHelper2.m11293a().m11272a(str16, this.f29122h, new C5833b());
                    return;
                }
                return;
            case 1201998538:
                if (str20.equals(VideoLoadModel2.DATA_TYPE_TYPE)) {
                    VideoLoadModel2 videoLoadModel221 = this.f30751o;
                    if (videoLoadModel221 == null || (searchListBean17 = videoLoadModel221.getSearchListBean()) == null || (str17 = searchListBean17.getType_id()) == null) {
                        str17 = "";
                    }
                    VideoLoadModel2 videoLoadModel222 = this.f30751o;
                    if (videoLoadModel222 == null || (searchListBean16 = videoLoadModel222.getSearchListBean()) == null || (str18 = searchListBean16.getIs_long()) == null) {
                        str18 = "";
                    }
                    VideoLoadModel2 videoLoadModel223 = this.f30751o;
                    if (videoLoadModel223 == null || (searchListBean15 = videoLoadModel223.getSearchListBean()) == null || (str19 = searchListBean15.getOrder_key()) == null) {
                        str19 = "";
                    }
                    HttpHelper2.m11293a().m11225d(str17, str18, this.f29122h, str19, new C5833b());
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: b */
    private final void m9037b(ArrayList<VideoInfo2> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            VideoInfo2 videoInfo2 = arrayList.get(size);
            Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "datas[index]");
            if (videoInfo2.getIs_long() == 1) {
                arrayList.remove(size);
            }
        }
    }

    /* compiled from: HotShortVideoFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¨\u0006\b"}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2$MyAbsHttpCallback;", "Lcom/niming/weipa/net/AbsHttpCallback;", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoFragment2;)V", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.d$b */
    /* loaded from: classes2.dex */
    public final class C5833b extends AbsHttpCallback {
        public C5833b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) HotShortVideoFragment2.this.m9044b(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) HotShortVideoFragment2.this.m9044b(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }

        /* compiled from: HotShortVideoFragment2.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.hot_video.d$b$a */
        /* loaded from: classes2.dex */
        static final class RunnableC5834a implements Runnable {

            /* renamed from: b */
            final /* synthetic */ Result f30764b;

            RunnableC5834a(Result result) {
                this.f30764b = result;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.f30764b.isOk()) {
                    List b = JSONUtil.m12168b(this.f30764b.getData(), VideoInfo2.class);
                    if (b != null) {
                        ArrayList arrayList = (ArrayList) b;
                        ArrayList a = CommonExt.m6539a(new VideoInfo2[0]);
                        HotShortVideoFragment2.this.m9045a(arrayList, a, 0);
                        if (HotShortVideoFragment2.this.f29122h == 1) {
                            if (arrayList.size() > 0) {
                                HotShortVideoFragment2.this.m9027s().addAll(a);
                                HotShortVideoFragment2.this.m9028r().notifyDataSetChanged();
                            }
                        } else if (arrayList.size() > 0) {
                            int size = HotShortVideoFragment2.this.m9027s().size();
                            HotShortVideoFragment2.this.m9027s().addAll(a);
                            HotShortVideoFragment2.this.m9028r().notifyItemRangeInserted(size, a.size());
                        } else {
                            HotShortVideoFragment2 dVar = HotShortVideoFragment2.this;
                            dVar.f29122h--;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.VideoInfo2> /* = java.util.ArrayList<com.niming.weipa.model.VideoInfo2> */");
                    }
                } else {
                    ToastUtils.m30052a(this.f30764b.getMessage(), new Object[0]);
                }
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            RecyclerView recyclerView = (RecyclerView) HotShortVideoFragment2.this.m9044b(C5205R.C5207id.viewPager);
            if (recyclerView != null) {
                recyclerView.postDelayed(new RunnableC5834a(result), 500L);
            }
        }
    }
}
