package com.niming.weipa.p298ui.profile;

import android.app.Activity;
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
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p298ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p298ui.record_video.adapter.ChooseTopicAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ProfileLikeLabelMoreActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeLabelMoreActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "chooseTopicAdapter", "Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter;", "getChooseTopicAdapter", "()Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter;", "setChooseTopicAdapter", "(Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "videoLikeTypeList", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.ProfileLikeLabelMoreActivity */
/* loaded from: classes2.dex */
public final class ProfileLikeLabelMoreActivity extends BaseActivity {

    /* renamed from: b */
    public static final C5947a f31167b = new C5947a(null);
    @NotNull

    /* renamed from: a */
    public ChooseTopicAdapter f31168a;

    /* renamed from: c */
    private HashMap f31169c;

    @JvmStatic
    /* renamed from: a */
    public static final void m8621a(@NotNull Context context) {
        f31167b.m8610a(context);
    }

    /* renamed from: a */
    public View m8622a(int i) {
        if (this.f31169c == null) {
            this.f31169c = new HashMap();
        }
        View view = (View) this.f31169c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31169c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m8616b() {
        HashMap hashMap = this.f31169c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_profile_like_label;
    }

    @NotNull
    /* renamed from: a */
    public final ChooseTopicAdapter m8623a() {
        ChooseTopicAdapter aVar = this.f31168a;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTopicAdapter");
        }
        return aVar;
    }

    /* renamed from: a */
    public final void m8617a(@NotNull ChooseTopicAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31168a = aVar;
    }

    /* compiled from: ProfileLikeLabelMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeLabelMoreActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.ProfileLikeLabelMoreActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5947a {
        private C5947a() {
        }

        public /* synthetic */ C5947a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8610a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, ProfileLikeLabelMoreActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m8622a(C5205R.C5207id.titleView), "标签收藏");
        setStatusLoading((XRefreshLayout) m8622a(C5205R.C5207id.refreshLayout));
        m8612d();
        m8614c();
        m8611e();
    }

    /* renamed from: c */
    private final void m8614c() {
        this.f31168a = new ChooseTopicAdapter(this.activity, false);
        ((RecyclerView) m8622a(C5205R.C5207id.recyclerView)).setLayoutManager(new LinearLayoutManager(this.activity));
        RecyclerView recyclerView = (RecyclerView) m8622a(C5205R.C5207id.recyclerView);
        ChooseTopicAdapter aVar = this.f31168a;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTopicAdapter");
        }
        recyclerView.setAdapter(aVar);
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(14.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        ((RecyclerView) m8622a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        ChooseTopicAdapter aVar2 = this.f31168a;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseTopicAdapter");
        }
        aVar2.setOnItemClickListener(new C5948b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeLabelMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.ProfileLikeLabelMoreActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5948b implements BaseAdapter.AbstractC5107a {
        C5948b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
                LabelTagInfoModel labelTagInfoModel = ProfileLikeLabelMoreActivity.this.m8623a().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(labelTagInfoModel, "chooseTopicAdapter.data[position]");
                dataBean.setKeys_title(labelTagInfoModel.getTitle());
                LabelTagInfoModel labelTagInfoModel2 = ProfileLikeLabelMoreActivity.this.m8623a().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(labelTagInfoModel2, "chooseTopicAdapter.data[position]");
                dataBean.setKey_id(labelTagInfoModel2.getId());
                DiscoveredDetailActivity2.C5314a aVar = DiscoveredDetailActivity2.f29447c;
                Activity activity = ProfileLikeLabelMoreActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m10961a(activity, dataBean);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeLabelMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.ProfileLikeLabelMoreActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5949c implements AbstractC6691b {
        C5949c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ProfileLikeLabelMoreActivity.this.currentPage++;
            ProfileLikeLabelMoreActivity.this.m8611e();
        }
    }

    /* renamed from: d */
    private final void m8612d() {
        ((XRefreshLayout) m8622a(C5205R.C5207id.refreshLayout)).mo5851b(new C5949c());
        ((XRefreshLayout) m8622a(C5205R.C5207id.refreshLayout)).mo5849b(new C5950d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeLabelMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.ProfileLikeLabelMoreActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5950d implements OnRefreshListener {
        C5950d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ProfileLikeLabelMoreActivity.this.currentPage = 1;
            ProfileLikeLabelMoreActivity.this.m8611e();
        }
    }

    /* compiled from: ProfileLikeLabelMoreActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/ProfileLikeLabelMoreActivity$videoLikeTypeList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.ProfileLikeLabelMoreActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5951e extends AbsHttpCallback {
        C5951e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getDataStr("data"), LabelTagInfoModel.class);
                if (ProfileLikeLabelMoreActivity.this.currentPage == 1) {
                    ProfileLikeLabelMoreActivity.this.m8623a().replaceAll(b);
                } else if (b.size() == 0) {
                    ProfileLikeLabelMoreActivity profileLikeLabelMoreActivity = ProfileLikeLabelMoreActivity.this;
                    profileLikeLabelMoreActivity.currentPage--;
                } else {
                    ProfileLikeLabelMoreActivity.this.m8623a().addAll(b);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            ProfileLikeLabelMoreActivity.this.setStatusComplete();
            ((XRefreshLayout) ProfileLikeLabelMoreActivity.this.m8622a(C5205R.C5207id.refreshLayout)).mo5826q();
            ((XRefreshLayout) ProfileLikeLabelMoreActivity.this.m8622a(C5205R.C5207id.refreshLayout)).mo5828p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m8611e() {
        HttpHelper2.m11293a().m11300J(this.currentPage, new C5951e());
    }
}
