package com.niming.weipa.p298ui.focus_on.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.p298ui.focus_on.LouFengFragment2;
import com.niming.weipa.p298ui.focus_on.WannaLadyFragment;
import com.niming.weipa.p298ui.focus_on.WebViewFragment;
import com.niming.weipa.p298ui.game.GameFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DateAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\rH\u0016R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/DateAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "titles", "", "Lcom/niming/weipa/model/TabListModel;", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V", "getTitles", "()Ljava/util/List;", "setTitles", "(Ljava/util/List;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DateAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    private List<? extends TabListModel> f30095e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateAdapter(@NotNull FragmentManager fragmentManager, @NotNull List<? extends TabListModel> titles) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        Intrinsics.checkParameterIsNotNull(titles, "titles");
        this.f30095e = titles;
    }

    /* renamed from: a */
    public final void m10107a(@NotNull List<? extends TabListModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f30095e = list;
    }

    @NotNull
    /* renamed from: d */
    public final List<TabListModel> m10106d() {
        return this.f30095e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f30095e.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        switch (i) {
            case 0:
                return WannaLadyFragment.f30025k.m10214a();
            case 1:
                return LouFengFragment2.C5651a.m9739a(LouFengFragment2.f30269k, false, 1, null);
            case 2:
                return LouFengFragment2.f30269k.m9738a(true);
            default:
                if (((TabListModel) this.f30095e.get(i)).getType() == 2) {
                    return GameFragment.f30579k.m9200a();
                }
                WebViewFragment.C5588a aVar = WebViewFragment.f30149j;
                String url = ((TabListModel) this.f30095e.get(i)).getUrl();
                Intrinsics.checkExpressionValueIsNotNull(url, "titles[position].url");
                return aVar.m10023a(url);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo6889c(int i) {
        return ((TabListModel) this.f30095e.get(i)).getTitle();
    }
}
