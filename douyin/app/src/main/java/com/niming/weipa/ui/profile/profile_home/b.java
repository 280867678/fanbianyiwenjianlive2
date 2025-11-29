package com.niming.weipa.ui.profile.profile_home;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.FloorOrderListModel;
import com.niming.weipa.widget.OnlyOneTextEmptyView;
import com.scwang.smartrefresh.layout.b.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DateOrderListFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0002J\u0012\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/niming/weipa/ui/profile/profile_home/DateOrderListFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "isBuyOrder", "", "()Z", "setBuyOrder", "(Z)V", "floorOrderList", "", "getViewRes", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "onResume", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class b extends com.niming.weipa.base.a {
    public static final a E0 = new a(null);
    @NotNull
    private com.chad.library.adapter.base.a B0 = new com.chad.library.adapter.base.a(null, 1, null);
    private boolean C0 = true;
    private HashMap D0;

    /* compiled from: DateOrderListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final b a(boolean z) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isBuyOrder", z);
            b bVar = new b();
            bVar.setArguments(bundle);
            return bVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: DateOrderListFragment.kt */
    /* renamed from: com.niming.weipa.ui.profile.profile_home.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0328b extends com.niming.weipa.e.a {
        C0328b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List parseArray = g.a(result.getData(), FloorOrderListModel.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) b.this.a(R.id.refresh_layout);
                if (parseArray.size() >= 15) {
                    z = true;
                }
                xRefreshLayout.s(z);
                if (parseArray.isEmpty()) {
                    if (((com.niming.weipa.base.a) b.this).w0 == 1) {
                        b.this.u().getData().clear();
                        Activity activity = ((com.niming.framework.base.a) b.this).q0;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                        onlyOneTextEmptyView.setContent("暂无购买订单");
                        b.this.u().d(onlyOneTextEmptyView);
                    } else {
                        b bVar = b.this;
                        ((com.niming.weipa.base.a) bVar).w0--;
                    }
                } else if (((com.niming.weipa.base.a) b.this).w0 == 1) {
                    b.this.u().getData().clear();
                    com.chad.library.adapter.base.a u = b.this.u();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    u.a((Collection) parseArray);
                } else {
                    com.chad.library.adapter.base.a u2 = b.this.u();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    u2.a((Collection) parseArray);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            b.this.setStatusComplete();
            ((XRefreshLayout) b.this.a(R.id.refresh_layout)).b();
            ((XRefreshLayout) b.this.a(R.id.refresh_layout)).g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateOrderListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.d {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) b.this).w0 = 1;
            b bVar = b.this;
            bVar.d(bVar.v());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DateOrderListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.b {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) b.this).w0++;
            b bVar = b.this;
            bVar.d(bVar.v());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(boolean z) {
        com.niming.weipa.e.c.b().a(z ? 1 : 2, this.w0, new C0328b());
    }

    private final void w() {
        RecyclerView recycler_view = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        recycler_view.setAdapter(this.B0);
        RecyclerView recycler_view2 = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(this.q0));
        this.B0.a(FloorOrderListModel.class, new com.niming.weipa.ui.profile.widget.b(this.C0), (i.f) null);
    }

    private final void x() {
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.d) new c());
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.b) new d());
    }

    public View a(int i) {
        if (this.D0 == null) {
            this.D0 = new HashMap();
        }
        View view = (View) this.D0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.D0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void c(boolean z) {
        this.C0 = z;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        d(this.C0);
    }

    public void t() {
        HashMap hashMap = this.D0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.chad.library.adapter.base.a u() {
        return this.B0;
    }

    public final boolean v() {
        return this.C0;
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.B0 = aVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        Bundle arguments = getArguments();
        boolean z = true;
        if (arguments != null) {
            z = arguments.getBoolean("isBuyOrder", true);
        }
        this.C0 = z;
        setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
        x();
        w();
    }
}
