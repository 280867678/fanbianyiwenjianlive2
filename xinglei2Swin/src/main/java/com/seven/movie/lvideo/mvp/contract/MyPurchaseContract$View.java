package com.seven.movie.lvideo.mvp.contract;

import androidx.fragment.app.Fragment;
import com.jess.arms.mvp.IView;
import java.util.List;

public interface MyPurchaseContract$View extends IView {
    void setFragment(Fragment fragment);

    void setViewPager(List<Fragment> list, List<String> list2, int i);
}
