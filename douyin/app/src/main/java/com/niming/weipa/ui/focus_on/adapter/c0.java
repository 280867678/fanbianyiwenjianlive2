package com.niming.weipa.ui.focus_on.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.ui.discovered.b.d;
import com.niming.weipa.ui.discovered.b.f;
import com.niming.weipa.ui.focus_on.x;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoTabChildAdapter.kt */
/* loaded from: classes2.dex */
public final class c0 extends l {
    @NotNull
    private List<? extends LabelModel> o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(@NotNull List<? extends LabelModel> tabTitle, @Nullable g gVar) {
        super(gVar);
        Intrinsics.checkParameterIsNotNull(tabTitle, "tabTitle");
        if (gVar == null) {
            Intrinsics.throwNpe();
        }
        this.o = tabTitle;
    }

    public final void a(@NotNull List<? extends LabelModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.o = list;
    }

    @Override // androidx.fragment.app.l
    @NotNull
    public Fragment c(int i) {
        if (i == 0) {
            return x.F0.a();
        }
        if (i != 1) {
            return d.G0.a(String.valueOf(((LabelModel) this.o.get(i)).getId()), "");
        }
        return f.D0.a();
    }

    @NotNull
    public final List<LabelModel> d() {
        return this.o;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.o.size();
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public CharSequence a(int i) {
        return ((LabelModel) this.o.get(i)).getTitle();
    }
}
