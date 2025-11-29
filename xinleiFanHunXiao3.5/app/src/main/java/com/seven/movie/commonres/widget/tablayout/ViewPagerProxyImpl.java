package com.seven.movie.commonres.widget.tablayout;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/commonres/widget/tablayout/ViewPagerProxyImpl;", "Lcom/seven/movie/commonres/widget/tablayout/IViewpagerProxy;", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "(Landroidx/viewpager/widget/ViewPager;)V", "Landroidx/viewpager2/widget/ViewPager2;", "(Landroidx/viewpager2/widget/ViewPager2;)V", "pagerAdapterProxy", "Lcom/seven/movie/commonres/widget/tablayout/PagerAdapterProxy;", "viewPager2", "viewPagerType", "", "getViewPagerType", "()Ljava/lang/Integer;", "setViewPagerType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAdapter", "", "getAdapterProxy", "getCurrentItem", "setCurrentItem", "", "position", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class ViewPagerProxyImpl implements IViewpagerProxy {
    private PagerAdapterProxy pagerAdapterProxy;
    private ViewPager viewPager;
    private ViewPager2 viewPager2;
    @Nullable
    private Integer viewPagerType;

    @Nullable
    public final Integer getViewPagerType() {
        return this.viewPagerType;
    }

    public final void setViewPagerType(@Nullable Integer num) {
        this.viewPagerType = num;
    }

    public ViewPagerProxyImpl(@NotNull ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.viewPagerType = 0;
        this.viewPager = viewPager;
        this.viewPagerType = 0;
        if (viewPager.getAdapter() instanceof PagerAdapter) {
            PagerAdapter adapter = viewPager.getAdapter();
            Intrinsics.checkNotNull(adapter);
            Intrinsics.checkNotNullExpressionValue(adapter, "viewPager.adapter!!");
            this.pagerAdapterProxy = new PagerAdapterProxy(adapter);
            return;
        }
        throw new IllegalStateException("the viewpager adapter must be instance of PagerAdapter");
    }

    public ViewPagerProxyImpl(@NotNull ViewPager2 viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.viewPagerType = 0;
        this.viewPager2 = viewPager;
        this.viewPagerType = 1;
        if (viewPager.getAdapter() instanceof PagerAdapter2) {
            RecyclerView.Adapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                this.pagerAdapterProxy = new PagerAdapterProxy((PagerAdapter2) adapter);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonres.widget.tablayout.PagerAdapter2");
        }
        throw new IllegalStateException("the viewpager2 adapter must be instance of PagerAdapter2");
    }

    @Override // com.seven.movie.commonres.widget.tablayout.IViewpagerProxy
    @NotNull
    public PagerAdapterProxy getAdapterProxy() {
        return this.pagerAdapterProxy;
    }

    @Override // com.seven.movie.commonres.widget.tablayout.IViewpagerProxy
    public int getCurrentItem() {
        Integer num = this.viewPagerType;
        if (num != null && num.intValue() == 0) {
            ViewPager viewPager = this.viewPager;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            }
            return viewPager.getCurrentItem();
        } else if (num == null || num.intValue() != 1) {
            return 0;
        } else {
            ViewPager2 viewPager2 = this.viewPager2;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
            }
            return viewPager2.getCurrentItem();
        }
    }

    @Override // com.seven.movie.commonres.widget.tablayout.IViewpagerProxy
    public void setCurrentItem(int i) {
        boolean z = Math.abs(getCurrentItem() - i) < 3;
        Integer num = this.viewPagerType;
        if (num != null && num.intValue() == 0) {
            ViewPager viewPager = this.viewPager;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            }
            viewPager.setCurrentItem(i, z);
        } else if (num != null && num.intValue() == 1) {
            ViewPager2 viewPager2 = this.viewPager2;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
            }
            viewPager2.setCurrentItem(i, z);
        }
    }

    @Override // com.seven.movie.commonres.widget.tablayout.IViewpagerProxy
    @Nullable
    public Object getAdapter() {
        Integer num = this.viewPagerType;
        if (num != null && num.intValue() == 0) {
            ViewPager viewPager = this.viewPager;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            }
            return viewPager.getAdapter();
        } else if (num == null || num.intValue() != 1) {
            return null;
        } else {
            ViewPager2 viewPager2 = this.viewPager2;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager2");
            }
            return viewPager2.getAdapter();
        }
    }
}
