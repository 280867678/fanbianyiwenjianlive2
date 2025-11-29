package com.niming.weipa.p298ui.discovered;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.model.TypePopupModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p298ui.focus_on.activity.AllCategoriesActivity;
import com.niming.weipa.p298ui.focus_on.activity.FindActivity;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.p298ui.profile.widget.VideoRecyclerView;
import com.niming.weipa.p298ui.search.view.TypePopupView;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.LabelHeaderLayout;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredDetailActivity2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 42\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020 H\u0002J\b\u0010$\u001a\u00020 H\u0002J\u0012\u0010%\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020\u000fH\u0002J\b\u0010-\u001a\u00020 H\u0002J\u0010\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020\u001eH\u0002J\u0012\u00100\u001a\u00020 2\b\u00101\u001a\u0004\u0018\u000102H\u0002J\u0010\u00103\u001a\u00020 2\u0006\u0010/\u001a\u00020\u001eH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00065"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/DiscoveredDetailActivity2;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "dataBean", "Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "getDataBean", "()Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "setDataBean", "(Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "labelTagInfoModel", "Lcom/niming/weipa/model/LabelTagInfoModel;", "getLabelTagInfoModel", "()Lcom/niming/weipa/model/LabelTagInfoModel;", "setLabelTagInfoModel", "(Lcom/niming/weipa/model/LabelTagInfoModel;)V", "order_key", "getOrder_key", "setOrder_key", "tvVideoType", "Landroid/widget/TextView;", "getTvVideoType", "()Landroid/widget/TextView;", "setTvVideoType", "(Landroid/widget/TextView;)V", "getViewRes", "", "init", "", "initListener", "initMean", "initRefreshLayout", "initUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "renderLikeButton", "isLike", "", "renderTagInfo", "data", "searchLabelList", "searchTagInfo", "type_id", "showPopWindow", "view", "Landroid/view/View;", "videoLikeType", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2 */
/* loaded from: classes2.dex */
public final class DiscoveredDetailActivity2 extends BaseActivity {

    /* renamed from: c */
    public static final C5314a f29447c = new C5314a(null);
    @NotNull

    /* renamed from: a */
    public DiscoverRecommendModel.DataBean f29448a;
    @NotNull

    /* renamed from: b */
    public LabelTagInfoModel f29449b;
    @NotNull

    /* renamed from: d */
    private String f29450d = "";
    @NotNull

    /* renamed from: e */
    private String f29451e = "";
    @Nullable

    /* renamed from: f */
    private TextView f29452f;

    /* renamed from: g */
    private HashMap f29453g;

    /* renamed from: a */
    public View m10992a(int i) {
        if (this.f29453g == null) {
            this.f29453g = new HashMap();
        }
        View view = (View) this.f29453g.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29453g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: f */
    public void m10967f() {
        HashMap hashMap = this.f29453g;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_discovered_detail2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/Button;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$b */
    /* loaded from: classes2.dex */
    public static final class C5315b extends Lambda implements Function1<Button, Unit> {
        C5315b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Button button) {
            m10960a(button);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10960a(Button button) {
            DiscoveredDetailActivity2.this.m10978b().getIs_like();
            DiscoveredDetailActivity2 discoveredDetailActivity2 = DiscoveredDetailActivity2.this;
            discoveredDetailActivity2.m10971c(discoveredDetailActivity2.m10978b().getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$c */
    /* loaded from: classes2.dex */
    public static final class C5316c extends Lambda implements Function1<ImageView, Unit> {
        C5316c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m10959a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10959a(ImageView imageView) {
            FindActivity.C5514a aVar = FindActivity.f29949c;
            Activity activity = DiscoveredDetailActivity2.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m10360a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$d */
    /* loaded from: classes2.dex */
    public static final class C5317d extends Lambda implements Function1<ImageView, Unit> {
        C5317d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m10958a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10958a(ImageView imageView) {
            AllCategoriesActivity.C5495a aVar = AllCategoriesActivity.f29916a;
            Activity activity = DiscoveredDetailActivity2.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m10449a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$f */
    /* loaded from: classes2.dex */
    public static final class C5319f extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5319f(Ref.ObjectRef objectRef) {
            super(1);
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m10957a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10957a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscoveredDetailActivity2.this.currentPage = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                DiscoveredDetailActivity2.this.m10980a("");
                DiscoveredDetailActivity2.this.m10962k();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                DiscoveredDetailActivity2.this.m10980a("1");
                DiscoveredDetailActivity2.this.m10962k();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                DiscoveredDetailActivity2.this.m10980a("0");
                DiscoveredDetailActivity2.this.m10962k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$g */
    /* loaded from: classes2.dex */
    public static final class C5320g extends Lambda implements Function1<View, Unit> {
        C5320g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m10956a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10956a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscoveredDetailActivity2.this.m10991a(it);
        }
    }

    @NotNull
    /* renamed from: a */
    public final DiscoverRecommendModel.DataBean m10993a() {
        DiscoverRecommendModel.DataBean dataBean = this.f29448a;
        if (dataBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
        }
        return dataBean;
    }

    /* renamed from: a */
    public final void m10981a(@NotNull DiscoverRecommendModel.DataBean dataBean) {
        Intrinsics.checkParameterIsNotNull(dataBean, "<set-?>");
        this.f29448a = dataBean;
    }

    /* renamed from: a */
    public final void m10989a(@NotNull LabelTagInfoModel labelTagInfoModel) {
        Intrinsics.checkParameterIsNotNull(labelTagInfoModel, "<set-?>");
        this.f29449b = labelTagInfoModel;
    }

    @NotNull
    /* renamed from: b */
    public final LabelTagInfoModel m10978b() {
        LabelTagInfoModel labelTagInfoModel = this.f29449b;
        if (labelTagInfoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelTagInfoModel");
        }
        return labelTagInfoModel;
    }

    /* renamed from: a */
    public final void m10980a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29450d = str;
    }

    @NotNull
    /* renamed from: c */
    public final String m10972c() {
        return this.f29450d;
    }

    /* renamed from: b */
    public final void m10973b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29451e = str;
    }

    @NotNull
    /* renamed from: d */
    public final String m10969d() {
        return this.f29451e;
    }

    /* renamed from: a */
    public final void m10990a(@Nullable TextView textView) {
        this.f29452f = textView;
    }

    @Nullable
    /* renamed from: e */
    public final TextView m10968e() {
        return this.f29452f;
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/DiscoveredDetailActivity2$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "item", "Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$a */
    /* loaded from: classes2.dex */
    public static final class C5314a {
        private C5314a() {
        }

        public /* synthetic */ C5314a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10961a(@NotNull Context context, @NotNull DiscoverRecommendModel.DataBean item) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(item, "item");
            Intent intent = new Intent(context, DiscoveredDetailActivity2.class);
            intent.putExtra("dataBean", item);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        Serializable serializableExtra = getIntent().getSerializableExtra("dataBean");
        if (serializableExtra != null) {
            this.f29448a = (DiscoverRecommendModel.DataBean) serializableExtra;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.discovered.model.DiscoverRecommendModel.DataBean");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        m10965h();
        setStatusLoading((XRefreshLayout) m10992a(C5205R.C5207id.refreshLayout));
        DiscoverRecommendModel.DataBean dataBean = this.f29448a;
        if (dataBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
        }
        m10977b(dataBean.getKey_id());
        m10962k();
        m10966g();
    }

    /* renamed from: g */
    private final void m10966g() {
        C6545i.m6557a((Button) m10992a(C5205R.C5207id.btnLike), 0L, new C5315b(), 1, null);
        C6545i.m6557a((ImageView) m10992a(C5205R.C5207id.ivSearch), 0L, new C5316c(), 1, null);
        C6545i.m6557a((ImageView) m10992a(C5205R.C5207id.ivFilter), 0L, new C5317d(), 1, null);
        ((VideoRecyclerView) m10992a(C5205R.C5207id.videoRecyclerView)).setOnItemClickListener1(new C5318e());
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/discovered/DiscoveredDetailActivity2$initListener$4", "Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "onItemClickListener", "", "position", "", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$e */
    /* loaded from: classes2.dex */
    public static final class C5318e implements VideoRecyclerView.AbstractC6149a {
        C5318e() {
        }

        @Override // com.niming.weipa.p298ui.profile.widget.VideoRecyclerView.AbstractC6149a
        /* renamed from: a */
        public void mo7294a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Activity activity = DiscoveredDetailActivity2.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.C5539a.m10228a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
            Activity activity2 = DiscoveredDetailActivity2.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            ActivityJumpUtil.m6605a(bVar, activity2, (ArrayList) datas, i, false, 8, null);
        }
    }

    /* renamed from: h */
    private final void m10965h() {
        m10964i();
        m10963j();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: i */
    private final void m10964i() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) m10992a(C5205R.C5207id.checkVideoTypeMenu)).m8008a("综合", (ArrayList) objectRef.element, new C5319f(objectRef));
        View defaultView = ((CheckVideoTypeMenu) m10992a(C5205R.C5207id.checkVideoTypeMenu)).getDefaultView();
        if (defaultView != null) {
            this.f29452f = (TextView) defaultView;
            ((CheckVideoTypeMenu) m10992a(C5205R.C5207id.checkVideoTypeMenu)).setOnDefaultViewClick(new C5320g());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$h */
    /* loaded from: classes2.dex */
    public static final class C5321h implements OnRefreshListener {
        C5321h() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscoveredDetailActivity2.this.currentPage = 1;
            DiscoveredDetailActivity2.this.m10962k();
        }
    }

    /* renamed from: j */
    private final void m10963j() {
        ((XRefreshLayout) m10992a(C5205R.C5207id.refreshLayout)).mo5849b(new C5321h());
        ((XRefreshLayout) m10992a(C5205R.C5207id.refreshLayout)).mo5851b(new C5322i());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$i */
    /* loaded from: classes2.dex */
    public static final class C5322i implements AbstractC6691b {
        C5322i() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscoveredDetailActivity2.this.currentPage++;
            DiscoveredDetailActivity2.this.m10962k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: a */
    public final void m10991a(View view) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a(new TypePopupModel("综合", true, ""), new TypePopupModel("播放最多", "play"), new TypePopupModel("收藏最多", "like"), new TypePopupModel("最新视频", "online_at"));
        for (TypePopupModel typePopupModel : (ArrayList) objectRef.element) {
            TextView textView = this.f29452f;
            typePopupModel.setSelected(Intrinsics.areEqual(String.valueOf(textView != null ? textView.getText() : null), typePopupModel.getContent()));
        }
        XPopup.C4900a d = new XPopup.C4900a(this.activity).m13179a(view).m13135e((Boolean) true).m13137d((Boolean) false);
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BasePopupView a = d.m13169a((BasePopupView) new TypePopupView(activity, (ArrayList) objectRef.element));
        if (a != null) {
            TypePopupView typePopupView = (TypePopupView) a;
            typePopupView.setOnItemClickListener1(new C5325l(objectRef));
            typePopupView.m13063f();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.view.TypePopupView");
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/discovered/DiscoveredDetailActivity2$showPopWindow$2", "Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;", "onClickListener", "", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$l */
    /* loaded from: classes2.dex */
    public static final class C5325l implements TypePopupView.AbstractC6364a {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f29460b;

        C5325l(Ref.ObjectRef objectRef) {
            this.f29460b = objectRef;
        }

        @Override // com.niming.weipa.p298ui.search.view.TypePopupView.AbstractC6364a
        /* renamed from: a */
        public void mo7157a(int i) {
            DiscoveredDetailActivity2 discoveredDetailActivity2 = DiscoveredDetailActivity2.this;
            Object obj = ((ArrayList) this.f29460b.element).get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "menuDatas[position]");
            String order_key = ((TypePopupModel) obj).getOrder_key();
            Intrinsics.checkExpressionValueIsNotNull(order_key, "menuDatas[position].order_key");
            discoveredDetailActivity2.m10973b(order_key);
            DiscoveredDetailActivity2.this.currentPage = 1;
            TextView e = DiscoveredDetailActivity2.this.m10968e();
            if (e != null) {
                Object obj2 = ((ArrayList) this.f29460b.element).get(i);
                Intrinsics.checkExpressionValueIsNotNull(obj2, "menuDatas[position]");
                e.setText(((TypePopupModel) obj2).getContent());
            }
            DiscoveredDetailActivity2.this.showLoading();
            DiscoveredDetailActivity2.this.m10962k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m10976b(LabelTagInfoModel labelTagInfoModel) {
        if (labelTagInfoModel.getCover() != null && labelTagInfoModel.getCover().size() > 0) {
            List<String> cover = labelTagInfoModel.getCover();
            Intrinsics.checkExpressionValueIsNotNull(cover, "data.cover");
            ((LabelHeaderLayout) m10992a(C5205R.C5207id.ivImage)).setHeaderIcons(cover);
        }
        TextView textView = (TextView) m10992a(C5205R.C5207id.tvDescribe);
        if (textView != null) {
            textView.setText(NumericFormatUtils.m6673a(String.valueOf(labelTagInfoModel.getJoin())) + "人参与 · " + NumericFormatUtils.m6673a(String.valueOf(labelTagInfoModel.getPlay())) + "次播放");
        }
        String intro = labelTagInfoModel.getIntro();
        Intrinsics.checkExpressionValueIsNotNull(intro, "data.intro");
        boolean z = false;
        if (intro.length() == 0) {
            TextView textView2 = (TextView) m10992a(C5205R.C5207id.tvTips);
            if (textView2 != null) {
                textView2.setText("该标签暂未添加详细介绍～");
            }
        } else {
            TextView textView3 = (TextView) m10992a(C5205R.C5207id.tvTips);
            if (textView3 != null) {
                textView3.setText(labelTagInfoModel.getIntro());
            }
        }
        if (labelTagInfoModel.getIs_like() == 1) {
            z = true;
        }
        m10979a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10979a(boolean z) {
        Button button = (Button) m10992a(C5205R.C5207id.btnLike);
        if (button != null) {
            button.setVisibility(0);
        }
        if (z) {
            Button button2 = (Button) m10992a(C5205R.C5207id.btnLike);
            if (button2 != null) {
                button2.setSelected(true);
            }
            Button button3 = (Button) m10992a(C5205R.C5207id.btnLike);
            if (button3 != null) {
                button3.setText("取消收藏");
                return;
            }
            return;
        }
        Button button4 = (Button) m10992a(C5205R.C5207id.btnLike);
        if (button4 != null) {
            button4.setSelected(false);
        }
        Button button5 = (Button) m10992a(C5205R.C5207id.btnLike);
        if (button5 != null) {
            button5.setText("收藏");
        }
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/discovered/DiscoveredDetailActivity2$searchLabelList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$j */
    /* loaded from: classes2.dex */
    public static final class C5323j extends AbsHttpCallback {
        C5323j() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            DiscoveredDetailActivity2.this.hideLoading();
            DiscoveredDetailActivity2.this.setStatusComplete();
            ((XRefreshLayout) DiscoveredDetailActivity2.this.m10992a(C5205R.C5207id.refreshLayout)).mo5828p();
            ((XRefreshLayout) DiscoveredDetailActivity2.this.m10992a(C5205R.C5207id.refreshLayout)).mo5826q();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VideoInfo2> parseArray = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (DiscoveredDetailActivity2.this.currentPage == 1) {
                    if (parseArray.size() == 0) {
                        ((VideoRecyclerView) DiscoveredDetailActivity2.this.m10992a(C5205R.C5207id.videoRecyclerView)).m7922a();
                        return;
                    }
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    ((VideoRecyclerView) DiscoveredDetailActivity2.this.m10992a(C5205R.C5207id.videoRecyclerView)).m7916b(parseArray);
                } else if (parseArray.size() == 0) {
                    DiscoveredDetailActivity2 discoveredDetailActivity2 = DiscoveredDetailActivity2.this;
                    discoveredDetailActivity2.currentPage--;
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    ((VideoRecyclerView) DiscoveredDetailActivity2.this.m10992a(C5205R.C5207id.videoRecyclerView)).m7918a(parseArray);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public final void m10962k() {
        HttpHelper2 a = HttpHelper2.m11293a();
        DiscoverRecommendModel.DataBean dataBean = this.f29448a;
        if (dataBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
        }
        a.m11234c(String.valueOf(dataBean.getKey_id()), this.f29450d, this.currentPage, this.f29451e, new C5323j());
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/discovered/DiscoveredDetailActivity2$searchTagInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$k */
    /* loaded from: classes2.dex */
    public static final class C5324k extends AbsHttpCallback {
        C5324k() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                DiscoveredDetailActivity2 discoveredDetailActivity2 = DiscoveredDetailActivity2.this;
                Object a = JSONUtil.m12169a(result.getData(), LabelTagInfoModel.class);
                Intrinsics.checkExpressionValueIsNotNull(a, "JSONUtil.parseObject(res…TagInfoModel::class.java)");
                discoveredDetailActivity2.m10989a((LabelTagInfoModel) a);
                DiscoveredDetailActivity2 discoveredDetailActivity22 = DiscoveredDetailActivity2.this;
                discoveredDetailActivity22.initTitle((TitleView) discoveredDetailActivity22.m10992a(C5205R.C5207id.titleView), '#' + DiscoveredDetailActivity2.this.m10978b().getTitle());
                DiscoveredDetailActivity2 discoveredDetailActivity23 = DiscoveredDetailActivity2.this;
                discoveredDetailActivity23.m10976b(discoveredDetailActivity23.m10978b());
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: b */
    private final void m10977b(int i) {
        HttpHelper2.m11293a().m11299K(i, new C5324k());
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/discovered/DiscoveredDetailActivity2$videoLikeType$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailActivity2$m */
    /* loaded from: classes2.dex */
    public static final class C5326m extends AbsHttpCallback {
        C5326m() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                String is_like = result.getData();
                DiscoveredDetailActivity2 discoveredDetailActivity2 = DiscoveredDetailActivity2.this;
                Intrinsics.checkExpressionValueIsNotNull(is_like, "is_like");
                if (Integer.parseInt(is_like) == 1) {
                    z = true;
                }
                discoveredDetailActivity2.m10979a(z);
                DiscoveredDetailActivity2.this.m10978b().setIs_like(Integer.parseInt(is_like));
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m10971c(int i) {
        HttpHelper2.m11293a().m11298L(i, new C5326m());
    }
}
