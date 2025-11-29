package com.niming.weipa.f.b.b;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.base.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindAdapter.kt */
/* loaded from: classes2.dex */
public final class d extends l {
    @NotNull
    private List<? extends a> o;
    @NotNull
    private List<String> p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull List<? extends a> fragmentList, @NotNull List<String> titleList, @NotNull g fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(fragmentList, "fragmentList");
        Intrinsics.checkParameterIsNotNull(titleList, "titleList");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        this.o = fragmentList;
        this.p = titleList;
    }

    public final void a(@NotNull List<? extends a> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.o = list;
    }

    public final void b(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.p = list;
    }

    @Override // androidx.fragment.app.l
    @NotNull
    public Fragment c(int i) {
        return (Fragment) this.o.get(i);
    }

    @NotNull
    public final List<a> d() {
        return this.o;
    }

    @NotNull
    public final List<String> e() {
        return this.p;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.o.size();
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public CharSequence a(int i) {
        return this.p.get(i);
    }
}
