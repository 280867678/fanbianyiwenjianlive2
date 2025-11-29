package com.niming.weipa.p298ui.focus_on.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.FindActivity;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.p298ui.search.adapter.FindAnchorResultAdapter;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AnchorMoreActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/AnchorMoreActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;)V", FirebaseAnalytics.C4375b.f24948k, "", "getGroup_id", "()I", "setGroup_id", "(I)V", "getViewRes", "initRecyclerView", "", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "searchAnchorMore", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.activity.AnchorMoreActivity */
/* loaded from: classes2.dex */
public final class AnchorMoreActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5498a f29920a = new C5498a(null);
    @Nullable

    /* renamed from: b */
    private FindAnchorResultAdapter f29921b;

    /* renamed from: c */
    private int f29922c;

    /* renamed from: d */
    private HashMap f29923d;

    @JvmStatic
    /* renamed from: a */
    public static final void m10439a(@NotNull Context context, int i, @NotNull String str) {
        f29920a.m10426a(context, i, str);
    }

    /* renamed from: b */
    public View m10433b(int i) {
        if (this.f29923d == null) {
            this.f29923d = new HashMap();
        }
        View view = (View) this.f29923d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29923d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public void m10430c() {
        HashMap hashMap = this.f29923d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_anchor_more;
    }

    /* compiled from: AnchorMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.AnchorMoreActivity$e */
    /* loaded from: classes2.dex */
    static final class C5502e extends Lambda implements Function1<ImageView, Unit> {
        C5502e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m10425a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m10425a(ImageView imageView) {
            FindActivity.C5514a aVar = FindActivity.f29949c;
            Activity activity = AnchorMoreActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m10360a(activity);
        }
    }

    @Nullable
    /* renamed from: a */
    public final FindAnchorResultAdapter m10441a() {
        return this.f29921b;
    }

    /* renamed from: a */
    public final void m10435a(@Nullable FindAnchorResultAdapter eVar) {
        this.f29921b = eVar;
    }

    /* renamed from: a */
    public final void m10440a(int i) {
        this.f29922c = i;
    }

    /* renamed from: b */
    public final int m10434b() {
        return this.f29922c;
    }

    /* compiled from: AnchorMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/AnchorMoreActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", FirebaseAnalytics.C4375b.f24948k, "", "title", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.AnchorMoreActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5498a {
        private C5498a() {
        }

        public /* synthetic */ C5498a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m10426a(@NotNull Context context, int i, @NotNull String title) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(title, "title");
            Intent intent = new Intent(context, AnchorMoreActivity.class);
            intent.putExtra(FirebaseAnalytics.C4375b.f24948k, i);
            intent.putExtra("title", title);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.f29922c = getIntent().getIntExtra(FirebaseAnalytics.C4375b.f24948k, 0);
        initTitle((TitleView) m10433b(C5205R.C5207id.titleView), getIntent().getStringExtra("title"));
        C6545i.m6557a((ImageView) m10433b(C5205R.C5207id.ivSearch), 0L, new C5502e(), 1, null);
        m10428d();
        m10427e();
        setStatusLoading((XRefreshLayout) m10433b(C5205R.C5207id.refreshLayout));
        m10429c(this.f29922c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.AnchorMoreActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5500c implements AbstractC6691b {
        C5500c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            AnchorMoreActivity.this.currentPage++;
            AnchorMoreActivity anchorMoreActivity = AnchorMoreActivity.this;
            anchorMoreActivity.m10429c(anchorMoreActivity.m10434b());
        }
    }

    /* renamed from: d */
    private final void m10428d() {
        ((XRefreshLayout) m10433b(C5205R.C5207id.refreshLayout)).mo5851b(new C5500c());
        ((XRefreshLayout) m10433b(C5205R.C5207id.refreshLayout)).mo5849b(new C5501d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.AnchorMoreActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5501d implements OnRefreshListener {
        C5501d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            AnchorMoreActivity.this.currentPage = 1;
            AnchorMoreActivity anchorMoreActivity = AnchorMoreActivity.this;
            anchorMoreActivity.m10429c(anchorMoreActivity.m10434b());
        }
    }

    /* renamed from: e */
    private final void m10427e() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f29921b = new FindAnchorResultAdapter(activity);
        RecyclerView recyclerView = (RecyclerView) m10433b(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f29921b);
        RecyclerView recyclerView2 = (RecyclerView) m10433b(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(17.0f));
        fVar.m6065b(false);
        fVar.m6066a(false);
        ((RecyclerView) m10433b(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        FindAnchorResultAdapter eVar = this.f29921b;
        if (eVar != null) {
            eVar.setOnItemClickListener(new C5499b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.AnchorMoreActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5499b implements BaseAdapter.AbstractC5107a {
        C5499b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            List<RelationListBean> data;
            RelationListBean relationListBean;
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                PersonalHomePageActivity.C6097a aVar = PersonalHomePageActivity.f31430a;
                Activity activity = AnchorMoreActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                Activity activity2 = activity;
                FindAnchorResultAdapter a = AnchorMoreActivity.this.m10441a();
                aVar.m8152a(activity2, (a == null || (data = a.getData()) == null || (relationListBean = data.get(i)) == null) ? null : relationListBean.getCode());
            }
        }
    }

    /* compiled from: AnchorMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/AnchorMoreActivity$searchAnchorMore$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.AnchorMoreActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5503f extends AbsHttpCallback {
        C5503f() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            ((XRefreshLayout) AnchorMoreActivity.this.m10433b(C5205R.C5207id.refreshLayout)).mo5828p();
            ((XRefreshLayout) AnchorMoreActivity.this.m10433b(C5205R.C5207id.refreshLayout)).mo5826q();
            AnchorMoreActivity.this.setStatusComplete();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), RelationListBean.class);
                if (AnchorMoreActivity.this.currentPage == 1) {
                    if (b.size() == 0) {
                        FindAnchorResultAdapter a = AnchorMoreActivity.this.m10441a();
                        if (a != null) {
                            a.clear();
                            return;
                        }
                        return;
                    }
                    FindAnchorResultAdapter a2 = AnchorMoreActivity.this.m10441a();
                    if (a2 != null) {
                        a2.replaceAll(b);
                    }
                } else if (b.size() == 0) {
                    AnchorMoreActivity anchorMoreActivity = AnchorMoreActivity.this;
                    anchorMoreActivity.currentPage--;
                } else {
                    FindAnchorResultAdapter a3 = AnchorMoreActivity.this.m10441a();
                    if (a3 != null) {
                        a3.addAll(b);
                    }
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m10429c(int i) {
        HttpHelper2.m11293a().m11201h(i, this.currentPage, new C5503f());
    }
}
