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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J[\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062K\u0010\u0007\u001aG\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000f0\bJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013¨\u0006\u0014"}, m3940d2 = {"Lcom/lxj/easyadapter/WrapperUtils;", "", "()V", "onAttachedToRecyclerView", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "fn", "Lkotlin/Function3;", "Landroidx/recyclerview/widget/GridLayoutManager;", "Lkotlin/ParameterName;", "name", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "oldLookup", "", "position", "setFullSpan", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "easy-adapter_release"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.lxj.easyadapter.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class WrapperUtils {

    /* renamed from: a */
    public static final WrapperUtils f27694a = new WrapperUtils();

    private WrapperUtils() {
    }

    /* renamed from: a */
    public final void m13251a(@NotNull RecyclerView recyclerView, @NotNull Function3<? super GridLayoutManager, ? super GridLayoutManager.AbstractC0916b, ? super Integer, Integer> fn) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        Intrinsics.checkParameterIsNotNull(fn, "fn");
        RecyclerView.AbstractC0938f layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.m36811a(new C4873a(fn, layoutManager, gridLayoutManager.m36817a()));
            gridLayoutManager.m36815a(gridLayoutManager.m36804b());
        }
    }

    /* compiled from: WrapperUtils.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/lxj/easyadapter/WrapperUtils$onAttachedToRecyclerView$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "easy-adapter_release"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.g$a */
    /* loaded from: classes2.dex */
    public static final class C4873a extends GridLayoutManager.AbstractC0916b {

        /* renamed from: c */
        final /* synthetic */ Function3 f27695c;

        /* renamed from: d */
        final /* synthetic */ RecyclerView.AbstractC0938f f27696d;

        /* renamed from: e */
        final /* synthetic */ GridLayoutManager.AbstractC0916b f27697e;

        C4873a(Function3 function3, RecyclerView.AbstractC0938f fVar, GridLayoutManager.AbstractC0916b bVar) {
            this.f27695c = function3;
            this.f27696d = fVar;
            this.f27697e = bVar;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0916b
        /* renamed from: a */
        public int mo7704a(int i) {
            Function3 function3 = this.f27695c;
            RecyclerView.AbstractC0938f fVar = this.f27696d;
            GridLayoutManager.AbstractC0916b spanSizeLookup = this.f27697e;
            Intrinsics.checkExpressionValueIsNotNull(spanSizeLookup, "spanSizeLookup");
            return ((Number) function3.invoke(fVar, spanSizeLookup, Integer.valueOf(i))).intValue();
        }
    }

    /* renamed from: a */
    public final void m13252a(@NotNull RecyclerView.AbstractC0959t holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        View view = holder.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).m36549a(true);
        }
    }
}
