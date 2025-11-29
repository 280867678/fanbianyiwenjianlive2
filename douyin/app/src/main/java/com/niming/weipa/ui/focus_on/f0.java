package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.FloorFeelModel;
import com.scwang.smartrefresh.layout.b.j;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YuePaoTiYanFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0002J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/niming/weipa/ui/focus_on/YuePaoTiYanFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;)V", "floorFeelList", "", "getViewRes", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class f0 extends com.niming.weipa.base.a {
    public static final a D0 = new a(null);
    @Nullable
    private com.niming.weipa.ui.focus_on.adapter.f0 B0;
    private HashMap C0;

    /* compiled from: YuePaoTiYanFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final f0 a() {
            Bundle bundle = new Bundle();
            f0 f0Var = new f0();
            f0Var.setArguments(bundle);
            return f0Var;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: YuePaoTiYanFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            com.niming.weipa.ui.focus_on.adapter.f0 v;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getData(), FloorFeelModel.class);
                if (a2.size() != 0) {
                    if (((com.niming.weipa.base.a) f0.this).w0 == 1 && (v = f0.this.v()) != null) {
                        v.clear();
                    }
                    com.niming.weipa.ui.focus_on.adapter.f0 v2 = f0.this.v();
                    if (v2 != null) {
                        v2.addAll(a2);
                    }
                    f0.this.setStatusComplete();
                } else if (((com.niming.weipa.base.a) f0.this).w0 == 1) {
                    com.niming.weipa.ui.focus_on.adapter.f0 v3 = f0.this.v();
                    if (v3 != null) {
                        v3.clear();
                    }
                    f0.this.setStatusEmpty();
                } else {
                    f0 f0Var = f0.this;
                    ((com.niming.weipa.base.a) f0Var).w0--;
                    f0.this.setStatusComplete();
                }
            } else {
                f0.this.setStatusComplete();
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            XRefreshLayout xRefreshLayout = (XRefreshLayout) f0.this.a(R.id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) f0.this.a(R.id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: YuePaoTiYanFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.b {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) f0.this).w0++;
            f0.this.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: YuePaoTiYanFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) f0.this).w0 = 1;
            f0.this.u();
        }
    }

    private final void x() {
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.b) new c());
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.d) new d());
    }

    public View a(int i) {
        if (this.C0 == null) {
            this.C0 = new HashMap();
        }
        View view = (View) this.C0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.C0.put(Integer.valueOf(i), findViewById);
        return findViewById;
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

    public void t() {
        HashMap hashMap = this.C0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void u() {
        com.niming.weipa.e.c.b().c(this.w0, "", new b());
    }

    @Nullable
    public final com.niming.weipa.ui.focus_on.adapter.f0 v() {
        return this.B0;
    }

    public void w() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.B0 = new com.niming.weipa.ui.focus_on.adapter.f0(activity, false, 2, null);
        RecyclerView recycler_view = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        recycler_view.setAdapter(this.B0);
        RecyclerView recycler_view2 = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(this.q0));
    }

    public final void a(@Nullable com.niming.weipa.ui.focus_on.adapter.f0 f0Var) {
        this.B0 = f0Var;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
        x();
        w();
        u();
    }
}
