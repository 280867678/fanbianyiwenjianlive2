package com.niming.weipa.ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.DiamondDetailDetailModel;
import com.niming.weipa.widget.f;
import com.scwang.smartrefresh.layout.b.j;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondDetailDetailActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0012\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0002J\b\u0010\u001d\u001a\u00020\u0014H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/niming/weipa/ui/vip/DiamondDetailDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/vip/adapter/DiamondDetailDetailAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/vip/adapter/DiamondDetailDetailAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/vip/adapter/DiamondDetailDetailAdapter;)V", "moneyDetailType", "", "getMoneyDetailType", "()I", "setMoneyDetailType", "(I)V", "gameOrder", "", "getViewRes", "initRecyclerView", "initRefesh", "initView", "savedInstanceState", "Landroid/os/Bundle;", "loadData", "logCoins", "userUploadDetail", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class DiamondDetailDetailActivity extends BaseActivity {
    private static int s0;
    @NotNull
    public com.niming.weipa.ui.vip.b.c o0;
    private int p0 = u0;
    @NotNull
    private final com.niming.weipa.e.a q0 = new b();
    private HashMap r0;
    public static final a v0 = new a(null);
    private static int t0 = 1;
    private static int u0 = 2;

    /* compiled from: DiamondDetailDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final int a() {
            return DiamondDetailDetailActivity.s0;
        }

        public final int b() {
            return DiamondDetailDetailActivity.t0;
        }

        public final int c() {
            return DiamondDetailDetailActivity.u0;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int i) {
            DiamondDetailDetailActivity.s0 = i;
        }

        public final void b(int i) {
            DiamondDetailDetailActivity.t0 = i;
        }

        public final void c(int i) {
            DiamondDetailDetailActivity.u0 = i;
        }

        public final void a(@NotNull Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, DiamondDetailDetailActivity.class);
            intent.putExtra("moneyDetailType", i);
            context.startActivity(intent);
        }
    }

    /* compiled from: DiamondDetailDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getDataStr("data"), DiamondDetailDetailModel.class);
                if (((BaseActivity) DiamondDetailDetailActivity.this).currentPage == 1) {
                    DiamondDetailDetailActivity.this.d().replaceAll(a2);
                } else if (a2.size() == 0) {
                    DiamondDetailDetailActivity diamondDetailDetailActivity = DiamondDetailDetailActivity.this;
                    ((BaseActivity) diamondDetailDetailActivity).currentPage--;
                } else {
                    DiamondDetailDetailActivity.this.d().addAll(a2);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            DiamondDetailDetailActivity.this.setStatusComplete();
            ((XRefreshLayout) DiamondDetailDetailActivity.this.a(R.id.refresh_layout)).g();
            ((XRefreshLayout) DiamondDetailDetailActivity.this.a(R.id.refresh_layout)).b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.d {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) DiamondDetailDetailActivity.this).currentPage = 1;
            DiamondDetailDetailActivity.this.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.b {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) DiamondDetailDetailActivity.this).currentPage++;
            DiamondDetailDetailActivity.this.n();
        }
    }

    private final void k() {
        com.niming.weipa.e.c.b().i(((BaseActivity) this).currentPage, this.q0);
    }

    private final void l() {
        this.o0 = new com.niming.weipa.ui.vip.b.c(this, this.p0);
        RecyclerView recycler_view = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        com.niming.weipa.ui.vip.b.c cVar = this.o0;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recycler_view.setAdapter(cVar);
        RecyclerView recycler_view2 = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(this));
        f fVar = new f(z0.a(15.0f));
        fVar.d(false);
        fVar.b(false);
        ((RecyclerView) a(R.id.recycler_view)).addItemDecoration(fVar);
    }

    private final void m() {
        setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.d) new c());
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.b) new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        int i = this.p0;
        if (i == s0) {
            o();
        } else if (i == t0) {
            k();
        } else if (i == u0) {
            p();
        }
    }

    private final void o() {
        com.niming.weipa.e.c.b().k(((BaseActivity) this).currentPage, this.q0);
    }

    private final void p() {
        com.niming.weipa.e.c.b().A(((BaseActivity) this).currentPage, this.q0);
    }

    public View a(int i) {
        if (this.r0 == null) {
            this.r0 = new HashMap();
        }
        View view = (View) this.r0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.r0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.r0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final int g() {
        return this.p0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_diamond_detail_detail;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        String str;
        super.initView(bundle);
        this.p0 = getIntent().getIntExtra("moneyDetailType", u0);
        int i = this.p0;
        if (i == s0) {
            str = "消费明细";
        } else if (i == t0) {
            str = "资金明细";
        } else {
            str = i == u0 ? "收益明细" : "";
        }
        initTitle((TitleView) a(R.id.titleView), str);
        m();
        l();
        n();
    }

    public final void b(int i) {
        this.p0 = i;
    }

    @NotNull
    public final com.niming.weipa.e.a c() {
        return this.q0;
    }

    @NotNull
    public final com.niming.weipa.ui.vip.b.c d() {
        com.niming.weipa.ui.vip.b.c cVar = this.o0;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return cVar;
    }

    public final void a(@NotNull com.niming.weipa.ui.vip.b.c cVar) {
        Intrinsics.checkParameterIsNotNull(cVar, "<set-?>");
        this.o0 = cVar;
    }
}
