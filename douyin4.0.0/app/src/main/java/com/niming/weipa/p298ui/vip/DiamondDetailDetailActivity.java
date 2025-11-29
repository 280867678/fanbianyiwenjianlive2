package com.niming.weipa.p298ui.vip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.DiamondDetailDetailModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.vip.p313a.DiamondDetailDetailAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondDetailDetailActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0012\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0002J\b\u0010\u001d\u001a\u00020\u0014H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/DiamondDetailDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/vip/adapter/DiamondDetailDetailAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/vip/adapter/DiamondDetailDetailAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/vip/adapter/DiamondDetailDetailAdapter;)V", "moneyDetailType", "", "getMoneyDetailType", "()I", "setMoneyDetailType", "(I)V", "gameOrder", "", "getViewRes", "initRecyclerView", "initRefesh", "initView", "savedInstanceState", "Landroid/os/Bundle;", "loadData", "logCoins", "userUploadDetail", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.DiamondDetailDetailActivity */
/* loaded from: classes2.dex */
public final class DiamondDetailDetailActivity extends BaseActivity {

    /* renamed from: e */
    private static int f32232e;
    @NotNull

    /* renamed from: a */
    public DiamondDetailDetailAdapter f32235a;

    /* renamed from: c */
    private int f32236c = f32234g;
    @NotNull

    /* renamed from: d */
    private final AbsHttpCallback f32237d = new C6432b();

    /* renamed from: h */
    private HashMap f32238h;

    /* renamed from: b */
    public static final C6431a f32231b = new C6431a(null);

    /* renamed from: f */
    private static int f32233f = 1;

    /* renamed from: g */
    private static int f32234g = 2;

