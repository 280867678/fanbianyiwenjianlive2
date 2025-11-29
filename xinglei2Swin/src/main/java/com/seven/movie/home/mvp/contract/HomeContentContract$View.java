package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import java.util.LinkedList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/home/mvp/contract/HomeContentContract$View;", "Lcom/jess/arms/mvp/IView;", "setContentData", "", "contentTypeItemLinkedList", "Ljava/util/LinkedList;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface HomeContentContract$View extends IView {
    void setContentData(@NotNull LinkedList<MultiTypeItem> linkedList);
}
