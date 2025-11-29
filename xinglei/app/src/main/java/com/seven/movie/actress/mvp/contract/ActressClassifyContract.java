package com.seven.movie.actress.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import java.util.List;

/* loaded from: classes7.dex */
public interface ActressClassifyContract {

    /* loaded from: classes8.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes8.dex */
    public interface View extends IView {
        void refreshTabDataSuccess(List<List<String>> list);
    }
}
