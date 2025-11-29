package com.niming.weipa.ui.profile.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.ui.focus_on.e;
import com.niming.weipa.ui.profile.n;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WorkManagerPagerAdapter.kt */
/* loaded from: classes2.dex */
public final class r extends l {
    @NotNull
    private ArrayList<String> o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(@NotNull g fragmentManager, @NotNull ArrayList<String> titleList) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        Intrinsics.checkParameterIsNotNull(titleList, "titleList");
        this.o = titleList;
    }

    public final void a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.o = arrayList;
    }

    @Override // androidx.fragment.app.l
    @NotNull
    public Fragment c(int i) {
        if (i == 0) {
            return n.E0.a(-1);
        }
        if (i == 1) {
            return n.E0.a(1);
        }
        if (i == 2) {
            return n.E0.a(0);
        }
        if (i != 3) {
            return e.C0.a();
        }
        return n.E0.a(2);
    }

    @NotNull
    public final ArrayList<String> d() {
        return this.o;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.o.size();
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public CharSequence a(int i) {
        return this.o.get(i);
    }
}
