package com.seven.movie.actress.mvp.contract;

import com.jess.arms.mvp.IView;
import java.util.List;

public interface ActressClassifyContract$View extends IView {
    void refreshTabDataSuccess(List<List<String>> list);
}
