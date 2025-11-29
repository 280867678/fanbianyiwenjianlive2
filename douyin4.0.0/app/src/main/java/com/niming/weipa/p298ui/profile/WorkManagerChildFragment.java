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
import com.lzy.okgo.OkGo;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.WordManagerModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.profile.widget.WorkManagerChildBinderView;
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

/* compiled from: WorkManagerChildFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001c"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/WorkManagerChildFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "check", "", "getCheck", "()I", "setCheck", "(I)V", "getViewRes", "init", "", "initRecyclerView", "initRefresh", "initView", "view", "Landroid/view/View;", "onClick", "v", "onDestroy", "videoUserVideo", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.n  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class WorkManagerChildFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C6084a f31405j = new C6084a(null);

    /* renamed from: k */
    private int f31406k = -1;
    @Nullable

    /* renamed from: l */
    private BaseBinderAdapter f31407l = new BaseBinderAdapter(null, 1, null);

    /* renamed from: m */
    private HashMap f31408m;

    /* renamed from: b */
    public View m8187b(int i) {
        if (this.f31408m == null) {
            this.f31408m = new HashMap();
        }
        View view = (View) this.f31408m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31408m.put(Integer.valueOf(i), findViewById);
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
        m8182t();
    }

    /* renamed from: t */
    public void m8182t() {
        HashMap hashMap = this.f31408m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: WorkManagerChildFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/WorkManagerChildFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/WorkManagerChildFragment;", "check", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.n$a */
    /* loaded from: classes2.dex */
    public static final class C6084a {
        private C6084a() {
        }

        public /* synthetic */ C6084a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final WorkManagerChildFragment m8178a(int i) {
            Bundle bundle = new Bundle();
            bundle.putInt("check", i);
            WorkManagerChildFragment nVar = new WorkManagerChildFragment();
            nVar.setArguments(bundle);
            return nVar;
        }
    }

    /* renamed from: a */
    public final void m8192a(int i) {
        this.f31406k = i;
    }

    /* renamed from: r */
    public final int m8184r() {
        return this.f31406k;
    }

    /* renamed from: a */
    public final void m8191a(@Nullable BaseBinderAdapter aVar) {
        this.f31407l = aVar;
    }

    @Nullable
    /* renamed from: s */
    public final BaseBinderAdapter m8183s() {
        return this.f31407l;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        Bundle arguments = getArguments();
        int i = -1;
        if (arguments != null) {
            i = arguments.getInt("check", -1);
        }
        this.f31406k = i;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        setStatusLoading((XRefreshLayout) m8187b(C5205R.C5207id.refresh_layout));
        m8180v();
        m8181u();
        m8179w();
    }

    /* renamed from: u */
    private final void m8181u() {
        RecyclerView recycler_view = (RecyclerView) m8187b(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        recycler_view.setAdapter(this.f31407l);
        RecyclerView recycler_view2 = (RecyclerView) m8187b(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(getContext()));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(15.0f));
        fVar.m6065b(true);
        fVar.m6066a(true);
        ((RecyclerView) m8187b(C5205R.C5207id.recycler_view)).addItemDecoration(fVar);
        BaseBinderAdapter aVar = this.f31407l;
        if (aVar != null) {
            aVar.m27167a(WordManagerModel.class, new WorkManagerChildBinderView(), (DiffUtil.AbstractC1018e) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerChildFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.n$b */
    /* loaded from: classes2.dex */
    public static final class C6085b implements OnRefreshListener {
        C6085b() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            WorkManagerChildFragment.this.f29122h = 1;
            WorkManagerChildFragment.this.m8179w();
        }
    }

    /* renamed from: v */
    private final void m8180v() {
        ((XRefreshLayout) m8187b(C5205R.C5207id.refresh_layout)).mo5849b(new C6085b());
        ((XRefreshLayout) m8187b(C5205R.C5207id.refresh_layout)).mo5851b(new C6086c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerChildFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.n$c */
    /* loaded from: classes2.dex */
    public static final class C6086c implements AbstractC6691b {
        C6086c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            WorkManagerChildFragment.this.f29122h++;
            WorkManagerChildFragment.this.m8179w();
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        OkGo.m12789a().m12782a((Object) "videoUserVideo");
    }

    /* compiled from: WorkManagerChildFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/WorkManagerChildFragment$videoUserVideo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.n$d */
    /* loaded from: classes2.dex */
    public static final class C6087d extends AbsHttpCallback {
        C6087d() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            List<Object> b;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getData(), WordManagerModel.class);
                if (WorkManagerChildFragment.this.f29122h == 1) {
                    BaseBinderAdapter s = WorkManagerChildFragment.this.m8183s();
                    if (!(s == null || (b = s.m27247b()) == null)) {
                        b.clear();
                    }
                    if (parseArray.size() > 0) {
                        BaseBinderAdapter s2 = WorkManagerChildFragment.this.m8183s();
                        if (s2 != null) {
                            Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                            s2.mo27079b((Collection) parseArray);
                            return;
                        }
                        return;
                    }
                    Activity activity = WorkManagerChildFragment.this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                    onlyOneTextEmptyView.setContent("空空乳液～");
                    BaseBinderAdapter s3 = WorkManagerChildFragment.this.m8183s();
                    if (s3 != null) {
                        s3.m27199h(onlyOneTextEmptyView);
                    }
                } else if (parseArray.size() > 0) {
                    BaseBinderAdapter s4 = WorkManagerChildFragment.this.m8183s();
                    if (s4 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        s4.mo27079b((Collection) parseArray);
                    }
                } else {
                    WorkManagerChildFragment nVar = WorkManagerChildFragment.this;
                    nVar.f29122h--;
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            WorkManagerChildFragment.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) WorkManagerChildFragment.this.m8187b(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5828p();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) WorkManagerChildFragment.this.m8187b(C5205R.C5207id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5826q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public final void m8179w() {
        HttpHelper2.m11293a().m11284a(this.f29122h, String.valueOf(this.f31406k), "", new C6087d());
    }
}
