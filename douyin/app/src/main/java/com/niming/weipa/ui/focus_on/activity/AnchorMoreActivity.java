package com.niming.weipa.ui.focus_on.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.baseadapter.a;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.ui.focus_on.activity.FindActivity;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.i;
import com.scwang.smartrefresh.layout.b.j;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/niming/weipa/ui/focus_on/activity/AnchorMoreActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;)V", FirebaseAnalytics.b.k, "", "getGroup_id", "()I", "setGroup_id", "(I)V", "getViewRes", "initRecyclerView", "", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "searchAnchorMore", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class AnchorMoreActivity extends BaseActivity {
    public static final a r0 = new a(null);
    @Nullable
    private com.niming.weipa.f.b.b.e o0;
    private int p0;
    private HashMap q0;

    /* compiled from: AnchorMoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context, int i, @NotNull String title) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(title, "title");
            Intent intent = new Intent(context, AnchorMoreActivity.class);
            intent.putExtra(FirebaseAnalytics.b.k, i);
            intent.putExtra("title", title);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorMoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            List<RelationListBean> data;
            RelationListBean relationListBean;
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                PersonalHomePageActivity.a aVar = PersonalHomePageActivity.s0;
                Activity activity = ((com.niming.framework.base.BaseActivity) AnchorMoreActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                com.niming.weipa.f.b.b.e c2 = AnchorMoreActivity.this.c();
                aVar.a(activity, (c2 == null || (data = c2.getData()) == null || (relationListBean = data.get(i)) == null) ? null : relationListBean.getCode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorMoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.b {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) AnchorMoreActivity.this).currentPage++;
            AnchorMoreActivity anchorMoreActivity = AnchorMoreActivity.this;
            anchorMoreActivity.c(anchorMoreActivity.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorMoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) AnchorMoreActivity.this).currentPage = 1;
            AnchorMoreActivity anchorMoreActivity = AnchorMoreActivity.this;
            anchorMoreActivity.c(anchorMoreActivity.d());
        }
    }

    /* compiled from: AnchorMoreActivity.kt */
    /* loaded from: classes2.dex */
    static final class e extends Lambda implements Function1<ImageView, Unit> {
        e() {
            super(1);
        }

        public final void a(ImageView imageView) {
            FindActivity.a aVar = FindActivity.r0;
            Activity activity = ((com.niming.framework.base.BaseActivity) AnchorMoreActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AnchorMoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f extends com.niming.weipa.e.a {
        f() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            ((XRefreshLayout) AnchorMoreActivity.this.a(R.id.refreshLayout)).b();
            ((XRefreshLayout) AnchorMoreActivity.this.a(R.id.refreshLayout)).g();
            AnchorMoreActivity.this.setStatusComplete();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getData(), RelationListBean.class);
                if (((BaseActivity) AnchorMoreActivity.this).currentPage == 1) {
                    if (a2.size() == 0) {
                        com.niming.weipa.f.b.b.e c2 = AnchorMoreActivity.this.c();
                        if (c2 != null) {
                            c2.clear();
                            return;
                        }
                        return;
                    }
                    com.niming.weipa.f.b.b.e c3 = AnchorMoreActivity.this.c();
                    if (c3 != null) {
                        c3.replaceAll(a2);
                    }
                } else if (a2.size() == 0) {
                    AnchorMoreActivity anchorMoreActivity = AnchorMoreActivity.this;
                    ((BaseActivity) anchorMoreActivity).currentPage--;
                } else {
                    com.niming.weipa.f.b.b.e c4 = AnchorMoreActivity.this.c();
                    if (c4 != null) {
                        c4.addAll(a2);
                    }
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context, int i, @NotNull String str) {
        r0.a(context, i, str);
    }

    private final void g() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.o0 = new com.niming.weipa.f.b.b.e(activity);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.o0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(17.0f));
        fVar.d(false);
        fVar.b(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        com.niming.weipa.f.b.b.e eVar = this.o0;
        if (eVar != null) {
            eVar.setOnItemClickListener(new b());
        }
    }

    private final void h() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new c());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new d());
    }

    public View a(int i) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final com.niming.weipa.f.b.b.e c() {
        return this.o0;
    }

    public final int d() {
        return this.p0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_anchor_more;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.p0 = getIntent().getIntExtra(FirebaseAnalytics.b.k, 0);
        initTitle((TitleView) a(R.id.titleView), getIntent().getStringExtra("title"));
        i.a((ImageView) a(R.id.ivSearch), 0L, new e(), 1, null);
        h();
        g();
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        c(this.p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(int i) {
        com.niming.weipa.e.c.b().d(i, ((BaseActivity) this).currentPage, new f());
    }

    public final void b(int i) {
        this.p0 = i;
    }

    public final void a(@Nullable com.niming.weipa.f.b.b.e eVar) {
        this.o0 = eVar;
    }
}