    /* renamed from: e */
    public View m7002e(int i) {
        if (this.f32238h == null) {
            this.f32238h = new HashMap();
        }
        View view = (View) this.f32238h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32238h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: g */
    public void m7000g() {
        HashMap hashMap = this.f32238h;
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
    public final DiamondDetailDetailAdapter m7015a() {
        DiamondDetailDetailAdapter cVar = this.f32235a;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return cVar;
    }

    /* renamed from: a */
    public final void m7011a(@NotNull DiamondDetailDetailAdapter cVar) {
        Intrinsics.checkParameterIsNotNull(cVar, "<set-?>");
        this.f32235a = cVar;
    }

    /* renamed from: a */
    public final void m7014a(int i) {
        this.f32236c = i;
    }

    /* renamed from: b */
    public final int m7010b() {
        return this.f32236c;
    }

    /* compiled from: DiamondDetailDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u0014"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/DiamondDetailDetailActivity$Companion;", "", "()V", "TYPE_DIAMOND", "", "getTYPE_DIAMOND", "()I", "setTYPE_DIAMOND", "(I)V", "TYPE_GAME", "getTYPE_GAME", "setTYPE_GAME", "TYPE_OTHER", "getTYPE_OTHER", "setTYPE_OTHER", "newInstance", "", "context", "Landroid/content/Context;", "moneyDetailType", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailDetailActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6431a {
        private C6431a() {
        }

        public /* synthetic */ C6431a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m6993a() {
            return DiamondDetailDetailActivity.f32232e;
        }

        /* renamed from: a */
        public final void m6992a(int i) {
            DiamondDetailDetailActivity.f32232e = i;
        }

        /* renamed from: b */
        public final int m6990b() {
            return DiamondDetailDetailActivity.f32233f;
        }

        /* renamed from: b */
        public final void m6989b(int i) {
            DiamondDetailDetailActivity.f32233f = i;
        }

        /* renamed from: c */
        public final int m6988c() {
            return DiamondDetailDetailActivity.f32234g;
        }

        /* renamed from: c */
        public final void m6987c(int i) {
            DiamondDetailDetailActivity.f32234g = i;
        }

        /* renamed from: a */
        public final void m6991a(@NotNull Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, DiamondDetailDetailActivity.class);
            intent.putExtra("moneyDetailType", i);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.f32236c = getIntent().getIntExtra("moneyDetailType", f32234g);
        String str = "";
        int i = this.f32236c;
        if (i == f32232e) {
            str = "消费明细";
        } else if (i == f32233f) {
            str = "资金明细";
        } else if (i == f32234g) {
            str = "收益明细";
        }
        initTitle((TitleView) m7002e(C5205R.C5207id.titleView), str);
        m6999h();
        m6998i();
        m6997j();
    }

    /* renamed from: h */
    private final void m6999h() {
        setStatusLoading((XRefreshLayout) m7002e(C5205R.C5207id.refresh_layout));
        ((XRefreshLayout) m7002e(C5205R.C5207id.refresh_layout)).mo5849b(new C6433c());
        ((XRefreshLayout) m7002e(C5205R.C5207id.refresh_layout)).mo5851b(new C6434d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailDetailActivity$c */
    /* loaded from: classes2.dex */
    public static final class C6433c implements OnRefreshListener {
        C6433c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiamondDetailDetailActivity.this.currentPage = 1;
            DiamondDetailDetailActivity.this.m6997j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiamondDetailDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailDetailActivity$d */
    /* loaded from: classes2.dex */
    public static final class C6434d implements AbstractC6691b {
        C6434d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiamondDetailDetailActivity.this.currentPage++;
            DiamondDetailDetailActivity.this.m6997j();
        }
    }

    /* renamed from: i */
    private final void m6998i() {
        DiamondDetailDetailActivity diamondDetailDetailActivity = this;
        this.f32235a = new DiamondDetailDetailAdapter(diamondDetailDetailActivity, this.f32236c);
        RecyclerView recycler_view = (RecyclerView) m7002e(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        DiamondDetailDetailAdapter cVar = this.f32235a;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recycler_view.setAdapter(cVar);
        RecyclerView recycler_view2 = (RecyclerView) m7002e(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(diamondDetailDetailActivity));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(15.0f));
        fVar.m6065b(false);
        fVar.m6066a(false);
        ((RecyclerView) m7002e(C5205R.C5207id.recycler_view)).addItemDecoration(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void m6997j() {
        int i = this.f32236c;
        if (i == f32232e) {
            m6994m();
        } else if (i == f32233f) {
            m6996k();
        } else if (i == f32234g) {
            m6995l();
        }
    }

    /* renamed from: k */
    private final void m6996k() {
        HttpHelper2.m11293a().m11160t(this.currentPage, this.f32237d);
    }

    /* renamed from: l */
    private final void m6995l() {
        HttpHelper2.m11293a().m11163s(this.currentPage, this.f32237d);
    }

    /* renamed from: m */
    private final void m6994m() {
        HttpHelper2.m11293a().m11166r(this.currentPage, this.f32237d);
    }

    /* compiled from: DiamondDetailDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/vip/DiamondDetailDetailActivity$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.DiamondDetailDetailActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6432b extends AbsHttpCallback {
        C6432b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getDataStr("data"), DiamondDetailDetailModel.class);
                if (DiamondDetailDetailActivity.this.currentPage == 1) {
                    DiamondDetailDetailActivity.this.m7015a().replaceAll(b);
                } else if (b.size() == 0) {
                    DiamondDetailDetailActivity diamondDetailDetailActivity = DiamondDetailDetailActivity.this;
                    diamondDetailDetailActivity.currentPage--;
                } else {
                    DiamondDetailDetailActivity.this.m7015a().addAll(b);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            DiamondDetailDetailActivity.this.setStatusComplete();
            ((XRefreshLayout) DiamondDetailDetailActivity.this.m7002e(C5205R.C5207id.refresh_layout)).mo5826q();
            ((XRefreshLayout) DiamondDetailDetailActivity.this.m7002e(C5205R.C5207id.refresh_layout)).mo5828p();
        }
    }

    @NotNull
    /* renamed from: c */
    public final AbsHttpCallback m7007c() {
        return this.f32237d;
    }
}
