package com.niming.weipa.ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.lxj.xpopup.b;
import com.lxj.xpopup.core.BasePopupView;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.TypePopupModel;
import com.niming.weipa.model.WordManagerModel;
import com.niming.weipa.ui.profile.activity.UploadListActivity;
import com.niming.weipa.ui.profile.adapter.q;
import com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.ui.search.view.TypePopupView;
import com.scwang.smartrefresh.layout.b.j;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\u0012\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010#\u001a\u00020\u001aH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/niming/weipa/ui/profile/activity/WorkManagerActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/WorkManagerAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/WorkManagerAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/WorkManagerAdapter;)V", "check", "", "getCheck", "()Ljava/lang/String;", "setCheck", "(Ljava/lang/String;)V", "is_long", "set_long", "tvVideoType", "Landroid/widget/TextView;", "getTvVideoType", "()Landroid/widget/TextView;", "setTvVideoType", "(Landroid/widget/TextView;)V", "getViewRes", "", "initMean", "", "initRecyclerView", "initRefresh", "initView", "savedInstanceState", "Landroid/os/Bundle;", "showPopWindow", "view", "Landroid/view/View;", "videoUserVideo", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class WorkManagerActivity extends BaseActivity {
    public static final a t0 = new a(null);
    @NotNull
    private String o0 = "";
    @NotNull
    private String p0 = "";
    @Nullable
    private TextView q0;
    @NotNull
    public q r0;
    private HashMap s0;

    /* compiled from: WorkManagerActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, WorkManagerActivity.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerActivity.kt */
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
            ((BaseActivity) WorkManagerActivity.this).currentPage = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                WorkManagerActivity.this.c("");
                WorkManagerActivity.this.l();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                WorkManagerActivity.this.c("1");
                WorkManagerActivity.this.l();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                WorkManagerActivity.this.c("0");
                WorkManagerActivity.this.l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<View, Unit> {
        c() {
            super(1);
        }

        public final void a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            WorkManagerActivity.this.a(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) WorkManagerActivity.this).currentPage = 1;
            WorkManagerActivity.this.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.b {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) WorkManagerActivity.this).currentPage++;
            WorkManagerActivity.this.l();
        }
    }

    /* compiled from: WorkManagerActivity.kt */
    /* loaded from: classes2.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UploadListActivity.a aVar = UploadListActivity.r0;
            Activity activity = ((com.niming.framework.base.BaseActivity) WorkManagerActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }
    }

    /* compiled from: WorkManagerActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g implements TypePopupView.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8966b;

        g(Ref.ObjectRef objectRef) {
            this.f8966b = objectRef;
        }

        @Override // com.niming.weipa.ui.search.view.TypePopupView.a
        public void a(int i) {
            WorkManagerActivity workManagerActivity = WorkManagerActivity.this;
            Object obj = ((ArrayList) this.f8966b.element).get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "menuDatas[position]");
            String order_key = ((TypePopupModel) obj).getOrder_key();
            Intrinsics.checkExpressionValueIsNotNull(order_key, "menuDatas[position].order_key");
            workManagerActivity.b(order_key);
            ((BaseActivity) WorkManagerActivity.this).currentPage = 1;
            TextView g = WorkManagerActivity.this.g();
            if (g != null) {
                Object obj2 = ((ArrayList) this.f8966b.element).get(i);
                Intrinsics.checkExpressionValueIsNotNull(obj2, "menuDatas[position]");
                g.setText(((TypePopupModel) obj2).getContent());
            }
            WorkManagerActivity.this.l();
        }
    }

    /* compiled from: WorkManagerActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends com.niming.weipa.e.a {
        h() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            WorkManagerActivity.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) WorkManagerActivity.this.a(R.id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.b();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) WorkManagerActivity.this.a(R.id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.g();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), WordManagerModel.class);
                if (((BaseActivity) WorkManagerActivity.this).currentPage == 1) {
                    if (a2.size() > 0) {
                        WorkManagerActivity.this.c().replaceAll(a2);
                    } else {
                        WorkManagerActivity.this.c().clear();
                    }
                } else if (a2.size() > 0) {
                    WorkManagerActivity.this.c().addAll(a2);
                } else {
                    WorkManagerActivity workManagerActivity = WorkManagerActivity.this;
                    ((BaseActivity) workManagerActivity).currentPage--;
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        t0.a(context);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.util.ArrayList] */
    private final void i() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).a("全部", (ArrayList) objectRef.element, new b(objectRef));
        View defaultView = ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).getDefaultView();
        if (defaultView != null) {
            this.q0 = (TextView) defaultView;
            ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).setOnDefaultViewClick(new c());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
    }

    private final void j() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.r0 = new q(activity);
        RecyclerView recycler_view = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        q qVar = this.r0;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recycler_view.setAdapter(qVar);
        RecyclerView recycler_view2 = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(this.activity));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(15.0f));
        fVar.d(true);
        fVar.b(true);
        ((RecyclerView) a(R.id.recycler_view)).addItemDecoration(fVar);
    }

    private final void k() {
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.d) new d());
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.b) new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        com.niming.weipa.e.c.b().a(((BaseActivity) this).currentPage, this.p0, this.o0, new h());
    }

    public View a(int i) {
        if (this.s0 == null) {
            this.s0 = new HashMap();
        }
        View view = (View) this.s0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.s0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.s0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final String d() {
        return this.p0;
    }

    @Nullable
    public final TextView g() {
        return this.q0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_work_mananger;
    }

    @NotNull
    public final String h() {
        return this.o0;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) a(R.id.titleView), "作品管理");
        TitleView titleView = (TitleView) a(R.id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getRightText().setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_text_white));
        ((TitleView) a(R.id.titleView)).b("上传列表", new f());
        k();
        j();
        i();
        setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
        l();
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.p0 = str;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.o0 = str;
    }

    @NotNull
    public final q c() {
        q qVar = this.r0;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return qVar;
    }

    public final void a(@Nullable TextView textView) {
        this.q0 = textView;
    }

    public final void a(@NotNull q qVar) {
        Intrinsics.checkParameterIsNotNull(qVar, "<set-?>");
        this.r0 = qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    public final void a(View view) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a(new TypePopupModel("全部", true, ""), new TypePopupModel("已发布", "1"), new TypePopupModel("审核中", "0"), new TypePopupModel("未通过", "2"));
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
            typePopupView.setOnItemClickListener1(new g(objectRef));
            typePopupView.r();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.search.view.TypePopupView");
    }
}
