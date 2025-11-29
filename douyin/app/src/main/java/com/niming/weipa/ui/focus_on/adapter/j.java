package com.niming.weipa.ui.focus_on.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.ui.focus_on.c0;
import com.niming.weipa.ui.focus_on.y;
import com.niming.weipa.ui.game.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FocusOnAdapter.kt */
/* loaded from: classes2.dex */
public final class j extends l {
    @NotNull
    private List<? extends TabListModel> o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull List<? extends TabListModel> tabTitle, @Nullable g gVar) {
        super(gVar);
        Intrinsics.checkParameterIsNotNull(tabTitle, "tabTitle");
        if (gVar == null) {
            Intrinsics.throwNpe();
        }
        this.o = tabTitle;
    }

    public final void a(@NotNull List<? extends TabListModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.o = list;
    }

    @Override // androidx.fragment.app.l
    @NotNull
    public Fragment c(int i) {
        if (i == 0) {
            return y.F0.a();
        }
        if (((TabListModel) this.o.get(i)).getType() == 3) {
            return a.C0312a.a(a.F0, false, 1, null);
        }
        return c0.Q0.a((TabListModel) this.o.get(i), false, true);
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
