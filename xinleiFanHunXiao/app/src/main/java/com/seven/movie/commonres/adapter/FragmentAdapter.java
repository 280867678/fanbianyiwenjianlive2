package com.seven.movie.commonres.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.seven.movie.commonres.widget.tablayout.PagerAdapter2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class FragmentAdapter extends PagerAdapter2 {
    private String[] mTitles = new String[0];
    private List<Fragment> fragments = new ArrayList();

    public void setFragmentData(String[] strArr, List<Fragment> list) {
        this.mTitles = strArr;
        this.fragments = list;
    }

    public FragmentAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @Override // com.seven.movie.commonres.widget.tablayout.PagerAdapter2
    public String getPageTitle(int i) {
        String[] strArr = this.mTitles;
        return strArr.length > 0 ? strArr[i] : "";
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i) {
        return this.fragments.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.fragments.size();
    }
}
