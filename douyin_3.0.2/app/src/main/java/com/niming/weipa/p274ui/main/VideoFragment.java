package com.niming.weipa.p274ui.main;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import cc.shinichi.library.p068a.ImageLoader;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.SignInModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.hot_video.HotVideoV2Fragment;
import com.niming.weipa.p274ui.main.SignInDetailActivity;
import com.niming.weipa.p274ui.main.adapter.VideoAdapter;
import com.niming.weipa.p274ui.vip.DiamondDetailActivity;
import com.niming.weipa.utils.C5502h;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.FireBaseUtil;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 M2\u00020\u0001:\u0001MB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\nH\u0002J\u000e\u00103\u001a\u0002012\u0006\u00104\u001a\u000205J\u0006\u00106\u001a\u00020\nJ\b\u00107\u001a\u00020\nH\u0016J\u0010\u00108\u001a\u0002012\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u000201H\u0002J\u0012\u0010<\u001a\u0002012\b\u0010=\u001a\u0004\u0018\u00010:H\u0016J\u0010\u0010>\u001a\u0002012\u0006\u0010?\u001a\u000205H\u0016J\u0012\u0010@\u001a\u0002012\b\u0010A\u001a\u0004\u0018\u00010BH\u0007J\u0010\u0010@\u001a\u0002012\u0006\u0010C\u001a\u00020DH\u0007J\u0018\u0010E\u001a\u0002012\u0006\u0010F\u001a\u0002052\u0006\u0010G\u001a\u000205H\u0016J\b\u0010H\u001a\u000201H\u0002J\u0006\u0010I\u001a\u000201J\u0010\u0010J\u001a\u0002012\u0006\u0010K\u001a\u000205H\u0002J\b\u0010L\u001a\u000201H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR!\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001a\u0010'\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001a\u0010*\u001a\u00020+X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006N"}, m3936d2 = {"Lcom/niming/weipa/ui/main/VideoFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/main/adapter/VideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/main/adapter/VideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/main/adapter/VideoAdapter;)V", "currentChoosePosition", "", "getCurrentChoosePosition", "()I", "setCurrentChoosePosition", "(I)V", "dataFragment", "Ljava/util/ArrayList;", "Lcom/niming/weipa/ui/hot_video/HotVideoV2Fragment;", "Lkotlin/collections/ArrayList;", "getDataFragment", "()Ljava/util/ArrayList;", "ivDiamond", "Landroid/widget/ImageView;", "getIvDiamond", "()Landroid/widget/ImageView;", "setIvDiamond", "(Landroid/widget/ImageView;)V", "ivGoSignIn", "getIvGoSignIn", "setIvGoSignIn", "tvDiamondNum", "Landroid/widget/TextView;", "getTvDiamondNum", "()Landroid/widget/TextView;", "setTvDiamondNum", "(Landroid/widget/TextView;)V", "tvFree", "getTvFree", "setTvFree", "tvRecommended", "getTvRecommended", "setTvRecommended", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "controlFragment", "", "position", "controlPlayVideo", "isPlay", "", "getCurrentVideoFragment", "getViewRes", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "onHiddenChanged", "hidden", "onMessageEvent", NotificationCompat.f2834ag, "Lcom/niming/weipa/model/NoticeEvent;", "refreshEvent", "Lcom/niming/weipa/model/RefreshEvent;", "onVisibleToUserChanged", "isVisibleToUser", "invokeInResumeOrPause", "releaseRecycleData", "renderDiamondNumUI", "renderTopMenu", "chooseFree", "userSign", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.main.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class VideoFragment extends AbstractC4808a {

    /* renamed from: q */
    public static final C5192a f28163q = new C5192a(null);
    @NotNull

    /* renamed from: j */
    public ViewPager f28164j;
    @NotNull

    /* renamed from: k */
    public TextView f28165k;
    @NotNull

    /* renamed from: l */
    public TextView f28166l;
    @NotNull

    /* renamed from: m */
    public TextView f28167m;
    @NotNull

    /* renamed from: n */
    public ImageView f28168n;
    @NotNull

    /* renamed from: o */
    public ImageView f28169o;
    @NotNull

    /* renamed from: p */
    public VideoAdapter f28170p;

    /* renamed from: r */
    private int f28171r = 1;
    @NotNull

    /* renamed from: s */
    private final ArrayList<HotVideoV2Fragment> f28172s = CommonExt.m6454a(HotVideoV2Fragment.m8003a(0), HotVideoV2Fragment.m8003a(1));

    /* renamed from: t */
    private HashMap f28173t;

    /* renamed from: D */
    public void m7601D() {
        HashMap hashMap = this.f28173t;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: b */
    public View m7585b(int i) {
        if (this.f28173t == null) {
            this.f28173t = new HashMap();
        }
        View view = (View) this.f28173t.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28173t.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_video;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7601D();
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.c$b */
    /* loaded from: classes2.dex */
    static final class C5193b extends Lambda implements Function1<ImageView, Unit> {
        C5193b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m7568a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7568a(@NotNull ImageView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            FireBaseUtil.m6407a().m6404a("点击 左上角进入签到界面");
            VideoFragment.this.m7598G();
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.c$c */
    /* loaded from: classes2.dex */
    static final class C5194c extends Lambda implements Function1<TextView, Unit> {
        C5194c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7567a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7567a(@NotNull TextView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            VideoFragment.this.m7577s().setCurrentItem(0);
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.c$d */
    /* loaded from: classes2.dex */
    static final class C5195d extends Lambda implements Function1<TextView, Unit> {
        C5195d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7566a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7566a(@NotNull TextView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            VideoFragment.this.m7577s().setCurrentItem(1);
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.c$e */
    /* loaded from: classes2.dex */
    static final class C5196e extends Lambda implements Function1<TextView, Unit> {
        C5196e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7565a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7565a(@NotNull TextView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiamondDetailActivity.C5405a aVar = DiamondDetailActivity.f28780b;
            Activity activity = VideoFragment.this.f26512c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6755a(activity);
        }
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.c$f */
    /* loaded from: classes2.dex */
    static final class C5197f extends Lambda implements Function1<ImageView, Unit> {
        C5197f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m7564a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7564a(@NotNull ImageView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiamondDetailActivity.C5405a aVar = DiamondDetailActivity.f28780b;
            Activity activity = VideoFragment.this.f26512c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6755a(activity);
        }
    }

    /* renamed from: a */
    public final void m7594a(@NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "<set-?>");
        this.f28164j = viewPager;
    }

    @NotNull
    /* renamed from: s */
    public final ViewPager m7577s() {
        ViewPager viewPager = this.f28164j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return viewPager;
    }

    /* renamed from: a */
    public final void m7595a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28165k = textView;
    }

    @NotNull
    /* renamed from: t */
    public final TextView m7576t() {
        TextView textView = this.f28165k;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFree");
        }
        return textView;
    }

    /* renamed from: b */
    public final void m7583b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28166l = textView;
    }

    @NotNull
    /* renamed from: u */
    public final TextView m7575u() {
        TextView textView = this.f28166l;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecommended");
        }
        return textView;
    }

    /* renamed from: c */
    public final void m7580c(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28167m = textView;
    }

    @NotNull
    /* renamed from: v */
    public final TextView m7574v() {
        TextView textView = this.f28167m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDiamondNum");
        }
        return textView;
    }

    /* renamed from: a */
    public final void m7596a(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28168n = imageView;
    }

    @NotNull
    /* renamed from: w */
    public final ImageView m7573w() {
        ImageView imageView = this.f28168n;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivGoSignIn");
        }
        return imageView;
    }

    /* renamed from: b */
    public final void m7584b(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28169o = imageView;
    }

    @NotNull
    /* renamed from: x */
    public final ImageView m7572x() {
        ImageView imageView = this.f28169o;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDiamond");
        }
        return imageView;
    }

    /* renamed from: a */
    public final void m7597a(int i) {
        this.f28171r = i;
    }

    /* renamed from: y */
    public final int m7571y() {
        return this.f28171r;
    }

    /* renamed from: a */
    public final void m7591a(@NotNull VideoAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f28170p = aVar;
    }

    @NotNull
    /* renamed from: z */
    public final VideoAdapter m7570z() {
        VideoAdapter aVar = this.f28170p;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return aVar;
    }

    @NotNull
    /* renamed from: A */
    public final ArrayList<HotVideoV2Fragment> m7604A() {
        return this.f28172s;
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/main/VideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/main/VideoFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.c$a */
    /* loaded from: classes2.dex */
    public static final class C5192a {
        private C5192a() {
        }

        public /* synthetic */ C5192a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final VideoFragment m7569a() {
            Bundle bundle = new Bundle();
            VideoFragment cVar = new VideoFragment();
            cVar.setArguments(bundle);
            return cVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        View findViewById = view.findViewById(R.id.viewpager_video);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.viewpager_video)");
        this.f28164j = (ViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.tvDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tvDiamondNum)");
        this.f28167m = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.tvFree);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.tvFree)");
        this.f28165k = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.tvRecommended);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.tvRecommended)");
        this.f28166l = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R.id.ivGoSignIn);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "view.findViewById(R.id.ivGoSignIn)");
        this.f28168n = (ImageView) findViewById5;
        View findViewById6 = view.findViewById(R.id.ivDiamond);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "view.findViewById(R.id.ivDiamond)");
        this.f28169o = (ImageView) findViewById6;
        ImageView imageView = this.f28168n;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivGoSignIn");
        }
        C5502h.m6472a(imageView, 0L, new C5193b(), 1, null);
        TextView textView = this.f28165k;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFree");
        }
        C5502h.m6472a(textView, 0L, new C5194c(), 1, null);
        TextView textView2 = this.f28166l;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecommended");
        }
        C5502h.m6472a(textView2, 0L, new C5195d(), 1, null);
        TextView textView3 = this.f28167m;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDiamondNum");
        }
        C5502h.m6472a(textView3, 0L, new C5196e(), 1, null);
        ImageView imageView2 = this.f28169o;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDiamond");
        }
        C5502h.m6472a(imageView2, 0L, new C5197f(), 1, null);
        m7600E();
        m7602C();
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3936d2 = {"com/niming/weipa/ui/main/VideoFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.c$g */
    /* loaded from: classes2.dex */
    public static final class C5198g implements ViewPager.AbstractC1085d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
        }

        C5198g() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            VideoFragment.this.m7597a(i);
            VideoFragment.this.m7578d(i == 0);
            VideoFragment.this.m7581c(i);
        }
    }

    /* renamed from: E */
    private final void m7600E() {
        ViewPager viewPager = this.f28164j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager.setAdapter(new VideoAdapter(getFragmentManager(), this.f28172s));
        ViewPager viewPager2 = this.f28164j;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager2.m31144a(new C5198g());
        ViewPager viewPager3 = this.f28164j;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager3.setCurrentItem(1);
    }

    /* renamed from: B */
    public final int m7603B() {
        return this.f28171r;
    }

    /* renamed from: C */
    public final void m7602C() {
        TextView textView = this.f28167m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDiamondNum");
        }
        UserInfo2 userInfo2 = m9134n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        textView.setText(String.valueOf(userInfo2.getCoins()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m7578d(boolean z) {
        if (z) {
            TextView textView = this.f28165k;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvFree");
            }
            textView.setTextColor(getResources().getColor(R.color.white));
            TextView textView2 = this.f28166l;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRecommended");
            }
            textView2.setTextColor(Color.parseColor("#99ffffff"));
            return;
        }
        TextView textView3 = this.f28165k;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFree");
        }
        textView3.setTextColor(Color.parseColor("#99ffffff"));
        TextView textView4 = this.f28166l;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRecommended");
        }
        textView4.setTextColor(getResources().getColor(R.color.white));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m7581c(int i) {
        int size = this.f28172s.size();
        int i2 = 0;
        while (i2 < size) {
            this.f28172s.get(i2).m7988c(i2 == i);
            i2++;
        }
    }

    /* renamed from: F */
    private final void m7599F() {
        int size = this.f28172s.size();
        for (int i = 0; i < size; i++) {
            if (this.f28172s.get(i).f27759l != null) {
                RecyclerView recyclerView = this.f28172s.get(i).f27759l;
                Intrinsics.checkExpressionValueIsNotNull(recyclerView, "dataFragment[index].viewPager");
                recyclerView.getRecycledViewPool().m32715a();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        m7579c(!z);
        if (!z) {
            LogUtils.m27671b("onHiddenChanged===开始可见 可以播放 isVisible() = " + isVisible());
            return;
        }
        LogUtils.m27671b("onHiddenChanged===暂停播放");
        m7599F();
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
        if (!z || !isVisible()) {
            m7579c(false);
            LogUtils.m27671b("===暂停播放");
            ImageLoader.m30388a(this.f26512c);
            return;
        }
        m7579c(true);
        LogUtils.m27671b("===开始可见 可以播放");
    }

    /* renamed from: c */
    public final void m7579c(boolean z) {
        this.f28172s.get(this.f28171r).m7988c(z);
    }

    /* compiled from: VideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/main/VideoFragment$userSign$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.c$h */
    /* loaded from: classes2.dex */
    public static final class C5199h extends AbsHttpCallback {
        C5199h() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                SignInModel signInModel = (SignInModel) JSONUtil.m9779a(result.getData(), SignInModel.class);
                SignInDetailActivity.C5190a aVar = SignInDetailActivity.f28156c;
                Context context = VideoFragment.this.getContext();
                if (context == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
                Intrinsics.checkExpressionValueIsNotNull(signInModel, "signInModel");
                aVar.m7608a(context, signInModel);
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public final void m7598G() {
        HttpHelper2.m8877a().m8813l(new C5199h());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7592a(@NotNull RefreshEvent refreshEvent) {
        Intrinsics.checkParameterIsNotNull(refreshEvent, "refreshEvent");
        if (refreshEvent.getCode() == 26 || refreshEvent.getCode() == 27) {
            m7602C();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7593a(@Nullable NoticeEvent noticeEvent) {
        if (noticeEvent != null && noticeEvent.isCode(4)) {
            this.f28172s.get(this.f28171r).m7971t();
        }
    }
}
