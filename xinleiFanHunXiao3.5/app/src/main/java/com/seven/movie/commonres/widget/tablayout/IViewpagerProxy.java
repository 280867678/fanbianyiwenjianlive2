package com.seven.movie.commonres.widget.tablayout;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0001H&J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H&¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/commonres/widget/tablayout/IViewpagerProxy;", "", "getAdapter", "getAdapterProxy", "Lcom/seven/movie/commonres/widget/tablayout/PagerAdapterProxy;", "getCurrentItem", "", "setCurrentItem", "", "position", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface IViewpagerProxy {
    @Nullable
    Object getAdapter();

    @NotNull
    PagerAdapterProxy getAdapterProxy();

    int getCurrentItem();

    void setCurrentItem(int i);
}
