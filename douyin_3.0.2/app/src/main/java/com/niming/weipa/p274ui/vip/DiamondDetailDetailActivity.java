package com.niming.weipa.p274ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.widget.C1509d;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C4800R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.DiamondDetailDetailModel;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.vip.p285a.DiamondDetailDetailAdapter;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondDetailDetailActivity.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m3936d2 = {"Lcom/niming/weipa/ui/vip/DiamondDetailDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/vip/adapter/DiamondDetailDetailAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/vip/adapter/DiamondDetailDetailAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/vip/adapter/DiamondDetailDetailAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initRefesh", "initView", "savedInstanceState", "Landroid/os/Bundle;", "logCoins", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.DiamondDetailDetailActivity */
/* loaded from: classes2.dex */
public final class DiamondDetailDetailActivity extends BaseActivity {

    /* renamed from: b */
    public static final C5411a f28788b = new C5411a(null);
    @NotNull

    /* renamed from: a */
    public DiamondDetailDetailAdapter f28789a;

    /* renamed from: c */
    private HashMap f28790c;

    /* renamed from: a */
    public View m6753a(int i) {
        if (this.f28790c == null) {
            this.f28790c = new HashMap();
        }
        View view = (View) this.f28790c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f28790c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m6749b() {
        HashMap hashMap = this.f28790c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_diamond_detail_detail;
    }

    @NotNull
    /* renamed from: a */
    public final DiamondDetailDetailAdapter m6754a() {
        DiamondDetailDetailAdapter cVar = this.f28789a;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return cVar;
    }

    /* renamed from: a */
    public final void m6750a(@NotNull DiamondDetailDetailAdapter cVar) {
        Intrinsics.checkParameterIsNotNull(cVar, "<set-?>");
        this.f28789a = cVar;
    }

    /* compiled from: DiamondDetailDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/ui/vip/DiamondDetailDetailActivity$Companion;", "", "()V", "newInstance", "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailDetailActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5411a {
        private C5411a() {
        }

        public /* synthetic */ C5411a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m6744a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, DiamondDetailDetailActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m6753a(C4800R.C4802id.titleView), "鉆石明細");
        m6747c();
        m6746d();
        m6745e();
    }

    /* renamed from: c */
    private final void m6747c() {
        setStatusLoading((XRefreshLayout) m6753a(C4800R.C4802id.refresh_layout));
        ((XRefreshLayout) m6753a(C4800R.C4802id.refresh_layout)).mo5928b(new C5412b());
        ((XRefreshLayout) m6753a(C4800R.C4802id.refresh_layout)).mo5930b(new C5413c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1509d.f10053g}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailDetailActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5412b implements OnRefreshListener {
        C5412b() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5888a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiamondDetailDetailActivity.this.currentPage = 1;
            DiamondDetailDetailActivity.this.m6745e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailDetailActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5413c implements OnLoadMoreListener {
        C5413c() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
        /* renamed from: a */
        public final void mo5889a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiamondDetailDetailActivity.this.currentPage++;
            DiamondDetailDetailActivity.this.m6745e();
        }
    }

    /* renamed from: d */
    private final void m6746d() {
        DiamondDetailDetailActivity diamondDetailDetailActivity = this;
        this.f28789a = new DiamondDetailDetailAdapter(diamondDetailDetailActivity);
        RecyclerView recycler_view = (RecyclerView) m6753a(C4800R.C4802id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        DiamondDetailDetailAdapter cVar = this.f28789a;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recycler_view.setAdapter(cVar);
        RecyclerView recycler_view2 = (RecyclerView) m6753a(C4800R.C4802id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(diamondDetailDetailActivity));
    }

    /* compiled from: DiamondDetailDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/vip/DiamondDetailDetailActivity$logCoins$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailDetailActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5414d extends AbsHttpCallback {
        C5414d() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getDataStr("data"), DiamondDetailDetailModel.class);
                if (DiamondDetailDetailActivity.this.currentPage == 1) {
                    DiamondDetailDetailActivity.this.m6754a().replaceAll(b);
                } else if (b.size() == 0) {
                    DiamondDetailDetailActivity diamondDetailDetailActivity = DiamondDetailDetailActivity.this;
                    diamondDetailDetailActivity.currentPage--;
                } else {
                    DiamondDetailDetailActivity.this.m6754a().addAll(b);
                }
            } else {
                ToastUtils.m26594a(result.getMessage(), new Object[0]);
            }
            DiamondDetailDetailActivity.this.setStatusComplete();
            ((XRefreshLayout) DiamondDetailDetailActivity.this.m6753a(C4800R.C4802id.refresh_layout)).mo5905q();
            ((XRefreshLayout) DiamondDetailDetailActivity.this.m6753a(C4800R.C4802id.refresh_layout)).mo5907p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m6745e() {
        HttpHelper2.m8877a().m8814l(this.currentPage, new C5414d());
    }
}
