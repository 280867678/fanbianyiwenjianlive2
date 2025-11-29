package com.niming.weipa.p298ui.discovered.fragment;

import android.os.Bundle;
import android.view.View;
import com.niming.weipa.utils.CommonExt;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoveredDetailLittleVideoFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailLittleVideoFragment;", "Lcom/niming/weipa/ui/discovered/fragment/BaseCustomLabFragment;", "()V", "targetId", "", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "initBundle", "", "initFragment", "initTabTitle", "", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.b.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DiscoveredDetailLittleVideoFragment extends BaseCustomLabFragment {

    /* renamed from: j */
    public static final C5333a f29482j = new C5333a(null);
    @NotNull

    /* renamed from: k */
    private String f29483k = "";

    /* renamed from: l */
    private HashMap f29484l;

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: a */
    public View mo8221a(int i) {
        if (this.f29484l == null) {
            this.f29484l = new HashMap();
        }
        View view = (View) this.f29484l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29484l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment, com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        mo8216v();
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: v */
    public void mo8216v() {
        HashMap hashMap = this.f29484l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: DiscoveredDetailLittleVideoFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailLittleVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/discovered/fragment/DiscoveredDetailLittleVideoFragment;", "targetId", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.b.b$a */
    /* loaded from: classes2.dex */
    public static final class C5333a {
        private C5333a() {
        }

        public /* synthetic */ C5333a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final DiscoveredDetailLittleVideoFragment m10929a(@Nullable String str) {
            Bundle bundle = new Bundle();
            DiscoveredDetailLittleVideoFragment bVar = new DiscoveredDetailLittleVideoFragment();
            bundle.putString("targetId", str);
            bVar.setArguments(bundle);
            return bVar;
        }
    }

    /* renamed from: b */
    public final void m10931b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29483k = str;
    }

    @NotNull
    /* renamed from: w */
    public final String m10930w() {
        return this.f29483k;
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: s */
    public void mo8219s() {
        m10933r().add(DiscoveredDetailShortVideoFragment.f29491j.m10907a(this.f29483k, "hot"));
        m10933r().add(DiscoveredDetailShortVideoFragment.f29491j.m10907a(this.f29483k, "latest"));
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    /* renamed from: t */
    public void mo8218t() {
        String str;
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("targetId")) == null) {
            str = "";
        }
        this.f29483k = str;
    }

    @Override // com.niming.weipa.p298ui.discovered.fragment.BaseCustomLabFragment
    @NotNull
    /* renamed from: u */
    public List<String> mo8217u() {
        return CommonExt.m6539a("最热", "最新");
    }
}
