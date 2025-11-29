package com.niming.weipa.ui.main.c;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoAdapter.kt */
/* loaded from: classes2.dex */
public final class a extends l {
    @NotNull
    private List<? extends Fragment> o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@Nullable g gVar, @NotNull List<? extends Fragment> data) {
        super(gVar);
        Intrinsics.checkParameterIsNotNull(data, "data");
        if (gVar == null) {
            Intrinsics.throwNpe();
        }
        this.o = data;
    }

    public final void a(@NotNull List<? extends Fragment> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.o = list;
    }

    @Override // androidx.fragment.app.l
    @NotNull
    public Fragment c(int i) {
        return (Fragment) this.o.get(i);
    }

    @NotNull
    public final List<Fragment> d() {
        return this.o;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.o.size();
    }
}
