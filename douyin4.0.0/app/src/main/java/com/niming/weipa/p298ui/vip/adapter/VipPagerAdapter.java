package com.niming.weipa.p298ui.vip.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.p298ui.focus_on.AllCategoriesFragment;
import com.niming.weipa.p298ui.focus_on.RecommendedFragment;
import com.niming.weipa.p298ui.game.GameFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipPagerAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\rH\u0016R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/adapter/VipPagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "tabTitle", "", "Lcom/niming/weipa/model/TabListModel;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "(Ljava/util/List;Landroidx/fragment/app/FragmentManager;)V", "getTabTitle", "()Ljava/util/List;", "setTabTitle", "(Ljava/util/List;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.a.i  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class VipPagerAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    private List<? extends TabListModel> f32292e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipPagerAdapter(@NotNull List<? extends TabListModel> tabTitle, @NotNull FragmentManager fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(tabTitle, "tabTitle");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        this.f32292e = tabTitle;
    }

    /* renamed from: a */
    public final void m6890a(@NotNull List<? extends TabListModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f32292e = list;
    }

    @NotNull
    /* renamed from: d */
    public final List<TabListModel> m6888d() {
        return this.f32292e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f32292e.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        if (i == 2) {
            return AllCategoriesFragment.f29830z.m10546a(false);
        }
        if (((TabListModel) this.f32292e.get(i)).getType() == 2) {
            return GameFragment.f30579k.m9200a();
        }
        return RecommendedFragment.f29895k.m10452a((TabListModel) this.f32292e.get(i), true, false);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo6889c(int i) {
        return ((TabListModel) this.f32292e.get(i)).getTitle();
    }
}
