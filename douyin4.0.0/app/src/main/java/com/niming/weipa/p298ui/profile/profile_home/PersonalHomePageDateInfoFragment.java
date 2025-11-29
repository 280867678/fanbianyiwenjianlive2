package com.niming.weipa.p298ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.LoufenModel;
import com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment;
import com.niming.weipa.p298ui.focus_on.widget.FenLouXiYuViewBinder;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PersonalHomePageDateInfoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J0\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\u0012\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0018"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageDateInfoFragment;", "Lcom/niming/weipa/ui/focus_on/BaseWaiWeiFragment;", "()V", "targetId", "", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "floorList", "", "province", "city", "type", "", "code", C1721d.f11590n, "", "initRecyclerView", "initView", "view", "Landroid/view/View;", "loadData", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.profile_home.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PersonalHomePageDateInfoFragment extends BaseWaiWeiFragment {

    /* renamed from: j */
    public static final C6113a f31465j = new C6113a(null);
    @NotNull

    /* renamed from: k */
    private String f31466k = "";

    /* renamed from: l */
    private HashMap f31467l;

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: A */
    public void mo8099A() {
        HashMap hashMap = this.f31467l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: c */
    public View mo8096c(int i) {
        if (this.f31467l == null) {
            this.f31467l = new HashMap();
        }
        View view = (View) this.f31467l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31467l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8099A();
    }

    @NotNull
    /* renamed from: B */
    public final String m8098B() {
        return this.f31466k;
    }

    /* renamed from: e */
    public final void m8095e(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31466k = str;
    }

    /* compiled from: PersonalHomePageDateInfoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageDateInfoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/profile_home/PersonalHomePageDateInfoFragment;", "targetId", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.profile_home.c$a */
    /* loaded from: classes2.dex */
    public static final class C6113a {
        private C6113a() {
        }

        public /* synthetic */ C6113a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final PersonalHomePageDateInfoFragment m8092a(@Nullable String str) {
            Bundle bundle = new Bundle();
            PersonalHomePageDateInfoFragment cVar = new PersonalHomePageDateInfoFragment();
            bundle.putString("targetId", str);
            cVar.setArguments(bundle);
            return cVar;
        }
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: y */
    public void mo8093y() {
        RecyclerView recyclerView = (RecyclerView) mo8096c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(m9962r());
        RecyclerView recyclerView2 = (RecyclerView) mo8096c(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f28719c));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(12.0f));
        fVar.m6065b(true);
        ((RecyclerView) mo8096c(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        m9962r().m27167a(LoufenModel.class, new FenLouXiYuViewBinder(), (DiffUtil.AbstractC1018e) null);
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment, com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        Bundle arguments = getArguments();
        this.f31466k = String.valueOf(arguments != null ? arguments.getString("targetId") : null);
        super.mo6934a(view);
        LogUtils.m31413b("initView");
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: x */
    public void mo8094x() {
        mo8097a(m9961s(), m9960t(), 0, this.f31466k, m9957w());
        LogUtils.m31413b("loadData");
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseWaiWeiFragment
    /* renamed from: a */
    public void mo8097a(@NotNull String province, @NotNull String city, int i, @NotNull String code, boolean z) {
        Intrinsics.checkParameterIsNotNull(province, "province");
        Intrinsics.checkParameterIsNotNull(city, "city");
        Intrinsics.checkParameterIsNotNull(code, "code");
        super.mo8097a(province, city, 0, this.f31466k, z);
        LogUtils.m31413b("floorList");
    }
}
