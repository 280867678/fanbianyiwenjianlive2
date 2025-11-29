package com.niming.weipa.p274ui.search.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.base.AbstractC4808a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindAdapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0014\u001a\u00020\u0011H\u0016R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u0017"}, m3936d2 = {"Lcom/niming/weipa/ui/search/adapter/FindAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fragmentList", "", "Lcom/niming/weipa/base/BaseFragment;", "titleList", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "(Ljava/util/List;Ljava/util/List;Landroidx/fragment/app/FragmentManager;)V", "getFragmentList", "()Ljava/util/List;", "setFragmentList", "(Ljava/util/List;)V", "getTitleList", "setTitleList", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.a.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FindAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    private List<? extends AbstractC4808a> f28511e;
    @NotNull

    /* renamed from: f */
    private List<String> f28512f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindAdapter(@NotNull List<? extends AbstractC4808a> fragmentList, @NotNull List<String> titleList, @NotNull FragmentManager fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(fragmentList, "fragmentList");
        Intrinsics.checkParameterIsNotNull(titleList, "titleList");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        this.f28511e = fragmentList;
        this.f28512f = titleList;
    }

    /* renamed from: a */
    public final void m7097a(@NotNull List<? extends AbstractC4808a> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f28511e = list;
    }

    /* renamed from: b */
    public final void m7096b(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f28512f = list;
    }

    @NotNull
    /* renamed from: d */
    public final List<AbstractC4808a> m7094d() {
        return this.f28511e;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m7093e() {
        return this.f28512f;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6500a(int i) {
        return (Fragment) this.f28511e.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return this.f28511e.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo7095c(int i) {
        return this.f28512f.get(i);
    }
}
