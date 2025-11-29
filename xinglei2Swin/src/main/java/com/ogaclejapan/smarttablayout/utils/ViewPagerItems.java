package com.ogaclejapan.smarttablayout.utils;

import android.content.Context;

public class ViewPagerItems extends PagerItems<ViewPagerItem> {
    public ViewPagerItems(Context context) {
        super(context);
    }

    public static ViewPagerItems$Creator with(Context context) {
        return new ViewPagerItems$Creator(context);
    }
}
