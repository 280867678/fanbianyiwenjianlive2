package com.seven.movie.commonres.viewpager;

import androidx.fragment.app.FragmentManager;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentStatePagerItemAdapter;

public class FragmentNewStatePagerItemAdapter extends FragmentStatePagerItemAdapter {
    public int getItemPosition(Object obj) {
        return -2;
    }

    public FragmentNewStatePagerItemAdapter(FragmentManager fragmentManager, FragmentPagerItems fragmentPagerItems) {
        super(fragmentManager, fragmentPagerItems);
    }
}
