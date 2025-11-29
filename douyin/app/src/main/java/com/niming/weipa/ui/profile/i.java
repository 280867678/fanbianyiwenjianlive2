package com.niming.weipa.ui.profile;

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
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.widget.f;
import com.scwang.smartrefresh.layout.b.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileLikeLouFengFragment2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/niming/weipa/ui/profile/ProfileLikeLouFengFragment2;", "Lcom/niming/weipa/ui/focus_on/BaseWaiWeiFragment;", "()V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setAbsHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "getVideoInfo", "", "initRecyclerView", "initRefreshLayout", "loadData", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public class i extends com.niming.weipa.ui.focus_on.c {
    public static final a K0 = new a(null);
    @NotNull
    private com.niming.weipa.e.a I0 = new b();
    private HashMap J0;

    /* compiled from: ProfileLikeLouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final i a() {
            Bundle bundle = new Bundle();
            i iVar = new i();
            iVar.setArguments(bundle);
            return iVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: ProfileLikeLouFengFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List parseArray = g.a(result.getDataStr("data"), LoufenModel.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) i.this.a(R.id.refreshLayout);
                if (parseArray.size() >= 15) {
                    z = true;
                }
                xRefreshLayout.s(z);
                if (parseArray.size() != 0) {
                    if (((com.niming.weipa.base.a) i.this).w0 == 1) {
                        i.this.u().getData().clear();
                    }
                    com.chad.library.adapter.base.a u = i.this.u();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    u.a((Collection) parseArray);
                } else if (((com.niming.weipa.base.a) i.this).w0 == 1) {
                    i.this.u().getData().clear();
                    CommonVideoEmptyItemView commonVideoEmptyItemView = new CommonVideoEmptyItemView(((com.niming.framework.base.a) i.this).q0);
                    commonVideoEmptyItemView.setData("空空乳液～");
                    i.this.u().d(commonVideoEmptyItemView);
                } else {
                    i iVar = i.this;
                    ((com.niming.weipa.base.a) iVar).w0--;
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            i.this.setStatusComplete();
            ((XRefreshLayout) i.this.a(R.id.refreshLayout)).g();
            ((XRefreshLayout) i.this.a(R.id.refreshLayout)).b();
        }
    }

    /* compiled from: ProfileLikeLouFengFragment2.kt */
    /* loaded from: classes2.dex */
    static final class c implements com.scwang.smartrefresh.layout.c.b {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) i.this).w0++;
            i.this.C();
        }
    }

    /* compiled from: ProfileLikeLouFengFragment2.kt */
    /* loaded from: classes2.dex */
    static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) i.this).w0 = 1;
            i.this.C();
        }
    }

    @Override // com.niming.weipa.ui.focus_on.c
    public void A() {
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(u());
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.q0));
        f fVar = new f(z0.a(12.0f));
        fVar.d(true);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        u().a(LoufenModel.class, new com.niming.weipa.ui.focus_on.widget.i(), (i.f) null);
    }

    @Override // com.niming.weipa.ui.focus_on.c
    public void B() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new c());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new d());
    }

    @Override // com.niming.weipa.ui.focus_on.c
    public void C() {
        E();
    }

    @NotNull
    public final com.niming.weipa.e.a D() {
        return this.I0;
    }

    public void E() {
        com.niming.weipa.e.c.b().g(this.w0, this.I0);
    }

    @Override // com.niming.weipa.ui.focus_on.c
    public View a(int i) {
        if (this.J0 == null) {
            this.J0 = new HashMap();
        }
        View view = (View) this.J0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.J0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.ui.focus_on.c, com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // com.niming.weipa.ui.focus_on.c
    public void t() {
        HashMap hashMap = this.J0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void a(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.I0 = aVar;
    }
}
