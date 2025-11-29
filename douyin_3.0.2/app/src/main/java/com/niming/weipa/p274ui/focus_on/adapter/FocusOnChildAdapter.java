package com.niming.weipa.p274ui.focus_on.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.p274ui.focus_on.ErrorFragment;
import com.niming.weipa.p274ui.focus_on.FocusOnChildLongVideoFragment;
import com.niming.weipa.p274ui.focus_on.FocusOnChildShortVideoFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FocusOnChildAdapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\u0006\u0010\n\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\tH\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\""}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "tabTitle", "", "", "fm", "Landroidx/fragment/app/FragmentManager;", "(Ljava/util/List;Landroidx/fragment/app/FragmentManager;)V", "currentFragment", "", "getCurrentFragment", "()Ljava/lang/Object;", "setCurrentFragment", "(Ljava/lang/Object;)V", "position", "", "getPosition", "()I", "setPosition", "(I)V", "getTabTitle", "()Ljava/util/List;", "setTabTitle", "(Ljava/util/List;)V", "getCount", "Landroidx/fragment/app/Fragment;", "getItem", "getPageTitle", "", "setPrimaryItem", "", "container", "Landroid/view/ViewGroup;", "object", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.a.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FocusOnChildAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    public Object f27444e;

    /* renamed from: f */
    private int f27445f;
    @NotNull

    /* renamed from: g */
    private List<String> f27446g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusOnChildAdapter(@NotNull List<String> tabTitle, @Nullable FragmentManager gVar) {
        super(gVar);
        Intrinsics.checkParameterIsNotNull(tabTitle, "tabTitle");
        if (gVar == null) {
            Intrinsics.throwNpe();
        }
        this.f27446g = tabTitle;
        this.f27445f = -1;
    }

    /* renamed from: a */
    public final void m8467a(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f27446g = list;
    }

    @NotNull
    /* renamed from: g */
    public final List<String> m8460g() {
        return this.f27446g;
    }

    /* renamed from: b */
    public final void m8464b(@NotNull Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "<set-?>");
        this.f27444e = obj;
    }

    @NotNull
    /* renamed from: d */
    public final Object m8463d() {
        Object obj = this.f27444e;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
        }
        return obj;
    }

    /* renamed from: b */
    public final void m8466b(int i) {
        this.f27445f = i;
    }

    /* renamed from: e */
    public final int m8462e() {
        return this.f27445f;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6500a(int i) {
        switch (i) {
            case 0:
                return FocusOnChildShortVideoFragment.f27531j.m8330a();
            case 1:
                return FocusOnChildLongVideoFragment.f27528j.m8339a();
            default:
                return ErrorFragment.f27433j.m8480a();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return this.f27446g.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo7095c(int i) {
        return this.f27446g.get(i);
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo8465b(@NotNull ViewGroup container, int i, @NotNull Object object) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(object, "object");
        super.mo8465b(container, i, object);
        this.f27444e = object;
        this.f27445f = i;
    }

    @NotNull
    /* renamed from: f */
    public final Fragment m8461f() {
        switch (this.f27445f) {
            case 0:
                Object obj = this.f27444e;
                if (obj == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
                }
                if (obj != null) {
                    return (FocusOnChildShortVideoFragment) obj;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildShortVideoFragment");
            case 1:
                Object obj2 = this.f27444e;
                if (obj2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
                }
                if (obj2 != null) {
                    return (FocusOnChildLongVideoFragment) obj2;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildLongVideoFragment");
            default:
                Object obj3 = this.f27444e;
                if (obj3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
                }
                if (obj3 != null) {
                    return (FocusOnChildShortVideoFragment) obj3;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildShortVideoFragment");
        }
    }
}
