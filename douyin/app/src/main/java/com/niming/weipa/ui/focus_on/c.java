package com.niming.weipa.ui.focus_on;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.alipay.sdk.widget.d;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.t;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.widget.f;
import com.scwang.smartrefresh.layout.b.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseWaiWeiFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010!\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010#\u001a\u00020\u001cH\u0016J\b\u0010$\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\"H\u0016J\u0012\u0010&\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020\"H\u0016J\u0012\u0010*\u001a\u00020\"2\b\u0010+\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u001cH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006."}, d2 = {"Lcom/niming/weipa/ui/focus_on/BaseWaiWeiFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "code", "getCode", "setCode", "province", "getProvince", "setProvince", d.K0, "", "getRefresh", "()Z", "setRefresh", "(Z)V", "type", "", "getType", "()I", "setType", "(I)V", "floorList", "", "getViewRes", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "loadData", "onClick", "v", "setCurrentPage", "page", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public class c extends com.niming.weipa.base.a {
    @NotNull
    private com.chad.library.adapter.base.a B0 = new com.chad.library.adapter.base.a(null, 1, null);
    @NotNull
    private String C0 = "";
    @NotNull
    private String D0 = "";
    private int E0 = 1;
    @NotNull
    private String F0 = "";
    private boolean G0;
    private HashMap H0;

    /* compiled from: BaseWaiWeiFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            c.this.o();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) c.this.a(R.id.refreshLayout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) c.this.a(R.id.refreshLayout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = g.a(result.getDataStr("data"), LoufenModel.class);
                if (parseArray.size() != 0) {
                    if (((com.niming.weipa.base.a) c.this).w0 == 1) {
                        c.this.u().getData().clear();
                    }
                    com.chad.library.adapter.base.a u = c.this.u();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    u.a((Collection) parseArray);
                    c.this.setStatusComplete();
                } else if (((com.niming.weipa.base.a) c.this).w0 == 1) {
                    c.this.u().getData().clear();
                    c.this.setStatusEmpty();
                } else {
                    c cVar = c.this;
                    ((com.niming.weipa.base.a) cVar).w0--;
                    c.this.setStatusComplete();
                }
            } else {
                c.this.setStatusComplete();
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseWaiWeiFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements com.scwang.smartrefresh.layout.c.b {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) c.this).w0++;
            c cVar = c.this;
            cVar.a(cVar.x(), c.this.v(), c.this.z(), c.this.w(), c.this.y());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseWaiWeiFragment.kt */
    /* renamed from: com.niming.weipa.ui.focus_on.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0307c implements com.scwang.smartrefresh.layout.c.d {
        C0307c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) c.this).w0 = 1;
            c cVar = c.this;
            cVar.a(cVar.x(), c.this.v(), c.this.z(), c.this.w(), c.this.y());
        }
    }

    public void A() {
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.B0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new GridLayoutManager(this.q0, 2));
        f fVar = new f(t.a(9.0f));
        fVar.b(true);
        fVar.d(true);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        this.B0.a(LoufenModel.class, new com.niming.weipa.ui.focus_on.widget.t(), (i.f) null);
    }

    public void B() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new b());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new C0307c());
    }

    public void C() {
        a(this, this.C0, this.D0, 0, null, false, 28, null);
    }

    public View a(int i) {
        if (this.H0 == null) {
            this.H0 = new HashMap();
        }
        View view = (View) this.H0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.H0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.D0 = str;
    }

    public final void c(int i) {
        this.E0 = i;
    }

    public final void d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.C0 = str;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_gaoduanwaiwei;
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
        HashMap hashMap = this.H0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.chad.library.adapter.base.a u() {
        return this.B0;
    }

    @NotNull
    public final String v() {
        return this.D0;
    }

    @NotNull
    public final String w() {
        return this.F0;
    }

    @NotNull
    public final String x() {
        return this.C0;
    }

    public final boolean y() {
        return this.G0;
    }

    public final int z() {
        return this.E0;
    }

    public void b(int i) {
        this.w0 = i;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.F0 = str;
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.B0 = aVar;
    }

    public final void c(boolean z) {
        this.G0 = z;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        B();
        A();
        C();
    }

    public static /* synthetic */ void a(c cVar, String str, String str2, int i, String str3, boolean z, int i2, Object obj) {
        if (obj == null) {
            int i3 = (i2 & 4) != 0 ? 1 : i;
            if ((i2 & 8) != 0) {
                str3 = "";
            }
            cVar.a(str, str2, i3, str3, (i2 & 16) != 0 ? false : z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: floorList");
    }

    public void a(@NotNull String province, @NotNull String city, int i, @NotNull String code, boolean z) {
        Intrinsics.checkParameterIsNotNull(province, "province");
        Intrinsics.checkParameterIsNotNull(city, "city");
        Intrinsics.checkParameterIsNotNull(code, "code");
        this.E0 = i;
        this.F0 = code;
        this.G0 = z;
        this.C0 = province;
        this.D0 = city;
        if (z) {
            s();
        }
        com.niming.weipa.e.c.b().a(province, city, this.w0, i, code, new a());
    }
}
