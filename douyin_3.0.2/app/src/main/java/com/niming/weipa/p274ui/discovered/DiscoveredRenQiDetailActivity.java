package com.niming.weipa.p274ui.discovered;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.widget.C1509d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lili.dwalulu.R;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p274ui.discovered.adapter.DiscoverRenQiDetailAdapter;
import com.niming.weipa.p274ui.discovered.model.DiscoverBannerModel;
import com.niming.weipa.p274ui.discovered.model.DiscoverRenQiHeaderModel;
import com.niming.weipa.p274ui.discovered.model.RankDetailItem;
import com.niming.weipa.p274ui.discovered.widget.DiscoverdRenQiDetailAdapterHeaderView;
import com.niming.weipa.utils.L;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredRenQiDetailActivity.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020(H\u0002J\u0010\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020\u0013H\u0002J\b\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020(H\u0016J\b\u0010/\u001a\u00020(H\u0002J\b\u00100\u001a\u00020(H\u0002J\u0012\u00101\u001a\u00020(2\b\u00102\u001a\u0004\u0018\u000103H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017¨\u00065"}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/DiscoveredRenQiDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/discovered/adapter/DiscoverRenQiDetailAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/discovered/adapter/DiscoverRenQiDetailAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/discovered/adapter/DiscoverRenQiDetailAdapter;)V", "headerView", "Lcom/niming/weipa/ui/discovered/widget/DiscoverdRenQiDetailAdapterHeaderView;", "getHeaderView", "()Lcom/niming/weipa/ui/discovered/widget/DiscoverdRenQiDetailAdapterHeaderView;", "setHeaderView", "(Lcom/niming/weipa/ui/discovered/widget/DiscoverdRenQiDetailAdapterHeaderView;)V", "mVideoData", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/VideoInfo;", "rankType", "", "getRankType", "()Ljava/lang/String;", "setRankType", "(Ljava/lang/String;)V", "refreshLayout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefreshLayout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefreshLayout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "rvRenQiDetailListView", "Landroidx/recyclerview/widget/RecyclerView;", "getRvRenQiDetailListView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvRenQiDetailListView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "topImgUrl", "getTopImgUrl", "setTopImgUrl", "getAdDetail", "", "getNetData", "getVideoRank", "type", "getViewRes", "", "init", "initRecyclerView", "initUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.DiscoveredRenQiDetailActivity */
/* loaded from: classes2.dex */
public final class DiscoveredRenQiDetailActivity extends BaseActivity {

    /* renamed from: g */
    public static final C4876a f27129g = new C4876a(null);
    @NotNull

    /* renamed from: a */
    public RecyclerView f27130a;
    @NotNull

    /* renamed from: b */
    public XRefreshLayout f27131b;
    @NotNull

    /* renamed from: c */
    public String f27132c;
    @NotNull

    /* renamed from: d */
    public String f27133d;
    @NotNull

    /* renamed from: e */
    public DiscoverdRenQiDetailAdapterHeaderView f27134e;
    @NotNull

    /* renamed from: f */
    public DiscoverRenQiDetailAdapter f27135f;

    /* renamed from: h */
    private ArrayList<VideoInfo> f27136h = new ArrayList<>();

    /* renamed from: i */
    private HashMap f27137i;

    /* renamed from: a */
    public View m8734a(int i) {
        if (this.f27137i == null) {
            this.f27137i = new HashMap();
        }
        View view = (View) this.f27137i.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27137i.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: g */
    public void m8715g() {
        HashMap hashMap = this.f27137i;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_discovered_renqi_detail;
    }

    @NotNull
    /* renamed from: a */
    public final RecyclerView m8735a() {
        RecyclerView recyclerView = this.f27130a;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRenQiDetailListView");
        }
        return recyclerView;
    }

    /* renamed from: a */
    public final void m8733a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.f27130a = recyclerView;
    }

    /* renamed from: a */
    public final void m8732a(@NotNull XRefreshLayout xRefreshLayout) {
        Intrinsics.checkParameterIsNotNull(xRefreshLayout, "<set-?>");
        this.f27131b = xRefreshLayout;
    }

    @NotNull
    /* renamed from: b */
    public final XRefreshLayout m8725b() {
        XRefreshLayout xRefreshLayout = this.f27131b;
        if (xRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        }
        return xRefreshLayout;
    }

    /* renamed from: a */
    public final void m8726a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f27132c = str;
    }

    @NotNull
    /* renamed from: c */
    public final String m8722c() {
        String str = this.f27132c;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankType");
        }
        return str;
    }

    /* renamed from: b */
    public final void m8723b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f27133d = str;
    }

    @NotNull
    /* renamed from: d */
    public final String m8719d() {
        String str = this.f27133d;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topImgUrl");
        }
        return str;
    }

    /* renamed from: a */
    public final void m8727a(@NotNull DiscoverdRenQiDetailAdapterHeaderView discoverdRenQiDetailAdapterHeaderView) {
        Intrinsics.checkParameterIsNotNull(discoverdRenQiDetailAdapterHeaderView, "<set-?>");
        this.f27134e = discoverdRenQiDetailAdapterHeaderView;
    }

    @NotNull
    /* renamed from: e */
    public final DiscoverdRenQiDetailAdapterHeaderView m8717e() {
        DiscoverdRenQiDetailAdapterHeaderView discoverdRenQiDetailAdapterHeaderView = this.f27134e;
        if (discoverdRenQiDetailAdapterHeaderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        return discoverdRenQiDetailAdapterHeaderView;
    }

    /* renamed from: a */
    public final void m8728a(@NotNull DiscoverRenQiDetailAdapter bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.f27135f = bVar;
    }

    @NotNull
    /* renamed from: f */
    public final DiscoverRenQiDetailAdapter m8716f() {
        DiscoverRenQiDetailAdapter bVar = this.f27135f;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return bVar;
    }

    /* compiled from: DiscoveredRenQiDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\n"}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/DiscoveredRenQiDetailActivity$Companion;", "", "()V", TtmlNode.f17432L, "", "context", "Landroid/content/Context;", "rankType", "", "topImgUrl", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredRenQiDetailActivity$a */
    /* loaded from: classes2.dex */
    public static final class C4876a {
        private C4876a() {
        }

        public /* synthetic */ C4876a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m8710a(@NotNull Context context, @NotNull String rankType, @NotNull String topImgUrl) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(rankType, "rankType");
            Intrinsics.checkParameterIsNotNull(topImgUrl, "topImgUrl");
            Intent intent = new Intent(context, DiscoveredRenQiDetailActivity.class);
            intent.putExtra("rankType", rankType);
            intent.putExtra("topImgUrl", topImgUrl);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        String stringExtra = getIntent().getStringExtra("rankType");
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(\"rankType\")");
        this.f27132c = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("topImgUrl");
        Intrinsics.checkExpressionValueIsNotNull(stringExtra2, "intent.getStringExtra(\"topImgUrl\")");
        this.f27133d = stringExtra2;
        String str = this.f27132c;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankType");
        }
        m8720c(str);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        m8714h();
    }

    /* renamed from: h */
    private final void m8714h() {
        setTranslucentBar();
        View findViewById = findViewById(R.id.rvRenQiDetailListView);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.rvRenQiDetailListView)");
        this.f27130a = (RecyclerView) findViewById;
        View findViewById2 = findViewById(R.id.refresh_layout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.refresh_layout)");
        this.f27131b = (XRefreshLayout) findViewById2;
        m8713i();
    }

    /* renamed from: i */
    private final void m8713i() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        Activity activity2 = activity;
        String str = this.f27132c;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankType");
        }
        this.f27135f = new DiscoverRenQiDetailAdapter(activity2, str);
        DiscoverRenQiDetailAdapter bVar = this.f27135f;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        bVar.setOnItemClickListener(new C4879d());
        RecyclerView recyclerView = this.f27130a;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRenQiDetailListView");
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.activity));
        RecyclerView recyclerView2 = this.f27130a;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRenQiDetailListView");
        }
        DiscoverRenQiDetailAdapter bVar2 = this.f27135f;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView2.setAdapter(bVar2);
        Activity activity3 = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
        this.f27134e = new DiscoverdRenQiDetailAdapterHeaderView(activity3);
        DiscoverRenQiDetailAdapter bVar3 = this.f27135f;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        DiscoverdRenQiDetailAdapterHeaderView discoverdRenQiDetailAdapterHeaderView = this.f27134e;
        if (discoverdRenQiDetailAdapterHeaderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
        }
        bVar3.addHeaderView(discoverdRenQiDetailAdapterHeaderView);
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(19.0f));
        cVar.m6140b(false);
        cVar.m6139c(false);
        RecyclerView recyclerView3 = this.f27130a;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRenQiDetailListView");
        }
        recyclerView3.m32970a(cVar);
        XRefreshLayout xRefreshLayout = this.f27131b;
        if (xRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        }
        xRefreshLayout.mo5928b(new C4880e());
        XRefreshLayout xRefreshLayout2 = this.f27131b;
        if (xRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        }
        xRefreshLayout2.mo5930b(new C4881f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredRenQiDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredRenQiDetailActivity$d */
    /* loaded from: classes2.dex */
    public static final class C4879d implements BaseAdapter.AbstractC4722a {
        C4879d() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            if (DiscoveredRenQiDetailActivity.this.f27136h.size() == 0) {
                List<RankDetailItem.DataBean> data = DiscoveredRenQiDetailActivity.this.m8716f().getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
                for (RankDetailItem.DataBean it : data) {
                    ArrayList arrayList = DiscoveredRenQiDetailActivity.this.f27136h;
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    arrayList.add(it.getVideo_model());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredRenQiDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1509d.f10053g}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredRenQiDetailActivity$e */
    /* loaded from: classes2.dex */
    public static final class C4880e implements OnRefreshListener {
        C4880e() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5888a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscoveredRenQiDetailActivity.this.currentPage = 1;
            DiscoveredRenQiDetailActivity.this.m8712j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredRenQiDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredRenQiDetailActivity$f */
    /* loaded from: classes2.dex */
    public static final class C4881f implements OnLoadMoreListener {
        C4881f() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
        /* renamed from: a */
        public final void mo5889a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscoveredRenQiDetailActivity.this.currentPage++;
            DiscoveredRenQiDetailActivity.this.m8712j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void m8712j() {
        String str = this.f27132c;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rankType");
        }
        m8720c(str);
    }

    /* compiled from: DiscoveredRenQiDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3936d2 = {"com/niming/weipa/ui/discovered/DiscoveredRenQiDetailActivity$getVideoRank$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredRenQiDetailActivity$c */
    /* loaded from: classes2.dex */
    public static final class C4878c extends AbsHttpCallback {
        C4878c() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (!result.isOk()) {
                ToastUtils.m26594a(result.getMessage(), new Object[0]);
            } else if (result.isOk()) {
                DiscoveredRenQiDetailActivity.this.f27136h.clear();
                L.m6387a(DiscoveredRenQiDetailActivity.this.TAG, "before result.result = " + result.getResult());
                RankDetailItem info = (RankDetailItem) JSONUtil.m9779a(result.getResult(), RankDetailItem.class);
                L.m6387a(DiscoveredRenQiDetailActivity.this.TAG, "result.result = " + result.getResult());
                if (DiscoveredRenQiDetailActivity.this.currentPage == 1) {
                    DiscoverRenQiDetailAdapter f = DiscoveredRenQiDetailActivity.this.m8716f();
                    Intrinsics.checkExpressionValueIsNotNull(info, "info");
                    f.replaceAll(info.getData());
                    DiscoveredRenQiDetailActivity.this.m8717e().setData(new DiscoverRenQiHeaderModel(DiscoveredRenQiDetailActivity.this.m8719d(), info.getUpdate()));
                } else if (ObjectUtils.m27085a(info)) {
                    DiscoveredRenQiDetailActivity discoveredRenQiDetailActivity = DiscoveredRenQiDetailActivity.this;
                    discoveredRenQiDetailActivity.currentPage--;
                } else {
                    DiscoverRenQiDetailAdapter f2 = DiscoveredRenQiDetailActivity.this.m8716f();
                    Intrinsics.checkExpressionValueIsNotNull(info, "info");
                    f2.addAll(info.getData());
                }
                DiscoveredRenQiDetailActivity.this.m8725b().mo5905q();
                DiscoveredRenQiDetailActivity.this.m8725b().mo5907p();
                DiscoveredRenQiDetailActivity.this.m8725b().setVisibility(0);
            }
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback, com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
        public void onFinish() {
            super.onFinish();
            DiscoveredRenQiDetailActivity.this.hideLoading();
        }
    }

    /* renamed from: c */
    private final void m8720c(String str) {
        showLoading();
        HttpHelper.m9008a().m8915m(str, this.currentPage, new C4878c());
    }

    /* compiled from: DiscoveredRenQiDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/discovered/DiscoveredRenQiDetailActivity$getAdDetail$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.DiscoveredRenQiDetailActivity$b */
    /* loaded from: classes2.dex */
    public static final class C4877b extends AbsHttpCallback {
        C4877b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<DiscoverBannerModel> b = JSONUtil.m9778b(result.getResultStr("data"), DiscoverBannerModel.class);
                ArrayList arrayList = new ArrayList();
                for (DiscoverBannerModel item : b) {
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    arrayList.add(item.getCover_oss_path());
                }
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: k */
    private final void m8711k() {
        HttpHelper.m9008a().m9014B(new C4877b());
    }
}
