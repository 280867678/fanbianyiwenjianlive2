package com.seven.movie.commonres.viewpager;

import androidx.fragment.app.FragmentManager;
import com.ogaclejapan.smarttablayout.utils.p052v4.FragmentPagerItems;
import com.ogaclejapan.smarttablayout.utils.p052v4.FragmentStatePagerItemAdapter;

/* loaded from: classes10.dex */
public class FragmentNewStatePagerItemAdapter extends FragmentStatePagerItemAdapter {
    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    public FragmentNewStatePagerItemAdapter(FragmentManager fragmentManager, FragmentPagerItems fragmentPagerItems) {
        super(fragmentManager, fragmentPagerItems);
    }
}
