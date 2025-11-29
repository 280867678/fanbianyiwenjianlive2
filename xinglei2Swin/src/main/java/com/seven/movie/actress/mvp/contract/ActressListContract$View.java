package com.seven.movie.actress.mvp.contract;

import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;

public interface ActressListContract$View extends IPageView {
    void setAgeRange(Integer num);

    void setCup(String str);

    void setQuery(AvQueryBean avQueryBean);

    void setQueryType(Integer num);
}
