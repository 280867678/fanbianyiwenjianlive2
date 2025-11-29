package com.chad.library.adapter.base;

import androidx.annotation.LayoutRes;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.entity.SectionEntity;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseSectionQuickAdapter.kt */
/* loaded from: classes.dex */
public abstract class BaseSectionQuickAdapter<T extends SectionEntity, VH extends BaseViewHolder> extends BaseMultiItemQuickAdapter<T, VH> {

    /* renamed from: G */
    public final int f12452G;

    @JvmOverloads
    public BaseSectionQuickAdapter(@LayoutRes int i, @Nullable List<T> list) {
        super(list);
        this.f12452G = i;
        m32014e(-99, this.f12452G);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo31930a(RecyclerView.ViewHolder viewHolder, int i, List list) {
        mo31929a((BaseSectionQuickAdapter<T, VH>) ((BaseViewHolder) viewHolder), i, (List<Object>) list);
    }

    /* renamed from: a */
    public abstract void mo9223a(@NotNull VH vh, @NotNull T t);

    /* renamed from: a */
    public void m31928a(@NotNull VH helper, @NotNull T item, @NotNull List<Object> payloads) {
        Intrinsics.m3921d(helper, "helper");
        Intrinsics.m3921d(item, "item");
        Intrinsics.m3921d(payloads, "payloads");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo8886b(RecyclerView.ViewHolder viewHolder, int i) {
        mo31927b((BaseSectionQuickAdapter<T, VH>) ((BaseViewHolder) viewHolder), i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: j */
    public boolean mo31926j(int i) {
        return super.mo31926j(i) || i == -99;
    }

    /* renamed from: l */
    public final void m31925l(@LayoutRes int i) {
        m32014e(-100, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo31929a(@NotNull VH holder, int i, @NotNull List<Object> payloads) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(payloads, "payloads");
        if (payloads.isEmpty()) {
            mo31927b((BaseSectionQuickAdapter<T, VH>) holder, i);
        } else if (holder.getItemViewType() == -99) {
            m31928a((BaseSectionQuickAdapter<T, VH>) holder, (VH) ((SectionEntity) m31955h(i - m31946o())), payloads);
        } else {
            super.mo31929a((BaseSectionQuickAdapter<T, VH>) holder, i, payloads);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b */
    public void mo31927b(@NotNull VH holder, int i) {
        Intrinsics.m3921d(holder, "holder");
        if (holder.getItemViewType() == -99) {
            mo9223a((BaseSectionQuickAdapter<T, VH>) holder, (VH) ((SectionEntity) m31955h(i - m31946o())));
        } else {
            super.mo31927b((BaseSectionQuickAdapter<T, VH>) holder, i);
        }
    }

    public BaseSectionQuickAdapter(@LayoutRes int i, @LayoutRes int i2, @Nullable List<T> list) {
        this(i, list);
        m31925l(i2);
    }

    public /* synthetic */ BaseSectionQuickAdapter(int i, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? null : list);
    }
}
