package com.lxj.easyadapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WrapperUtils.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J[\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062K\u0010\u0007\u001aG\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000f0\bJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013¨\u0006\u0014"}, m3936d2 = {"Lcom/lxj/easyadapter/WrapperUtils;", "", "()V", "onAttachedToRecyclerView", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "fn", "Lkotlin/Function3;", "Landroidx/recyclerview/widget/GridLayoutManager;", "Lkotlin/ParameterName;", "name", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "oldLookup", "", "position", "setFullSpan", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "easy-adapter_release"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.lxj.easyadapter.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class WrapperUtils {

    /* renamed from: a */
    public static final WrapperUtils f25510a = new WrapperUtils();

    private WrapperUtils() {
    }

    /* renamed from: a */
    public final void m10849a(@NotNull RecyclerView recyclerView, @NotNull Function3<? super GridLayoutManager, ? super GridLayoutManager.AbstractC0790b, ? super Integer, Integer> fn) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        Intrinsics.checkParameterIsNotNull(fn, "fn");
        RecyclerView.AbstractC0811g layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.m33114a(new C4484a(fn, layoutManager, gridLayoutManager.m33106b()));
            gridLayoutManager.m33118a(gridLayoutManager.m33103c());
        }
    }

    /* compiled from: WrapperUtils.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3936d2 = {"com/lxj/easyadapter/WrapperUtils$onAttachedToRecyclerView$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "easy-adapter_release"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.g$a */
    /* loaded from: classes2.dex */
    public static final class C4484a extends GridLayoutManager.AbstractC0790b {

        /* renamed from: b */
        final /* synthetic */ Function3 f25511b;

        /* renamed from: c */
        final /* synthetic */ RecyclerView.AbstractC0811g f25512c;

        /* renamed from: d */
        final /* synthetic */ GridLayoutManager.AbstractC0790b f25513d;

        C4484a(Function3 function3, RecyclerView.AbstractC0811g gVar, GridLayoutManager.AbstractC0790b bVar) {
            this.f25511b = function3;
            this.f25512c = gVar;
            this.f25513d = bVar;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0790b
        /* renamed from: a */
        public int mo9814a(int i) {
            Function3 function3 = this.f25511b;
            RecyclerView.AbstractC0811g gVar = this.f25512c;
            GridLayoutManager.AbstractC0790b spanSizeLookup = this.f25513d;
            Intrinsics.checkExpressionValueIsNotNull(spanSizeLookup, "spanSizeLookup");
            return ((Number) function3.invoke(gVar, spanSizeLookup, Integer.valueOf(i))).intValue();
        }
    }

    /* renamed from: a */
    public final void m10850a(@NotNull RecyclerView.AbstractC0832u holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        View view = holder.f6243a;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).m32475a(true);
        }
    }
}
