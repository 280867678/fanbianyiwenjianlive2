package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2;
import com.niming.weipa.ui.focus_on.adapter.w;
import com.niming.weipa.widget.f;
import com.scwang.smartrefresh.layout.b.j;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WannaLadyFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/niming/weipa/ui/focus_on/WannaLadyFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/LoufengAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initRefreshView", "initView", "view", "Landroid/view/View;", "onClick", "v", "yuepaListLike", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class d0 extends com.niming.weipa.base.a {
    public static final a D0 = new a(null);
    @NotNull
    public w B0;
    private HashMap C0;

    /* compiled from: WannaLadyFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final d0 a() {
            Bundle bundle = new Bundle();
            d0 d0Var = new d0();
            d0Var.setArguments(bundle);
            return d0Var;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WannaLadyFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                LouFengDetailActivity2.a aVar = LouFengDetailActivity2.y0;
                Activity activity = ((com.niming.framework.base.a) d0.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                LoufenModel loufenModel = d0.this.u().getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(loufenModel, "adapter.data[position]");
                String code = loufenModel.getCode();
                Intrinsics.checkExpressionValueIsNotNull(code, "adapter.data[position].code");
                aVar.a(activity, code);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WannaLadyFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.b {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) d0.this).w0++;
            d0.this.x();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WannaLadyFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) d0.this).w0 = 1;
            d0.this.x();
        }
    }

    /* compiled from: WannaLadyFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            d0.this.setStatusComplete();
            ((XRefreshLayout) d0.this.a(R.id.refresh_layout)).g();
            ((XRefreshLayout) d0.this.a(R.id.refresh_layout)).b();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getData(), LoufenModel.class);
                if (((com.niming.weipa.base.a) d0.this).w0 == 1) {
                    if (a2.size() > 0) {
                        d0.this.u().replaceAll(a2);
                    } else {
                        d0.this.u().clear();
                    }
                } else if (a2.size() > 0) {
                    d0.this.u().addAll(a2);
                } else {
                    d0 d0Var = d0.this;
                    ((com.niming.weipa.base.a) d0Var).w0--;
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    private final void v() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.B0 = new w(activity);
        RecyclerView recycler_view = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        w wVar = this.B0;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recycler_view.setAdapter(wVar);
        RecyclerView recycler_view2 = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(this.q0));
        f fVar = new f(z0.a(17.0f));
        fVar.d(true);
        fVar.b(true);
        ((RecyclerView) a(R.id.recycler_view)).addItemDecoration(fVar);
        w wVar2 = this.B0;
        if (wVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        wVar2.setOnItemClickListener(new b());
    }

    private final void w() {
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.b) new c());
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.d) new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        com.niming.weipa.e.c.b().P(this.w0, new e());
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

    @NotNull
    public final w u() {
        w wVar = this.B0;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return wVar;
    }

    public final void a(@NotNull w wVar) {
        Intrinsics.checkParameterIsNotNull(wVar, "<set-?>");
        this.B0 = wVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        w();
        v();
        setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
        x();
    }
}
