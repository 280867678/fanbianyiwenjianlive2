package com.niming.weipa.p298ui.discovered;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LabelTypeInfoModel;
import com.niming.weipa.model.TypePopupModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.AllCategoriesActivity;
import com.niming.weipa.p298ui.focus_on.activity.FindActivity;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.p298ui.profile.widget.VideoRecyclerView;
import com.niming.weipa.p298ui.search.view.TypePopupView;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\u0012\u0010\u001a\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010 \u001a\u00020\u0017H\u0002J\b\u0010!\u001a\u00020\u0017H\u0002J\u0012\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010$H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0005\"\u0004\b\u0013\u0010\u0007¨\u0006&"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/ClassifyDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "order_key", "getOrder_key", "setOrder_key", "tvVideoType", "Landroid/widget/TextView;", "getTvVideoType", "()Landroid/widget/TextView;", "setTvVideoType", "(Landroid/widget/TextView;)V", "type_id", "getType_id", "setType_id", "getViewRes", "", "initMean", "", "initRefreshLayout", "initUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "renderTypeInfo", "labelTagInfoModel", "Lcom/niming/weipa/model/LabelTypeInfoModel;", "searchLabelList", "searchTypeInfo", "showPopWindow", "view", "Landroid/view/View;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity */
/* loaded from: classes2.dex */
public final class ClassifyDetailActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5302a f29434a = new C5302a(null);
    @Nullable

    /* renamed from: d */
    private TextView f29437d;

    /* renamed from: f */
    private HashMap f29439f;
    @NotNull

    /* renamed from: b */
    private String f29435b = "";
    @NotNull

    /* renamed from: c */
    private String f29436c = "";
    @NotNull

    /* renamed from: e */
    private String f29438e = "";

    @JvmStatic
    /* renamed from: a */
    public static final void m11022a(@NotNull Context context, @NotNull String str) {
        f29434a.m10999a(context, str);
    }

    /* renamed from: a */
    public View m11023a(int i) {
        if (this.f29439f == null) {
            this.f29439f = new HashMap();
        }
        View view = (View) this.f29439f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29439f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: e */
    public void m11005e() {
        HashMap hashMap = this.f29439f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_classify_detail;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5303b extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5303b(Ref.ObjectRef objectRef) {
            super(1);
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m10998a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10998a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ClassifyDetailActivity.this.currentPage = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                ClassifyDetailActivity.this.m11013a("");
                ClassifyDetailActivity.this.m11000j();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                ClassifyDetailActivity.this.m11013a("1");
                ClassifyDetailActivity.this.m11000j();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                ClassifyDetailActivity.this.m11013a("0");
                ClassifyDetailActivity.this.m11000j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5304c extends Lambda implements Function1<View, Unit> {
        C5304c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m10997a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10997a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ClassifyDetailActivity.this.m11021a(it);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5307f extends Lambda implements Function1<ImageView, Unit> {
        C5307f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m10996a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10996a(ImageView imageView) {
            ClassifyDetailActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$g */
    /* loaded from: classes2.dex */
    public static final class C5308g extends Lambda implements Function1<ImageView, Unit> {
        C5308g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m10995a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10995a(ImageView imageView) {
            FindActivity.C5514a aVar = FindActivity.f29949c;
            Activity activity = ClassifyDetailActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m10360a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$h */
    /* loaded from: classes2.dex */
    public static final class C5309h extends Lambda implements Function1<ImageView, Unit> {
        C5309h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m10994a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10994a(ImageView imageView) {
            AllCategoriesActivity.C5495a aVar = AllCategoriesActivity.f29916a;
            Activity activity = ClassifyDetailActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m10449a(activity);
        }
    }

    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/ClassifyDetailActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "type_id", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5302a {
        private C5302a() {
        }

        public /* synthetic */ C5302a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m10999a(@NotNull Context context, @NotNull String type_id) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(type_id, "type_id");
            Intent intent = new Intent(context, ClassifyDetailActivity.class);
            intent.putExtra("type_id", type_id);
            context.startActivity(intent);
        }
    }

    @NotNull
    /* renamed from: a */
    public final String m11024a() {
        return this.f29435b;
    }

    /* renamed from: a */
    public final void m11013a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29435b = str;
    }

    @NotNull
    /* renamed from: b */
    public final String m11012b() {
        return this.f29436c;
    }

    /* renamed from: b */
    public final void m11010b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29436c = str;
    }

    /* renamed from: a */
    public final void m11020a(@Nullable TextView textView) {
        this.f29437d = textView;
    }

    @Nullable
    /* renamed from: c */
    public final TextView m11009c() {
        return this.f29437d;
    }

    /* renamed from: c */
    public final void m11007c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29438e = str;
    }

    @NotNull
    /* renamed from: d */
    public final String m11006d() {
        return this.f29438e;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        String stringExtra = getIntent().getStringExtra("type_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f29438e = stringExtra;
        m11004f();
        m11001i();
        m11000j();
    }

    /* renamed from: f */
    private final void m11004f() {
        C6545i.m6557a((ImageView) m11023a(C5205R.C5207id.tvBack), 0L, new C5307f(), 1, null);
        C6545i.m6557a((ImageView) m11023a(C5205R.C5207id.ivSearch), 0L, new C5308g(), 1, null);
        C6545i.m6557a((ImageView) m11023a(C5205R.C5207id.ivFilter), 0L, new C5309h(), 1, null);
        ((VideoRecyclerView) m11023a(C5205R.C5207id.videoRecyclerView)).setOnItemClickListener1(new C5310i());
        m11003g();
        m11002h();
    }

    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/discovered/ClassifyDetailActivity$initUI$4", "Lcom/niming/weipa/ui/profile/widget/VideoRecyclerView$OnItemClickListener;", "onItemClickListener", "", "position", "", "datas", "", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$i */
    /* loaded from: classes2.dex */
    public static final class C5310i implements VideoRecyclerView.AbstractC6149a {
        C5310i() {
        }

        @Override // com.niming.weipa.p298ui.profile.widget.VideoRecyclerView.AbstractC6149a
        /* renamed from: a */
        public void mo7294a(int i, @NotNull List<? extends VideoInfo2> datas) {
            Intrinsics.checkParameterIsNotNull(datas, "datas");
            VideoInfo2 videoInfo2 = (VideoInfo2) datas.get(i);
            if (videoInfo2.getIs_long() == 1) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Activity activity = ClassifyDetailActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetailActivity.C5539a.m10228a(aVar, activity, videoInfo2, 0, 4, null);
                return;
            }
            ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
            Activity activity2 = ClassifyDetailActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            ActivityJumpUtil.m6605a(bVar, activity2, (ArrayList) datas, i, false, 8, null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: g */
    private final void m11003g() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) m11023a(C5205R.C5207id.checkVideoTypeMenu)).m8008a("综合", (ArrayList) objectRef.element, new C5303b(objectRef));
        View defaultView = ((CheckVideoTypeMenu) m11023a(C5205R.C5207id.checkVideoTypeMenu)).getDefaultView();
        if (defaultView != null) {
            this.f29437d = (TextView) defaultView;
            ((CheckVideoTypeMenu) m11023a(C5205R.C5207id.checkVideoTypeMenu)).setOnDefaultViewClick(new C5304c());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5305d implements OnRefreshListener {
        C5305d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ClassifyDetailActivity.this.currentPage = 1;
            ClassifyDetailActivity.this.m11000j();
        }
    }

    /* renamed from: h */
    private final void m11002h() {
        ((XRefreshLayout) m11023a(C5205R.C5207id.refreshLayout)).mo5849b(new C5305d());
        ((XRefreshLayout) m11023a(C5205R.C5207id.refreshLayout)).mo5851b(new C5306e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5306e implements AbstractC6691b {
        C5306e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ClassifyDetailActivity.this.currentPage++;
            ClassifyDetailActivity.this.m11000j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: a */
    public final void m11021a(View view) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a(new TypePopupModel("综合", true, ""), new TypePopupModel("播放最多", "play"), new TypePopupModel("收藏最多", "like"), new TypePopupModel("最新视频", "online_at"));
        for (TypePopupModel typePopupModel : (ArrayList) objectRef.element) {
            TextView textView = this.f29437d;
            typePopupModel.setSelected(Intrinsics.areEqual(String.valueOf(textView != null ? textView.getText() : null), typePopupModel.getContent()));
        }
        XPopup.C4900a d = new XPopup.C4900a(this.activity).m13179a(view).m13135e((Boolean) true).m13137d((Boolean) false);
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BasePopupView a = d.m13169a((BasePopupView) new TypePopupView(activity, (ArrayList) objectRef.element));
        if (a != null) {
            TypePopupView typePopupView = (TypePopupView) a;
            typePopupView.setOnItemClickListener1(new C5313l(objectRef));
            typePopupView.m13063f();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.view.TypePopupView");
    }

    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/discovered/ClassifyDetailActivity$showPopWindow$2", "Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;", "onClickListener", "", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$l */
    /* loaded from: classes2.dex */
    public static final class C5313l implements TypePopupView.AbstractC6364a {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f29446b;

        C5313l(Ref.ObjectRef objectRef) {
            this.f29446b = objectRef;
        }

        @Override // com.niming.weipa.p298ui.search.view.TypePopupView.AbstractC6364a
        /* renamed from: a */
        public void mo7157a(int i) {
            ClassifyDetailActivity classifyDetailActivity = ClassifyDetailActivity.this;
            Object obj = ((ArrayList) this.f29446b.element).get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "menuDatas[position]");
            String order_key = ((TypePopupModel) obj).getOrder_key();
            Intrinsics.checkExpressionValueIsNotNull(order_key, "menuDatas[position].order_key");
            classifyDetailActivity.m11010b(order_key);
            ClassifyDetailActivity.this.currentPage = 1;
            TextView c = ClassifyDetailActivity.this.m11009c();
            if (c != null) {
                Object obj2 = ((ArrayList) this.f29446b.element).get(i);
                Intrinsics.checkExpressionValueIsNotNull(obj2, "menuDatas[position]");
                c.setText(((TypePopupModel) obj2).getContent());
            }
            ClassifyDetailActivity.this.m11000j();
        }
    }

    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/discovered/ClassifyDetailActivity$searchTypeInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$k */
    /* loaded from: classes2.dex */
    public static final class C5312k extends AbsHttpCallback {
        C5312k() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ClassifyDetailActivity.this.m11019a((LabelTypeInfoModel) JSONUtil.m12169a(result.getData(), LabelTypeInfoModel.class));
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: i */
    private final void m11001i() {
        HttpHelper2.m11293a().m11158t(this.f29438e, new C5312k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m11019a(LabelTypeInfoModel labelTypeInfoModel) {
        TextView tvTitle = (TextView) m11023a(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        String str = null;
        tvTitle.setText(labelTypeInfoModel != null ? labelTypeInfoModel.getTitle() : null);
        TextView tvTips = (TextView) m11023a(C5205R.C5207id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
        tvTips.setText(labelTypeInfoModel != null ? labelTypeInfoModel.getIntro() : null);
        TextView tvToolbarTitle = (TextView) m11023a(C5205R.C5207id.tvToolbarTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvToolbarTitle, "tvToolbarTitle");
        tvToolbarTitle.setText(labelTypeInfoModel != null ? labelTypeInfoModel.getTitle() : null);
        Activity activity = this.activity;
        if (labelTypeInfoModel != null) {
            str = labelTypeInfoModel.getCover();
        }
        ImageLoaderUtils.m11504c(activity, str, (ImageView) m11023a(C5205R.C5207id.ivCover));
    }

    /* compiled from: ClassifyDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/discovered/ClassifyDetailActivity$searchLabelList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.ClassifyDetailActivity$j */
    /* loaded from: classes2.dex */
    public static final class C5311j extends AbsHttpCallback {
        C5311j() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            ClassifyDetailActivity.this.hideLoading();
            ((XRefreshLayout) ClassifyDetailActivity.this.m11023a(C5205R.C5207id.refreshLayout)).mo5828p();
            ((XRefreshLayout) ClassifyDetailActivity.this.m11023a(C5205R.C5207id.refreshLayout)).mo5826q();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<? extends VideoInfo2> parseArray = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (ClassifyDetailActivity.this.currentPage == 1) {
                    if (parseArray.size() == 0) {
                        ((VideoRecyclerView) ClassifyDetailActivity.this.m11023a(C5205R.C5207id.videoRecyclerView)).m7922a();
                        return;
                    }
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    ((VideoRecyclerView) ClassifyDetailActivity.this.m11023a(C5205R.C5207id.videoRecyclerView)).m7916b(parseArray);
                } else if (parseArray.size() == 0) {
                    ClassifyDetailActivity classifyDetailActivity = ClassifyDetailActivity.this;
                    classifyDetailActivity.currentPage--;
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    ((VideoRecyclerView) ClassifyDetailActivity.this.m11023a(C5205R.C5207id.videoRecyclerView)).m7918a(parseArray);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void m11000j() {
        HttpHelper2.m11293a().m11225d(this.f29438e, this.f29435b, this.currentPage, this.f29436c, new C5311j());
    }
}
