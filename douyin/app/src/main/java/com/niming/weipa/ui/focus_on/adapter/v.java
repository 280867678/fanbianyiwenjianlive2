package com.niming.weipa.ui.focus_on.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.model.LouFengDetailModel;
import com.niming.weipa.ui.focus_on.r;
import com.niming.weipa.ui.focus_on.s;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailServiceAdapter.kt */
/* loaded from: classes2.dex */
public final class v extends l {
    @NotNull
    private LouFengDetailModel o;
    @NotNull
    private List<String> p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NotNull LouFengDetailModel data, @NotNull List<String> titleList, @NotNull g fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(titleList, "titleList");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        this.o = data;
        this.p = titleList;
    }

    public final void a(@NotNull LouFengDetailModel louFengDetailModel) {
        Intrinsics.checkParameterIsNotNull(louFengDetailModel, "<set-?>");
        this.o = louFengDetailModel;
    }

    @Override // androidx.fragment.app.l
    @NotNull
    public Fragment c(int i) {
        if (i == 0) {
            return s.F0.a(this.o);
        }
        return r.F0.a(this.o);
    }

    @NotNull
    public final LouFengDetailModel d() {
        return this.o;
    }

    @NotNull
    public final List<String> e() {
        return this.p;
    }

    public final void a(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.p = list;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.p.size();
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public CharSequence a(int i) {
        return this.p.get(i);
    }
}
