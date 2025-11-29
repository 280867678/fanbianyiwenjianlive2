package com.seven.movie.search.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.search.bean.RankInfo;
import java.util.List;

public interface SearchHotContract {

    public interface Model extends IModel {
    }

    public interface View extends IView {
        void initView(List<RankInfo> list);
    }
}
