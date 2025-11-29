package com.niming.weipa.ui.discovered;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.lxj.xpopup.b;
import com.lxj.xpopup.core.BasePopupView;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LabelTypeInfoModel;
import com.niming.weipa.model.TypePopupModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.AllCategoriesActivity;
import com.niming.weipa.ui.focus_on.activity.FindActivity;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.ui.profile.widget.VideoRecyclerView;
import com.niming.weipa.ui.search.view.TypePopupView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ClassifyDetailActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\u0012\u0010\u001a\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010 \u001a\u00020\u0017H\u0002J\b\u0010!\u001a\u00020\u0017H\u0002J\u0012\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010$H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0005\"\u0004\b\u0013\u0010\u0007¨\u0006&"}, d2 = {"Lcom/niming/weipa/ui/discovered/ClassifyDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "order_key", "getOrder_key", "setOrder_key", "tvVideoType", "Landroid/widget/TextView;", "getTvVideoType", "()Landroid/widget/TextView;", "setTvVideoType", "(Landroid/widget/TextView;)V", "type_id", "getType_id", "setType_id", "getViewRes", "", "initMean", "", "initRefreshLayout", "initUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "renderTypeInfo", "labelTagInfoModel", "Lcom/niming/weipa/model/LabelTypeInfoModel;", "searchLabelList", "searchTypeInfo", "showPopWindow", "view", "Landroid/view/View;", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class ClassifyDetailActivity extends BaseActivity {
    public static final a t0 = new a(null);
    @Nullable
    private TextView q0;
    private HashMap s0;
    @NotNull
    private String o0 = "";
    @NotNull
    private String p0 = "";
    @NotNull
    private String r0 = "";

    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull String type_id) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(type_id, "type_id");
            Intent intent = new Intent(context, ClassifyDetailActivity.class);
            intent.putExtra("type_id", type_id);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.ObjectRef objectRef) {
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
            ((BaseActivity) ClassifyDetailActivity.this).currentPage = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                ClassifyDetailActivity.this.d("");
                ClassifyDetailActivity.this.l();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                ClassifyDetailActivity.this.d("1");
                ClassifyDetailActivity.this.l();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                ClassifyDetailActivity.this.d("0");
                ClassifyDetailActivity.this.l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<View, Unit> {
        c() {
            super(1);
        }

        public final void a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ClassifyDetailActivity.this.a(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) ClassifyDetailActivity.this).currentPage = 1;
            ClassifyDetailActivity.this.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.b {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) ClassifyDetailActivity.this).currentPage++;
            ClassifyDetailActivity.this.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f extends Lambda implements Function1<ImageView, Unit> {
        f() {
            super(1);
        }

        public final void a(ImageView imageView) {
            ClassifyDetailActivity.this.finish();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g extends Lambda implements Function1<ImageView, Unit> {
        g() {
            super(1);
        }

        public final void a(ImageView imageView) {
            FindActivity.a aVar = FindActivity.r0;
            Activity activity = ((com.niming.framework.base.BaseActivity) ClassifyDetailActivity.this).activity;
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
    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends Lambda implements Function1<ImageView, Unit> {
        h() {
            super(1);
        }

        public final void a(ImageView imageView) {
            AllCategoriesActivity.a aVar = AllCategoriesActivity.p0;
            Activity activity = ((com.niming.framework.base.BaseActivity) ClassifyDetailActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i implements VideoRecyclerView.a {
        i() {
        }

        @Override // com.niming.weipa.ui.profile.widget.VideoRecyclerView.a
        public void a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                Activity activity = ((com.niming.framework.base.BaseActivity) ClassifyDetailActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.a.a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
            Activity activity2 = ((com.niming.framework.base.BaseActivity) ClassifyDetailActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            com.niming.weipa.utils.b.a(bVar, (Context) activity2, (ArrayList) datas, i, false, 8, (Object) null);
        }
    }

    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j extends com.niming.weipa.e.a {
        j() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            ClassifyDetailActivity.this.hideLoading();
            ((XRefreshLayout) ClassifyDetailActivity.this.a(R.id.refreshLayout)).b();
            ((XRefreshLayout) ClassifyDetailActivity.this.a(R.id.refreshLayout)).g();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                if (((BaseActivity) ClassifyDetailActivity.this).currentPage == 1) {
                    if (parseArray.size() == 0) {
                        ((VideoRecyclerView) ClassifyDetailActivity.this.a(R.id.videoRecyclerView)).b();
                        return;
                    }
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    VideoRecyclerView.b((VideoRecyclerView) ClassifyDetailActivity.this.a(R.id.videoRecyclerView), parseArray, false, 2, null);
                } else if (parseArray.size() == 0) {
                    ClassifyDetailActivity classifyDetailActivity = ClassifyDetailActivity.this;
                    ((BaseActivity) classifyDetailActivity).currentPage--;
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    VideoRecyclerView.a((VideoRecyclerView) ClassifyDetailActivity.this.a(R.id.videoRecyclerView), parseArray, false, 2, null);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class k extends com.niming.weipa.e.a {
        k() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ClassifyDetailActivity.this.a((LabelTypeInfoModel) com.niming.framework.b.g.b(result.getData(), LabelTypeInfoModel.class));
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: ClassifyDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class l implements TypePopupView.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8449b;

        l(Ref.ObjectRef objectRef) {
            this.f8449b = objectRef;
        }

        @Override // com.niming.weipa.ui.search.view.TypePopupView.a
        public void a(int i) {
            ClassifyDetailActivity classifyDetailActivity = ClassifyDetailActivity.this;
            Object obj = ((ArrayList) this.f8449b.element).get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "menuDatas[position]");
            String order_key = ((TypePopupModel) obj).getOrder_key();
            Intrinsics.checkExpressionValueIsNotNull(order_key, "menuDatas[position].order_key");
            classifyDetailActivity.b(order_key);
            ((BaseActivity) ClassifyDetailActivity.this).currentPage = 1;
            TextView d2 = ClassifyDetailActivity.this.d();
            if (d2 != null) {
                Object obj2 = ((ArrayList) this.f8449b.element).get(i);
                Intrinsics.checkExpressionValueIsNotNull(obj2, "menuDatas[position]");
                d2.setText(((TypePopupModel) obj2).getContent());
            }
            ClassifyDetailActivity.this.l();
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context, @NotNull String str) {
        t0.a(context, str);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    private final void i() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).a("综合", (ArrayList) objectRef.element, new b(objectRef));
        View defaultView = ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).getDefaultView();
        if (defaultView != null) {
            this.q0 = (TextView) defaultView;
            ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).setOnDefaultViewClick(new c());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
    }

    private final void j() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new d());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new e());
    }

    private final void k() {
        com.niming.weipa.utils.i.a((ImageView) a(R.id.tvBack), 0L, new f(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(R.id.ivSearch), 0L, new g(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(R.id.ivFilter), 0L, new h(), 1, null);
        ((VideoRecyclerView) a(R.id.videoRecyclerView)).setOnItemClickListener1(new i());
        i();
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        com.niming.weipa.e.c.b().c(this.r0, this.o0, ((BaseActivity) this).currentPage, this.p0, new j());
    }

    private final void m() {
        com.niming.weipa.e.c.b().m(this.r0, new k());
    }

    public View a(int i2) {
        if (this.s0 == null) {
            this.s0 = new HashMap();
        }
        View view = (View) this.s0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.s0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.s0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.o0 = str;
    }

    @NotNull
    public final String g() {
        return this.r0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_classify_detail;
    }

    @NotNull
    public final String h() {
        return this.o0;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        String stringExtra = getIntent().getStringExtra("type_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.r0 = stringExtra;
        k();
        m();
        l();
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.p0 = str;
    }

    @NotNull
    public final String c() {
        return this.p0;
    }

    @Nullable
    public final TextView d() {
        return this.q0;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.r0 = str;
    }

    public final void a(@Nullable TextView textView) {
        this.q0 = textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    public final void a(View view) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a(new TypePopupModel("综合", true, ""), new TypePopupModel("播放最多", "play"), new TypePopupModel("收藏最多", "like"), new TypePopupModel("最新视频", "online_at"));
        for (TypePopupModel typePopupModel : (ArrayList) objectRef.element) {
            TextView textView = this.q0;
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
    public final void a(LabelTypeInfoModel labelTypeInfoModel) {
        TextView tvTitle = (TextView) a(R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        String str = null;
        tvTitle.setText(labelTypeInfoModel != null ? labelTypeInfoModel.getTitle() : null);
        TextView tvTips = (TextView) a(R.id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
        tvTips.setText(labelTypeInfoModel != null ? labelTypeInfoModel.getIntro() : null);
        TextView tvToolbarTitle = (TextView) a(R.id.tvToolbarTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvToolbarTitle, "tvToolbarTitle");
        tvToolbarTitle.setText(labelTypeInfoModel != null ? labelTypeInfoModel.getTitle() : null);
        Activity activity = this.activity;
        if (labelTypeInfoModel != null) {
            str = labelTypeInfoModel.getCover();
        }
        com.niming.weipa.c.a.b(activity, str, (ImageView) a(R.id.ivCover));
    }
}
