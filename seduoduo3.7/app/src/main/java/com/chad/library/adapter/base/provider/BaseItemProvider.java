package com.chad.library.adapter.base.provider;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.util.AdapterUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseItemProvider.kt */
/* loaded from: classes.dex */
public abstract class BaseItemProvider<T> {
    @NotNull

    /* renamed from: a */
    public Context f12532a;

    /* renamed from: b */
    public final Lazy f12533b = LazyJVM.m4424a(LazyThreadSafetyMode.NONE, BaseItemProvider$clickViewIds$2.f12535b);

    /* renamed from: c */
    public final Lazy f12534c = LazyJVM.m4424a(LazyThreadSafetyMode.NONE, BaseItemProvider$longClickViewIds$2.f12536b);

    /* renamed from: a */
    public final void m31802a(@NotNull Context context) {
        Intrinsics.m3921d(context, "<set-?>");
        this.f12532a = context;
    }

    /* renamed from: a */
    public void m31800a(@NotNull BaseViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
    }

    /* renamed from: a */
    public void m31799a(@NotNull BaseViewHolder viewHolder, int i) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
    }

    /* renamed from: a */
    public void m31798a(@NotNull BaseViewHolder helper, @NotNull View view, T t, int i) {
        Intrinsics.m3921d(helper, "helper");
        Intrinsics.m3921d(view, "view");
    }

    /* renamed from: a */
    public abstract void m31797a(@NotNull BaseViewHolder baseViewHolder, T t);

    /* renamed from: a */
    public void m31796a(@NotNull BaseViewHolder helper, T t, @NotNull List<? extends Object> payloads) {
        Intrinsics.m3921d(helper, "helper");
        Intrinsics.m3921d(payloads, "payloads");
    }

    @NotNull
    /* renamed from: b */
    public final ArrayList<Integer> m31795b() {
        return m31788e();
    }

    /* renamed from: b */
    public void m31794b(@NotNull BaseViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
    }

    /* renamed from: b */
    public boolean m31793b(@NotNull BaseViewHolder helper, @NotNull View view, T t, int i) {
        Intrinsics.m3921d(helper, "helper");
        Intrinsics.m3921d(view, "view");
        return false;
    }

    /* renamed from: c */
    public final ArrayList<Integer> m31792c() {
        return (ArrayList) this.f12533b.getValue();
    }

    /* renamed from: c */
    public void m31791c(@NotNull BaseViewHolder helper, @NotNull View view, T t, int i) {
        Intrinsics.m3921d(helper, "helper");
        Intrinsics.m3921d(view, "view");
    }

    @LayoutRes
    /* renamed from: d */
    public abstract int m31790d();

    /* renamed from: d */
    public boolean m31789d(@NotNull BaseViewHolder helper, @NotNull View view, T t, int i) {
        Intrinsics.m3921d(helper, "helper");
        Intrinsics.m3921d(view, "view");
        return false;
    }

    /* renamed from: e */
    public final ArrayList<Integer> m31788e() {
        return (ArrayList) this.f12534c.getValue();
    }

    @NotNull
    /* renamed from: a */
    public BaseViewHolder m31801a(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3921d(parent, "parent");
        return new BaseViewHolder(AdapterUtils.m31787a(parent, m31790d()));
    }

    @NotNull
    /* renamed from: a */
    public final ArrayList<Integer> m31803a() {
        return m31792c();
    }
}
