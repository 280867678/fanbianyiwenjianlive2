package com.seven.movie.community.mvp.contract;

import com.jess.arms.mvp.IView;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\tH&J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH&¨\u0006\r"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityPageContract$View;", "Lcom/jess/arms/mvp/IView;", "dismissFilterView", "", "setFilterText", "text", "", "setMarqueeData", "listName", "", "setResultPosts", "data", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface CommunityPageContract$View extends IView {
    void dismissFilterView();

    void setFilterText(@NotNull String str);

    void setMarqueeData(@Nullable List<String> list);

    void setResultPosts(@NotNull List<Integer> list);
}
