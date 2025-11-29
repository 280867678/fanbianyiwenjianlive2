package com.seven.movie.common.mvp;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.List;

public interface IFilterView extends IView {
    void refreshTabDataSuccess(List<List<String>> list);

    void setClassificationDatas(List<SearchTypep> list);
}
