package com.niming.weipa.p274ui.focus_on.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.p274ui.focus_on.ErrorFragment;
import com.niming.weipa.p274ui.focus_on.LongVideoTabFragment;
import com.niming.weipa.p274ui.focus_on.LouFengFragment;
import com.niming.weipa.p274ui.focus_on.PrivatePhotosFragment;
import com.niming.weipa.p274ui.focus_on.RecommendedFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FocusOnAdapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\rH\u0016R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/FocusOnAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "tabTitle", "", "", "fm", "Landroidx/fragment/app/FragmentManager;", "(Ljava/util/List;Landroidx/fragment/app/FragmentManager;)V", "getTabTitle", "()Ljava/util/List;", "setTabTitle", "(Ljava/util/List;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.a.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FocusOnAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    private List<String> f27443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusOnAdapter(@NotNull List<String> tabTitle, @Nullable FragmentManager gVar) {
        super(gVar);
        Intrinsics.checkParameterIsNotNull(tabTitle, "tabTitle");
        if (gVar == null) {
            Intrinsics.throwNpe();
        }
        this.f27443e = tabTitle;
    }

    /* renamed from: a */
    public final void m8469a(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f27443e = list;
    }

    @NotNull
    /* renamed from: d */
    public final List<String> m8468d() {
        return this.f27443e;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6500a(int i) {
        switch (i) {
            case 0:
                return LongVideoTabFragment.f27544n.m8277a();
            case 1:
                return RecommendedFragment.f27630j.m8133a();
            case 2:
                return LouFengFragment.f27568q.m8209a();
            case 3:
                return PrivatePhotosFragment.f27602j.m8175a();
            default:
                return ErrorFragment.f27433j.m8480a();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return this.f27443e.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo7095c(int i) {
        return this.f27443e.get(i);
    }
}
