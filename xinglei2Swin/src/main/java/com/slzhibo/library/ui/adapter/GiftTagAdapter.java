package com.slzhibo.library.ui.adapter;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.utils.StringUtils;
import java.util.List;

public class GiftTagAdapter extends FragmentStatePagerAdapter {
    private List<GiftDownloadItemEntity> entityList;
    private List<BaseFragment> mFragments;

    public GiftTagAdapter(List<BaseFragment> list, List<GiftDownloadItemEntity> list2, FragmentManager fragmentManager) {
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
        return StringUtils.formatStrLen(((GiftDownloadItemEntity) this.entityList.get(i)).name, 4);
    }
}
