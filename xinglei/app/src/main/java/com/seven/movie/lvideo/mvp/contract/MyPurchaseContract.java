package com.seven.movie.lvideo.mvp.contract;

import androidx.fragment.app.Fragment;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import java.util.List;

/* loaded from: classes13.dex */
public interface MyPurchaseContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes14.dex */
    public interface View extends IView {
        void setFragment(Fragment fragment);

        void setViewPager(List<Fragment> list, List<String> list2, int i);
    }
}
