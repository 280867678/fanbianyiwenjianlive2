package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.AnchorHotModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.AnchorAdapter;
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

/* compiled from: AnchorFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/AnchorFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/AnchorAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/AnchorAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/AnchorAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "searchAnchorHotV2", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class AnchorFragment extends AbstractC5212a {

    /* renamed from: k */
    public static final C5594a f30159k = new C5594a(null);
    @NotNull

    /* renamed from: j */
    public AnchorAdapter f30160j;

    /* renamed from: l */
    private HashMap f30161l;

    /* renamed from: a */
    public View m10012a(int i) {
        if (this.f30161l == null) {
            this.f30161l = new HashMap();
        }
        View view = (View) this.f30161l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30161l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_anchor;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m10006s();
    }

    /* renamed from: s */
    public void m10006s() {
        HashMap hashMap = this.f30161l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m10011a(@NotNull AnchorAdapter bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.f30160j = bVar;
    }

    @NotNull
    /* renamed from: r */
    public final AnchorAdapter m10007r() {
        AnchorAdapter bVar = this.f30160j;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return bVar;
    }

    /* compiled from: AnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/AnchorFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/AnchorFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b$a */
    /* loaded from: classes2.dex */
    public static final class C5594a {
        private C5594a() {
        }

        public /* synthetic */ C5594a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AnchorFragment m10001a() {
            Bundle bundle = new Bundle();
            AnchorFragment bVar = new AnchorFragment();
            bVar.setArguments(bundle);
            return bVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        setStatusLoading((XRefreshLayout) m10012a(C5205R.C5207id.refreshLayout));
        m10004u();
        m10005t();
    }

    /* renamed from: t */
    private final void m10005t() {
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f30160j = new AnchorAdapter(activity);
        RecyclerView recyclerView = (RecyclerView) m10012a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        AnchorAdapter bVar = this.f30160j;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(bVar);
        RecyclerView recyclerView2 = (RecyclerView) m10012a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f28719c));
        AnchorAdapter bVar2 = this.f30160j;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        bVar2.setOnItemClickListener(C5595b.f30162a);
        m10003v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b$b */
    /* loaded from: classes2.dex */
    public static final class C5595b implements BaseAdapter.AbstractC5107a {

        /* renamed from: a */
        public static final C5595b f30162a = new C5595b();

        C5595b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b$c */
    /* loaded from: classes2.dex */
    public static final class C5596c implements AbstractC6691b {
        C5596c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            AnchorFragment.this.f29122h++;
            AnchorFragment.this.m10003v();
        }
    }

    /* renamed from: u */
    private final void m10004u() {
        ((XRefreshLayout) m10012a(C5205R.C5207id.refreshLayout)).mo5851b(new C5596c());
        ((XRefreshLayout) m10012a(C5205R.C5207id.refreshLayout)).mo5849b(new C5597d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b$d */
    /* loaded from: classes2.dex */
    public static final class C5597d implements OnRefreshListener {
        C5597d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            AnchorFragment.this.f29122h = 1;
            AnchorFragment.this.m10003v();
        }
    }

    /* compiled from: AnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/AnchorFragment$searchAnchorHotV2$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.b$e */
    /* loaded from: classes2.dex */
    public static final class C5598e extends AbsHttpCallback {
        C5598e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), AnchorHotModel.class);
                if (b.size() != 0) {
                    if (AnchorFragment.this.f29122h == 1) {
                        AnchorFragment.this.m10007r().clear();
                    }
                    AnchorFragment.this.m10007r().addAll(b);
                } else if (AnchorFragment.this.f29122h == 1) {
                    AnchorFragment.this.setStatusEmpty();
                } else {
                    AnchorFragment bVar = AnchorFragment.this;
                    bVar.f29122h--;
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            AnchorFragment.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) AnchorFragment.this.m10012a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5826q();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) AnchorFragment.this.m10012a(C5205R.C5207id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.mo5828p();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public final void m10003v() {
        HttpHelper2.m11293a().m11301I(this.f29122h, new C5598e());
    }
}
