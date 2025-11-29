package com.chad.library.adapter.base.binder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseItemBinder.kt */
/* loaded from: classes.dex */
public abstract class BaseItemBinder<T, VH extends BaseViewHolder> {

    /* renamed from: a */
    public final Lazy f12457a = LazyJVM.m4424a(LazyThreadSafetyMode.NONE, BaseItemBinder$clickViewIds$2.f12460b);

    /* renamed from: b */
    public final Lazy f12458b = LazyJVM.m4424a(LazyThreadSafetyMode.NONE, BaseItemBinder$longClickViewIds$2.f12461b);
    @Nullable

    /* renamed from: c */
    public Context f12459c;

    @NotNull
    /* renamed from: a */
    public abstract VH mo31906a(@NotNull ViewGroup viewGroup, int i);

    /* renamed from: a */
    public final void m31922a(@Nullable Context context) {
        this.f12459c = context;
    }

    /* renamed from: a */
    public void m31920a(@NotNull VH holder, @NotNull View view, T t, int i) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(view, "view");
    }

    /* renamed from: a */
    public abstract void m31919a(@NotNull VH vh, T t);

    /* renamed from: a */
    public void m31918a(@NotNull VH holder, T t, @NotNull List<? extends Object> payloads) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(payloads, "payloads");
    }

    /* renamed from: a */
    public boolean m31921a(@NotNull VH holder) {
        Intrinsics.m3921d(holder, "holder");
        return false;
    }

    @NotNull
    /* renamed from: b */
    public final ArrayList<Integer> m31917b() {
        return m31911d();
    }

    /* renamed from: b */
    public void m31916b(@NotNull VH holder) {
        Intrinsics.m3921d(holder, "holder");
    }

    /* renamed from: b */
    public boolean m31915b(@NotNull VH holder, @NotNull View view, T t, int i) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(view, "view");
        return false;
    }

    /* renamed from: c */
    public final ArrayList<Integer> m31914c() {
        return (ArrayList) this.f12457a.getValue();
    }

    /* renamed from: c */
    public void m31913c(@NotNull VH holder) {
        Intrinsics.m3921d(holder, "holder");
    }

    /* renamed from: c */
    public void m31912c(@NotNull VH holder, @NotNull View view, T t, int i) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(view, "view");
    }

    /* renamed from: d */
    public final ArrayList<Integer> m31911d() {
        return (ArrayList) this.f12458b.getValue();
    }

    /* renamed from: d */
    public boolean m31910d(@NotNull VH holder, @NotNull View view, T t, int i) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(view, "view");
        return false;
    }

    @NotNull
    /* renamed from: a */
    public final ArrayList<Integer> m31923a() {
        return m31914c();
    }
}
