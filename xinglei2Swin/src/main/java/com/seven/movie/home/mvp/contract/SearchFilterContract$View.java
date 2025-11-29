package com.seven.movie.home.mvp.contract;

import com.seven.movie.common.mvp.IFilterView;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import java.util.List;

public interface SearchFilterContract$View extends IFilterView {
    void addAvHeadHeader();

    void addSVideoHeader();

    MyRecyclerView getRecyclerView();

    void setData(List<PVideoPage> list);

    void setFilterInfo(int i, String str);

    void setMoreData(List<PVideoPage> list);

    void setTitle(String str);

    void showTypeError(boolean z);
}
