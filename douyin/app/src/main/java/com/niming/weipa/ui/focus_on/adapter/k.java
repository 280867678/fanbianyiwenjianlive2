package com.niming.weipa.ui.focus_on.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import com.niming.weipa.ui.focus_on.e;
import com.niming.weipa.ui.focus_on.i;
import com.niming.weipa.ui.focus_on.j;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FocusOnChildAdapter.kt */
/* loaded from: classes2.dex */
public final class k extends l {
    @NotNull
    public Object o;
    private int p;
    @NotNull
    private List<String> q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull List<String> tabTitle, @Nullable g gVar) {
        super(gVar);
        Intrinsics.checkParameterIsNotNull(tabTitle, "tabTitle");
        if (gVar == null) {
            Intrinsics.throwNpe();
        }
        this.q = tabTitle;
        this.p = -1;
    }

    public final void a(@NotNull List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.q = list;
    }

    public final void b(@NotNull Object obj) {
        Intrinsics.checkParameterIsNotNull(obj, "<set-?>");
        this.o = obj;
    }

    @Override // androidx.fragment.app.l
    @NotNull
    public Fragment c(int i) {
        if (i == 0) {
            return i.E0.a();
        }
        if (i != 1) {
            return e.C0.a();
        }
        return j.E0.a();
    }

    @NotNull
    /* renamed from: d  reason: collision with other method in class */
    public final Object m6d() {
        Object obj = this.o;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
        }
        return obj;
    }

    public final int e() {
        return this.p;
    }

    @NotNull
    public final List<String> f() {
        return this.q;
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.q.size();
    }

    @Override // androidx.fragment.app.l, androidx.viewpager.widget.a
    public void b(@NotNull ViewGroup container, int i, @NotNull Object object) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(object, "object");
        super.b(container, i, object);
        this.o = object;
        this.p = i;
    }

    public final void d(int i) {
        this.p = i;
    }

    @Override // androidx.viewpager.widget.a
    @Nullable
    public CharSequence a(int i) {
        return this.q.get(i);
    }

    @NotNull
    public final Fragment d() {
        int i = this.p;
        if (i == 0) {
            Object obj = this.o;
            if (obj == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
            }
            if (obj != null) {
                return (j) obj;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildShortVideoFragment");
        } else if (i != 1) {
            Object obj2 = this.o;
            if (obj2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
            }
            if (obj2 != null) {
                return (j) obj2;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildShortVideoFragment");
        } else {
            Object obj3 = this.o;
            if (obj3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
            }
            if (obj3 != null) {
                return (i) obj3;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.FocusOnChildLongVideoFragment");
        }
    }
}
