package com.niming.weipa.ui.vip.b;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.ui.focus_on.a;
import com.niming.weipa.ui.focus_on.c0;
import com.niming.weipa.ui.game.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipPagerAdapter.kt */
/* loaded from: classes2.dex */
public final class i extends l {
    @NotNull
    private List<? extends TabListModel> o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull List<? extends TabListModel> tabTitle, @NotNull g fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(tabTitle, "tabTitle");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        this.o = tabTitle;
    }

    public final void a(@NotNull List<? extends TabListModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.o = list;
    }

    @Override // androidx.fragment.app.l
    @NotNull
    public Fragment c(int i) {
        if (i == 2) {
            return a.f1.a(false);
        }
        if (((TabListModel) this.o.get(i)).getType() == 2) {
            return a.C0312a.a(com.niming.weipa.ui.game.a.F0, false, 1, null);
        }
        return c0.Q0.a((TabListModel) this.o.get(i), true, false);
    }

    @NotNull
    public final List<TabListModel> d() {
        return this.o;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.o.size();
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public CharSequence a(int i) {
        return ((TabListModel) this.o.get(i)).getTitle();
    }
}
