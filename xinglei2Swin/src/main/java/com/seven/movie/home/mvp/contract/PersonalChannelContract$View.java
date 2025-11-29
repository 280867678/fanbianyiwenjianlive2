package com.seven.movie.home.mvp.contract;

import androidx.recyclerview.widget.RecyclerView;
import com.jess.arms.mvp.IView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\n"}, d2 = {"Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$View;", "Lcom/jess/arms/mvp/IView;", "getChannelMoreView", "Landroidx/recyclerview/widget/RecyclerView;", "getChannelView", "setEditText", "", "text", "", "setResetText", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface PersonalChannelContract$View extends IView {
    @NotNull
    RecyclerView getChannelMoreView();

    @NotNull
    RecyclerView getChannelView();

    void setEditText(@NotNull String str);

    void setResetText(@NotNull String str);
}
