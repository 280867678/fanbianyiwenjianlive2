package com.seven.movie.community.mvp.contract;

import androidx.fragment.app.Fragment;
import com.jess.arms.mvp.IView;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H&¨\u0006\t"}, d2 = {"Lcom/seven/movie/community/mvp/contract/MyInvestContract$View;", "Lcom/jess/arms/mvp/IView;", "initViewPager", "", "fragments", "", "Landroidx/fragment/app/Fragment;", "titles", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface MyInvestContract$View extends IView {
    void initViewPager(@NotNull List<? extends Fragment> list, @NotNull List<String> list2);
}
