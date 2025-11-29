package com.seven.movie.commonres.widget.tablayout;

import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.viewpager.widget.PagerAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0007R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/commonres/widget/tablayout/PagerAdapterProxy;", "", "adapter", "Landroidx/viewpager/widget/PagerAdapter;", "(Landroidx/viewpager/widget/PagerAdapter;)V", "adapter2", "Lcom/seven/movie/commonres/widget/tablayout/PagerAdapter2;", "(Lcom/seven/movie/commonres/widget/tablayout/PagerAdapter2;)V", "getAdapter", "()Landroidx/viewpager/widget/PagerAdapter;", "setAdapter", "getAdapter2", "()Lcom/seven/movie/commonres/widget/tablayout/PagerAdapter2;", "setAdapter2", "adapterType", "", "getAdapterType", "()Ljava/lang/Integer;", "setAdapterType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCount", "getPageTitle", "", "position", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PagerAdapterProxy {
    @Nullable
    private PagerAdapter adapter;
    @Nullable
    private PagerAdapter2 adapter2;
    @Nullable
    private Integer adapterType;

    @Nullable
    public final PagerAdapter getAdapter() {
        return this.adapter;
    }

    public final void setAdapter(@Nullable PagerAdapter pagerAdapter) {
        this.adapter = pagerAdapter;
    }

    @Nullable
    public final PagerAdapter2 getAdapter2() {
        return this.adapter2;
    }

    public final void setAdapter2(@Nullable PagerAdapter2 pagerAdapter2) {
        this.adapter2 = pagerAdapter2;
    }

    @Nullable
    public final Integer getAdapterType() {
        return this.adapterType;
    }

    public final void setAdapterType(@Nullable Integer num) {
        this.adapterType = num;
    }

    public PagerAdapterProxy(@NotNull PagerAdapter pagerAdapter) {
        Intrinsics.checkNotNullParameter(pagerAdapter, "adapter");
        Integer valueOf = Integer.valueOf(0);
        this.adapterType = valueOf;
        this.adapter = pagerAdapter;
        this.adapterType = valueOf;
    }

    public PagerAdapterProxy(@NotNull PagerAdapter2 pagerAdapter2) {
        Intrinsics.checkNotNullParameter(pagerAdapter2, "adapter2");
        this.adapterType = Integer.valueOf(0);
        this.adapter2 = pagerAdapter2;
        this.adapterType = Integer.valueOf(1);
    }

    public final int getCount() {
        Integer num = this.adapterType;
        if (num != null) {
            if (num.intValue() == 0) {
                PagerAdapter pagerAdapter = this.adapter;
                if (pagerAdapter != null) {
                    return pagerAdapter.getCount();
                }
                return 0;
            }
        }
        if (num == null) {
            return 0;
        }
        if (num.intValue() != 1) {
            return 0;
        }
        Adapter adapter = this.adapter2;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    @NotNull
    public final CharSequence getPageTitle(int i) {
        Integer num = this.adapterType;
        CharSequence charSequence = "";
        if (num != null) {
            if (num.intValue() == 0) {
                PagerAdapter pagerAdapter = this.adapter;
                if (pagerAdapter != null) {
                    i = pagerAdapter.getPageTitle(i);
                    if (i != 0) {
                        charSequence = i;
                    }
                }
                Intrinsics.checkNotNullExpressionValue(charSequence, "adapter?.getPageTitle(position) ?: \"\"");
                return charSequence;
            }
        }
        if (num == null) {
            return charSequence;
        }
        if (num.intValue() != 1) {
            return charSequence;
        }
        PagerAdapter2 pagerAdapter2 = this.adapter2;
        if (pagerAdapter2 == null) {
            return charSequence;
        }
        i = pagerAdapter2.getPageTitle(i);
        return i != 0 ? i : charSequence;
    }
}
