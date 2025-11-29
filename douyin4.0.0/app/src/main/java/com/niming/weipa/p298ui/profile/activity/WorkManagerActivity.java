package com.niming.weipa.p298ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.SizeUtils;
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
import com.niming.weipa.model.TypePopupModel;
import com.niming.weipa.model.WordManagerModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.profile.activity.UploadListActivity;
import com.niming.weipa.p298ui.profile.adapter.WorkManagerAdapter;
import com.niming.weipa.p298ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.p298ui.search.view.TypePopupView;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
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

/* compiled from: WorkManagerActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\u0012\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010#\u001a\u00020\u001aH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006%"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/WorkManagerActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/WorkManagerAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/WorkManagerAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/WorkManagerAdapter;)V", "check", "", "getCheck", "()Ljava/lang/String;", "setCheck", "(Ljava/lang/String;)V", "is_long", "set_long", "tvVideoType", "Landroid/widget/TextView;", "getTvVideoType", "()Landroid/widget/TextView;", "setTvVideoType", "(Landroid/widget/TextView;)V", "getViewRes", "", "initMean", "", "initRecyclerView", "initRefresh", "initView", "savedInstanceState", "Landroid/os/Bundle;", "showPopWindow", "view", "Landroid/view/View;", "videoUserVideo", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.activity.WorkManagerActivity */
/* loaded from: classes2.dex */
public final class WorkManagerActivity extends BaseActivity {

    /* renamed from: b */
    public static final C6031a f31307b = new C6031a(null);
    @NotNull

    /* renamed from: a */
    public WorkManagerAdapter f31308a;
    @NotNull

    /* renamed from: c */
    private String f31309c = "";
    @NotNull

    /* renamed from: d */
    private String f31310d = "";
    @Nullable

    /* renamed from: e */
    private TextView f31311e;

    /* renamed from: f */
    private HashMap f31312f;

    @JvmStatic
    /* renamed from: a */
    public static final void m8373a(@NotNull Context context) {
        f31307b.m8353a(context);
    }

    /* renamed from: a */
    public View m8374a(int i) {
        if (this.f31312f == null) {
            this.f31312f = new HashMap();
        }
        View view = (View) this.f31312f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31312f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: e */
    public void m8358e() {
        HashMap hashMap = this.f31312f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_work_mananger;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.WorkManagerActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6032b extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6032b(Ref.ObjectRef objectRef) {
            super(1);
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m8352a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8352a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            WorkManagerActivity.this.currentPage = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                WorkManagerActivity.this.m8365a("");
                WorkManagerActivity.this.m8354i();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                WorkManagerActivity.this.m8365a("1");
                WorkManagerActivity.this.m8354i();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                WorkManagerActivity.this.m8365a("0");
                WorkManagerActivity.this.m8354i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.WorkManagerActivity$c */
    /* loaded from: classes2.dex */
    public static final class C6033c extends Lambda implements Function1<View, Unit> {
        C6033c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m8351a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8351a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            WorkManagerActivity.this.m8372a(it);
        }
    }

    @NotNull
    /* renamed from: a */
    public final String m8375a() {
        return this.f31309c;
    }

    /* renamed from: a */
    public final void m8365a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31309c = str;
    }

    @NotNull
    /* renamed from: b */
    public final String m8364b() {
        return this.f31310d;
    }

    /* renamed from: b */
    public final void m8362b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31310d = str;
    }

    /* renamed from: a */
    public final void m8371a(@Nullable TextView textView) {
        this.f31311e = textView;
    }

    @Nullable
    /* renamed from: c */
    public final TextView m8361c() {
        return this.f31311e;
    }

    /* renamed from: a */
    public final void m8366a(@NotNull WorkManagerAdapter qVar) {
        Intrinsics.checkParameterIsNotNull(qVar, "<set-?>");
        this.f31308a = qVar;
    }

    @NotNull
    /* renamed from: d */
    public final WorkManagerAdapter m8359d() {
        WorkManagerAdapter qVar = this.f31308a;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return qVar;
    }

