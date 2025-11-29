package com.seven.movie.commonres.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.seven.movie.commonres.widget.tablayout.PagerAdapter2;
import java.util.ArrayList;
import java.util.List;

public class FragmentAdapter extends PagerAdapter2 {
    private List<Fragment> fragments = new ArrayList();
    private String[] mTitles = new String[null];

    public void setFragmentData(String[] strArr, List<Fragment> list) {
        this.mTitles = strArr;
        this.fragments = list;
    }

    public FragmentAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    public String getPageTitle(int i) {
        String[] strArr = this.mTitles;
        return strArr.length > 0 ? strArr[i] : "";
    }

    @NonNull
    public Fragment createFragment(int i) {
        return (Fragment) this.fragments.get(i);
    }

    public int getItemCount() {
        return this.fragments.size();
    }
}
