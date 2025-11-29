package com.niming.weipa.p298ui.profile;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.profile.widget.LabelBinder;
import com.niming.weipa.widget.OnlyOneTextEmptyView;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ProfileLabelFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001a"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileLabelFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "isLike", "", "()Z", "setLike", "(Z)V", "getViewRes", "", "initRecyclerView", "", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "videoLikeTypeList", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ProfileLabelFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C6062a f31362j = new C6062a(null);
    @NotNull

    /* renamed from: k */
    private BaseBinderAdapter f31363k = new BaseBinderAdapter(null, 1, null);

    /* renamed from: l */
    private boolean f31364l = true;

    /* renamed from: m */
    private HashMap f31365m;

    /* renamed from: a */
    public View m8272a(int i) {
        if (this.f31365m == null) {
            this.f31365m = new HashMap();
        }
        View view = (View) this.f31365m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31365m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8262t();
    }

    /* renamed from: t */
    public void m8262t() {
        HashMap hashMap = this.f31365m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m8271a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31363k = aVar;
    }

    @NotNull
    /* renamed from: r */
    public final BaseBinderAdapter m8264r() {
        return this.f31363k;
    }

    /* renamed from: c */
    public final void m8265c(boolean z) {
        this.f31364l = z;
    }

    /* renamed from: s */
    public final boolean m8263s() {
        return this.f31364l;
    }

    /* compiled from: ProfileLabelFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/ProfileLabelFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/ProfileLabelFragment;", "isLike", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.g$a */
    /* loaded from: classes2.dex */
    public static final class C6062a {
        private C6062a() {
        }

        public /* synthetic */ C6062a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ProfileLabelFragment m8258a(boolean z) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isLike", z);
            ProfileLabelFragment gVar = new ProfileLabelFragment();
            gVar.setArguments(bundle);
            return gVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        Bundle arguments = getArguments();
        boolean z = true;
        if (arguments != null) {
            z = arguments.getBoolean("isLike", true);
        }
        this.f31364l = z;
        setStatusLoading((XRefreshLayout) m8272a(C5205R.C5207id.refresh_layout));
        m8260v();
        m8261u();
        m8259w();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLabelFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.g$b */
    /* loaded from: classes2.dex */
    public static final class C6063b implements AbstractC6691b {
        C6063b() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ProfileLabelFragment.this.f29122h++;
            ProfileLabelFragment.this.m8259w();
        }
    }

    /* renamed from: u */
    private final void m8261u() {
        ((XRefreshLayout) m8272a(C5205R.C5207id.refresh_layout)).mo5851b(new C6063b());
        ((XRefreshLayout) m8272a(C5205R.C5207id.refresh_layout)).mo5849b(new C6064c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLabelFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.g$c */
    /* loaded from: classes2.dex */
    public static final class C6064c implements OnRefreshListener {
        C6064c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ProfileLabelFragment.this.f29122h = 1;
            ProfileLabelFragment.this.m8259w();
        }
    }

    /* renamed from: v */
    private final void m8260v() {
        RecyclerView recycler_view = (RecyclerView) m8272a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        recycler_view.setAdapter(this.f31363k);
        RecyclerView recycler_view2 = (RecyclerView) m8272a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f31363k.m27167a(LabelTagInfoModel.class, new LabelBinder(), (DiffUtil.AbstractC1018e) null);
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(13.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        ((RecyclerView) m8272a(C5205R.C5207id.recycler_view)).addItemDecoration(fVar);
    }

    /* compiled from: ProfileLabelFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/ProfileLabelFragment$videoLikeTypeList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.g$d */
    /* loaded from: classes2.dex */
    public static final class C6065d extends AbsHttpCallback {
        C6065d() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getDataStr("data"), LabelTagInfoModel.class);
                if (ProfileLabelFragment.this.f29122h == 1) {
                    if (parseArray.size() > 0) {
                        ProfileLabelFragment.this.m8264r().m27247b().clear();
                        BaseBinderAdapter r = ProfileLabelFragment.this.m8264r();
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        r.mo27079b((Collection) parseArray);
                        return;
                    }
                    Activity activity = ProfileLabelFragment.this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                    onlyOneTextEmptyView.setContent("暂无收藏标签");
                    ProfileLabelFragment.this.m8264r().m27199h(onlyOneTextEmptyView);
                } else if (parseArray.size() > 0) {
                    BaseBinderAdapter r2 = ProfileLabelFragment.this.m8264r();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    r2.mo27079b((Collection) parseArray);
                } else {
                    ProfileLabelFragment gVar = ProfileLabelFragment.this;
                    gVar.f29122h--;
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            ProfileLabelFragment.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) ProfileLabelFragment.this.m8272a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) ProfileLabelFragment.this.m8272a(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public final void m8259w() {
        HttpHelper2.m11293a().m11300J(this.f29122h, new C6065d());
    }
}
