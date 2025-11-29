package com.niming.weipa.ui.discovered;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.b;
import com.lxj.xpopup.core.BasePopupView;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.model.TypePopupModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.ui.focus_on.activity.AllCategoriesActivity;
import com.niming.weipa.ui.focus_on.activity.FindActivity;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.ui.profile.widget.VideoRecyclerView;
import com.niming.weipa.ui.search.view.TypePopupView;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.LabelHeaderLayout;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 42\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020 H\u0002J\b\u0010$\u001a\u00020 H\u0002J\u0012\u0010%\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020\u000fH\u0002J\b\u0010-\u001a\u00020 H\u0002J\u0010\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020\u001eH\u0002J\u0012\u00100\u001a\u00020 2\b\u00101\u001a\u0004\u0018\u000102H\u0002J\u0010\u00103\u001a\u00020 2\u0006\u0010/\u001a\u00020\u001eH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00065"}, d2 = {"Lcom/niming/weipa/ui/discovered/DiscoveredDetailActivity2;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "dataBean", "Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "getDataBean", "()Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "setDataBean", "(Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "labelTagInfoModel", "Lcom/niming/weipa/model/LabelTagInfoModel;", "getLabelTagInfoModel", "()Lcom/niming/weipa/model/LabelTagInfoModel;", "setLabelTagInfoModel", "(Lcom/niming/weipa/model/LabelTagInfoModel;)V", "order_key", "getOrder_key", "setOrder_key", "tvVideoType", "Landroid/widget/TextView;", "getTvVideoType", "()Landroid/widget/TextView;", "setTvVideoType", "(Landroid/widget/TextView;)V", "getViewRes", "", "init", "", "initListener", "initMean", "initRefreshLayout", "initUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "renderLikeButton", "isLike", "", "renderTagInfo", "data", "searchLabelList", "searchTagInfo", "type_id", "showPopWindow", "view", "Landroid/view/View;", "videoLikeType", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class DiscoveredDetailActivity2 extends BaseActivity {
    public static final a u0 = new a(null);
    @NotNull
    public DiscoverRecommendModel.DataBean o0;
    @NotNull
    public LabelTagInfoModel p0;
    @NotNull
    private String q0 = "";
    @NotNull
    private String r0 = "";
    @Nullable
    private TextView s0;
    private HashMap t0;

    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context, @NotNull DiscoverRecommendModel.DataBean item) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(item, "item");
            Intent intent = new Intent(context, DiscoveredDetailActivity2.class);
            intent.putExtra("dataBean", item);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<Button, Unit> {
        b() {
            super(1);
        }

        public final void a(Button button) {
            DiscoveredDetailActivity2.this.d().getIs_like();
            DiscoveredDetailActivity2 discoveredDetailActivity2 = DiscoveredDetailActivity2.this;
            discoveredDetailActivity2.c(discoveredDetailActivity2.d().getId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Button button) {
            a(button);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<ImageView, Unit> {
        c() {
            super(1);
        }

        public final void a(ImageView imageView) {
            FindActivity.a aVar = FindActivity.r0;
            Activity activity = ((com.niming.framework.base.BaseActivity) DiscoveredDetailActivity2.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class d extends Lambda implements Function1<ImageView, Unit> {
        d() {
            super(1);
        }

        public final void a(ImageView imageView) {
            AllCategoriesActivity.a aVar = AllCategoriesActivity.p0;
            Activity activity = ((com.niming.framework.base.BaseActivity) DiscoveredDetailActivity2.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class e implements VideoRecyclerView.a {
        e() {
        }

        @Override // com.niming.weipa.ui.profile.widget.VideoRecyclerView.a
        public void a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                Activity activity = ((com.niming.framework.base.BaseActivity) DiscoveredDetailActivity2.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.a.a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
            Activity activity2 = ((com.niming.framework.base.BaseActivity) DiscoveredDetailActivity2.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            com.niming.weipa.utils.b.a(bVar, (Context) activity2, (ArrayList) datas, i, false, 8, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class f extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Ref.ObjectRef objectRef) {
            super(1);
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) DiscoveredDetailActivity2.this).currentPage = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                DiscoveredDetailActivity2.this.c("");
                DiscoveredDetailActivity2.this.n();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                DiscoveredDetailActivity2.this.c("1");
                DiscoveredDetailActivity2.this.n();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                DiscoveredDetailActivity2.this.c("0");
                DiscoveredDetailActivity2.this.n();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class g extends Lambda implements Function1<View, Unit> {
        g() {
            super(1);
        }

        public final void a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscoveredDetailActivity2.this.a(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class h implements com.scwang.smartrefresh.layout.c.d {
        h() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) DiscoveredDetailActivity2.this).currentPage = 1;
            DiscoveredDetailActivity2.this.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class i implements com.scwang.smartrefresh.layout.c.b {
        i() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) DiscoveredDetailActivity2.this).currentPage++;
            DiscoveredDetailActivity2.this.n();
        }
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class j extends com.niming.weipa.e.a {
        j() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            DiscoveredDetailActivity2.this.hideLoading();
            DiscoveredDetailActivity2.this.setStatusComplete();
            ((XRefreshLayout) DiscoveredDetailActivity2.this.a(R.id.refreshLayout)).b();
            ((XRefreshLayout) DiscoveredDetailActivity2.this.a(R.id.refreshLayout)).g();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                if (((BaseActivity) DiscoveredDetailActivity2.this).currentPage == 1) {
                    if (parseArray.size() == 0) {
                        ((VideoRecyclerView) DiscoveredDetailActivity2.this.a(R.id.videoRecyclerView)).b();
                        return;
                    }
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    VideoRecyclerView.b((VideoRecyclerView) DiscoveredDetailActivity2.this.a(R.id.videoRecyclerView), parseArray, false, 2, null);
                } else if (parseArray.size() == 0) {
                    DiscoveredDetailActivity2 discoveredDetailActivity2 = DiscoveredDetailActivity2.this;
                    ((BaseActivity) discoveredDetailActivity2).currentPage--;
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    VideoRecyclerView.a((VideoRecyclerView) DiscoveredDetailActivity2.this.a(R.id.videoRecyclerView), parseArray, false, 2, null);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class k extends com.niming.weipa.e.a {
        k() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                DiscoveredDetailActivity2 discoveredDetailActivity2 = DiscoveredDetailActivity2.this;
                Object b2 = com.niming.framework.b.g.b(result.getData(), LabelTagInfoModel.class);
                Intrinsics.checkExpressionValueIsNotNull(b2, "JSONUtil.parseObject(res…TagInfoModel::class.java)");
                discoveredDetailActivity2.a((LabelTagInfoModel) b2);
                DiscoveredDetailActivity2 discoveredDetailActivity22 = DiscoveredDetailActivity2.this;
                discoveredDetailActivity22.initTitle((TitleView) discoveredDetailActivity22.a(R.id.titleView), '#' + DiscoveredDetailActivity2.this.d().getTitle());
                DiscoveredDetailActivity2 discoveredDetailActivity23 = DiscoveredDetailActivity2.this;
                discoveredDetailActivity23.b(discoveredDetailActivity23.d());
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class l implements TypePopupView.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8454b;

        l(Ref.ObjectRef objectRef) {
            this.f8454b = objectRef;
        }

        @Override // com.niming.weipa.ui.search.view.TypePopupView.a
        public void a(int i) {
            DiscoveredDetailActivity2 discoveredDetailActivity2 = DiscoveredDetailActivity2.this;
            Object obj = ((ArrayList) this.f8454b.element).get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "menuDatas[position]");
            String order_key = ((TypePopupModel) obj).getOrder_key();
            Intrinsics.checkExpressionValueIsNotNull(order_key, "menuDatas[position].order_key");
            discoveredDetailActivity2.b(order_key);
            ((BaseActivity) DiscoveredDetailActivity2.this).currentPage = 1;
            TextView h = DiscoveredDetailActivity2.this.h();
            if (h != null) {
                Object obj2 = ((ArrayList) this.f8454b.element).get(i);
                Intrinsics.checkExpressionValueIsNotNull(obj2, "menuDatas[position]");
                h.setText(((TypePopupModel) obj2).getContent());
            }
            DiscoveredDetailActivity2.this.showLoading();
            DiscoveredDetailActivity2.this.n();
        }
    }

    /* compiled from: DiscoveredDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class m extends com.niming.weipa.e.a {
        m() {
        }

        @Override // com.niming.weipa.e.a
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
                discoveredDetailActivity2.b(z);
                DiscoveredDetailActivity2.this.d().setIs_like(Integer.parseInt(is_like));
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    private final void j() {
        com.niming.weipa.utils.i.a((Button) a(R.id.btnLike), 0L, new b(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(R.id.ivSearch), 0L, new c(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(R.id.ivFilter), 0L, new d(), 1, null);
        ((VideoRecyclerView) a(R.id.videoRecyclerView)).setOnItemClickListener1(new e());
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    private final void k() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).a("综合", (ArrayList) objectRef.element, new f(objectRef));
        View defaultView = ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).getDefaultView();
        if (defaultView != null) {
            this.s0 = (TextView) defaultView;
            ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).setOnDefaultViewClick(new g());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
    }

    private final void l() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new h());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new i());
    }

    private final void m() {
        k();
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        DiscoverRecommendModel.DataBean dataBean = this.o0;
        if (dataBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
        }
        b2.b(String.valueOf(dataBean.getKey_id()), this.q0, ((BaseActivity) this).currentPage, this.r0, new j());
    }

    public View a(int i2) {
        if (this.t0 == null) {
            this.t0 = new HashMap();
        }
        View view = (View) this.t0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.t0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.t0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final LabelTagInfoModel d() {
        LabelTagInfoModel labelTagInfoModel = this.p0;
        if (labelTagInfoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelTagInfoModel");
        }
        return labelTagInfoModel;
    }

    @NotNull
    public final String g() {
        return this.r0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_discovered_detail2;
    }

    @Nullable
    public final TextView h() {
        return this.s0;
    }

    @NotNull
    public final String i() {
        return this.q0;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void init() {
        super.init();
        Serializable serializableExtra = getIntent().getSerializableExtra("dataBean");
        if (serializableExtra != null) {
            this.o0 = (DiscoverRecommendModel.DataBean) serializableExtra;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.discovered.model.DiscoverRecommendModel.DataBean");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        m();
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        DiscoverRecommendModel.DataBean dataBean = this.o0;
        if (dataBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
        }
        b(dataBean.getKey_id());
        n();
        j();
    }

    @NotNull
    public final DiscoverRecommendModel.DataBean c() {
        DiscoverRecommendModel.DataBean dataBean = this.o0;
        if (dataBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
        }
        return dataBean;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.r0 = str;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.q0 = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(LabelTagInfoModel labelTagInfoModel) {
        if (labelTagInfoModel.getCover() != null && labelTagInfoModel.getCover().size() > 0) {
            List<String> cover = labelTagInfoModel.getCover();
            Intrinsics.checkExpressionValueIsNotNull(cover, "data.cover");
            ((LabelHeaderLayout) a(R.id.ivImage)).setHeaderIcons(cover);
        }
        TextView textView = (TextView) a(R.id.tvDescribe);
        if (textView != null) {
            textView.setText(NumericFormatUtils.a(String.valueOf(labelTagInfoModel.getJoin())) + "人参与 · " + NumericFormatUtils.a(String.valueOf(labelTagInfoModel.getPlay())) + "次播放");
        }
        String intro = labelTagInfoModel.getIntro();
        Intrinsics.checkExpressionValueIsNotNull(intro, "data.intro");
        boolean z = false;
        if (intro.length() == 0) {
            TextView textView2 = (TextView) a(R.id.tvTips);
            if (textView2 != null) {
                textView2.setText("该标签暂未添加详细介绍～");
            }
        } else {
            TextView textView3 = (TextView) a(R.id.tvTips);
            if (textView3 != null) {
                textView3.setText(labelTagInfoModel.getIntro());
            }
        }
        if (labelTagInfoModel.getIs_like() == 1) {
            z = true;
        }
        b(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(int i2) {
        com.niming.weipa.e.c.b().J(i2, new m());
    }

    public final void a(@NotNull DiscoverRecommendModel.DataBean dataBean) {
        Intrinsics.checkParameterIsNotNull(dataBean, "<set-?>");
        this.o0 = dataBean;
    }

    public final void a(@NotNull LabelTagInfoModel labelTagInfoModel) {
        Intrinsics.checkParameterIsNotNull(labelTagInfoModel, "<set-?>");
        this.p0 = labelTagInfoModel;
    }

    public final void a(@Nullable TextView textView) {
        this.s0 = textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    public final void a(View view) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a(new TypePopupModel("综合", true, ""), new TypePopupModel("播放最多", "play"), new TypePopupModel("收藏最多", "like"), new TypePopupModel("最新视频", "online_at"));
        for (TypePopupModel typePopupModel : (ArrayList) objectRef.element) {
            TextView textView = this.s0;
            typePopupModel.setSelected(Intrinsics.areEqual(String.valueOf(textView != null ? textView.getText() : null), typePopupModel.getContent()));
        }
        b.a e2 = new b.a(this.activity).a(view).b((Boolean) true).e((Boolean) false);
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BasePopupView a2 = e2.a((BasePopupView) new TypePopupView(activity, (ArrayList) objectRef.element));
        if (a2 != null) {
            TypePopupView typePopupView = (TypePopupView) a2;
            typePopupView.setOnItemClickListener1(new l(objectRef));
            typePopupView.r();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.view.TypePopupView");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        Button button = (Button) a(R.id.btnLike);
        if (button != null) {
            button.setVisibility(0);
        }
        if (z) {
            Button button2 = (Button) a(R.id.btnLike);
            if (button2 != null) {
                button2.setSelected(true);
            }
            Button button3 = (Button) a(R.id.btnLike);
            if (button3 != null) {
                button3.setText("取消收藏");
                return;
            }
            return;
        }
        Button button4 = (Button) a(R.id.btnLike);
        if (button4 != null) {
            button4.setSelected(false);
        }
        Button button5 = (Button) a(R.id.btnLike);
        if (button5 != null) {
            button5.setText("收藏");
        }
    }

    private final void b(int i2) {
        com.niming.weipa.e.c.b().y(i2, new k());
    }
}
