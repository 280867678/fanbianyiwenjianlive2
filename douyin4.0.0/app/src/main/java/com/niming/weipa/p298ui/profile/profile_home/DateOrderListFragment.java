package com.niming.weipa.p298ui.profile.profile_home;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.FloorOrderListModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.profile.widget.DateOrderListItemBinder;
import com.niming.weipa.widget.OnlyOneTextEmptyView;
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

/* compiled from: DateOrderListFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0002J\u0012\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001b"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/DateOrderListFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "isBuyOrder", "", "()Z", "setBuyOrder", "(Z)V", "floorOrderList", "", "getViewRes", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "onResume", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.profile_home.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DateOrderListFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C6109a f31458j = new C6109a(null);
    @NotNull

    /* renamed from: k */
    private BaseBinderAdapter f31459k = new BaseBinderAdapter(null, 1, null);

    /* renamed from: l */
    private boolean f31460l = true;

    /* renamed from: m */
    private HashMap f31461m;

    /* renamed from: a */
    public View m8114a(int i) {
        if (this.f31461m == null) {
            this.f31461m = new HashMap();
        }
        View view = (View) this.f31461m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31461m.put(Integer.valueOf(i), findViewById);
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
        m8103t();
    }

    /* renamed from: t */
    public void m8103t() {
        HashMap hashMap = this.f31461m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m8113a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31459k = aVar;
    }

    @NotNull
    /* renamed from: r */
    public final BaseBinderAdapter m8105r() {
        return this.f31459k;
    }

    /* renamed from: c */
    public final void m8107c(boolean z) {
        this.f31460l = z;
    }

    /* renamed from: s */
    public final boolean m8104s() {
        return this.f31460l;
    }

    /* compiled from: DateOrderListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/DateOrderListFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/profile_home/DateOrderListFragment;", "isBuyOrder", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.b$a */
    /* loaded from: classes2.dex */
    public static final class C6109a {
        private C6109a() {
        }

        public /* synthetic */ C6109a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final DateOrderListFragment m8100a(boolean z) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isBuyOrder", z);
            DateOrderListFragment bVar = new DateOrderListFragment();
            bVar.setArguments(bundle);
            return bVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        Bundle arguments = getArguments();
        boolean z = true;
        if (arguments != null) {
            z = arguments.getBoolean("isBuyOrder", true);
        }
        this.f31460l = z;
        setStatusLoading((XRefreshLayout) m8114a(C5205R.C5207id.refresh_layout));
        m8101v();
        m8102u();
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m8106d(this.f31460l);
    }

    /* renamed from: u */
    private final void m8102u() {
        RecyclerView recycler_view = (RecyclerView) m8114a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        recycler_view.setAdapter(this.f31459k);
        RecyclerView recycler_view2 = (RecyclerView) m8114a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(this.f28719c));
        this.f31459k.m27167a(FloorOrderListModel.class, new DateOrderListItemBinder(this.f31460l), (DiffUtil.AbstractC1018e) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateOrderListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.b$c */
    /* loaded from: classes2.dex */
    public static final class C6111c implements OnRefreshListener {
        C6111c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DateOrderListFragment.this.f29122h = 1;
            DateOrderListFragment bVar = DateOrderListFragment.this;
            bVar.m8106d(bVar.m8104s());
        }
    }

    /* renamed from: v */
    private final void m8101v() {
        ((XRefreshLayout) m8114a(C5205R.C5207id.refresh_layout)).mo5849b(new C6111c());
        ((XRefreshLayout) m8114a(C5205R.C5207id.refresh_layout)).mo5851b(new C6112d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateOrderListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.b$d */
    /* loaded from: classes2.dex */
    public static final class C6112d implements AbstractC6691b {
        C6112d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DateOrderListFragment.this.f29122h++;
            DateOrderListFragment bVar = DateOrderListFragment.this;
            bVar.m8106d(bVar.m8104s());
        }
    }

    /* compiled from: DateOrderListFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/profile_home/DateOrderListFragment$floorOrderList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.b$b */
    /* loaded from: classes2.dex */
    public static final class C6110b extends AbsHttpCallback {
        C6110b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getData(), FloorOrderListModel.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) DateOrderListFragment.this.m8114a(C5205R.C5207id.refresh_layout);
                if (parseArray.size() >= 15) {
                    z = true;
                }
                xRefreshLayout.mo5865N(z);
                if (parseArray.isEmpty()) {
                    if (DateOrderListFragment.this.f29122h == 1) {
                        DateOrderListFragment.this.m8105r().m27247b().clear();
                        Activity activity = DateOrderListFragment.this.f28719c;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                        onlyOneTextEmptyView.setContent("暂无购买订单");
                        DateOrderListFragment.this.m8105r().m27199h(onlyOneTextEmptyView);
                    } else {
                        DateOrderListFragment bVar = DateOrderListFragment.this;
                        bVar.f29122h--;
                    }
                } else if (DateOrderListFragment.this.f29122h == 1) {
                    DateOrderListFragment.this.m8105r().m27247b().clear();
                    BaseBinderAdapter r = DateOrderListFragment.this.m8105r();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    r.mo27079b((Collection) parseArray);
                } else {
                    BaseBinderAdapter r2 = DateOrderListFragment.this.m8105r();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    r2.mo27079b((Collection) parseArray);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            DateOrderListFragment.this.setStatusComplete();
            ((XRefreshLayout) DateOrderListFragment.this.m8114a(C5205R.C5207id.refresh_layout)).mo5828p();
            ((XRefreshLayout) DateOrderListFragment.this.m8114a(C5205R.C5207id.refresh_layout)).mo5826q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m8106d(boolean z) {
        HttpHelper2.m11293a().m11208g(z ? 1 : 2, this.f29122h, new C6110b());
    }
}
