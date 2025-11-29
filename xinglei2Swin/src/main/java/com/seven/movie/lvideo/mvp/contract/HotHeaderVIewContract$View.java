package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.model.entity.HotTopBean;
import java.util.List;

public interface HotHeaderVIewContract$View extends IView {
    void showRank(List<LVideoPage> list);

    void showTopOne(List<HotTopBean> list);
}
