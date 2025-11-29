package com.seven.movie.search.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.search.bean.RankInfo;
import java.util.List;

/* loaded from: classes3.dex */
public interface SearchHotContract {

    /* loaded from: classes3.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes3.dex */
    public interface View extends IView {
        void initView(List<RankInfo> list);
    }
}
