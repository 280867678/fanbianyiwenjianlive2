package com.niming.weipa.p298ui.focus_on.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.model.LouFengDetailModel;
import com.niming.weipa.p298ui.focus_on.LouFengDetailEnvironmentFragment;
import com.niming.weipa.p298ui.focus_on.LouFengDetailServiceFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailServiceAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0016\u001a\u00020\u0013H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/LouFengDetailServiceAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "data", "Lcom/niming/weipa/model/LouFengDetailModel;", "titleList", "", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "(Lcom/niming/weipa/model/LouFengDetailModel;Ljava/util/List;Landroidx/fragment/app/FragmentManager;)V", "getData", "()Lcom/niming/weipa/model/LouFengDetailModel;", "setData", "(Lcom/niming/weipa/model/LouFengDetailModel;)V", "getTitleList", "()Ljava/util/List;", "setTitleList", "(Ljava/util/List;)V", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.v  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LouFengDetailServiceAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    private LouFengDetailModel f30139e;
    @NotNull

    /* renamed from: f */
    private List<String> f30140f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LouFengDetailServiceAdapter(@NotNull LouFengDetailModel data, @NotNull List<String> titleList, @NotNull FragmentManager fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(titleList, "titleList");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        this.f30139e = data;
        this.f30140f = titleList;
    }

    /* renamed from: a */
    public final void m10044a(@NotNull LouFengDetailModel louFengDetailModel) {
        Intrinsics.checkParameterIsNotNull(louFengDetailModel, "<set-?>");
        this.f30139e = louFengDetailModel;
    }

    /* renamed from: a */
    public final void m10043a(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f30140f = list;
    }

    @NotNull
    /* renamed from: d */
    public final LouFengDetailModel m10042d() {
        return this.f30139e;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m10041e() {
        return this.f30140f;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        if (i == 0) {
            return LouFengDetailServiceFragment.f30264l.m9768a(this.f30139e);
        }
        return LouFengDetailEnvironmentFragment.f30259l.m9779a(this.f30139e);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f30140f.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo6889c(int i) {
        return this.f30140f.get(i);
    }
}