    /* compiled from: WorkManagerActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/WorkManagerActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.WorkManagerActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6031a {
        private C6031a() {
        }

        public /* synthetic */ C6031a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8353a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, WorkManagerActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m8374a(C5205R.C5207id.titleView), "作品管理");
        TitleView titleView = (TitleView) m8374a(C5205R.C5207id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getRightText().setTextColor(getResources().getColor(R.color.color_text_white));
        ((TitleView) m8374a(C5205R.C5207id.titleView)).m11733a("上传列表", new View$OnClickListenerC6036f());
        m8356g();
        m8355h();
        m8357f();
        setStatusLoading((XRefreshLayout) m8374a(C5205R.C5207id.refresh_layout));
        m8354i();
    }

    /* compiled from: WorkManagerActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.WorkManagerActivity$f */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6036f implements View.OnClickListener {
        View$OnClickListenerC6036f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UploadListActivity.C6029a aVar = UploadListActivity.f31302a;
            Activity activity = WorkManagerActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m8378a(activity);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: f */
    private final void m8357f() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) m8374a(C5205R.C5207id.checkVideoTypeMenu)).m8008a("全部", (ArrayList) objectRef.element, new C6032b(objectRef));
        View defaultView = ((CheckVideoTypeMenu) m8374a(C5205R.C5207id.checkVideoTypeMenu)).getDefaultView();
        if (defaultView != null) {
            this.f31311e = (TextView) defaultView;
            ((CheckVideoTypeMenu) m8374a(C5205R.C5207id.checkVideoTypeMenu)).setOnDefaultViewClick(new C6033c());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.WorkManagerActivity$d */
    /* loaded from: classes2.dex */
    public static final class C6034d implements OnRefreshListener {
        C6034d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            WorkManagerActivity.this.currentPage = 1;
            WorkManagerActivity.this.m8354i();
        }
    }

    /* renamed from: g */
    private final void m8356g() {
        ((XRefreshLayout) m8374a(C5205R.C5207id.refresh_layout)).mo5849b(new C6034d());
        ((XRefreshLayout) m8374a(C5205R.C5207id.refresh_layout)).mo5851b(new C6035e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.WorkManagerActivity$e */
    /* loaded from: classes2.dex */
    public static final class C6035e implements AbstractC6691b {
        C6035e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            WorkManagerActivity.this.currentPage++;
            WorkManagerActivity.this.m8354i();
        }
    }

    /* renamed from: h */
    private final void m8355h() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f31308a = new WorkManagerAdapter(activity);
        RecyclerView recycler_view = (RecyclerView) m8374a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        WorkManagerAdapter qVar = this.f31308a;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recycler_view.setAdapter(qVar);
        RecyclerView recycler_view2 = (RecyclerView) m8374a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(this.activity));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(15.0f));
        fVar.m6065b(true);
        fVar.m6066a(true);
        ((RecyclerView) m8374a(C5205R.C5207id.recycler_view)).addItemDecoration(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: a */
    public final void m8372a(View view) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a(new TypePopupModel("全部", true, ""), new TypePopupModel("已发布", "1"), new TypePopupModel("审核中", "0"), new TypePopupModel("未通过", "2"));
        for (TypePopupModel typePopupModel : (ArrayList) objectRef.element) {
            TextView textView = this.f31311e;
            typePopupModel.setSelected(Intrinsics.areEqual(String.valueOf(textView != null ? textView.getText() : null), typePopupModel.getContent()));
        }
        XPopup.C4900a d = new XPopup.C4900a(this.activity).m13179a(view).m13135e((Boolean) true).m13137d((Boolean) false);
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        BasePopupView a = d.m13169a((BasePopupView) new TypePopupView(activity, (ArrayList) objectRef.element));
        if (a != null) {
            TypePopupView typePopupView = (TypePopupView) a;
            typePopupView.setOnItemClickListener1(new C6037g(objectRef));
            typePopupView.m13063f();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.view.TypePopupView");
    }

    /* compiled from: WorkManagerActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/WorkManagerActivity$showPopWindow$2", "Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;", "onClickListener", "", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.WorkManagerActivity$g */
    /* loaded from: classes2.dex */
    public static final class C6037g implements TypePopupView.AbstractC6364a {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f31317b;

        C6037g(Ref.ObjectRef objectRef) {
            this.f31317b = objectRef;
        }

        @Override // com.niming.weipa.p298ui.search.view.TypePopupView.AbstractC6364a
        /* renamed from: a */
        public void mo7157a(int i) {
            WorkManagerActivity workManagerActivity = WorkManagerActivity.this;
            Object obj = ((ArrayList) this.f31317b.element).get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "menuDatas[position]");
            String order_key = ((TypePopupModel) obj).getOrder_key();
            Intrinsics.checkExpressionValueIsNotNull(order_key, "menuDatas[position].order_key");
            workManagerActivity.m8362b(order_key);
            WorkManagerActivity.this.currentPage = 1;
            TextView c = WorkManagerActivity.this.m8361c();
            if (c != null) {
                Object obj2 = ((ArrayList) this.f31317b.element).get(i);
                Intrinsics.checkExpressionValueIsNotNull(obj2, "menuDatas[position]");
                c.setText(((TypePopupModel) obj2).getContent());
            }
            WorkManagerActivity.this.m8354i();
        }
    }

    /* compiled from: WorkManagerActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/WorkManagerActivity$videoUserVideo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.WorkManagerActivity$h */
    /* loaded from: classes2.dex */
    public static final class C6038h extends AbsHttpCallback {
        C6038h() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), WordManagerModel.class);
                if (WorkManagerActivity.this.currentPage == 1) {
                    if (b.size() > 0) {
                        WorkManagerActivity.this.m8359d().replaceAll(b);
                    } else {
                        WorkManagerActivity.this.m8359d().clear();
                    }
                } else if (b.size() > 0) {
                    WorkManagerActivity.this.m8359d().addAll(b);
                } else {
                    WorkManagerActivity workManagerActivity = WorkManagerActivity.this;
                    workManagerActivity.currentPage--;
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            WorkManagerActivity.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) WorkManagerActivity.this.m8374a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5828p();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) WorkManagerActivity.this.m8374a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5826q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final void m8354i() {
        HttpHelper2.m11293a().m11284a(this.currentPage, this.f31310d, this.f31309c, new C6038h());
    }
}
