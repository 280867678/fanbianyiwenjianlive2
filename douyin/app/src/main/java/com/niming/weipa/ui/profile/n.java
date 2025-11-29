package com.niming.weipa.ui.profile;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.WordManagerModel;
import com.niming.weipa.ui.profile.widget.k;
import com.niming.weipa.widget.OnlyOneTextEmptyView;
import com.niming.weipa.widget.f;
import com.scwang.smartrefresh.layout.b.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WorkManagerChildFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/niming/weipa/ui/profile/WorkManagerChildFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "check", "", "getCheck", "()I", "setCheck", "(I)V", "getViewRes", "init", "", "initRecyclerView", "initRefresh", "initView", "view", "Landroid/view/View;", "onClick", "v", "onDestroy", "videoUserVideo", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class n extends com.niming.weipa.base.a {
    public static final a E0 = new a(null);
    private int B0 = -1;
    @Nullable
    private com.chad.library.adapter.base.a C0 = new com.chad.library.adapter.base.a(null, 1, null);
    private HashMap D0;

    /* compiled from: WorkManagerChildFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final n a(int i) {
            Bundle bundle = new Bundle();
            bundle.putInt("check", i);
            n nVar = new n();
            nVar.setArguments(bundle);
            return nVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerChildFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements com.scwang.smartrefresh.layout.c.d {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) n.this).w0 = 1;
            n.this.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerChildFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.b {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) n.this).w0++;
            n.this.y();
        }
    }

    /* compiled from: WorkManagerChildFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            n.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) n.this.a(R.id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.b();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) n.this.a(R.id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.g();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            List<Object> data;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = g.a(result.getData(), WordManagerModel.class);
                if (((com.niming.weipa.base.a) n.this).w0 == 1) {
                    com.chad.library.adapter.base.a u = n.this.u();
                    if (!(u == null || (data = u.getData()) == null)) {
                        data.clear();
                    }
                    if (parseArray.size() > 0) {
                        com.chad.library.adapter.base.a u2 = n.this.u();
                        if (u2 != null) {
                            Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                            u2.a((Collection) parseArray);
                            return;
                        }
                        return;
                    }
                    Activity activity = ((com.niming.framework.base.a) n.this).q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                    onlyOneTextEmptyView.setContent("空空乳液～");
                    com.chad.library.adapter.base.a u3 = n.this.u();
                    if (u3 != null) {
                        u3.d(onlyOneTextEmptyView);
                    }
                } else if (parseArray.size() > 0) {
                    com.chad.library.adapter.base.a u4 = n.this.u();
                    if (u4 != null) {
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        u4.a((Collection) parseArray);
                    }
                } else {
                    n nVar = n.this;
                    ((com.niming.weipa.base.a) nVar).w0--;
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    private final void w() {
        RecyclerView recycler_view = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        recycler_view.setAdapter(this.C0);
        RecyclerView recycler_view2 = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        recycler_view2.setLayoutManager(new LinearLayoutManager(getContext()));
        f fVar = new f(z0.a(15.0f));
        fVar.d(true);
        fVar.b(true);
        ((RecyclerView) a(R.id.recycler_view)).addItemDecoration(fVar);
        com.chad.library.adapter.base.a aVar = this.C0;
        if (aVar != null) {
            aVar.a(WordManagerModel.class, new k(), (i.f) null);
        }
    }

    private final void x() {
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.d) new b());
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.b) new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        com.niming.weipa.e.c.b().a(this.w0, String.valueOf(this.B0), "", new d());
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

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_only_recycleview;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
        Bundle arguments = getArguments();
        int i = -1;
        if (arguments != null) {
            i = arguments.getInt("check", -1);
        }
        this.B0 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        c.f.a.b.k().a((Object) "videoUserVideo");
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.D0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final com.chad.library.adapter.base.a u() {
        return this.C0;
    }

    public final int v() {
        return this.B0;
    }

    public final void b(int i) {
        this.B0 = i;
    }

    public final void a(@Nullable com.chad.library.adapter.base.a aVar) {
        this.C0 = aVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
        x();
        w();
        y();
    }
}
