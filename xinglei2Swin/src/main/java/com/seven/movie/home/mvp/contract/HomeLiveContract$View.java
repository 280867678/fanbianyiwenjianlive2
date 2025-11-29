package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/home/mvp/contract/HomeLiveContract$View;", "Lcom/jess/arms/mvp/IView;", "setLiveList", "", "it", "", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface HomeLiveContract$View extends IView {
    @NotNull
    Object setLiveList(@NotNull List<MultiTypeItem> list);
}
