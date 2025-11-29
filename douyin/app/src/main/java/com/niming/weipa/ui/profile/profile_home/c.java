package com.niming.weipa.ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.alipay.sdk.widget.d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.z0;
import com.niming.weipa.R;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.ui.focus_on.widget.i;
import com.niming.weipa.widget.f;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PersonalHomePageDateInfoFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J0\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\u0012\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageDateInfoFragment;", "Lcom/niming/weipa/ui/focus_on/BaseWaiWeiFragment;", "()V", "targetId", "", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "floorList", "", "province", "city", "type", "", "code", d.K0, "", "initRecyclerView", "initView", "view", "Landroid/view/View;", "loadData", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class c extends com.niming.weipa.ui.focus_on.c {
    public static final a K0 = new a(null);
    @NotNull
    private String I0 = "";
    private HashMap J0;

    /* compiled from: PersonalHomePageDateInfoFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final c a(@Nullable String str) {
            Bundle bundle = new Bundle();
            c cVar = new c();
            bundle.putString("targetId", str);
            cVar.setArguments(bundle);
            return cVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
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
        u().a(LoufenModel.class, new i(), (i.f) null);
    }

    @Override // com.niming.weipa.ui.focus_on.c
    public void C() {
        a(x(), v(), 0, this.I0, y());
        LogUtils.b("loadData");
    }

    @NotNull
    public final String D() {
        return this.I0;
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

    @Override // com.niming.weipa.ui.focus_on.c, com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        Bundle arguments = getArguments();
        this.I0 = String.valueOf(arguments != null ? arguments.getString("targetId") : null);
        super.a(view);
        LogUtils.b("initView");
    }

    public final void e(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.I0 = str;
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

    @Override // com.niming.weipa.ui.focus_on.c
    public void a(@NotNull String province, @NotNull String city, int i, @NotNull String code, boolean z) {
        Intrinsics.checkParameterIsNotNull(province, "province");
        Intrinsics.checkParameterIsNotNull(city, "city");
        Intrinsics.checkParameterIsNotNull(code, "code");
        super.a(province, city, 0, this.I0, z);
        LogUtils.b("floorList");
    }
}
