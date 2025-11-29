package com.niming.weipa.p298ui.focus_on.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.niming.weipa.p298ui.focus_on.ErrorFragment;
import com.niming.weipa.p298ui.focus_on.FocusOnChildLongVideoFragment;
import com.niming.weipa.p298ui.focus_on.FocusOnChildShortVideoFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FocusOnChildAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\u0006\u0010\n\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\tH\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\""}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/FocusOnChildAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "tabTitle", "", "", "fm", "Landroidx/fragment/app/FragmentManager;", "(Ljava/util/List;Landroidx/fragment/app/FragmentManager;)V", "currentFragment", "", "getCurrentFragment", "()Ljava/lang/Object;", "setCurrentFragment", "(Ljava/lang/Object;)V", "position", "", "getPosition", "()I", "setPosition", "(I)V", "getTabTitle", "()Ljava/util/List;", "setTabTitle", "(Ljava/util/List;)V", "getCount", "Landroidx/fragment/app/Fragment;", "getItem", "getPageTitle", "", "setPrimaryItem", "", "container", "Landroid/view/ViewGroup;", "object", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.k  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FocusOnChildAdapter extends FragmentStatePagerAdapter {
    @NotNull

    /* renamed from: e */
    public Object f30105e;

    /* renamed from: f */
    private int f30106f;
    @NotNull

    /* renamed from: g */
    private List<String> f30107g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusOnChildAdapter(@NotNull List<String> tabTitle, @Nullable FragmentManager gVar) {
        super(gVar);
        Intrinsics.checkParameterIsNotNull(tabTitle, "tabTitle");
        if (gVar == null) {
            Intrinsics.throwNpe();
        }
        this.f30107g = tabTitle;
        this.f30106f = -1;
    }

    /* renamed from: a */
    public final void m10089a(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f30107g = list;
    }

    @NotNull
    /* renamed from: g */
    public final List<String> m10082g() {
        return this.f30107g;
    }

    /* renamed from: b */
    public final void m10086b(@NotNull Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "<set-?>");
        this.f30105e = obj;
    }

    @NotNull
    /* renamed from: d */
    public final Object m10085d() {
        Object obj = this.f30105e;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
        }
        return obj;
    }

    /* renamed from: b */
    public final void m10088b(int i) {
        this.f30106f = i;
    }

    /* renamed from: e */
    public final int m10084e() {
        return this.f30106f;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    @NotNull
    /* renamed from: a */
    public Fragment mo6675a(int i) {
        switch (i) {
            case 0:
                return FocusOnChildLongVideoFragment.f30214j.m9894a();
            case 1:
                return FocusOnChildShortVideoFragment.f30217j.m9885a();
            default:
                return ErrorFragment.f30194j.m9940a();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f30107g.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    /* renamed from: c */
    public CharSequence mo6889c(int i) {
        return this.f30107g.get(i);
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo10087b(@NotNull ViewGroup container, int i, @NotNull Object object) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(object, "object");
        super.mo10087b(container, i, object);
        this.f30105e = object;
        this.f30106f = i;
    }

    @NotNull
    /* renamed from: f */
    public final Fragment m10083f() {
        switch (this.f30106f) {
            case 0:
                Object obj = this.f30105e;
                if (obj == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
                }
                if (obj != null) {
                    return (FocusOnChildShortVideoFragment) obj;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildShortVideoFragment");
            case 1:
                Object obj2 = this.f30105e;
                if (obj2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
                }
                if (obj2 != null) {
                    return (FocusOnChildLongVideoFragment) obj2;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildLongVideoFragment");
            default:
                Object obj3 = this.f30105e;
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
