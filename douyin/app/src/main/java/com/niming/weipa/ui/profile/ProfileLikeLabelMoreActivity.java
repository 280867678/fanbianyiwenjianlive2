package com.niming.weipa.ui.profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.widget.f;
import com.scwang.smartrefresh.layout.b.j;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ProfileLikeLabelMoreActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeLabelMoreActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "chooseTopicAdapter", "Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter;", "getChooseTopicAdapter", "()Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter;", "setChooseTopicAdapter", "(Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "videoLikeTypeList", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class ProfileLikeLabelMoreActivity extends BaseActivity {
    public static final a q0 = new a(null);
    @NotNull
    public com.niming.weipa.ui.record_video.a.a o0;
    private HashMap p0;

    /* compiled from: ProfileLikeLabelMoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, ProfileLikeLabelMoreActivity.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeLabelMoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
                LabelTagInfoModel labelTagInfoModel = ProfileLikeLabelMoreActivity.this.c().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(labelTagInfoModel, "chooseTopicAdapter.data[position]");
                dataBean.setKeys_title(labelTagInfoModel.getTitle());
                LabelTagInfoModel labelTagInfoModel2 = ProfileLikeLabelMoreActivity.this.c().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(labelTagInfoModel2, "chooseTopicAdapter.data[position]");
                dataBean.setKey_id(labelTagInfoModel2.getId());
                DiscoveredDetailActivity2.a aVar = DiscoveredDetailActivity2.u0;
                Activity activity = ((com.niming.framework.base.BaseActivity) ProfileLikeLabelMoreActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity, dataBean);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeLabelMoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.b {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) ProfileLikeLabelMoreActivity.this).currentPage++;
            ProfileLikeLabelMoreActivity.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeLabelMoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) ProfileLikeLabelMoreActivity.this).currentPage = 1;
            ProfileLikeLabelMoreActivity.this.h();
        }
    }

    /* compiled from: ProfileLikeLabelMoreActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            ProfileLikeLabelMoreActivity.this.setStatusComplete();
            ((XRefreshLayout) ProfileLikeLabelMoreActivity.this.a(R.id.refreshLayout)).g();
            ((XRefreshLayout) ProfileLikeLabelMoreActivity.this.a(R.id.refreshLayout)).b();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getDataStr("data"), LabelTagInfoModel.class);
                if (((BaseActivity) ProfileLikeLabelMoreActivity.this).currentPage == 1) {
                    ProfileLikeLabelMoreActivity.this.c().replaceAll(a2);
                } else if (a2.size() == 0) {
                    ProfileLikeLabelMoreActivity profileLikeLabelMoreActivity = ProfileLikeLabelMoreActivity.this;
                    ((BaseActivity) profileLikeLabelMoreActivity).currentPage--;
                } else {
                    ProfileLikeLabelMoreActivity.this.c().addAll(a2);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        q0.a(context);
    }

    private final void d() {
        this.o0 = new com.niming.weipa.ui.record_video.a.a(this.activity, false);
        ((RecyclerView) a(R.id.recyclerView)).setLayoutManager(new LinearLayoutManager(this.activity));
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        com.niming.weipa.ui.record_video.a.a aVar = this.o0;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTopicAdapter");
        }
        recyclerView.setAdapter(aVar);
        f fVar = new f(z0.a(14.0f));
        fVar.b(true);
        fVar.d(true);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        com.niming.weipa.ui.record_video.a.a aVar2 = this.o0;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTopicAdapter");
        }
        aVar2.setOnItemClickListener(new b());
    }

    private final void g() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new c());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        com.niming.weipa.e.c.b().K(((BaseActivity) this).currentPage, new e());
    }

    public View a(int i) {
        if (this.p0 == null) {
            this.p0 = new HashMap();
        }
        View view = (View) this.p0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.p0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.p0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_profile_like_label;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) a(R.id.titleView), "标签收藏");
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        g();
        d();
        h();
    }

    @NotNull
    public final com.niming.weipa.ui.record_video.a.a c() {
        com.niming.weipa.ui.record_video.a.a aVar = this.o0;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTopicAdapter");
        }
        return aVar;
    }

    public final void a(@NotNull com.niming.weipa.ui.record_video.a.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.o0 = aVar;
    }
}
