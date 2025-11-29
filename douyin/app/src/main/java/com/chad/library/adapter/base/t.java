package com.chad.library.adapter.base;

import androidx.annotation.LayoutRes;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.chad.library.adapter.base.z.c;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseSectionQuickAdapter.kt */
/* loaded from: classes.dex */
public abstract class t<T extends c, VH extends BaseViewHolder> extends c<T, VH> {
    private final int W0;

    @JvmOverloads
    public t(@LayoutRes int i) {
        this(i, null, 2, null);
    }

    public /* synthetic */ t(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void a(@NotNull VH holder, int i, @NotNull List<Object> payloads) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(payloads, "payloads");
        if (payloads.isEmpty()) {
            b((t<T, VH>) holder, i);
        } else if (holder.getItemViewType() == -99) {
            a((t<T, VH>) holder, (VH) ((c) getItem(i - s())), payloads);
        } else {
            super.a((t<T, VH>) holder, i, payloads);
        }
    }

    protected abstract void a(@NotNull VH vh, @NotNull T t);

    protected void a(@NotNull VH helper, @NotNull T item, @NotNull List<Object> payloads) {
        Intrinsics.checkParameterIsNotNull(helper, "helper");
        Intrinsics.checkParameterIsNotNull(item, "item");
        Intrinsics.checkParameterIsNotNull(payloads, "payloads");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void b(@NotNull VH holder, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        if (holder.getItemViewType() == -99) {
            a((t<T, VH>) holder, (VH) ((c) getItem(i - s())));
        } else {
            super.b((t<T, VH>) holder, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public boolean d(int i) {
        return super.d(i) || i == -99;
    }

    protected final void g(@LayoutRes int i) {
        b(-100, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        b((t<T, VH>) ((BaseViewHolder) a0Var), i);
    }

    @JvmOverloads
    public t(@LayoutRes int i, @Nullable List<T> list) {
        super(list);
        this.W0 = i;
        b(-99, this.W0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 a0Var, int i, List list) {
        a((t<T, VH>) ((BaseViewHolder) a0Var), i, (List<Object>) list);
    }

    public t(@LayoutRes int i, @LayoutRes int i2, @Nullable List<T> list) {
        this(i, list);
        g(i2);
    }

    public /* synthetic */ t(int i, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? null : list);
    }
}
