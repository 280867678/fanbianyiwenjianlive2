package com.slzhibo.library.ui.adapter;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import java.util.List;

public class MLUserDetailTagAdapter extends FragmentStatePagerAdapter {
    private List<LabelEntity> entityList;
    private List<BaseFragment> mFragments;

    public MLUserDetailTagAdapter(List<BaseFragment> list, List<LabelEntity> list2, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.mFragments = list;
        this.entityList = list2;
    }

    public BaseFragment getItem(int i) {
        return (BaseFragment) this.mFragments.get(i);
    }

    public int getCount() {
        return this.mFragments.size();
    }

    public CharSequence getPageTitle(int i) {
        return ((LabelEntity) this.entityList.get(i)).name;
    }
}
