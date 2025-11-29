package com.ogaclejapan.smarttablayout.utils.v4;

import android.content.Context;
import com.ogaclejapan.smarttablayout.utils.PagerItems;

public class FragmentPagerItems extends PagerItems<FragmentPagerItem> {
    public FragmentPagerItems(Context context) {
        super(context);
    }

    public static FragmentPagerItems$Creator with(Context context) {
        return new FragmentPagerItems$Creator(context);
    }
}
