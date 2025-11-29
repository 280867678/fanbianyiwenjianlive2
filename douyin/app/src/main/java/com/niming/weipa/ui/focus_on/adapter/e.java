package com.niming.weipa.ui.focus_on.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.ui.focus_on.d0;
import com.niming.weipa.ui.focus_on.e0;
import com.niming.weipa.ui.focus_on.t;
import com.niming.weipa.ui.game.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DateAdapter.kt */
/* loaded from: classes2.dex */
public final class e extends l {
    @NotNull
    private List<? extends TabListModel> o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull g fragmentManager, @NotNull List<? extends TabListModel> titles) {
        super(fragmentManager);
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        Intrinsics.checkParameterIsNotNull(titles, "titles");
        this.o = titles;
    }

    public final void a(@NotNull List<? extends TabListModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.o = list;
    }

    @Override // androidx.fragment.app.l
    @NotNull
    public Fragment c(int i) {
        if (i == 0) {
            return d0.D0.a();
        }
        if (i == 1) {
            return t.a.a(t.I0, false, 1, null);
        }
        if (i == 2) {
            return t.I0.a(true);
        }
        if (((TabListModel) this.o.get(i)).getType() == 2) {
            return a.C0312a.a(a.F0, false, 1, null);
        }
        e0.a aVar = e0.D0;
        String url = ((TabListModel) this.o.get(i)).getUrl();
        Intrinsics.checkExpressionValueIsNotNull(url, "titles[position].url");
        return aVar.a(url);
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
