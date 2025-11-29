package com.niming.weipa.ui.publish;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.DateCenterModel;
import com.niming.weipa.model.LoufenModel2;
import com.niming.weipa.ui.focus_on.activity.ChooseLouFenAddressActivity;
import com.niming.weipa.ui.focus_on.activity.MMShowDetailsActivity;
import com.niming.weipa.ui.publish.AddLadyActivity;
import com.niming.weipa.ui.publish.ChangeIntroActivity;
import com.niming.weipa.widget.TipView;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DateCenterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 -2\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\u0012\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\"\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0002J \u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH\u0002J\u0012\u0010+\u001a\u00020\u001b2\b\b\u0002\u0010,\u001a\u00020(H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006."}, d2 = {"Lcom/niming/weipa/ui/publish/DateCenterActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;)V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "dateCenterModel", "Lcom/niming/weipa/model/DateCenterModel;", "getDateCenterModel", "()Lcom/niming/weipa/model/DateCenterModel;", "setDateCenterModel", "(Lcom/niming/weipa/model/DateCenterModel;)V", "province", "getProvince", "setProvince", "getViewRes", "", "initListener", "", "initRecyclerView", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "showHaveData", "isHaveData", "", "yuepaShopMMList", "shop_code", "yuepaShopMyInfo", "isLoadMMList", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class DateCenterActivity extends BaseActivity {
    @NotNull
    public com.niming.weipa.ui.publish.c.a o0;
    @NotNull
    private String p0 = "";
    @NotNull
    private String q0 = "";
    @Nullable
    private DateCenterModel r0;
    private HashMap s0;
    public static final a v0 = new a(null);
    private static int t0 = 11;
    private static int u0 = 12;

    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final int a() {
            return DateCenterActivity.t0;
        }

        public final int b() {
            return DateCenterActivity.u0;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i) {
            DateCenterActivity.t0 = i;
        }

        public final void b(int i) {
            DateCenterActivity.u0 = i;
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, DateCenterActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<TextView, Unit> {
        b() {
            super(1);
        }

        public final void a(TextView textView) {
            DateCenterModel g = DateCenterActivity.this.g();
            if (g != null) {
                ChangeIntroActivity.a aVar = ChangeIntroActivity.t0;
                Activity activity = ((com.niming.framework.base.BaseActivity) DateCenterActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity, true, g);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            DateCenterModel g = DateCenterActivity.this.g();
            if (g != null) {
                ChangeIntroActivity.a aVar = ChangeIntroActivity.t0;
                Activity activity = ((com.niming.framework.base.BaseActivity) DateCenterActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity, false, g);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d extends Lambda implements Function1<TextView, Unit> {
        d() {
            super(1);
        }

        public final void a(TextView textView) {
            AddLadyActivity.a aVar = AddLadyActivity.J0;
            Activity activity = ((com.niming.framework.base.BaseActivity) DateCenterActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            AddLadyActivity.a.a(aVar, activity, null, false, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e extends Lambda implements Function1<TipView, Unit> {
        e() {
            super(1);
        }

        public final void a(TipView tipView) {
            ChooseLouFenAddressActivity.a aVar = ChooseLouFenAddressActivity.x0;
            Activity activity = ((com.niming.framework.base.BaseActivity) DateCenterActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            DateCenterModel g = DateCenterActivity.this.g();
            String a2 = com.niming.framework.b.g.a(g != null ? g.getMm_citydata() : null);
            Intrinsics.checkExpressionValueIsNotNull(a2, "JSONUtil.toJSONString(da…CenterModel?.mm_citydata)");
            ChooseLouFenAddressActivity.a.a(aVar, activity, a2, false, true, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TipView tipView) {
            a(tipView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f implements a.b {
        f() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                MMShowDetailsActivity.a aVar = MMShowDetailsActivity.r0;
                Activity activity = ((com.niming.framework.base.BaseActivity) DateCenterActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                LoufenModel2 loufenModel2 = DateCenterActivity.this.c().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(loufenModel2, "adapter.data[position]");
                aVar.a(activity, loufenModel2);
            }
        }
    }

    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g extends GridLayoutManager.b {
        g() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int a(int i) {
            return DateCenterActivity.this.c().getData().size() == 0 ? 2 : 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h implements com.scwang.smartrefresh.layout.c.b {
        h() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            String code;
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) DateCenterActivity.this).currentPage++;
            DateCenterModel g = DateCenterActivity.this.g();
            if (g != null && (code = g.getCode()) != null) {
                DateCenterActivity dateCenterActivity = DateCenterActivity.this;
                dateCenterActivity.a(code, dateCenterActivity.d(), DateCenterActivity.this.h());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i implements com.scwang.smartrefresh.layout.c.d {
        i() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            String code;
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) DateCenterActivity.this).currentPage = 1;
            DateCenterModel g = DateCenterActivity.this.g();
            if (g != null && (code = g.getCode()) != null) {
                DateCenterActivity dateCenterActivity = DateCenterActivity.this;
                dateCenterActivity.a(code, dateCenterActivity.d(), DateCenterActivity.this.h());
            }
        }
    }

    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j extends com.niming.weipa.e.a {
        j() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            ((XRefreshLayout) DateCenterActivity.this.a(R.id.refreshLayout)).b();
            ((XRefreshLayout) DateCenterActivity.this.a(R.id.refreshLayout)).g();
            DateCenterActivity.this.hideLoading();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), LoufenModel2.class);
                if (((BaseActivity) DateCenterActivity.this).currentPage == 1) {
                    if (a2.size() > 0) {
                        DateCenterActivity.this.c().replaceAll(a2);
                    } else {
                        DateCenterActivity.this.b(false);
                    }
                } else if (a2.size() > 0) {
                    DateCenterActivity.this.c().addAll(a2);
                } else {
                    DateCenterActivity dateCenterActivity = DateCenterActivity.this;
                    ((BaseActivity) dateCenterActivity).currentPage--;
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* compiled from: DateCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class k extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f9072b;

        k(boolean z) {
            this.f9072b = z;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            DateCenterActivity.this.hideLoading();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            DateCenterModel parseObject = (DateCenterModel) com.niming.framework.b.g.b(result.getData(), DateCenterModel.class);
            DateCenterActivity.this.a(parseObject);
            DateCenterActivity dateCenterActivity = DateCenterActivity.this;
            Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
            dateCenterActivity.b(parseObject.getMm_citydata().size() > 0);
            if (parseObject.getMm_citydata().size() > 0) {
                ((TipView) DateCenterActivity.this.a(R.id.tvAddress)).setTip("全部");
                if (this.f9072b) {
                    DateCenterActivity dateCenterActivity2 = DateCenterActivity.this;
                    String code = parseObject.getCode();
                    Intrinsics.checkExpressionValueIsNotNull(code, "parseObject.code");
                    dateCenterActivity2.a(code, DateCenterActivity.this.d(), DateCenterActivity.this.h());
                }
            }
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        v0.a(context);
    }

    private final void k() {
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvContact), 0L, new b(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvServiceIntro), 0L, new c(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvAddLadyData), 0L, new d(), 1, null);
        com.niming.weipa.utils.i.a((TipView) a(R.id.tvAddress), 0L, new e(), 1, null);
    }

    private final void l() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.o0 = new com.niming.weipa.ui.publish.c.a(activity, true);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        com.niming.weipa.ui.publish.c.a aVar = this.o0;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(aVar);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.activity, 2);
        gridLayoutManager.a(new g());
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(10.0f));
        fVar.d(false);
        fVar.b(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        com.niming.weipa.ui.publish.c.a aVar2 = this.o0;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        aVar2.setOnItemClickListener(new f());
    }

    private final void m() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new h());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new i());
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

    @NotNull
    public final String d() {
        return this.p0;
    }

    @Nullable
    public final DateCenterModel g() {
        return this.r0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_date_center;
    }

    @NotNull
    public final String h() {
        return this.q0;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) a(R.id.titleView), "约啪中心");
        l();
        m();
        showLoading();
        a(this, false, 1, (Object) null);
        k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        String str;
        String str2;
        String str3;
        String code;
        String joinToString$default;
        super.onActivityResult(i2, i3, intent);
        boolean z = true;
        if (i2 == t0 && i3 == u0) {
            if (intent == null || (str2 = intent.getStringExtra("province")) == null) {
                str2 = "";
            }
            if (intent == null || (str3 = intent.getStringExtra("city")) == null) {
                str3 = "";
            }
            this.p0 = str3;
            this.q0 = str2;
            if (Intrinsics.areEqual(str2, "全部")) {
                this.q0 = "";
                this.p0 = "";
                ((TipView) a(R.id.tvAddress)).setTip("全部");
            } else {
                joinToString$default = CollectionsKt___CollectionsKt.joinToString$default(com.niming.weipa.utils.j.a(str2, str3), "·", null, null, 0, null, null, 62, null);
                ((TipView) a(R.id.tvAddress)).setTip(joinToString$default);
            }
            LogUtils.b("province = " + str2 + "  city = " + str3);
            ((BaseActivity) this).currentPage = 1;
            DateCenterModel dateCenterModel = this.r0;
            if (!(dateCenterModel == null || (code = dateCenterModel.getCode()) == null)) {
                a(code, this.p0, this.q0);
            }
        } else if (i2 == 11 && i3 == 333) {
            Serializable serializableExtra = intent != null ? intent.getSerializableExtra("LoufenModel2") : null;
            boolean booleanExtra = intent != null ? intent.getBooleanExtra("isUpdateFloor", false) : false;
            if (serializableExtra == null) {
                return;
            }
            if (serializableExtra != null) {
                LoufenModel2 loufenModel2 = (LoufenModel2) serializableExtra;
                if (booleanExtra) {
                    com.niming.weipa.ui.publish.c.a aVar = this.o0;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    }
                    List<LoufenModel2> data = aVar.getData();
                    Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
                    int i4 = -1;
                    for (LoufenModel2 loufenModel22 : data) {
                        if (loufenModel22 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LoufenModel2");
                        } else if (loufenModel22.getId() == loufenModel2.getId()) {
                            com.niming.weipa.ui.publish.c.a aVar2 = this.o0;
                            if (aVar2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            }
                            i4 = aVar2.getData().indexOf(loufenModel22);
                        }
                    }
                    if (i4 != -1) {
                        com.niming.weipa.ui.publish.c.a aVar3 = this.o0;
                        if (aVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        }
                        aVar3.remove(i4);
                        com.niming.weipa.ui.publish.c.a aVar4 = this.o0;
                        if (aVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        }
                        aVar4.add(i4, loufenModel2);
                        return;
                    }
                    return;
                }
                com.niming.weipa.ui.publish.c.a aVar5 = this.o0;
                if (aVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                if (aVar5.getData().size() == 0) {
                    com.niming.weipa.ui.publish.c.a aVar6 = this.o0;
                    if (aVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    }
                    aVar6.add(loufenModel2);
                } else {
                    com.niming.weipa.ui.publish.c.a aVar7 = this.o0;
                    if (aVar7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    }
                    aVar7.add(0, loufenModel2);
                }
                c(false);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LoufenModel2");
        } else if (i2 == ChangeIntroActivity.t0.a() && i3 == ChangeIntroActivity.t0.b()) {
            if (intent != null) {
                z = intent.getBooleanExtra("isChangeContact", true);
            }
            if (intent == null || (str = intent.getStringExtra(FirebaseAnalytics.b.N)) == null) {
                str = "";
            }
            if (z) {
                DateCenterModel dateCenterModel2 = this.r0;
                if (dateCenterModel2 != null) {
                    dateCenterModel2.setContact(str);
                    return;
                }
                return;
            }
            DateCenterModel dateCenterModel3 = this.r0;
            if (dateCenterModel3 != null) {
                dateCenterModel3.setServing_intro(str);
            }
        }
    }

    @NotNull
    public final com.niming.weipa.ui.publish.c.a c() {
        com.niming.weipa.ui.publish.c.a aVar = this.o0;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return aVar;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.p0 = str;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.q0 = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        ((XRefreshLayout) a(R.id.refreshLayout)).s(z);
        ((XRefreshLayout) a(R.id.refreshLayout)).h(z);
        if (z) {
            TextView tvNoDodyTips = (TextView) a(R.id.tvNoDodyTips);
            Intrinsics.checkExpressionValueIsNotNull(tvNoDodyTips, "tvNoDodyTips");
            tvNoDodyTips.setVisibility(8);
            TipView tvAddress = (TipView) a(R.id.tvAddress);
            Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
            tvAddress.setVisibility(0);
            XRefreshLayout refreshLayout = (XRefreshLayout) a(R.id.refreshLayout);
            Intrinsics.checkExpressionValueIsNotNull(refreshLayout, "refreshLayout");
            refreshLayout.setVisibility(0);
            return;
        }
        TextView tvNoDodyTips2 = (TextView) a(R.id.tvNoDodyTips);
        Intrinsics.checkExpressionValueIsNotNull(tvNoDodyTips2, "tvNoDodyTips");
        tvNoDodyTips2.setVisibility(0);
        TipView tvAddress2 = (TipView) a(R.id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress2, "tvAddress");
        tvAddress2.setVisibility(4);
        XRefreshLayout refreshLayout2 = (XRefreshLayout) a(R.id.refreshLayout);
        Intrinsics.checkExpressionValueIsNotNull(refreshLayout2, "refreshLayout");
        refreshLayout2.setVisibility(8);
    }

    private final void c(boolean z) {
        com.niming.weipa.e.c.b().F(new k(z));
    }

    public final void a(@NotNull com.niming.weipa.ui.publish.c.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.o0 = aVar;
    }

    public final void a(@Nullable DateCenterModel dateCenterModel) {
        this.r0 = dateCenterModel;
    }

    static /* synthetic */ void a(DateCenterActivity dateCenterActivity, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        dateCenterActivity.c(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, String str3) {
        com.niming.weipa.e.c.b().a(str, str3, str2, ((BaseActivity) this).currentPage, new j());
    }
}
