package com.niming.weipa.p298ui.main.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\rH\u0016R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0010"}, m3940d2 = {"Lcom/niming/weipa/ui/main/adapter/VideoAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "data", "", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "getCount", "", "getItem", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.main.a.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class VideoAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    private List<? extends Fragment> f31162e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAdapter(@Nullable FragmentManager gVar, @NotNull List<? extends Fragment> data) {
        super(gVar);
        Intrinsics.checkParameterIsNotNull(data, "data");
        if (gVar == null) {
            Intrinsics.throwNpe();
        }
        this.f31162e = data;
    }

    /* renamed from: a */
    public final void m8628a(@NotNull List<? extends Fragment> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f31162e = list;
    }

    @NotNull
    /* renamed from: d */
    public final List<Fragment> m8627d() {
        return this.f31162e;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        return (Fragment) this.f31162e.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f31162e.size();
    }
}
